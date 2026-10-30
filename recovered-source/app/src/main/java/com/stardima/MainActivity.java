package com.stardima;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.GamificationManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.dashboard.UpdateActivity;
import com.stardima.ui.details.HolderActivity;
import com.stardima.ui.more.AuthViewModel;
import com.stardima.ui.more.BuyCoinActivity;
import com.stardima.ui.subscription.SubscriptionActivity;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.ui.tools.PrettyDialog;
import com.stardima.ui.tools.ProfileBottomNavigation;
import com.stardima.ui.watchparty.WatchPartyActivity;
import com.stardima.utils.ErrorMapper;
import com.tonyodev.fetch2.AbstractFetchListener;
import com.tonyodev.fetch2.Download;
import com.tonyodev.fetch2.EnqueueAction;
import com.tonyodev.fetch2.Error;
import com.tonyodev.fetch2.Fetch;
import com.tonyodev.fetch2.FetchConfiguration;
import com.tonyodev.fetch2.NetworkType;
import com.tonyodev.fetch2.Priority;
import com.tonyodev.fetch2.Request;
import com.tonyodev.fetch2core.Func;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MainActivity extends BaseActivity {
    private static final String DEFAULT_AVATAR = "https://www.stardima.com/storage/branding/jIilPBoS046PwawHgt3EWYa1cj01pTgbEvumphDs.png";
    private static final int UNKNOWN_SOURCES_REQUEST_CODE = 2002;
    private AuthViewModel authViewModel;
    private ImageView btnCloseHadith;
    private ImageView btnCloseUpdate;
    private TextView btnDownload;
    private TextView btnReadMore;
    private Fetch fetch;
    private GamificationManager gamificationManager;
    private CardView hadithBanner;
    private LinearLayout layoutProgress;
    private NavController navController;
    private BottomNavigationView navView;
    private ImageView navigationBarView;
    private ProgressBar pbProgress;
    private ImageView statusBar;
    private TextView tvHadithText;
    private TextView tvPercentage;
    private TextView tvUpdateText;
    private TextView tvUpdateTitle;
    private CardView updateBanner;
    private boolean isNavVisible = true;
    private String updateUrl = "";
    private String playUrl = "";
    private String telegramUrl = "";
    private String manualUrl = "";
    private boolean isUpdateRequired = false;
    private String TAG = "MainAC";

    public void hideBottomNav() {
        BottomNavigationView bottomNavigationView;
        if (!this.isNavVisible || (bottomNavigationView = this.navView) == null) {
            return;
        }
        bottomNavigationView.animate().translationY(this.navView.getHeight() + 100).setDuration(250L).start();
        this.isNavVisible = false;
    }

    public void showBottomNav() {
        BottomNavigationView bottomNavigationView;
        if (this.isNavVisible || (bottomNavigationView = this.navView) == null || this.isUpdateRequired) {
            return;
        }
        bottomNavigationView.animate().translationY(0.0f).setDuration(250L).start();
        this.isNavVisible = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.bg_dark));
        getWindow().setStatusBarColor(0);
        setContentView(R.layout.activity_main);
        checkNotificationIntent(getIntent());
        this.navView = (BottomNavigationView) findViewById(R.id.navi);
        this.statusBar = (ImageView) findViewById(R.id.status_bar);
        this.navigationBarView = (ImageView) findViewById(R.id.navigation_bar);
        handleSafeAreas();
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            this.navController = navController;
            NavigationUI.setupWithNavController(this.navView, navController);
            setupBottomNavClicks();
        }
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        this.gamificationManager = GamificationManager.getInstance(this);
        observeAuthState();
        handleDeepLink(getIntent());
        openFragmentFromIntent(getIntent());
        setupOnBackPressed();
        ShowAds();
        initOtaViews();
        initFetchDownloader();
        checkInAppUpdate();
        showVipPromoIfNeeded();
    }

    private void showVipPromoIfNeeded() {
        if (SplashScreen.isUserSubscribed(this)) {
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0);
        int i = sharedPreferences.getInt("vip_promo_open_count", 0) + 1;
        sharedPreferences.edit().putInt("vip_promo_open_count", i).apply();
        if (i % 3 == 0) {
            showVipPromoDialog();
        }
    }

    private String getUserToken() {
        return new SecureSettingsManager(this).getString(CryptoManager.decrypt("c5nWziVd2BySDip8Y2jEuA=="), null);
    }

    private void showVipPromoDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        final Dialog dialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_vip_promo);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        }
        View viewFindViewById = dialog.findViewById(R.id.btn_close_promo);
        View viewFindViewById2 = dialog.findViewById(R.id.btn_subscribe_promo);
        View viewFindViewById3 = dialog.findViewById(R.id.btn_points_promo);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        final boolean z = getUserToken() == null;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m945lambda$showVipPromoDialog$1$comstardimaMainActivity(dialog, z, view);
            }
        });
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m946lambda$showVipPromoDialog$2$comstardimaMainActivity(dialog, z, view);
            }
        });
        dialog.show();
    }

    /* JADX INFO: renamed from: lambda$showVipPromoDialog$1$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m945lambda$showVipPromoDialog$1$comstardimaMainActivity(Dialog dialog, boolean z, View view) {
        dialog.dismiss();
        if (z) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(this, (Class<?>) SubscriptionActivity.class));
        }
    }

    /* JADX INFO: renamed from: lambda$showVipPromoDialog$2$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m946lambda$showVipPromoDialog$2$comstardimaMainActivity(Dialog dialog, boolean z, View view) {
        dialog.dismiss();
        if (z) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(this, (Class<?>) BuyCoinActivity.class));
        }
    }

    private void initOtaViews() {
        this.updateBanner = (CardView) findViewById(R.id.update_banner_container);
        this.tvUpdateTitle = (TextView) findViewById(R.id.tv_update_title);
        this.tvUpdateText = (TextView) findViewById(R.id.tv_update_text);
        this.layoutProgress = (LinearLayout) findViewById(R.id.layout_update_progress);
        this.pbProgress = (ProgressBar) findViewById(R.id.pb_update_progress);
        this.tvPercentage = (TextView) findViewById(R.id.tv_update_percentage);
        this.btnDownload = (TextView) findViewById(R.id.btn_download_update);
        this.btnCloseUpdate = (ImageView) findViewById(R.id.btn_close_update);
    }

    private void initFetchDownloader() {
        this.fetch = Fetch.Impl.getInstance(new FetchConfiguration.Builder(this).setDownloadConcurrentLimit(1).build());
    }

    private void checkInAppUpdate() {
        String string = SecureSettingsManager.getInstance(this).getString(CryptoManager.decrypt("sZmDG0bwb8UprowJ/6DATQ=="), null);
        if (string == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            String strOptString = jSONObject.optString("latest_version", "0.0.0");
            String strOptString2 = jSONObject.optString("minimum_version", "0.0.0");
            this.updateUrl = jSONObject.optString("update_url", "");
            String strOptString3 = jSONObject.optString("message", "تحديث جديد متوفر!");
            boolean z = false;
            String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            if (!isVersionLower(str, strOptString)) {
                Log.d(this.TAG, "App is already up-to-date: " + str);
                this.updateBanner.setVisibility(8);
                return;
            }
            boolean zOptBoolean = jSONObject.optBoolean("is_required", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("can_skip", false);
            if (isVersionLower(str, strOptString2) || (zOptBoolean && !zOptBoolean2)) {
                z = true;
            }
            this.isUpdateRequired = z;
            this.playUrl = jSONObject.optString("google_play_url", "");
            this.telegramUrl = jSONObject.optString("telegram_url", "");
            this.manualUrl = jSONObject.optString("manual_url", "");
            try {
                if (!"activity".equalsIgnoreCase(jSONObject.optString("update_method", "banner"))) {
                    setupUpdateBanner(strOptString3, strOptString, this.isUpdateRequired);
                } else {
                    this.updateBanner.setVisibility(8);
                    showUpdateActivity(strOptString3, this.updateUrl, this.isUpdateRequired, strOptString, jSONObject);
                }
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            Exception e = e2;
            e.printStackTrace();
        }
    }

    private void showUpdateActivity(String msg, String url, boolean forced, String latestVersion, JSONObject updateJson) {
        Intent intent = new Intent(this, (Class<?>) UpdateActivity.class);
        intent.putExtra("message", msg);
        intent.putExtra("update_url", url);
        intent.putExtra("is_forced", forced);
        intent.putExtra("latest_version", latestVersion);
        intent.putExtra("google_play_url", updateJson.optString("google_play_url", ""));
        intent.putExtra("telegram_url", updateJson.optString("telegram_url", ""));
        intent.putExtra("manual_url", updateJson.optString("manual_url", ""));
        startActivity(intent);
        if (forced) {
            hideBottomNav();
            this.navView.setVisibility(8);
            View viewFindViewById = findViewById(R.id.nav_host_fragment_activity_main);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    private void setupUpdateBanner(final String message, final String latestVersion, final boolean forced) {
        runOnUiThread(new Runnable() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                m943lambda$setupUpdateBanner$5$comstardimaMainActivity(message, latestVersion, forced);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupUpdateBanner$5$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m943lambda$setupUpdateBanner$5$comstardimaMainActivity(String str, String str2, boolean z) {
        this.updateBanner.setVisibility(0);
        this.tvUpdateText.setText(str);
        this.tvUpdateTitle.setText(String.format("تحديث جديد متوفر v%s", str2));
        View viewFindViewById = findViewById(R.id.nav_host_fragment_activity_main);
        if (z) {
            this.btnCloseUpdate.setVisibility(8);
            hideBottomNav();
            this.navView.setVisibility(8);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        } else {
            this.btnCloseUpdate.setVisibility(0);
            this.btnCloseUpdate.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m941lambda$setupUpdateBanner$3$comstardimaMainActivity(view);
                }
            });
            showBottomNav();
            this.navView.setVisibility(0);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        this.btnDownload.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m942lambda$setupUpdateBanner$4$comstardimaMainActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupUpdateBanner$3$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m941lambda$setupUpdateBanner$3$comstardimaMainActivity(View view) {
        this.updateBanner.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$setupUpdateBanner$4$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m942lambda$setupUpdateBanner$4$comstardimaMainActivity(View view) {
        handleDownloadClick();
    }

    private void handleDownloadClick() {
        String str;
        String str2;
        String str3 = this.playUrl;
        if ((str3 != null && !str3.isEmpty()) || (((str = this.telegramUrl) != null && !str.isEmpty()) || ((str2 = this.manualUrl) != null && !str2.isEmpty()))) {
            showUpdateOptionsDialog();
        } else {
            checkAndStartOta();
        }
    }

    private void showUpdateOptionsDialog() {
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        arrayList.add("تحميل مباشر (APK)");
        arrayList2.add("DIRECT");
        String str = this.playUrl;
        if (str != null && !str.isEmpty()) {
            arrayList.add("متجر بلاي");
            arrayList2.add(this.playUrl);
        }
        String str2 = this.telegramUrl;
        if (str2 != null && !str2.isEmpty()) {
            arrayList.add("تيليجرام");
            arrayList2.add(this.telegramUrl);
        }
        String str3 = this.manualUrl;
        if (str3 != null && !str3.isEmpty()) {
            arrayList.add("الموقع الرسمي");
            arrayList2.add(this.manualUrl);
        }
        new AlertDialog.Builder(this).setTitle("خيارات التحديث").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m944lambda$showUpdateOptionsDialog$6$comstardimaMainActivity(arrayList2, dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: lambda$showUpdateOptionsDialog$6$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m944lambda$showUpdateOptionsDialog$6$comstardimaMainActivity(List list, DialogInterface dialogInterface, int i) {
        String str = (String) list.get(i);
        if ("DIRECT".equals(str)) {
            checkAndStartOta();
        } else {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    private void checkAndStartOta() {
        if (!getPackageManager().canRequestPackageInstalls()) {
            new IOSDialog.Builder(this).setTitle("إذن تثبيت التطبيقات").setMessage("لتثبيت هذا التحديث، يرجى تفعيل إذن تثبيت التطبيقات غير المعروفة للتطبيق.").setCancelable(false).setPositiveButton("تعديل الإعدادات", new DialogInterface.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m935lambda$checkAndStartOta$7$comstardimaMainActivity(dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda10
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        } else {
            startOtaDownload();
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndStartOta$7$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m935lambda$checkAndStartOta$7$comstardimaMainActivity(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivityForResult(intent, 2002);
    }

    private void startOtaDownload() {
        String str = this.updateUrl;
        if (str == null || str.isEmpty()) {
            Toast.makeText(this, "رابط التحديث غير صالح", 0).show();
            return;
        }
        this.btnDownload.setVisibility(8);
        this.layoutProgress.setVisibility(0);
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            externalFilesDir = getFilesDir();
        }
        final File file = new File(externalFilesDir, "Stardima_Update.apk");
        if (file.exists()) {
            file.delete();
        }
        final Request request = new Request(this.updateUrl, file.getAbsolutePath());
        request.setPriority(Priority.HIGH);
        request.setNetworkType(NetworkType.ALL);
        request.setEnqueueAction(EnqueueAction.REPLACE_EXISTING);
        this.fetch.getDownloads(new Func() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda0
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                m948lambda$startOtaDownload$9$comstardimaMainActivity(file, request, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startOtaDownload$9$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m948lambda$startOtaDownload$9$comstardimaMainActivity(File file, Request request, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Download download = (Download) it.next();
            if (download.getUrl().equals(this.updateUrl) || download.getFile().equals(file.getAbsolutePath())) {
                this.fetch.delete(download.getId());
            }
        }
        enqueueFreshDownload(request, file);
    }

    /* JADX INFO: renamed from: com.stardima.MainActivity$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractFetchListener {
        final /* synthetic */ File val$destinationFile;
        final /* synthetic */ Request val$request;

        AnonymousClass1(final Request val$request, final File val$destinationFile) {
            this.val$request = val$request;
            this.val$destinationFile = val$destinationFile;
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onProgress(final Download download, final long etaInMilliSeconds, final long downloadedBytesPerSecond) {
            if (this.val$request.getId() == download.getRequest().getId()) {
                MainActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.MainActivity$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m952lambda$onProgress$0$comstardimaMainActivity$1(download, etaInMilliSeconds, downloadedBytesPerSecond);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onProgress$0$com-stardima-MainActivity$1, reason: not valid java name */
        /* synthetic */ void m952lambda$onProgress$0$comstardimaMainActivity$1(Download download, long j, long j2) {
            String str;
            int progress = download.getProgress();
            MainActivity.this.pbProgress.setProgress(progress);
            if (j > 0) {
                long j3 = j / 1000;
                str = String.format(Locale.getDefault(), "باقي %02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60));
            } else {
                str = "جاري التحميل...";
            }
            MainActivity.this.tvPercentage.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(progress)));
            MainActivity.this.tvUpdateText.setText(String.format("%s (%s)", str, MainActivity.this.getDownloadSpeedString(j2)));
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onCompleted(Download download) {
            if (this.val$request.getId() == download.getRequest().getId()) {
                MainActivity mainActivity = MainActivity.this;
                final File file = this.val$destinationFile;
                mainActivity.runOnUiThread(new Runnable() { // from class: com.stardima.MainActivity$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        m950lambda$onCompleted$2$comstardimaMainActivity$1(file);
                    }
                });
                MainActivity.this.fetch.removeListener(this);
            }
        }

        /* JADX INFO: renamed from: lambda$onCompleted$2$com-stardima-MainActivity$1, reason: not valid java name */
        /* synthetic */ void m950lambda$onCompleted$2$comstardimaMainActivity$1(final File file) {
            MainActivity.this.layoutProgress.setVisibility(8);
            MainActivity.this.tvUpdateText.setText("اكتمل التحميل، جاري التثبيت...");
            MainActivity.this.btnDownload.setVisibility(0);
            MainActivity.this.btnDownload.setText("تثبيت الآن");
            MainActivity.this.btnDownload.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$1$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m949lambda$onCompleted$1$comstardimaMainActivity$1(file, view);
                }
            });
            MainActivity.this.installApk(file);
        }

        /* JADX INFO: renamed from: lambda$onCompleted$1$com-stardima-MainActivity$1, reason: not valid java name */
        /* synthetic */ void m949lambda$onCompleted$1$comstardimaMainActivity$1(File file, View view) {
            MainActivity.this.installApk(file);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onError(Download download, final Error error, Throwable throwable) {
            if (this.val$request.getId() == download.getRequest().getId()) {
                MainActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.MainActivity$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m951lambda$onError$3$comstardimaMainActivity$1(error);
                    }
                });
                MainActivity.this.fetch.removeListener(this);
            }
        }

        /* JADX INFO: renamed from: lambda$onError$3$com-stardima-MainActivity$1, reason: not valid java name */
        /* synthetic */ void m951lambda$onError$3$comstardimaMainActivity$1(Error error) {
            MainActivity.this.layoutProgress.setVisibility(8);
            MainActivity.this.btnDownload.setVisibility(0);
            MainActivity.this.btnDownload.setText("إعادة المحاولة");
            MainActivity.this.tvUpdateText.setText(ErrorMapper.getFriendlyError(error.toString()));
        }
    }

    private void enqueueFreshDownload(Request request, File destinationFile) {
        this.fetch.addListener(new AnonymousClass1(request, destinationFile));
        this.fetch.enqueue(request, new Func() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda2
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                m936lambda$enqueueFreshDownload$10$comstardimaMainActivity((Request) obj);
            }
        }, new Func() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda3
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                m937lambda$enqueueFreshDownload$11$comstardimaMainActivity((Error) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$enqueueFreshDownload$10$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m936lambda$enqueueFreshDownload$10$comstardimaMainActivity(Request request) {
        Log.d(this.TAG, "OTA Download Request Enqueued Successfully");
    }

    /* JADX INFO: renamed from: lambda$enqueueFreshDownload$11$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m937lambda$enqueueFreshDownload$11$comstardimaMainActivity(Error error) {
        Log.e(this.TAG, "Failed to enqueue download: " + error.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void installApk(File apkFile) {
        if (apkFile == null || !apkFile.exists()) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435457);
        intent.setDataAndType(FileProvider.getUriForFile(this, getPackageName() + ".provider", apkFile), "application/vnd.android.package-archive");
        try {
            startActivity(intent);
        } catch (Exception e) {
            Log.e(this.TAG, "APK Installation failed", e);
            Toast.makeText(this, ErrorMapper.getFriendlyError("فشل تثبيت ملف APK تلقائياً"), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDownloadSpeedString(long bytesPerSecond) {
        if (bytesPerSecond < 1024) {
            return bytesPerSecond + " B/s";
        }
        double d = bytesPerSecond;
        int iLog = (int) (Math.log(d) / Math.log(1024.0d));
        return String.format(Locale.getDefault(), "%.1f %cB/s", Double.valueOf(d / Math.pow(1024.0d, iLog)), Character.valueOf("KMGTPE".charAt(iLog - 1)));
    }

    private boolean isVersionLower(String current, String target) {
        if (current != null && target != null) {
            String strReplaceAll = current.replaceAll("[^0-9.]", "");
            String strReplaceAll2 = target.replaceAll("[^0-9.]", "");
            String[] strArrSplit = strReplaceAll.split("\\.");
            String[] strArrSplit2 = strReplaceAll2.split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i = 0;
            while (i < iMax) {
                int i2 = i < strArrSplit.length ? Integer.parseInt(strArrSplit[i]) : 0;
                int i3 = i < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i]) : 0;
                if (i2 < i3) {
                    return true;
                }
                if (i2 > i3) {
                    return false;
                }
                i++;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 202) {
            if (resultCode == -1) {
                this.authViewModel.refreshUserData();
                return;
            } else {
                finish();
                return;
            }
        }
        if (requestCode == 2002) {
            if (getPackageManager().canRequestPackageInstalls()) {
                startOtaDownload();
            } else {
                Toast.makeText(this, "يجب إعطاء الإذن لتحديث التطبيق", 0).show();
            }
        }
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.container), new OnApplyWindowInsetsListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda6
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m938lambda$handleSafeAreas$12$comstardimaMainActivity(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$12$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m938lambda$handleSafeAreas$12$comstardimaMainActivity(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        ImageView imageView = this.statusBar;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.height = insets.top;
            this.statusBar.setLayoutParams(layoutParams);
        }
        ImageView imageView2 = this.navigationBarView;
        if (imageView2 != null) {
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            layoutParams2.height = insets.bottom;
            this.navigationBarView.setLayoutParams(layoutParams2);
        }
        View viewFindViewById = findViewById(R.id.topAppBar);
        if (viewFindViewById != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            marginLayoutParams.topMargin = insets.top;
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
        return WindowInsetsCompat.CONSUMED;
    }

    private void observeAuthState() {
        this.authViewModel.getAuthState().observe(this, new Observer() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m939lambda$observeAuthState$13$comstardimaMainActivity((AuthViewModel.AuthviewState) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeAuthState$13$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m939lambda$observeAuthState$13$comstardimaMainActivity(AuthViewModel.AuthviewState authviewState) {
        MenuItem menuItemFindItem = this.navView.getMenu().findItem(R.id.reviews);
        boolean z = authviewState.isAuthenticated;
        String str = DEFAULT_AVATAR;
        if (z) {
            menuItemFindItem.setVisible(true);
            if (authviewState.avatar != null && !authviewState.avatar.isEmpty()) {
                str = authviewState.avatar;
            }
            ProfileBottomNavigation.setupProfileMenuItem(this, this.navView, str, R.id.profi);
            return;
        }
        menuItemFindItem.setVisible(false);
        if (this.navController.getCurrentDestination() != null && this.navController.getCurrentDestination().getId() == R.id.reviews) {
            this.navController.navigate(R.id.foru);
        }
        ProfileBottomNavigation.setupProfileMenuItem(this, this.navView, DEFAULT_AVATAR, R.id.profi);
    }

    private void setupBottomNavClicks() {
        this.navView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda12
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return m940lambda$setupBottomNavClicks$14$comstardimaMainActivity(menuItem);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupBottomNavClicks$14$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m940lambda$setupBottomNavClicks$14$comstardimaMainActivity(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.foru) {
            this.navController.navigate(R.id.foru);
            return true;
        }
        if (itemId == R.id.reviews) {
            this.navController.navigate(R.id.reviews);
            return true;
        }
        if (itemId == R.id.discover) {
            this.navController.navigate(R.id.discover);
            return true;
        }
        if (itemId == R.id.downlaods) {
            this.navController.navigate(R.id.downlaods);
            return true;
        }
        if (itemId == R.id.profi) {
            this.navController.navigate(R.id.profi);
            return true;
        }
        return NavigationUI.onNavDestinationSelected(menuItem, this.navController);
    }

    private void setupOnBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) { // from class: com.stardima.MainActivity.2
            private long lastBackPressTime = 0;

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (MainActivity.this.isUpdateRequired) {
                    Toast.makeText(MainActivity.this, "يرجى تثبيت التحديث للمتابعة", 0).show();
                    return;
                }
                if (MainActivity.this.getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    MainActivity.this.getSupportFragmentManager().popBackStack();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastBackPressTime < 2000) {
                    MainActivity.this.finish();
                } else {
                    Toast.makeText(MainActivity.this, "اضغط مرة أخرى للخروج", 0).show();
                    this.lastBackPressTime = jCurrentTimeMillis;
                }
            }
        });
    }

    public static void openSearchFragment(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.putExtra("open_fragment", "search");
        intent.setFlags(335544320);
        context.startActivity(intent);
    }

    public static void openMoreFragment(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.putExtra("open_fragment", "more");
        intent.setFlags(335544320);
        context.startActivity(intent);
    }

    private void checkNotificationIntent(Intent intent) {
        String stringExtra;
        String str;
        if (intent == null) {
            return;
        }
        if (intent.getBooleanExtra("OPEN_WATCH_PARTY", false)) {
            String stringExtra2 = intent.getStringExtra("ROOM_CODE");
            String stringExtra3 = intent.getStringExtra("VIDEO_ID");
            String stringExtra4 = intent.getStringExtra("HOST_NAME");
            String stringExtra5 = intent.getStringExtra("VIDEO_TITLE");
            if (stringExtra4 != null && !stringExtra4.isEmpty() && stringExtra5 != null && !stringExtra5.isEmpty()) {
                str = stringExtra4 + " يدعوك لمشاهدة " + stringExtra5 + " معه الآن!";
            } else {
                str = "يدعوك صديق للمشاهدة جماعية";
            }
            showWatchPartyInviteDialog(stringExtra2, stringExtra3, str);
            intent.removeExtra("OPEN_WATCH_PARTY");
            return;
        }
        if (intent.getBooleanExtra("OPEN_VIDEO", false) && (stringExtra = intent.getStringExtra("VIDEO_ID")) != null && !stringExtra.isEmpty()) {
            try {
                openContentPage(Integer.parseInt(stringExtra), this);
            } catch (NumberFormatException unused) {
                Log.e("MainActivity", "Invalid Video ID");
            }
        }
        if (intent.getBooleanExtra("SHOW_ANNOUNCEMENT", false)) {
            showAnnouncementDialog(intent.getStringExtra("ANNOUNCEMENT_TITLE"), intent.getStringExtra("ANNOUNCEMENT_MESSAGE"));
        }
    }

    private void showWatchPartyInviteDialog(final String roomCode, final String videoId, String messageText) {
        if (isFinishing()) {
            return;
        }
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_watch_party_invite);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().setLayout(-2, -2);
        }
        TextView textView = (TextView) dialog.findViewById(R.id.dialog_message);
        View viewFindViewById = dialog.findViewById(R.id.btn_join_party);
        View viewFindViewById2 = dialog.findViewById(R.id.btn_dismiss);
        textView.setText(messageText);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m947lambda$showWatchPartyInviteDialog$15$comstardimaMainActivity(dialog, roomCode, videoId, view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    /* JADX INFO: renamed from: lambda$showWatchPartyInviteDialog$15$com-stardima-MainActivity, reason: not valid java name */
    /* synthetic */ void m947lambda$showWatchPartyInviteDialog$15$comstardimaMainActivity(Dialog dialog, String str, String str2, View view) {
        dialog.dismiss();
        Intent intent = new Intent(this, (Class<?>) WatchPartyActivity.class);
        intent.putExtra("ROOM_CODE", str);
        intent.putExtra("VIDEO_ID", str2);
        startActivity(intent);
        Toast.makeText(this, "Joining Room: " + str, 0).show();
    }

    private void showAnnouncementDialog(String title, String message) {
        new IOSDialog.Builder(this).setTitle(title).setMessage(message).setPositiveButton("حسنا", new DialogInterface.OnClickListener() { // from class: com.stardima.MainActivity$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).show();
    }

    public void openFragmentFromIntent(Intent intent) {
        String stringExtra;
        if (intent == null || navHostFragmentNull() || (stringExtra = intent.getStringExtra("open_fragment")) == null) {
            return;
        }
        stringExtra.hashCode();
        switch (stringExtra) {
            case "search":
                this.navController.navigate(R.id.discover);
                break;
            case "more":
                this.navController.navigate(R.id.profi);
                break;
            case "library":
                this.navController.navigate(R.id.reviews);
                break;
            case "downloads":
                this.navController.navigate(R.id.downlaods);
                break;
        }
    }

    private boolean navHostFragmentNull() {
        return getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main) == null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleDeepLink(intent);
        checkNotificationIntent(intent);
    }

    private void handleDeepLink(Intent intent) {
        Uri data = intent.getData();
        if (data == null || data.getPath() == null) {
            return;
        }
        String[] strArrSplit = data.getPath().split("/");
        if (strArrSplit.length >= 3) {
            try {
                openContentPage(Integer.parseInt(strArrSplit[2]), this);
            } catch (Exception unused) {
            }
        }
    }

    public static void openContentPage(int id, Context context) {
        Intent intent = new Intent(context, (Class<?>) HolderActivity.class);
        intent.putExtra("content_id", id);
        intent.addFlags(603979776);
        context.startActivity(intent);
    }

    public int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public void hideStatusBar() {
        ImageView imageView = this.statusBar;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void showStatusBar() {
        ImageView imageView = this.statusBar;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public void openSearchFragmentWithQuery(String query) {
        if (this.navController != null) {
            Bundle bundle = new Bundle();
            bundle.putString("search_query", query);
            this.navController.navigate(R.id.discover, bundle);
        }
    }

    public void ShowAds() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(this);
        boolean z = secureSettingsManager.getBoolean(CryptoManager.decrypt("mSshZT5aiBWEGk4s/VV3dKfQjKUbu7MwRqUdg1Fv30w="), false);
        String string = secureSettingsManager.getString(CryptoManager.decrypt("3xZO98jgkehttTzBcsRCUw=="), null);
        String string2 = secureSettingsManager.getString(CryptoManager.decrypt("/IkWWhWrU6SS1PBIWmAQDw=="), null);
        if (!z || string == null || string.isEmpty()) {
            return;
        }
        PrettyDialog prettyDialogNewInstance = PrettyDialog.newInstance(string, string2);
        prettyDialogNewInstance.setCancelable(false);
        prettyDialogNewInstance.show(getSupportFragmentManager(), "ad_dialog");
    }
}
