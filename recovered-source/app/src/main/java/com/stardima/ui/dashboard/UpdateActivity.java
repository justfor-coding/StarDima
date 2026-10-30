package com.stardima.ui.dashboard;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class UpdateActivity extends AppCompatActivity {
    private File apkFile;
    private MaterialButton btnManualDownload;
    private TextView btnSkip;
    private MaterialButton btnUpdateNow;
    private boolean isForced;
    private LinearLayout layoutProgress;
    private String manualUrl;
    private String playUrl;
    private LinearProgressIndicator progressBar;
    private String telegramUrl;
    private TextView tvProgressPercent;
    private TextView tvUpdateMessage;
    private TextView tvVersionInfo;
    private String updateUrl;
    private boolean isDownloading = false;
    private final ActivityResultLauncher<Intent> manageUnknownSourcesLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.stardima.ui.dashboard.UpdateActivity$$ExternalSyntheticLambda4
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            m1205lambda$new$0$comstardimauidashboardUpdateActivity((ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: lambda$new$0$com-stardima-ui-dashboard-UpdateActivity, reason: not valid java name */
    /* synthetic */ void m1205lambda$new$0$comstardimauidashboardUpdateActivity(ActivityResult activityResult) {
        if (canInstallApk()) {
            installApk();
        } else {
            Toast.makeText(this, "يجب السماح بتثبيت التطبيقات لتحديث التطبيق!", 1).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);
        this.updateUrl = getIntent().getStringExtra("update_url");
        this.playUrl = getIntent().getStringExtra("google_play_url");
        this.telegramUrl = getIntent().getStringExtra("telegram_url");
        this.manualUrl = getIntent().getStringExtra("manual_url");
        String stringExtra = getIntent().getStringExtra("message");
        this.isForced = getIntent().getBooleanExtra("is_forced", false);
        String stringExtra2 = getIntent().getStringExtra("latest_version");
        initViews();
        this.tvUpdateMessage.setText(stringExtra);
        this.tvVersionInfo.setText("الإصدار: " + stringExtra2);
        if (this.isForced) {
            this.btnSkip.setVisibility(8);
        }
        this.btnSkip.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.UpdateActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1206lambda$onCreate$1$comstardimauidashboardUpdateActivity(view);
            }
        });
        this.btnManualDownload.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.UpdateActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1207lambda$onCreate$2$comstardimauidashboardUpdateActivity(view);
            }
        });
        this.btnUpdateNow.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.UpdateActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1208lambda$onCreate$3$comstardimauidashboardUpdateActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-stardima-ui-dashboard-UpdateActivity, reason: not valid java name */
    /* synthetic */ void m1206lambda$onCreate$1$comstardimauidashboardUpdateActivity(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-stardima-ui-dashboard-UpdateActivity, reason: not valid java name */
    /* synthetic */ void m1207lambda$onCreate$2$comstardimauidashboardUpdateActivity(View view) {
        showOtherOptionsDialog();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-stardima-ui-dashboard-UpdateActivity, reason: not valid java name */
    /* synthetic */ void m1208lambda$onCreate$3$comstardimauidashboardUpdateActivity(View view) {
        if (this.isDownloading) {
            return;
        }
        String str = this.updateUrl;
        if (str == null || str.isEmpty()) {
            String str2 = this.playUrl;
            if (str2 != null && !str2.isEmpty()) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.playUrl)));
                return;
            } else {
                showOtherOptionsDialog();
                return;
            }
        }
        if (!this.updateUrl.toLowerCase().contains(".apk") && !this.updateUrl.toLowerCase().contains("download")) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.updateUrl)));
        } else {
            startDownload();
        }
    }

    private void showOtherOptionsDialog() {
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        String str = this.manualUrl;
        if (str != null && !str.isEmpty()) {
            arrayList.add("تحميل من الموقع الرسمي");
            arrayList2.add(this.manualUrl);
        } else {
            String str2 = this.updateUrl;
            if (str2 != null && !str2.isEmpty()) {
                arrayList.add("تحميل مباشر (متصفح)");
                arrayList2.add(this.updateUrl);
            }
        }
        String str3 = this.playUrl;
        if (str3 != null && !str3.isEmpty()) {
            arrayList.add("تحديث من متجر بلاي");
            arrayList2.add(this.playUrl);
        }
        String str4 = this.telegramUrl;
        if (str4 != null && !str4.isEmpty()) {
            arrayList.add("تحديث عبر تيليجرام");
            arrayList2.add(this.telegramUrl);
        }
        if (arrayList.isEmpty()) {
            String str5 = this.updateUrl;
            if (str5 != null && !str5.isEmpty()) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.updateUrl)));
                return;
            } else {
                Toast.makeText(this, "لا توجد روابط تحميل متاحة", 0).show();
                return;
            }
        }
        new AlertDialog.Builder(this).setTitle("اختر طريقة التحميل").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.stardima.ui.dashboard.UpdateActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1209xf3aac898(arrayList2, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showOtherOptionsDialog$4$com-stardima-ui-dashboard-UpdateActivity, reason: not valid java name */
    /* synthetic */ void m1209xf3aac898(List list, DialogInterface dialogInterface, int i) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) list.get(i))));
    }

    private void initViews() {
        this.tvUpdateMessage = (TextView) findViewById(R.id.tv_update_message);
        this.tvVersionInfo = (TextView) findViewById(R.id.tv_version_info);
        this.btnUpdateNow = (MaterialButton) findViewById(R.id.btn_update_now);
        this.btnManualDownload = (MaterialButton) findViewById(R.id.btn_manual_download);
        this.btnSkip = (TextView) findViewById(R.id.btn_skip);
        this.progressBar = (LinearProgressIndicator) findViewById(R.id.progress_bar);
        this.tvProgressPercent = (TextView) findViewById(R.id.tv_progress_percent);
        this.layoutProgress = (LinearLayout) findViewById(R.id.layout_progress);
    }

    private void startDownload() {
        this.apkFile = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "update_" + System.currentTimeMillis() + ".apk");
        this.layoutProgress.setVisibility(0);
        this.btnUpdateNow.setEnabled(false);
        this.btnUpdateNow.setText("جاري التحميل...");
        this.isDownloading = true;
        new OkHttpClient().newCall(new Request.Builder().url(this.updateUrl).build()).enqueue(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.stardima.ui.dashboard.UpdateActivity$1, reason: invalid class name */
    class AnonymousClass1 implements Callback {
        AnonymousClass1() {
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
            UpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.dashboard.UpdateActivity$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1210lambda$onFailure$0$comstardimauidashboardUpdateActivity$1();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onFailure$0$com-stardima-ui-dashboard-UpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m1210lambda$onFailure$0$comstardimauidashboardUpdateActivity$1() {
            Toast.makeText(UpdateActivity.this, "فشل التحميل، جرب التحميل اليدوي", 0).show();
            UpdateActivity.this.resetDownloadState();
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            if (!response.isSuccessful() || response.body() == null) {
                UpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.dashboard.UpdateActivity$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1211lambda$onResponse$1$comstardimauidashboardUpdateActivity$1();
                    }
                });
                return;
            }
            InputStream inputStreamByteStream = response.body().byteStream();
            long j = response.body().contentLength();
            FileOutputStream fileOutputStream = new FileOutputStream(UpdateActivity.this.apkFile);
            byte[] bArr = new byte[8192];
            long j2 = 0;
            while (true) {
                int i = inputStreamByteStream.read(bArr);
                if (i != -1) {
                    j2 += (long) i;
                    fileOutputStream.write(bArr, 0, i);
                    if (j > 0) {
                        final int i2 = (int) ((100 * j2) / j);
                        UpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.dashboard.UpdateActivity$1$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                m1212lambda$onResponse$2$comstardimauidashboardUpdateActivity$1(i2);
                            }
                        });
                    }
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStreamByteStream.close();
                    UpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.dashboard.UpdateActivity$1$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            m1214lambda$onResponse$4$comstardimauidashboardUpdateActivity$1();
                        }
                    });
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: lambda$onResponse$1$com-stardima-ui-dashboard-UpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m1211lambda$onResponse$1$comstardimauidashboardUpdateActivity$1() {
            Toast.makeText(UpdateActivity.this, "فشل الخادم في إرسال الملف", 0).show();
            UpdateActivity.this.resetDownloadState();
        }

        /* JADX INFO: renamed from: lambda$onResponse$2$com-stardima-ui-dashboard-UpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m1212lambda$onResponse$2$comstardimauidashboardUpdateActivity$1(int i) {
            UpdateActivity.this.progressBar.setProgress(i);
            UpdateActivity.this.tvProgressPercent.setText(i + "%");
        }

        /* JADX INFO: renamed from: lambda$onResponse$4$com-stardima-ui-dashboard-UpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m1214lambda$onResponse$4$comstardimauidashboardUpdateActivity$1() {
            UpdateActivity.this.btnUpdateNow.setText("تثبيت الآن");
            UpdateActivity.this.btnUpdateNow.setEnabled(true);
            UpdateActivity.this.isDownloading = false;
            UpdateActivity.this.btnUpdateNow.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.UpdateActivity$1$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1213lambda$onResponse$3$comstardimauidashboardUpdateActivity$1(view);
                }
            });
            UpdateActivity.this.checkPermissionAndInstall();
        }

        /* JADX INFO: renamed from: lambda$onResponse$3$com-stardima-ui-dashboard-UpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m1213lambda$onResponse$3$comstardimauidashboardUpdateActivity$1(View view) {
            UpdateActivity.this.checkPermissionAndInstall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetDownloadState() {
        this.isDownloading = false;
        this.layoutProgress.setVisibility(8);
        this.btnUpdateNow.setEnabled(true);
        this.btnUpdateNow.setText("تحديث الآن");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermissionAndInstall() {
        if (canInstallApk()) {
            installApk();
            return;
        }
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(Uri.parse("package:" + getPackageName()));
        this.manageUnknownSourcesLauncher.launch(intent);
    }

    private boolean canInstallApk() {
        return getPackageManager().canRequestPackageInstalls();
    }

    private void installApk() {
        try {
            Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".provider", this.apkFile);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
            intent.addFlags(1);
            intent.addFlags(268435456);
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "حدث خطأ أثناء التثبيت!", 0).show();
        }
    }
}
