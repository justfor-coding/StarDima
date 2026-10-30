package com.stardima.ui.more.downlaod;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import com.stardima.R;
import com.stardima.managers.DownloadManage;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadSettingsActivity extends AppCompatActivity {
    private DownloadManage downloadManage;
    private Button saveButton;
    private SwitchCompat wifiOnlySwitch;

    public static Intent newIntent(Context context) {
        return new Intent(context, (Class<?>) DownloadSettingsActivity.class);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bottom_sheet_download_settings);
        this.downloadManage = DownloadManage.getInstance(getApplicationContext());
        initializeViews();
        loadCurrentSettings();
        this.saveButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadSettingsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1595xfa147c6(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-more-downlaod-DownloadSettingsActivity, reason: not valid java name */
    /* synthetic */ void m1595xfa147c6(View view) {
        saveSettings();
    }

    private void initializeViews() {
        this.wifiOnlySwitch = (SwitchCompat) findViewById(R.id.wifi_only_switch);
        this.saveButton = (Button) findViewById(R.id.save_button);
    }

    private void loadCurrentSettings() {
        this.wifiOnlySwitch.setChecked(this.downloadManage.isWifiOnlyMode());
    }

    private void saveSettings() {
        this.downloadManage.setWifiOnlyMode(this.wifiOnlySwitch.isChecked());
        this.downloadManage.setStorageLocation(0);
        Toast.makeText(this, "تم حفظ الإعدادات!", 0).show();
        finish();
    }
}
