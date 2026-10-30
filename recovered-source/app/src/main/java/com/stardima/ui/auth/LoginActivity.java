package com.stardima.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.onesignal.OneSignal;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.managers.TraceManager;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.more.AuthViewModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class LoginActivity extends BaseActivity {
    private AuthViewModel authViewModel;
    private LinearLayout btnOne2Auth;
    private ProgressBar progressBar;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        setContentView(R.layout.fragment_login);
        initializeViews();
        setupListeners();
        observeLoginResult();
    }

    private void initializeViews() {
        this.btnOne2Auth = (LinearLayout) findViewById(R.id.btn_one2auth);
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar_login);
    }

    private void setupListeners() {
        this.btnOne2Auth.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.LoginActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1153lambda$setupListeners$0$comstardimauiauthLoginActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupListeners$0$com-stardima-ui-auth-LoginActivity, reason: not valid java name */
    /* synthetic */ void m1153lambda$setupListeners$0$comstardimauiauthLoginActivity(View view) {
        setLoading(true);
        this.authViewModel.startOne2AuthLogin(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        processOAuthRedirect();
    }

    @Override // com.stardima.ui.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        processOAuthRedirect();
    }

    private void processOAuthRedirect() {
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("oauth_code")) {
            return;
        }
        String stringExtra = intent.getStringExtra("oauth_code");
        intent.removeExtra("oauth_code");
        setLoading(true);
        this.authViewModel.handleOne2AuthCode(stringExtra);
    }

    public String getUserToken() {
        return SecureSettingsManager.getInstance(this).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    public int getUserID() {
        return SecureSettingsManager.getInstance(this).getInt(FirebaseAuthManager.USER_ID, 0);
    }

    private void observeLoginResult() {
        this.authViewModel.getAuthResult().observe(this, new Observer() { // from class: com.stardima.ui.auth.LoginActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1152lambda$observeLoginResult$1$comstardimauiauthLoginActivity((AuthResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeLoginResult$1$com-stardima-ui-auth-LoginActivity, reason: not valid java name */
    /* synthetic */ void m1152lambda$observeLoginResult$1$comstardimauiauthLoginActivity(AuthResult authResult) {
        setLoading(false);
        if (!authResult.isSuccess()) {
            Log.d("LoginActivity", "Login Failed: " + authResult.getErrorMessage());
            MyApp.getInstance().showCustomToast("فشل تسجيل الدخول: " + authResult.getErrorMessage(), R.drawable.ic_error);
            this.authViewModel.clearSession();
        } else {
            if (getUserToken() != null) {
                TraceManager.getInstance().setSession(getUserToken(), (ApiService) ApiClient.getRetrofit(this).create(ApiService.class));
                OneSignal.setExternalUserId(String.valueOf(getUserID()), new OneSignal.OSExternalUserIdUpdateCompletionHandler() { // from class: com.stardima.ui.auth.LoginActivity.1
                    @Override // com.onesignal.OneSignal.OSExternalUserIdUpdateCompletionHandler
                    public void onSuccess(JSONObject results) {
                        Log.i("OneSignal", "External user ID set successfully");
                    }

                    @Override // com.onesignal.OneSignal.OSExternalUserIdUpdateCompletionHandler
                    public void onFailure(OneSignal.ExternalIdError error) {
                        Log.e("OneSignal", "Failed to set external user ID: " + error.getMessage());
                    }
                });
            }
            MyApp.getInstance().showCustomToast("تم تسجيل الدخول بنجاح", R.drawable.ic_success);
            setResult(-1);
            finish();
        }
    }

    private void setLoading(boolean isLoading) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(isLoading ? 0 : 8);
        }
        LinearLayout linearLayout = this.btnOne2Auth;
        if (linearLayout != null) {
            linearLayout.setEnabled(!isLoading);
            this.btnOne2Auth.setAlpha(isLoading ? 0.5f : 1.0f);
        }
    }
}
