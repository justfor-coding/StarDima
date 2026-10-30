package com.stardima.managers;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.messaging.Constants;
import com.stardima.SplashScreen;
import com.stardima.models.User;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.request.GoogleLoginRequest;
import com.stardima.request.LoginRequest;
import com.stardima.request.One2AuthLoginRequest;
import com.stardima.request.RegisterRequest;
import com.stardima.request.UpdateRequest;
import com.stardima.response.LoginResponse;
import com.stardima.response.OAuthResponse;
import com.stardima.response.RegisterResponse;
import com.stardima.response.UpdateResponse;
import com.stardima.ui.auth.AuthListener;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.utils.ErrorMapper;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Objects;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class FirebaseAuthManager {
    private static final String AUTH_URL = "https://v2.one2auth.com/oauth/authorize";
    public static final String BIO = "user_bio";
    private static final String CLIENT_ID = "Os23gkHrg47orB+7fEJcz2oeZzK5sOhNq/SRUUsaGmODxb7zZAABJyHfNKlN1kMN";
    private static final String CLIENT_SECRET = "";
    public static final String IS_PREMIUM = "is_premium";
    public static final String KEY_TOKEN = "server_token";
    public static final String PREFS_NAME = "app_prefs";
    private static final String REDIRECT_URI = "9yiAYXHmHY3EjCTcS08LVh+BgZaQG8C6Yc6z2eAyjb0=";
    public static final String USER_AVATAR = "user_avatar";
    public static final String USER_COVER = "user_cover";
    public static final String USER_ID = "user_id";
    public static final String USER_USERNAME = "user_username";
    private final Context context;
    private final FirebaseAuth mAuth = FirebaseAuth.getInstance();

    public FirebaseAuthManager(Context context) {
        this.context = context.getApplicationContext();
    }

    public void addAuthStateListener(FirebaseAuth.AuthStateListener listener) {
        this.mAuth.addAuthStateListener(listener);
    }

    public String getUserID() {
        return String.valueOf(SecureSettingsManager.getInstance(this.context).getInt(USER_ID, 0));
    }

    public String getUserName() {
        return SecureSettingsManager.getInstance(this.context).getString(USER_USERNAME, "Guest");
    }

    public String getUserAvatar() {
        return SecureSettingsManager.getInstance(this.context).getString(USER_AVATAR, "");
    }

    public void removeAuthStateListener(FirebaseAuth.AuthStateListener listener) {
        this.mAuth.removeAuthStateListener(listener);
    }

    public void updateUserPremiumStatus(boolean isPremium) {
        SecureSettingsManager.getInstance(this.context).putBoolean(IS_PREMIUM, isPremium);
    }

    public static boolean isUserPremiumLocal(Context context) {
        return SecureSettingsManager.getInstance(context).getBoolean(IS_PREMIUM, false);
    }

    public void startOne2AuthLogin(Context activityContext) {
        CryptoManager.decrypt(AUTH_URL);
        Uri uriBuild = Uri.parse(AUTH_URL).buildUpon().appendQueryParameter("client_id", CryptoManager.decrypt(CLIENT_ID)).appendQueryParameter("redirect_uri", CryptoManager.decrypt(REDIRECT_URI)).appendQueryParameter("response_type", "code").build();
        try {
            try {
                new CustomTabsIntent.Builder().build().launchUrl(activityContext, uriBuild);
            } catch (Exception unused) {
                Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
                intent.addFlags(268435456);
                activityContext.startActivity(intent);
            }
        } catch (Exception unused2) {
        }
    }

    public void exchangeCodeForToken(String code, final AuthListener listener) {
        ApiClient.getOne2AuthRetrofit().exchangeToken("authorization_code", CryptoManager.decrypt(CLIENT_ID), CryptoManager.decrypt(CLIENT_SECRET), CryptoManager.decrypt(REDIRECT_URI), code).enqueue(new Callback<OAuthResponse>() { // from class: com.stardima.managers.FirebaseAuthManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<OAuthResponse> call, Response<OAuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    SecureSettingsManager.getInstance(FirebaseAuthManager.this.context).putString("ONE2AUTH_TOKEN", response.body().getAccessToken());
                    FirebaseAuthManager.this.loginToBackendServer(response.body().getUser(), listener);
                    return;
                }
                FirebaseAuthManager.this.handleErrorResponse(response.errorBody(), listener);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<OAuthResponse> call, Throwable t) {
                FirebaseAuthManager.this.postFailure(listener, ErrorMapper.getFriendlyError(t));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginToBackendServer(User oauthUser, final AuthListener listener) {
        ((ApiService) ApiClient.getRetrofit(this.context).create(ApiService.class)).one2authBackendLogin(new One2AuthLoginRequest(String.valueOf(oauthUser.getId()), oauthUser.getEmail(), oauthUser.getName(), oauthUser.getAvatar())).enqueue(new Callback<LoginResponse>() { // from class: com.stardima.managers.FirebaseAuthManager.2
            @Override // retrofit2.Callback
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("AuthManager", "Backend Login Success! Token: " + response.body().getToken());
                    FirebaseAuthManager.this.saveUserDataLocally(response.body().getToken(), response.body().getUser());
                    FirebaseAuthManager.this.postSuccess(listener);
                } else {
                    Log.e("AuthManager", "Backend Sync Failed");
                    FirebaseAuthManager.this.handleErrorResponse(response.errorBody(), listener);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                FirebaseAuthManager.this.postFailure(listener, ErrorMapper.getFriendlyError(t));
            }
        });
    }

    public void logoutUser(final AuthListener listener) {
        String userToken = getUserToken(this.context);
        if (userToken != null) {
            ApiClient.getOne2AuthRetrofit().revokeToken("Bearer " + userToken).enqueue(new Callback<Void>() { // from class: com.stardima.managers.FirebaseAuthManager.3
                @Override // retrofit2.Callback
                public void onResponse(Call<Void> call, Response<Void> response) {
                    Log.d("AuthManager", "Token revoked on server");
                    FirebaseAuthManager.this.performLocalLogout(listener);
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<Void> call, Throwable t) {
                    Log.e("AuthManager", "Revoke failed on network, forcing local logout");
                    FirebaseAuthManager.this.performLocalLogout(listener);
                }
            });
        } else {
            performLocalLogout(listener);
        }
    }

    public void performLocalLogout(AuthListener listener) {
        this.mAuth.signOut();
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(this.context);
        secureSettingsManager.remove(KEY_TOKEN);
        secureSettingsManager.remove(USER_ID);
        secureSettingsManager.remove("user_name");
        secureSettingsManager.remove("user_email");
        secureSettingsManager.remove(USER_AVATAR);
        secureSettingsManager.remove(USER_USERNAME);
        secureSettingsManager.remove(USER_COVER);
        secureSettingsManager.remove(BIO);
        secureSettingsManager.remove("user_type");
        secureSettingsManager.remove("coins");
        secureSettingsManager.remove("xp");
        secureSettingsManager.remove("streak_count");
        secureSettingsManager.remove("last_sub_check_time");
        secureSettingsManager.remove(IS_PREMIUM);
        secureSettingsManager.remove("ONE2AUTH_TOKEN");
        secureSettingsManager.remove(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIBED_STATUS));
        secureSettingsManager.remove(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_ENDS_AT));
        secureSettingsManager.remove(CryptoManager.decrypt(SplashScreen.PREF_SUBSCRIPTION_STATUS));
        if (listener != null) {
            listener.onSuccess();
        }
    }

    public void registerUser(final String name, final String email, final String password, String sex, Bitmap selectedAvatarBitmap, final AuthListener listener) {
        Exception exc;
        String str = null;
        try {
            ApiService apiService = (ApiService) ApiClient.getRetrofit(this.context).create(ApiService.class);
            if (selectedAvatarBitmap != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    selectedAvatarBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    str = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (Exception e) {
                    exc = e;
                    postFailure(listener, ErrorMapper.getFriendlyError(exc));
                }
            } else {
                str = null;
            }
            try {
                apiService.registerUser(new RegisterRequest(name, email, password, password, sex, str)).enqueue(new Callback<RegisterResponse>() { // from class: com.stardima.managers.FirebaseAuthManager.4
                    @Override // retrofit2.Callback
                    public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                        try {
                            if (response.isSuccessful() && response.body() != null) {
                                RegisterResponse registerResponseBody = response.body();
                                FirebaseAuthManager.this.saveUserDataLocally(registerResponseBody.getToken(), registerResponseBody.getUser());
                                FirebaseAuthManager.this.createFirebaseUser(name, email, password, registerResponseBody.getUser().getAvatar(), listener);
                                return;
                            }
                            FirebaseAuthManager.this.handleErrorResponse(response.errorBody(), listener);
                        } catch (Exception e2) {
                            FirebaseAuthManager.this.postFailure(listener, e2.getLocalizedMessage());
                        }
                    }

                    @Override // retrofit2.Callback
                    public void onFailure(Call<RegisterResponse> call, Throwable t) {
                        FirebaseAuthManager.this.postFailure(listener, ErrorMapper.getFriendlyError(t));
                    }
                });
            } catch (Exception e2) {
                exc = e2;
                postFailure(listener, ErrorMapper.getFriendlyError(exc));
            }
        } catch (Exception e3) {
            postFailure(listener, ErrorMapper.getFriendlyError(e3));
        }
    }

    public void signInWithGoogle(String idToken, final String sex, final AuthListener listener) {
        this.mAuth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null)).addOnCompleteListener(new OnCompleteListener() { // from class: com.stardima.managers.FirebaseAuthManager$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                m1090xb8cdcb93(sex, listener, task);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$signInWithGoogle$0$com-stardima-managers-FirebaseAuthManager, reason: not valid java name */
    /* synthetic */ void m1090xb8cdcb93(String str, AuthListener authListener, Task task) {
        if (task.isSuccessful()) {
            FirebaseUser currentUser = this.mAuth.getCurrentUser();
            if (currentUser != null) {
                registerOrLoginGoogleUser(currentUser, str, authListener);
                return;
            } else {
                postFailure(authListener, "عذراً، لم نتمكن من العثور على بيانات المستخدم.");
                return;
            }
        }
        postFailure(authListener, ErrorMapper.getFriendlyError(task.getException()));
    }

    public void registerOrLoginGoogleUser(final FirebaseUser firebaseUser, String sex, final AuthListener listener) {
        new Thread(new Runnable() { // from class: com.stardima.managers.FirebaseAuthManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1089x795d3a0(firebaseUser, listener);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$registerOrLoginGoogleUser$1$com-stardima-managers-FirebaseAuthManager, reason: not valid java name */
    /* synthetic */ void m1089x795d3a0(FirebaseUser firebaseUser, final AuthListener authListener) {
        try {
            String uid = firebaseUser.getUid();
            String email = firebaseUser.getEmail();
            String displayName = firebaseUser.getDisplayName();
            Uri photoUrl = firebaseUser.getPhotoUrl();
            String str = null;
            if (photoUrl != null) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(photoUrl.toString()).openConnection();
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    if (bitmapDecodeStream != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        str = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            ((ApiService) ApiClient.getRetrofit(this.context).create(ApiService.class)).googleLogin(new GoogleLoginRequest(uid, email, displayName, str)).enqueue(new Callback<LoginResponse>() { // from class: com.stardima.managers.FirebaseAuthManager.5
                @Override // retrofit2.Callback
                public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        FirebaseAuthManager.this.saveUserDataLocally(response.body().getToken(), response.body().getUser());
                        FirebaseAuthManager.this.postSuccess(authListener);
                    } else {
                        FirebaseAuthManager.this.handleErrorResponse(response.errorBody(), authListener);
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<LoginResponse> call, Throwable t) {
                    FirebaseAuthManager.this.postFailure(authListener, ErrorMapper.getFriendlyError(t));
                }
            });
        } catch (Exception e2) {
            postFailure(authListener, ErrorMapper.getFriendlyError(e2));
        }
    }

    /* JADX INFO: renamed from: com.stardima.managers.FirebaseAuthManager$6, reason: invalid class name */
    class AnonymousClass6 implements Callback<LoginResponse> {
        final /* synthetic */ String val$email;
        final /* synthetic */ AuthListener val$listener;
        final /* synthetic */ String val$password;

        AnonymousClass6(final String val$email, final String val$password, final AuthListener val$listener) {
            this.val$email = val$email;
            this.val$password = val$password;
            this.val$listener = val$listener;
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
            if (response.isSuccessful() && response.body() != null) {
                FirebaseAuthManager.this.saveUserDataLocally(response.body().getToken(), response.body().getUser());
                Task<AuthResult> taskSignInWithEmailAndPassword = FirebaseAuthManager.this.mAuth.signInWithEmailAndPassword(this.val$email, this.val$password);
                final AuthListener authListener = this.val$listener;
                taskSignInWithEmailAndPassword.addOnCompleteListener(new OnCompleteListener() { // from class: com.stardima.managers.FirebaseAuthManager$6$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        m1091lambda$onResponse$0$comstardimamanagersFirebaseAuthManager$6(authListener, task);
                    }
                });
                return;
            }
            FirebaseAuthManager.this.handleErrorResponse(response.errorBody(), this.val$listener);
        }

        /* JADX INFO: renamed from: lambda$onResponse$0$com-stardima-managers-FirebaseAuthManager$6, reason: not valid java name */
        /* synthetic */ void m1091lambda$onResponse$0$comstardimamanagersFirebaseAuthManager$6(AuthListener authListener, Task task) {
            if (task.isSuccessful()) {
                FirebaseAuthManager.this.postSuccess(authListener);
            } else {
                FirebaseAuthManager.this.postFailure(authListener, ErrorMapper.getFriendlyError(task.getException()));
            }
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<LoginResponse> call, Throwable t) {
            FirebaseAuthManager.this.postFailure(this.val$listener, ErrorMapper.getFriendlyError(t));
        }
    }

    public void loginUser(String email, String password, AuthListener listener) {
        ((ApiService) ApiClient.getRetrofit(this.context).create(ApiService.class)).login(new LoginRequest(email, password)).enqueue(new AnonymousClass6(email, password, listener));
    }

    public void updateUserFull(final Context context, String name, String username, String bio, String password, Bitmap avatarBitmap, Bitmap coverBitmap, final AuthListener listener) {
        String str;
        try {
            String userToken = getUserToken(context);
            if (userToken == null) {
                postFailure(listener, "الرمز المميز غير موجود");
                return;
            }
            String str2 = null;
            if (avatarBitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                avatarBitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
                str = "data:image/jpeg;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            } else {
                str = null;
            }
            if (coverBitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                coverBitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream2);
                str2 = "data:image/jpeg;base64," + Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
            }
            UpdateRequest updateRequest = new UpdateRequest();
            updateRequest.setName(name);
            updateRequest.setUsername(username);
            updateRequest.setBio(bio);
            updateRequest.setCover_photo(str2);
            updateRequest.setPassword(password);
            if (password != null && !password.isEmpty()) {
                updateRequest.setPassword_confirmation(password);
            }
            updateRequest.setAvatar(str);
            ((ApiService) ApiClient.getRetrofit(context).create(ApiService.class)).updateUser("Bearer " + userToken, updateRequest).enqueue(new Callback<UpdateResponse>() { // from class: com.stardima.managers.FirebaseAuthManager.7
                @Override // retrofit2.Callback
                public void onResponse(Call<UpdateResponse> call, Response<UpdateResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        UpdateResponse updateResponseBody = response.body();
                        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(context);
                        secureSettingsManager.putString("user_name", updateResponseBody.getUser().getName());
                        secureSettingsManager.putString("user_email", updateResponseBody.getUser().getEmail());
                        secureSettingsManager.putString(FirebaseAuthManager.USER_AVATAR, updateResponseBody.getUser().getAvatar());
                        secureSettingsManager.putString(FirebaseAuthManager.USER_USERNAME, updateResponseBody.getUser().getUsername());
                        secureSettingsManager.putString(FirebaseAuthManager.USER_COVER, updateResponseBody.getUser().getCoverPhoto());
                        secureSettingsManager.putString(FirebaseAuthManager.BIO, updateResponseBody.getUser().getBio());
                        FirebaseAuthManager.this.postSuccess(listener);
                        return;
                    }
                    FirebaseAuthManager.this.handleErrorResponse(response.errorBody(), listener);
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<UpdateResponse> call, Throwable t) {
                    FirebaseAuthManager.this.postFailure(listener, ErrorMapper.getFriendlyError(t));
                }
            });
        } catch (Exception e) {
            postFailure(listener, ErrorMapper.getFriendlyError(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveUserDataLocally(String token, User user) {
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(this.context);
        secureSettingsManager.putString(KEY_TOKEN, token);
        secureSettingsManager.putLong(USER_ID, user.getId());
        secureSettingsManager.putString("user_name", user.getName());
        secureSettingsManager.putString("user_email", user.getEmail());
        secureSettingsManager.putString(USER_AVATAR, user.getAvatar());
        secureSettingsManager.putString(USER_USERNAME, user.getUsername());
        secureSettingsManager.putString(USER_COVER, user.getCoverPhoto());
        secureSettingsManager.putString(BIO, user.getBio());
        secureSettingsManager.putString("user_type", user.getTypeAcc());
        secureSettingsManager.putLong("coins", user.getCoins());
        secureSettingsManager.putLong("xp", user.getXp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleErrorResponse(ResponseBody errorBody, AuthListener listener) {
        String string = null;
        String str = "عذراً، فشل الاتصال بخادم ستارديما. يرجى المحاولة لاحقاً.";
        if (errorBody != null) {
            try {
                String strTrim = errorBody.string().trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("<!DOCTYPE") || strTrim.startsWith("<html")) {
                        string = "استجابة غير صالحة من الخادم (HTML). يرجى التحقق من إعدادات النطاق.";
                    } else {
                        JSONObject jSONObject = new JSONObject(strTrim);
                        if (jSONObject.has("message")) {
                            string = jSONObject.getString("message");
                        } else if (jSONObject.has(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                            string = jSONObject.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                        }
                    }
                    if (string != null) {
                        str = string;
                    }
                }
            } catch (Exception e) {
                Log.e("AuthManager", "Suppressed parser error (empty or malformed payload)", e);
            }
        }
        postFailure(listener, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createFirebaseUser(final String name, final String email, final String password, final String avatarUrl, final AuthListener listener) {
        this.mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener() { // from class: com.stardima.managers.FirebaseAuthManager$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                m1088x1e9fb164(avatarUrl, name, listener, email, password, task);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$createFirebaseUser$4$com-stardima-managers-FirebaseAuthManager, reason: not valid java name */
    /* synthetic */ void m1088x1e9fb164(String str, String str2, final AuthListener authListener, String str3, String str4, Task task) {
        if (task.isSuccessful()) {
            FirebaseUser currentUser = this.mAuth.getCurrentUser();
            if (currentUser != null) {
                currentUser.updateProfile(new UserProfileChangeRequest.Builder().setDisplayName(str2).setPhotoUri(str != null ? Uri.parse(str) : null).build()).addOnCompleteListener(new OnCompleteListener() { // from class: com.stardima.managers.FirebaseAuthManager$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task2) {
                        m1086x541cd3e2(authListener, task2);
                    }
                });
                return;
            }
            return;
        }
        if (((Exception) Objects.requireNonNull(task.getException())).getMessage().contains("email address is already in use")) {
            this.mAuth.signInWithEmailAndPassword(str3, str4).addOnCompleteListener(new OnCompleteListener() { // from class: com.stardima.managers.FirebaseAuthManager$$ExternalSyntheticLambda3
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    m1087x395e42a3(authListener, task2);
                }
            });
        } else {
            postFailure(authListener, task.getException().getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$createFirebaseUser$2$com-stardima-managers-FirebaseAuthManager, reason: not valid java name */
    /* synthetic */ void m1086x541cd3e2(AuthListener authListener, Task task) {
        postSuccess(authListener);
    }

    /* JADX INFO: renamed from: lambda$createFirebaseUser$3$com-stardima-managers-FirebaseAuthManager, reason: not valid java name */
    /* synthetic */ void m1087x395e42a3(AuthListener authListener, Task task) {
        if (task.isSuccessful()) {
            postSuccess(authListener);
        } else {
            postFailure(authListener, "Email used");
        }
    }

    public static String getUserToken(Context context) {
        return SecureSettingsManager.getInstance(context).getString(KEY_TOKEN, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postSuccess(AuthListener listener) {
        if (listener != null) {
            listener.onSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postFailure(AuthListener listener, String message) {
        if (listener != null) {
            listener.onFailure(message);
        }
    }

    public FirebaseUser getCurrentUser() {
        return this.mAuth.getCurrentUser();
    }
}
