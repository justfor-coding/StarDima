package com.stardima.ui.tools;

import android.content.Context;
import android.os.Build;
import java.io.IOException;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class AppHeadersInterceptor implements Interceptor {
    private final Context context;

    public AppHeadersInterceptor(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        String str = Build.MANUFACTURER + " " + Build.MODEL;
        String str2 = "Android " + Build.VERSION.RELEASE;
        String string = this.context.getSharedPreferences("user_prefs", 0).getString("token", null);
        Request.Builder builderHeader = request.newBuilder().header("X-App-Language", language).header("X-App-Country", country).header("X-App-Device", str).header("X-App-OS", str2).header("X-App-Version", "1.0.0").header("X-App-Timezone", TimeZone.getDefault().getID());
        if (string != null) {
            builderHeader.header("Authorization", "Bearer " + string);
        }
        return chain.proceed(builderHeader.build());
    }
}
