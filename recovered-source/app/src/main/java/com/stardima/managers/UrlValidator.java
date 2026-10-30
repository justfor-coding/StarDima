package com.stardima.managers;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.tonyodev.fetch2core.FetchCoreUtils;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public class UrlValidator {
    private static final String TAG = "UrlValidator";
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";

    public interface ValidationCallback {
        void onFailure(String error);

        void onSuccess(int responseCode, String contentType);
    }

    public static void validateUrl(final String urlString, final ValidationCallback callback) {
        new Thread(new Runnable() { // from class: com.stardima.managers.UrlValidator$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UrlValidator.lambda$validateUrl$0(urlString, callback);
            }
        }).start();
    }

    static /* synthetic */ void lambda$validateUrl$0(String str, ValidationCallback validationCallback) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str.replace(" ", "%20")).openConnection();
            httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, USER_AGENT);
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "video/*");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestMethod(FetchCoreUtils.HEAD_REQUEST_METHOD);
            int responseCode = httpURLConnection.getResponseCode();
            String contentType = httpURLConnection.getContentType();
            Log.d(TAG, "Response Code: " + responseCode);
            Log.d(TAG, "Content Type: " + contentType);
            httpURLConnection.disconnect();
            if (responseCode == 200 && contentType != null && contentType.startsWith("video/")) {
                validationCallback.onSuccess(responseCode, contentType);
            } else {
                validationCallback.onFailure("Invalid response: " + responseCode + ", Content-Type: " + contentType);
            }
        } catch (Exception e) {
            Log.e(TAG, "Validation error: " + e.getMessage());
            validationCallback.onFailure(e.getMessage());
        }
    }
}
