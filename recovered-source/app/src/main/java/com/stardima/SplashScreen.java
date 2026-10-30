package com.stardima;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.onesignal.OneSignal;
import com.stardima.extractor.util.PatternHelper;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.managers.TraceManager;
import com.stardima.models.category;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.dashboard.UpdateActivity;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.ui.tools.ProgressSyncService;
import com.stardima.utils.ErrorMapper;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SplashScreen extends BaseActivity {
    public static String API_KEY = "";
    public static String API_URL = "";
    public static final String APP_NAME = "stardima";
    public static final OkHttpClient CLIENT = new OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).readTimeout(20, TimeUnit.SECONDS).writeTimeout(20, TimeUnit.SECONDS).retryOnConnectionFailure(true).build();
    private static final int NOTIFICATION_PERMISSION_CODE = 1001;
    public static final String PREF_SUBSCRIBED_STATUS = "pKlc8Tt1Ta6oY+wjQUgRdQ==";
    public static final String PREF_SUBSCRIPTION_ENDS_AT = "wCe5/QEobPR/2QYV49Avrvm6D1rm/d8kLgtUHSS3whg=";
    public static final String PREF_SUBSCRIPTION_STATUS = "McbAG/sDBrWFQrmLRApc7A==";
    public static final String SUBSCRIPTION_API_SUFFIX_ENC = "UvBxOjyhKycsGPolyM95jR3uITJWxvtQDKVGpwJa6wcBf4MKJBJhRyY8F6mwbnh3";
    private boolean hasNavigated = false;
    private FirebaseRemoteConfig remoteConfig;
    private SecureSettingsManager secureSettings;

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT < 33 || checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 1001);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        this.secureSettings = SecureSettingsManager.getInstance(this);
        ApplicationInfo prohibitedAppInfo = getProhibitedAppInfo();
        if (prohibitedAppInfo != null) {
            showProhibitedAppDialog(prohibitedAppInfo);
            return;
        }
        if (EnvironmentGuardian.isCompromised(this)) {
            showCompromisedEnvironmentDialog();
            return;
        }
        requestNotificationPermission();
        StartAppSDK.init((Context) this, CryptoManager.decrypt("0IgoeoIh9HDQIQY9YMgyjQ=="), true);
        StartAppAd.disableAutoInterstitial();
        StartAppAd.disableSplash();
        hideSystemBars();
        x();
    }

    private void showCompromisedEnvironmentDialog() {
        new IOSDialog.Builder(this).setTitle("تعذر تشغيل التطبيق").setMessage("لقد اكتشفنا أنك تستخدم VPN أو Proxy أو إعدادات Private DNS (مثل خوادم AdGuard لحجب الإعلانات).\n\nلضمان استمرار التطبيق المجاني، يرجى إيقاف هذه الإعدادات والمحاولة مرة أخرى.").setCancelable(false).setPositiveButton("إغلاق التطبيق", new DialogInterface.OnClickListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m964x24ae345c(dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showCompromisedEnvironmentDialog$0$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m964x24ae345c(DialogInterface dialogInterface, int i) {
        finishAffinity();
        System.exit(0);
    }

    private void x() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                m971lambda$x$2$comstardimaSplashScreen();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$x$2$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m971lambda$x$2$comstardimaSplashScreen() {
        final boolean z = isNetworkAvailable() && isInternetAccessible();
        runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m970lambda$x$1$comstardimaSplashScreen(z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$x$1$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m970lambda$x$1$comstardimaSplashScreen(boolean z) {
        if (z) {
            y();
        } else {
            z();
        }
    }

    private void y() {
        this.remoteConfig = FirebaseRemoteConfig.getInstance();
        this.remoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(3600L).build());
        this.remoteConfig.fetchAndActivate().addOnCompleteListener(this, new OnCompleteListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda7
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                m972lambda$y$3$comstardimaSplashScreen(task);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$y$3$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m972lambda$y$3$comstardimaSplashScreen(Task task) {
        if (task.isSuccessful()) {
            String strDecrypt = CryptoManager.decrypt("mdNYHcYVhHDm7oIt/JU0EOD7Y/GHWank0F+xLeRW/t0=");
            String strDecrypt2 = CryptoManager.decrypt("2yZscc2dv8LWKbvhCsRK5A==");
            API_URL = this.remoteConfig.getString(strDecrypt);
            API_KEY = this.remoteConfig.getString(strDecrypt2);
            if (API_URL.isEmpty() || !API_URL.startsWith(ProxyConfig.MATCH_HTTP)) {
                sscd();
                return;
            }
            this.secureSettings.putString(CryptoManager.decrypt("q644PtQHiJKrg/2aeXNn3Q=="), API_KEY);
            String string = this.remoteConfig.getString("stardima_player_package");
            this.secureSettings.putBoolean(CryptoManager.decrypt("pxvb8blaiEBIUUU4rpJy/A=="), true);
            this.secureSettings.putBoolean(CryptoManager.decrypt("MvnmwxjqEXwCTrLQd78VMN0NnGgxQgMkCF/QTJBFSYg="), true);
            this.secureSettings.putBoolean(CryptoManager.decrypt("/OrUU8Lc3rOwOadJtDp9Vw=="), true);
            this.secureSettings.putString(CryptoManager.decrypt("Lg7cClvMwgA+FrgU3Yq3Hg=="), string);
            String string2 = this.remoteConfig.getString(CryptoManager.decrypt("iyZLJ84QaXNCujJlFXaOnw=="));
            String string3 = this.remoteConfig.getString("wezee_package");
            String string4 = this.remoteConfig.getString("wezee_package_title");
            boolean z = this.remoteConfig.getBoolean("wezee_show");
            if (!string2.isEmpty()) {
                PatternHelper.savePatternsFromFirebase(this, string2);
            }
            this.secureSettings.putString("wezee_package", string3);
            this.secureSettings.putString("wezee_package_title", string4);
            this.secureSettings.putBoolean("wezee_show", z);
            fetchServerInfo();
            return;
        }
        z();
    }

    private void sscd() {
        runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                m969lambda$sscd$6$comstardimaSplashScreen();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$sscd$6$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m969lambda$sscd$6$comstardimaSplashScreen() {
        final String string = this.secureSettings.getString(CryptoManager.decrypt("h1KA0az1PBvldUhTbAtL6Q=="), "https://jcartoon.top");
        new IOSDialog.Builder(this).setTitle("نسخة غير رسمية").setMessage("هذه النسخة من التطبيق غير مدعومة أو تم تعديلها. يرجى تحميل النسخة الرسمية.").setCancelable(false).setPositiveButton("تحميل التحديث", new DialogInterface.OnClickListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m967lambda$sscd$4$comstardimaSplashScreen(string, dialogInterface, i);
            }
        }).setNegativeButton("إغلاق", new DialogInterface.OnClickListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m968lambda$sscd$5$comstardimaSplashScreen(dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$sscd$4$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m967lambda$sscd$4$comstardimaSplashScreen(String str, DialogInterface dialogInterface, int i) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        finishAffinity();
    }

    /* JADX INFO: renamed from: lambda$sscd$5$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m968lambda$sscd$5$comstardimaSplashScreen(DialogInterface dialogInterface, int i) {
        finishAffinity();
        System.exit(0);
    }

    private boolean isNetworkAvailable() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0))) ? false : true;
    }

    private boolean isInternetAccessible() {
        try {
            String strDecrypt = CryptoManager.decrypt("XtIDWBWcDLSYSNXwARw0zA==");
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(strDecrypt, 80), 3000);
                socket.close();
                return true;
            } catch (Throwable th) {
                try {
                    socket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (this.hasNavigated) {
            return;
        }
        this.hasNavigated = true;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("open_fragment", CryptoManager.decrypt("IEiS52byVGoJonXgN+G5cQ=="));
        intent.setFlags(335544320);
        startActivity(intent);
        finish();
    }

    private void hideSystemBars() {
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(2);
                return;
            }
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private void fetchServerInfo() {
        String str = API_URL;
        if (str == null || str.isEmpty()) {
            z();
        } else {
            ((ApiService) ApiClient.getRetrofit(this).create(ApiService.class)).fetchServerInfo(API_URL).enqueue(new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: com.stardima.SplashScreen$1, reason: invalid class name */
    class AnonymousClass1 implements Callback<ResponseBody> {
        AnonymousClass1() {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
            if (response.code() == 403) {
                try {
                    JSONObject jSONObject = new JSONObject(response.errorBody() != null ? response.errorBody().string() : "بدون محتوى (Null)");
                    if ("KILL_APP".equals(jSONObject.optString("action"))) {
                        final String strOptString = jSONObject.optString("message", "هذه النسخة غير صالحة، يرجى تحديث التطبيق من التيليجرام.");
                        SplashScreen.this.runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                m974lambda$onResponse$0$comstardimaSplashScreen$1(strOptString);
                            }
                        });
                        return;
                    }
                } catch (Exception e) {
                    Log.e("SplashScreen", "Failed to parse 403 kill switch", e);
                }
            }
            if (!response.isSuccessful()) {
                Log.w("SplashScreen", "Unsuccessful response code: " + response.code());
                SplashScreen.this.goNext();
                return;
            }
            if (response.body() == null) {
                SplashScreen.this.goNext();
                return;
            }
            try {
                String strString = response.body().string();
                Log.d("responseData apiUrlKey", strString);
                JSONObject jSONObject2 = new JSONObject(strString);
                if (jSONObject2.optBoolean("success")) {
                    SplashScreen.this.saveAllData(jSONObject2.optJSONObject("data"));
                    SplashScreen.this.syncLocalProgress();
                    SplashScreen.this.fetchSubscriptionStatus();
                } else {
                    SplashScreen.this.goNext();
                }
            } catch (Exception e2) {
                Log.e("SplashScreen", "JSON Parsing or stream error", e2);
                SplashScreen.this.goNext();
            }
        }

        /* JADX INFO: renamed from: lambda$onResponse$0$com-stardima-SplashScreen$1, reason: not valid java name */
        /* synthetic */ void m974lambda$onResponse$0$comstardimaSplashScreen$1(String str) {
            SplashScreen.showApiErrorDialog(SplashScreen.this, str);
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<ResponseBody> call, Throwable t) {
            Log.e("SplashScreen", "Network call failed", t);
            SplashScreen.this.runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    m973lambda$onFailure$1$comstardimaSplashScreen$1();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onFailure$1$com-stardima-SplashScreen$1, reason: not valid java name */
        /* synthetic */ void m973lambda$onFailure$1$comstardimaSplashScreen$1() {
            SplashScreen.this.z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveAllData(JSONObject data) throws JSONException {
        this.secureSettings.putString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), data.getString("server_url").replace("\\/", "/"));
        if (data.has("site")) {
            JSONObject jSONObject = data.getJSONObject("site");
            this.secureSettings.putString(CryptoManager.decrypt("h1KA0az1PBvldUhTbAtL6Q=="), jSONObject.optString("main_url", ""));
            this.secureSettings.putString(CryptoManager.decrypt("KhQgISwCSgBJnEAbp/voZA=="), jSONObject.optString("twitter_url", ""));
        }
        if (data.has("limits")) {
            this.secureSettings.putInt(CryptoManager.decrypt("bmGrpPg2H0xxAlCL4VrStMt7FxJ+GQy2dK2mpRpcHxI="), data.getJSONObject("limits").optInt("daily_download_limit", 30));
        }
        if (data.has("ads")) {
            JSONObject jSONObject2 = data.getJSONObject("ads");
            this.secureSettings.putString(CryptoManager.decrypt("vEK/mYhvtBEd3Cn+Gtv1XQ=="), jSONObject2.optString("banner_id", null));
            this.secureSettings.putString(CryptoManager.decrypt("s+rc+Rxc6vYf0lqo5+zpKw0i/9a6egVtosbHDOmDviI="), jSONObject2.optString("interstitial_id", null));
            this.secureSettings.putString(CryptoManager.decrypt("2EPAcsaioSKS44P5eUW2Ez3Zt9aYJRLsbPIa+Vo7+e8="), jSONObject2.optString("rewarded_id", null));
            if (jSONObject2.has("custom")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("custom");
                this.secureSettings.putBoolean(CryptoManager.decrypt("mSshZT5aiBWEGk4s/VV3dKfQjKUbu7MwRqUdg1Fv30w="), jSONObject3.optBoolean("enabled", false));
                this.secureSettings.putString(CryptoManager.decrypt("3xZO98jgkehttTzBcsRCUw=="), jSONObject3.optString("image", ""));
                this.secureSettings.putString(CryptoManager.decrypt("/IkWWhWrU6SS1PBIWmAQDw=="), jSONObject3.optString("link", ""));
            }
        }
        if (data.has("player")) {
            JSONObject jSONObject4 = data.getJSONObject("player");
            this.secureSettings.putBoolean(CryptoManager.decrypt("EFamQ1ujnpUCPsbS5Qbx/7BV/fQ8YgaSR6XPtm4U/mQ="), jSONObject4.optBoolean("open_direct_watch", false));
            this.secureSettings.putString(CryptoManager.decrypt("dgZNxm8zOPdrjMwBdjrZilah5pOKlkCbkLP2i+i2Ads="), jSONObject4.optString("player_current_version", "1.0.0"));
            this.secureSettings.putString("player_download_url", jSONObject4.optString("player_download_url", ""));
            this.secureSettings.putString("wiplayer_version", jSONObject4.optString("wiplayer_version", jSONObject4.optString("player_current_version", "1.0.0")));
            this.secureSettings.putString("wiplayer_url", jSONObject4.optString("wiplayer_url", jSONObject4.optString("player_download_url", "")));
            this.secureSettings.putString("playvoro_version", jSONObject4.optString("playvoro_version", jSONObject4.optString("player_current_version", "1.0.0")));
            this.secureSettings.putString("playvoro_url", jSONObject4.optString("playvoro_url", jSONObject4.optString("player_download_url", "")));
            this.secureSettings.putBoolean("player_hide_store_button", jSONObject4.optBoolean("hide_store_button", false));
        }
        if (data.has("providers")) {
            JSONObject jSONObject5 = data.getJSONObject("providers");
            this.secureSettings.putString(CryptoManager.decrypt("2yFl8trHBuE40DxQcWXmdA=="), jSONObject5.optString("embed_base_url", ""));
            this.secureSettings.putString(CryptoManager.decrypt("kW9HUdTK1iX/LueNT2hx62hRsfOyMiwyfYef+2hVkU8="), jSONObject5.optJSONArray("list") != null ? jSONObject5.getJSONArray("list").toString() : "");
        }
        if (data.has("update")) {
            this.secureSettings.putString(CryptoManager.decrypt("sZmDG0bwb8UprowJ/6DATQ=="), data.getJSONObject("update").toString());
        }
        if (data.has("categories")) {
            this.secureSettings.putString(CryptoManager.decrypt("1Z4eNDqKESfOeMCWJAd6yQ=="), data.getJSONArray("categories").toString());
        }
    }

    public static boolean isPlayerStoreButtonHidden(Context context) {
        return SecureSettingsManager.getInstance(context).getBoolean("player_hide_store_button", false);
    }

    public static boolean isUserSubscribed(Context context) {
        SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(context);
        if (!secureSettingsManager.getBoolean(CryptoManager.decrypt(PREF_SUBSCRIBED_STATUS), false)) {
            return false;
        }
        String string = secureSettingsManager.getString(CryptoManager.decrypt(PREF_SUBSCRIPTION_ENDS_AT), null);
        if (string == null || string.isEmpty()) {
            String string2 = secureSettingsManager.getString(CryptoManager.decrypt(PREF_SUBSCRIPTION_STATUS), "free");
            return "active".equalsIgnoreCase(string2) || "premium".equalsIgnoreCase(string2) || "vip".equalsIgnoreCase(string2);
        }
        try {
            return !new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(string).before(new Date());
        } catch (Exception unused) {
            return false;
        }
    }

    public static String getUserStatusSubscribed(Context context) {
        return SecureSettingsManager.getInstance(context).getString(CryptoManager.decrypt(PREF_SUBSCRIPTION_STATUS), "free");
    }

    public static List<category> getSavedCategories(Context context) {
        return (List) new Gson().fromJson(SecureSettingsManager.getInstance(context).getString(CryptoManager.decrypt("1Z4eNDqKESfOeMCWJAd6yQ=="), ""), new TypeToken<List<category>>() { // from class: com.stardima.SplashScreen.2
        }.getType());
    }

    public static boolean isOpenDirectWatch(Context context) {
        return SecureSettingsManager.getInstance(context).getBoolean(CryptoManager.decrypt("EFamQ1ujnpUCPsbS5Qbx/7BV/fQ8YgaSR6XPtm4U/mQ="), false);
    }

    public static String getPlayerCurrentVersion(Context context) {
        return SecureSettingsManager.getInstance(context).getString(CryptoManager.decrypt("dgZNxm8zOPdrjMwBdjrZilah5pOKlkCbkLP2i+i2Ads="), "1.0.0");
    }

    public static String getWiPlayerVersion(Context context) {
        return SecureSettingsManager.getInstance(context).getString("wiplayer_version", "1.0.0");
    }

    public static String getWiPlayerUrl(Context context) {
        return SecureSettingsManager.getInstance(context).getString("wiplayer_url", "");
    }

    public static String getPlayVoroVersion(Context context) {
        return SecureSettingsManager.getInstance(context).getString("playvoro_version", "1.0.0");
    }

    public static String getPlayVoroUrl(Context context) {
        return SecureSettingsManager.getInstance(context).getString("playvoro_url", "");
    }

    public static String getplayerdirecturl(Context context) {
        return SecureSettingsManager.getInstance(context).getString("player_download_url", "");
    }

    public static String getEmbedBaseUrl(Context context) {
        return SecureSettingsManager.getInstance(context).getString(CryptoManager.decrypt("2yFl8trHBuE40DxQcWXmdA=="), "");
    }

    public static boolean isWezeeShow(Context context) {
        return SecureSettingsManager.getInstance(context).getBoolean("wezee_show", false);
    }

    public static String getWezeePackage(Context context) {
        return SecureSettingsManager.getInstance(context).getString("wezee_package_title", "cc.wezee");
    }

    public static String getWezeeVersion(Context context) {
        return SecureSettingsManager.getInstance(context).getString("wezee_package", "1.0.1");
    }

    public static List<String> getProvidersList(Context context) {
        try {
            JSONArray jSONArray = new JSONArray(SecureSettingsManager.getInstance(context).getString(CryptoManager.decrypt("kW9HUdTK1iX/LueNT2hx62hRsfOyMiwyfYef+2hVkU8="), ""));
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i).trim().toLowerCase(Locale.ROOT));
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static void showApiErrorDialog(final Context context, String errorMessage) {
        new IOSDialog.Builder(context).setTitle("عذراً، حدث خطأ!").setMessage(ErrorMapper.getFriendlyError(errorMessage)).setCancelable(true).setPositiveButton("قناة التيليجرام", new DialogInterface.OnClickListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SplashScreen.lambda$showApiErrorDialog$7(context, dialogInterface, i);
            }
        }).setNegativeButton("إغلاق", new DialogInterface.OnClickListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    static /* synthetic */ void lambda$showApiErrorDialog$7(Context context, DialogInterface dialogInterface, int i) {
        String str = "https://stardima.com/social/telegram.php";
        try {
            String string = SecureSettingsManager.getInstance(context).getString(CryptoManager.decrypt("KhQgISwCSgBJnEAbp/voZA=="), "https://stardima.com/social/telegram.php");
            if (string != null && !string.trim().isEmpty()) {
                str = string;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                Toast.makeText(context, "لا يوجد تطبيق لفتح الرابط", 0).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "فشل فتح الرابط", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void goNext() {
        if (this.hasNavigated) {
            return;
        }
        this.hasNavigated = true;
        runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                m962lambda$goNext$9$comstardimaSplashScreen();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$goNext$9$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m962lambda$goNext$9$comstardimaSplashScreen() {
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncLocalProgress() {
        String string = this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null);
        String string2 = this.secureSettings.getString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), null);
        String string3 = this.secureSettings.getString(CryptoManager.decrypt("q644PtQHiJKrg/2aeXNn3Q=="), null);
        if (string == null || string2 == null) {
            return;
        }
        new ProgressSyncService(this).syncAllProgress(string, string2, string3);
    }

    public void fetchSubscriptionStatus() {
        String string = this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null);
        String strDecrypt = CryptoManager.decrypt(SUBSCRIPTION_API_SUFFIX_ENC);
        if (string == null || strDecrypt == null || strDecrypt.isEmpty()) {
            saveSubscriptionStatus(false, null);
            checkUpdateAndGoNext();
            return;
        }
        long j = this.secureSettings.getLong("last_sub_check_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.secureSettings.getBoolean(CryptoManager.decrypt(PREF_SUBSCRIBED_STATUS), false) && jCurrentTimeMillis - j < 86400000) {
            Log.d("SplashScreen", "Skipping API subscription check at startup. Launching instantly via cache.");
            checkUpdateAndGoNext();
        } else {
            ((ApiService) ApiClient.getRetrofit(this).create(ApiService.class)).checkSubscription(strDecrypt, "Bearer " + string).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.SplashScreen.3
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response.code() == 403) {
                        SplashScreen.this.handleKillSwitch(response);
                        return;
                    }
                    if (!response.isSuccessful()) {
                        if (response.code() == 401) {
                            SplashScreen.this.saveSubscriptionStatus(false, null);
                        }
                        SplashScreen.this.checkUpdateAndGoNext();
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(response.body().string());
                        boolean zOptBoolean = jSONObject.optBoolean("is_subscribed", false);
                        SplashScreen.this.saveSubscriptionStatus(zOptBoolean, jSONObject.optString("ends_at", null), jSONObject.optString("status", zOptBoolean ? "active" : "free"));
                        SplashScreen.this.secureSettings.putLong("last_sub_check_time", System.currentTimeMillis());
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        SplashScreen.this.checkUpdateAndGoNext();
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    SplashScreen.this.checkUpdateAndGoNext();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleKillSwitch(Response<ResponseBody> response) {
        try {
            JSONObject jSONObject = new JSONObject(response.errorBody().string());
            if ("KILL_APP".equals(jSONObject.optString("action"))) {
                final String strOptString = jSONObject.optString("message");
                runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        m963lambda$handleKillSwitch$10$comstardimaSplashScreen(strOptString);
                    }
                });
            }
        } catch (Exception unused) {
            checkUpdateAndGoNext();
        }
    }

    /* JADX INFO: renamed from: lambda$handleKillSwitch$10$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m963lambda$handleKillSwitch$10$comstardimaSplashScreen(String str) {
        showApiErrorDialog(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSubscriptionStatus(boolean isSubscribed, String endsAt) {
        this.secureSettings.putBoolean(CryptoManager.decrypt(PREF_SUBSCRIBED_STATUS), isSubscribed);
        this.secureSettings.putString(CryptoManager.decrypt(PREF_SUBSCRIPTION_ENDS_AT), endsAt);
        TraceManager.getInstance().setSession(this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null), (ApiService) ApiClient.getRetrofit(this).create(ApiService.class));
        OneSignal.setExternalUserId(String.valueOf(getUserID()), new OneSignal.OSExternalUserIdUpdateCompletionHandler() { // from class: com.stardima.SplashScreen.4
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

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSubscriptionStatus(boolean isSubscribed, String endsAt, String status) {
        this.secureSettings.putBoolean(CryptoManager.decrypt(PREF_SUBSCRIBED_STATUS), isSubscribed);
        this.secureSettings.putString(CryptoManager.decrypt(PREF_SUBSCRIPTION_ENDS_AT), endsAt);
        this.secureSettings.putString(CryptoManager.decrypt(PREF_SUBSCRIPTION_STATUS), status);
        TraceManager.getInstance().setSession(this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null), (ApiService) ApiClient.getRetrofit(this).create(ApiService.class));
        OneSignal.setExternalUserId(String.valueOf(getUserID()), new OneSignal.OSExternalUserIdUpdateCompletionHandler() { // from class: com.stardima.SplashScreen.5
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

    private String getUserID() {
        return String.valueOf(this.secureSettings.getInt(FirebaseAuthManager.USER_ID, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkUpdateAndGoNext() {
        goNext();
    }

    private void showUpdateDialog(final String msg, final String url, final boolean required, final String latestVersion) {
        runOnUiThread(new Runnable() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                m966lambda$showUpdateDialog$11$comstardimaSplashScreen(msg, url, required, latestVersion);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showUpdateDialog$11$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m966lambda$showUpdateDialog$11$comstardimaSplashScreen(String str, String str2, boolean z, String str3) {
        Intent intent = new Intent(this, (Class<?>) UpdateActivity.class);
        intent.putExtra("message", str);
        intent.putExtra("update_url", str2);
        intent.putExtra("is_forced", z);
        intent.putExtra("latest_version", str3);
        startActivity(intent);
        if (z) {
            finishAffinity();
        }
    }

    private boolean checkAppUpdate(JSONObject updateJson) {
        try {
            String strOptString = updateJson.optString("latest_version", "0.0.0");
            String strOptString2 = updateJson.optString("minimum_version", "0.0.0");
            String strOptString3 = updateJson.optString("update_url", "https://yourdomain.com/app.apk");
            String strOptString4 = updateJson.optString("message", "تحديث جديد متوفر يحمل ميزات خرافية!");
            boolean z = updateJson.optBoolean("is_required", false) && !updateJson.optBoolean("can_skip", false);
            String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            if (isVersionLower(str, strOptString2)) {
                showUpdateDialog(strOptString4, strOptString3, true, strOptString);
                return true;
            }
            if (isVersionLower(str, strOptString)) {
                showUpdateDialog(strOptString4, strOptString3, z, strOptString);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean isVersionLower(String current, String target) {
        int i = 0;
        int i2 = 0;
        if (current != null && target != null) {
            String strReplaceAll = current.replaceAll("[^0-9.]", "");
            String strReplaceAll2 = target.replaceAll("[^0-9.]", "");
            String[] strArrSplit = strReplaceAll.split("\\.");
            String[] strArrSplit2 = strReplaceAll2.split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i3 = 0;
            while (i3 < iMax) {
                try {
                    i = i3 < strArrSplit.length ? Integer.parseInt(strArrSplit[i3]) : 0;
                    try {
                        i2 = i3 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i3]) : 0;
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i = 0;
                }
                if (i < i2) {
                    return true;
                }
                if (i > i2) {
                    return false;
                }
                i3++;
            }
        }
        return false;
    }

    private ApplicationInfo getProhibitedAppInfo() {
        for (ApplicationInfo applicationInfo : getPackageManager().getInstalledApplications(128)) {
            String str = applicationInfo.packageName;
            if (str.equals("com.guoshi.httpcanary") || str.equals("org.blokada.alarm.dnschanger") || str.equals("com.adguard.android.contentblocker") || str.equals("com.protectstar.adblocker") || str.equals("tech.httptoolkit.android") || str.equals("tech.httptoolkit.android.v1") || str.equals("com.guoshi.httpcanary.premium") || str.equals("com.hsv.freeadblockerbrowser") || str.equals("s.sdownload.adblockerultimatebrowser") || str.equals("com.egorovandreyrm.pcapremote") || str.equals("com.packagesniffer.frtparlak") || str.equals("jp.co.taosoftware.android.packetcapture") || str.equals("app.greyshirts.sslcapture") || str.equals("com.minhui.networkcapture.pro") || str.equals("com.minhui.networkcapture") || str.equals("com.evbadroid.wicapdemo") || str.equals("com.evbadroid.wicap") || str.equals("com.luckypatchers.luckypatcherinstaller") || str.equals("ru.UbLBBRLf.jSziIaUjL") || str.equals("com.emanuelef.remote_capture") || str.equals("com.minhui.wifianalyzer") || str.equals("com.evbadroid.proxymon")) {
                return applicationInfo;
            }
        }
        return null;
    }

    private void showProhibitedAppDialog(ApplicationInfo appInfo) {
        new IOSDialog.Builder(this).setTitle("تم اكتشاف تطبيق محظور").setMessage("لا يمكن تشغيل التطبيق أثناء وجود أدوات تحليل الشبكة أو حجب الإعلانات.\n\nيرجى حذف التطبيق التالي: " + getPackageManager().getApplicationLabel(appInfo).toString()).setCancelable(false).setPositiveButton("إغلاق التطبيق", new DialogInterface.OnClickListener() { // from class: com.stardima.SplashScreen$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m965lambda$showProhibitedAppDialog$12$comstardimaSplashScreen(dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showProhibitedAppDialog$12$com-stardima-SplashScreen, reason: not valid java name */
    /* synthetic */ void m965lambda$showProhibitedAppDialog$12$comstardimaSplashScreen(DialogInterface dialogInterface, int i) {
        finishAffinity();
        System.exit(0);
    }

    public static class EnvironmentGuardian {
        public static boolean isCompromised(Context context) {
            return isVpnActive(context) || isProxySet() || isAdBlockingDnsActive(context);
        }

        public static boolean isVpnActive(Context context) {
            NetworkCapabilities networkCapabilities;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null || !networkCapabilities.hasTransport(4)) ? false : true;
        }

        public static boolean isProxySet() {
            return (System.getProperty("http.proxyHost") == null && System.getProperty("https.proxyHost") == null) ? false : true;
        }

        public static boolean isAdBlockingDnsActive(Context context) {
            String string;
            if (Build.VERSION.SDK_INT < 28) {
                return false;
            }
            try {
                if (!"hostname".equals(Settings.Global.getString(context.getContentResolver(), "private_dns_mode")) || (string = Settings.Global.getString(context.getContentResolver(), "private_dns_specifier")) == null) {
                    return false;
                }
                String lowerCase = string.toLowerCase(Locale.ROOT);
                return lowerCase.contains("adguard") || lowerCase.contains("nextdns") || lowerCase.contains("blokada") || lowerCase.contains("dnsforge") || lowerCase.contains("mullvad") || lowerCase.contains("controld") || lowerCase.contains("ahadns");
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public static String getCertificateSHA256Fingerprint(Context context) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr.length > 0) {
                    Signature signature = signatureArr[0];
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(signature.toByteArray());
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb.append(String.format("%02X", Byte.valueOf(b)));
                    }
                    return sb.toString();
                }
                return "";
            } catch (Exception unused) {
                return "";
            }
        }
    }
}
