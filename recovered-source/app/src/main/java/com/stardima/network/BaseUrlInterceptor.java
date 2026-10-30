package com.stardima.network;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.stardima.SplashScreen;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.ui.tools.CryptoManager;
import java.io.IOException;
import java.util.Locale;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class BaseUrlInterceptor implements Interceptor {
    private static final String TAG = "BaseUrlInterceptor";
    private final Context context;

    public BaseUrlInterceptor(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        HttpUrl httpUrl;
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        try {
            boolean zContains = request.url().encodedPath().contains("app/info");
            SecureSettingsManager secureSettingsManager = SecureSettingsManager.getInstance(this.context);
            String string = secureSettingsManager.getString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), null);
            String string2 = secureSettingsManager.getString(CryptoManager.decrypt("q644PtQHiJKrg/2aeXNn3Q=="), null);
            if (!zContains && string != null && !string.isEmpty() && (httpUrl = HttpUrl.parse(string)) != null) {
                builderNewBuilder.url(request.url().newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build());
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String dynamicNetworkToken = CryptoManager.getDynamicNetworkToken(this.context, jCurrentTimeMillis);
            builderNewBuilder.addHeader("X-Timestamp", String.valueOf(jCurrentTimeMillis));
            builderNewBuilder.addHeader("X-Secure-Token", dynamicNetworkToken);
            builderNewBuilder.addHeader(HttpHeaders.ACCEPT, "application/json");
            builderNewBuilder.addHeader(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().toLanguageTag());
            builderNewBuilder.addHeader("Accept-Country", Locale.getDefault().getCountry());
            builderNewBuilder.addHeader("X-Platform", "Android " + Build.VERSION.RELEASE);
            builderNewBuilder.addHeader("X-Device", Build.MANUFACTURER + " " + Build.MODEL);
            builderNewBuilder.addHeader(HttpHeaders.USER_AGENT, "jcartoonApp/" + getAppVersion() + " (Android)");
            builderNewBuilder.addHeader("X-App-Version", getAppVersion());
            builderNewBuilder.addHeader("X-App-Name", SplashScreen.APP_NAME);
            if (string2 != null && !string2.isEmpty()) {
                builderNewBuilder.addHeader(CryptoManager.decrypt("jHiE7aEcifgU/pHVn7DHWg=="), string2);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error in BaseUrlInterceptor: " + e.getMessage(), e);
        }
        return chain.proceed(builderNewBuilder.build());
    }

    private String getAppVersion() {
        try {
            return this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "1.0";
        }
    }
}
