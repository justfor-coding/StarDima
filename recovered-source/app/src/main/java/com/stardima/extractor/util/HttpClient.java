package com.stardima.extractor.util;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class HttpClient {
    private static final String TAG = "HttpClient";
    private static OkHttpClient client = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).readTimeout(30, TimeUnit.SECONDS).writeTimeout(30, TimeUnit.SECONDS).followRedirects(true).followSslRedirects(true).addInterceptor(new Interceptor() { // from class: com.stardima.extractor.util.HttpClient$$ExternalSyntheticLambda0
        @Override // okhttp3.Interceptor
        public final Response intercept(Interceptor.Chain chain) throws IOException {
            return HttpClient.lambda$static$0(chain);
        }
    }).build();

    static /* synthetic */ Response lambda$static$0(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Log.d(TAG, "Request URL: " + request.url());
        Log.d(TAG, "Request Headers: " + request.headers());
        Response responseProceed = chain.proceed(request);
        Log.d(TAG, "Response Code: " + responseProceed.code());
        Log.d(TAG, "Response Headers: " + responseProceed.headers());
        return responseProceed;
    }

    public static String get(String url, Map<String, String> headers, int timeoutMs) throws IOException {
        Request.Builder builderUrl = new Request.Builder().url(url);
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        Request requestBuild = builderUrl.build();
        Log.d(TAG, "Making GET request to: " + url);
        Response responseExecute = client.newCall(requestBuild).execute();
        try {
            if (!responseExecute.isSuccessful()) {
                Log.e(TAG, "Request failed with code: " + responseExecute.code() + " message: " + responseExecute.message());
                throw new IOException("Unexpected code " + responseExecute);
            }
            String strString = responseExecute.body().string();
            Log.d(TAG, "Response received, length: " + strString.length());
            if (strString.length() > 0) {
                Log.d(TAG, "Response preview: " + (strString.length() > 500 ? strString.substring(0, 500) + "..." : strString));
            }
            if (responseExecute != null) {
                responseExecute.close();
            }
            return strString;
        } catch (Throwable th) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static String post(String url, Map<String, String> headers, String body, int timeoutMs) throws IOException {
        Request.Builder builderUrl = new Request.Builder().url(url);
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        Request requestBuild = builderUrl.post(RequestBody.create(body, MediaType.parse("application/x-www-form-urlencoded"))).build();
        Log.d(TAG, "Making POST request to: " + url);
        Response responseExecute = client.newCall(requestBuild).execute();
        try {
            if (!responseExecute.isSuccessful()) {
                Log.e(TAG, "Request failed with code: " + responseExecute.code() + " message: " + responseExecute.message());
                throw new IOException("Unexpected code " + responseExecute);
            }
            String strString = responseExecute.body().string();
            Log.d(TAG, "Response received, length: " + strString.length());
            if (strString.length() > 0) {
                Log.d(TAG, "Response preview: " + (strString.length() > 500 ? strString.substring(0, 500) + "..." : strString));
            }
            if (responseExecute != null) {
                responseExecute.close();
            }
            return strString;
        } catch (Throwable th) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static class ResponseWithHeaders {
        public String body;
        public Map<String, String> headers;

        public ResponseWithHeaders(String body, Map<String, String> headers) {
            this.body = body;
            this.headers = headers;
        }
    }

    public static ResponseWithHeaders getWithHeaders(String url, Map<String, String> headers, int timeoutMs) throws IOException {
        long j = timeoutMs;
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().connectTimeout(j, TimeUnit.MILLISECONDS).readTimeout(j, TimeUnit.MILLISECONDS).build();
        Request.Builder builderUrl = new Request.Builder().url(url);
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        Response responseExecute = okHttpClientBuild.newCall(builderUrl.build()).execute();
        try {
            if (!responseExecute.isSuccessful()) {
                throw new IOException("Unexpected code " + responseExecute);
            }
            String strString = responseExecute.body() != null ? responseExecute.body().string() : "";
            HashMap map = new HashMap();
            for (String str : responseExecute.headers().names()) {
                map.put(str.toLowerCase(), responseExecute.header(str));
            }
            ResponseWithHeaders responseWithHeaders = new ResponseWithHeaders(strString, map);
            if (responseExecute != null) {
                responseExecute.close();
            }
            return responseWithHeaders;
        } catch (Throwable th) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static String postJson(String url, String jsonBody, Map<String, String> headers, int timeoutMs) throws IOException {
        Request.Builder builderPost = new Request.Builder().url(url).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jsonBody));
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderPost.addHeader(entry.getKey(), entry.getValue());
            }
        }
        long j = timeoutMs;
        Response responseExecute = new OkHttpClient.Builder().connectTimeout(j, TimeUnit.MILLISECONDS).readTimeout(j, TimeUnit.MILLISECONDS).build().newCall(builderPost.build()).execute();
        try {
            String strString = responseExecute.body() != null ? responseExecute.body().string() : null;
            if (responseExecute != null) {
                responseExecute.close();
            }
            return strString;
        } catch (Throwable th) {
            if (responseExecute != null) {
                try {
                    responseExecute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
