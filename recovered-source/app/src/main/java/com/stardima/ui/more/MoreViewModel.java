package com.stardima.ui.more;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;

/* JADX INFO: loaded from: classes3.dex */
public class MoreViewModel extends AndroidViewModel {
    private final FirebaseAuthManager authManager;
    private final MutableLiveData<AuthState> authState;
    private final FirebaseAuth.AuthStateListener authStateListener;
    private final MutableLiveData<Boolean> logoutEvent;

    public LiveData<Boolean> getLogoutEvent() {
        return this.logoutEvent;
    }

    public MoreViewModel(Application application) {
        super(application);
        this.authState = new MutableLiveData<>();
        this.logoutEvent = new MutableLiveData<>();
        FirebaseAuthManager firebaseAuthManager = new FirebaseAuthManager(application);
        this.authManager = firebaseAuthManager;
        FirebaseAuth.AuthStateListener authStateListener = new FirebaseAuth.AuthStateListener() { // from class: com.stardima.ui.more.MoreViewModel$$ExternalSyntheticLambda0
            @Override // com.google.firebase.auth.FirebaseAuth.AuthStateListener
            public final void onAuthStateChanged(FirebaseAuth firebaseAuth) {
                m1576lambda$new$0$comstardimauimoreMoreViewModel(firebaseAuth);
            }
        };
        this.authStateListener = authStateListener;
        firebaseAuthManager.addAuthStateListener(authStateListener);
        refreshUserData();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-stardima-ui-more-MoreViewModel, reason: not valid java name */
    /* synthetic */ void m1576lambda$new$0$comstardimauimoreMoreViewModel(FirebaseAuth firebaseAuth) {
        updateAuthState(firebaseAuth.getCurrentUser());
    }

    public void refreshUserData() {
        updateAuthState(this.authManager.getCurrentUser());
    }

    private void updateAuthState(FirebaseUser currentUser) {
        String userAvatar;
        if (currentUser != null) {
            if (currentUser.getPhotoUrl() != null) {
                userAvatar = currentUser.getPhotoUrl().toString();
            } else {
                userAvatar = getUserAvatar(getApplication());
            }
            this.authState.postValue(new AuthState(true, currentUser.getDisplayName(), currentUser.getEmail(), userAvatar));
            return;
        }
        this.authState.postValue(new AuthState(false, null, null, null));
    }

    public LiveData<AuthState> getAuthState() {
        return this.authState;
    }

    private String getUserAvatar(Context context) {
        return SecureSettingsManager.getInstance(context).getString(FirebaseAuthManager.USER_AVATAR, "");
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.authManager.removeAuthStateListener(this.authStateListener);
    }

    public static class AuthState {
        public final String avatar;
        public final String displayName;
        public final String email;
        public final boolean isAuthenticated;

        public AuthState(boolean isAuthenticated, String displayName, String email, String avatar) {
            this.isAuthenticated = isAuthenticated;
            this.displayName = displayName;
            this.email = email;
            this.avatar = avatar;
        }
    }
}
