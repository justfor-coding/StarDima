package com.stardima.ui.auth;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class AuthCallbackActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        handleIntent(getIntent());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        Uri data = intent.getData();
        if (data != null && data.toString().startsWith("stardima://auth/callback")) {
            String queryParameter = data.getQueryParameter("code");
            String queryParameter2 = data.getQueryParameter(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (queryParameter != null) {
                Intent intent2 = new Intent(this, (Class<?>) LoginActivity.class);
                intent2.putExtra("oauth_code", queryParameter);
                intent2.addFlags(603979776);
                startActivity(intent2);
            } else if (queryParameter2 != null) {
                Toast.makeText(this, "Login Cancelled: " + queryParameter2, 0).show();
            }
        }
        finish();
    }
}
