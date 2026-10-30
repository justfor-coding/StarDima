package com.stardima.ui.more;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.onesignal.OneSignal;
import com.stardima.SplashScreen;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.ui.auth.AuthListener;
import com.stardima.ui.auth.AuthResult;
import com.stardima.ui.tools.CryptoManager;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AuthViewModel extends AndroidViewModel {
    private static OkHttpClient sharedClient;
    private final MutableLiveData<String> SubscribeStatusLiveData;
    private final MutableLiveData<AuthResult> authResultLiveData;
    private final MutableLiveData<AuthviewState> authState;
    private final FirebaseAuth.AuthStateListener authStateListener;
    private final OkHttpClient client;
    private final MutableLiveData<FirebaseUser> currentUserLiveData;
    private final FirebaseAuthManager firebaseAuthManager;
    private final MutableLiveData<Boolean> isSubscribedLiveData;
    private final MutableLiveData<AuthResult> updateResultLiveData;

    private static synchronized OkHttpClient getSharedClient() {
        if (sharedClient == null) {
            sharedClient = new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).retryOnConnectionFailure(true).build();
        }
        return sharedClient;
    }

    public AuthViewModel(Application application) {
        super(application);
        this.authResultLiveData = new MutableLiveData<>();
        this.updateResultLiveData = new MutableLiveData<>();
        this.currentUserLiveData = new MutableLiveData<>();
        this.authState = new MutableLiveData<>();
        this.isSubscribedLiveData = new MutableLiveData<>();
        this.SubscribeStatusLiveData = new MutableLiveData<>();
        FirebaseAuthManager firebaseAuthManager = new FirebaseAuthManager(application);
        this.firebaseAuthManager = firebaseAuthManager;
        this.client = getSharedClient();
        FirebaseAuth.AuthStateListener authStateListener = new FirebaseAuth.AuthStateListener() { // from class: com.stardima.ui.more.AuthViewModel$$ExternalSyntheticLambda0
            @Override // com.google.firebase.auth.FirebaseAuth.AuthStateListener
            public final void onAuthStateChanged(FirebaseAuth firebaseAuth) {
                m1535lambda$new$0$comstardimauimoreAuthViewModel(firebaseAuth);
            }
        };
        this.authStateListener = authStateListener;
        firebaseAuthManager.addAuthStateListener(authStateListener);
        refreshUserData();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-stardima-ui-more-AuthViewModel, reason: not valid java name */
    /* synthetic */ void m1535lambda$new$0$comstardimauimoreAuthViewModel(FirebaseAuth firebaseAuth) {
        refreshUserData();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.firebaseAuthManager.removeAuthStateListener(this.authStateListener);
    }

    public void fetchCurrentUser() {
        this.currentUserLiveData.postValue(this.firebaseAuthManager.getCurrentUser());
        refreshUserData();
    }

    public void clearSession() {
        clearSubscriptionData();
        this.firebaseAuthManager.logoutUser(null);
        this.authState.postValue(new AuthviewState(false, null, null, null, null, null, null, null));
    }

    public void refreshUserData() {
        boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(getApplication());
        String userStatusSubscribed = SplashScreen.getUserStatusSubscribed(getApplication());
        this.isSubscribedLiveData.postValue(Boolean.valueOf(zIsUserSubscribed));
        this.SubscribeStatusLiveData.postValue(userStatusSubscribed);
        this.currentUserLiveData.postValue(this.firebaseAuthManager.getCurrentUser());
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(getApplication());
        String string = secureSettingsManager.getString(FirebaseAuthManager.KEY_TOKEN, null);
        int i = secureSettingsManager.getInt(FirebaseAuthManager.USER_ID, 0);
        if (string != null) {
            updateAuthStateFromSecureSettings(secureSettingsManager);
            if (i > 0) {
                OneSignal.setExternalUserId(String.valueOf(i));
                return;
            }
            return;
        }
        clearSubscriptionData();
        OneSignal.removeExternalUserId();
        this.authState.postValue(new AuthviewState(false, null, null, null, null, null, null, null));
    }

    private void updateAuthStateFromSecureSettings(SecureSettingsManager sm) {
        fetchSubscriptionStatus();
        String string = sm.getString("user_name", "User");
        String string2 = sm.getString("user_email", "");
        String string3 = sm.getString(FirebaseAuthManager.USER_AVATAR, null);
        this.authState.postValue(new AuthviewState(true, string, sm.getString(FirebaseAuthManager.USER_USERNAME, ""), string2, string3, "custom", sm.getString(FirebaseAuthManager.USER_COVER, ""), sm.getString(FirebaseAuthManager.BIO, "")));
    }

    public void fetchSubscriptionStatus() {
        fetchSubscriptionStatus(null);
    }

    public void fetchSubscriptionStatus(final Runnable onComplete) {
        Context applicationContext = getApplication().getApplicationContext();
        String certificateSHA256Fingerprint = SplashScreen.EnvironmentGuardian.getCertificateSHA256Fingerprint(applicationContext);
        final SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(applicationContext);
        String string = secureSettingsManager.getString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), null);
        String string2 = secureSettingsManager.getString(FirebaseAuthManager.KEY_TOKEN, null);
        if (string == null || string2 == null) {
            saveSubscriptionStatus(false, null, "free");
            if (onComplete != null) {
                onComplete.run();
                return;
            }
            return;
        }
        long j = secureSettingsManager.getLong("last_sub_check_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (secureSettingsManager.getBoolean(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIBED_STATUS), false) && jCurrentTimeMillis - j < 86400000) {
            Log.d("AuthViewModel", "Skipping network check. Preserving active VIP subscription from secure cache.");
            this.isSubscribedLiveData.postValue(true);
            this.SubscribeStatusLiveData.postValue(secureSettingsManager.getString(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_STATUS), "active"));
            if (onComplete != null) {
                onComplete.run();
                return;
            }
            return;
        }
        this.client.newCall(new Request.Builder().url(string + CryptoManager.decrypt(SplashScreen.SUBSCRIPTION_API_SUFFIX_ENC)).addHeader("X-App-Signature", certificateSHA256Fingerprint).addHeader(CryptoManager.decrypt("jHiE7aEcifgU/pHVn7DHWg=="), SplashScreen.API_KEY).addHeader(CryptoManager.decrypt("M6TbMU58/Inyut36FDvMFg=="), "Bearer " + string2).addHeader(CryptoManager.decrypt("nvrg0bXqyuUZ9j3ujxfQBA=="), CryptoManager.decrypt("b5Rx4LRQGSFZbvh5AtOVPw==")).get().build()).enqueue(new Callback() { // from class: com.stardima.ui.more.AuthViewModel.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Log.w("AuthViewModel", "Subscription check API failure. Keeping cached VIP status active.");
                SecureSettingsManager secureSettingsManager2 = SecureSettingsManager.getInstance(AuthViewModel.this.getApplication());
                boolean z = secureSettingsManager2.getBoolean(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIBED_STATUS), false);
                String string3 = secureSettingsManager2.getString(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_STATUS), "free");
                AuthViewModel.this.isSubscribedLiveData.postValue(Boolean.valueOf(z));
                AuthViewModel.this.SubscribeStatusLiveData.postValue(string3);
                Runnable runnable = onComplete;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    try {
                        if (response.isSuccessful() && response.body() != null) {
                            JSONObject jSONObject = new JSONObject(response.body().string());
                            AuthViewModel.this.saveSubscriptionStatus(jSONObject.optBoolean("is_subscribed", false), jSONObject.optString("ends_at", null), jSONObject.optString("status", null));
                            secureSettingsManager.putLong("last_sub_check_time", System.currentTimeMillis());
                        } else if (response.code() == 401) {
                            AuthViewModel.this.saveSubscriptionStatus(false, null, "free");
                        }
                        if (response != null) {
                            response.close();
                        }
                        Runnable runnable = onComplete;
                        if (runnable != null) {
                            runnable.run();
                        }
                    } catch (Exception e) {
                        Log.e("AuthViewModel", "JSON Error", e);
                    } finally {
                        Runnable runnable2 = onComplete;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                } catch (Throwable th) {
                    if (response != null) {
                        try {
                            response.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
    }

    private void clearSubscriptionData() {
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(getApplication());
        secureSettingsManager.remove(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIBED_STATUS));
        secureSettingsManager.remove(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_ENDS_AT));
        secureSettingsManager.remove(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_STATUS));
        secureSettingsManager.remove("last_sub_check_time");
        this.isSubscribedLiveData.postValue(false);
        this.SubscribeStatusLiveData.postValue("free");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSubscriptionStatus(boolean isSubscribed, String endsAt, String status) {
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(getApplication());
        secureSettingsManager.putBoolean(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIBED_STATUS), isSubscribed);
        secureSettingsManager.putString(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_ENDS_AT), endsAt);
        secureSettingsManager.putString(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_STATUS), status);
        this.isSubscribedLiveData.postValue(Boolean.valueOf(isSubscribed));
        this.SubscribeStatusLiveData.postValue(status);
    }

    public LiveData<AuthResult> getAuthResult() {
        return this.authResultLiveData;
    }

    public LiveData<AuthResult> getUpdateResult() {
        return this.updateResultLiveData;
    }

    public LiveData<FirebaseUser> getCurrentUser() {
        return this.currentUserLiveData;
    }

    public LiveData<AuthviewState> getAuthState() {
        return this.authState;
    }

    public LiveData<Boolean> getIsSubscribed() {
        return this.isSubscribedLiveData;
    }

    public LiveData<String> getStatusSubscribed() {
        return this.SubscribeStatusLiveData;
    }

    public void startOne2AuthLogin(Context context) {
        this.firebaseAuthManager.startOne2AuthLogin(context);
    }

    public void handleOne2AuthCode(String code) {
        this.firebaseAuthManager.exchangeCodeForToken(code, new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.2
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, "Login Success"));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(false, message));
            }
        });
    }

    public void forceRefreshAll() {
        refreshUserData();
        fetchSubscriptionStatus();
    }

    public void logout() {
        clearSubscriptionData();
        this.firebaseAuthManager.logoutUser(new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.3
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, "Logged out"));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, "Logged out locally"));
                AuthViewModel.this.refreshUserData();
            }
        });
    }

    public void updateUser(String name, String username, String bio, String password, Bitmap avatarBitmap, Bitmap selectedCoverBitmap) {
        this.firebaseAuthManager.updateUserFull(getApplication().getApplicationContext(), name, username, bio, password, avatarBitmap, selectedCoverBitmap, new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.4
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.updateResultLiveData.postValue(new AuthResult(true, null));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.updateResultLiveData.postValue(new AuthResult(false, message));
            }
        });
    }

    public void loginWithGoogle(String idToken) {
        this.firebaseAuthManager.signInWithGoogle(idToken, "male", new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.5
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, null));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(false, message));
            }
        });
    }

    public void registerUser(String email, String password, String displayName, String sex, Bitmap image) {
        this.firebaseAuthManager.registerUser(displayName, email, password, sex, image, new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.6
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, null));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(false, message));
            }
        });
    }

    public void loginUser(String email, String password) {
        this.firebaseAuthManager.loginUser(email, password, new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.7
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, null));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(false, message));
            }
        });
    }

    public void loginOrRegisterWithGoogle(FirebaseUser firebaseUser, String sex) {
        if (firebaseUser == null) {
            return;
        }
        this.firebaseAuthManager.registerOrLoginGoogleUser(firebaseUser, sex, new AuthListener() { // from class: com.stardima.ui.more.AuthViewModel.8
            @Override // com.stardima.ui.auth.AuthListener
            public void onSuccess() {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(true, null));
                AuthViewModel.this.refreshUserData();
            }

            @Override // com.stardima.ui.auth.AuthListener
            public void onFailure(String message) {
                AuthViewModel.this.authResultLiveData.postValue(new AuthResult(false, message));
            }
        });
    }

    public static class AuthviewState {
        public final String avatar;
        public final String bio;
        public final String cover;
        public final String displayName;
        public final String email;
        public final boolean isAuthenticated;
        public final String provider;
        public final String username;

        public AuthviewState(boolean isAuthenticated, String displayName, String username, String email, String avatar, String provider, String cover, String bio) {
            this.isAuthenticated = isAuthenticated;
            this.displayName = displayName;
            this.username = username;
            this.email = email;
            this.avatar = avatar;
            this.provider = provider;
            this.cover = cover;
            this.bio = bio;
        }
    }
}
