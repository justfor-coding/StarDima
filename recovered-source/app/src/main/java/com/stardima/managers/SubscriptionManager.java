package com.stardima.managers;

import android.content.Context;
import android.util.Log;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.DownloadLimitResponse;
import com.stardima.utils.ErrorMapper;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionManager {
    private final ApiService apiService;
    private final Context context;
    private final SecureSettingsManager secureSettings;

    public interface OnDownloadCheckListener {
        void onAllowed(int remaining);

        void onDenied(String message);

        void onError(String error);

        void onTokenExpired();
    }

    public SubscriptionManager(Context context) {
        this.context = context;
        this.secureSettings = SecureSettingsManager.getInstance(context);
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public void checkAndLogDownload(int episodeId, int videoid, final OnDownloadCheckListener listener) {
        String userToken = getUserToken();
        if (userToken == null) {
            listener.onTokenExpired();
        } else {
            this.apiService.checkDownloadLimit("Bearer " + userToken, episodeId, videoid).enqueue(new Callback<DownloadLimitResponse>() { // from class: com.stardima.managers.SubscriptionManager.1
                @Override // retrofit2.Callback
                public void onResponse(Call<DownloadLimitResponse> call, Response<DownloadLimitResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        DownloadLimitResponse downloadLimitResponseBody = response.body();
                        if (downloadLimitResponseBody.isAllowed()) {
                            listener.onAllowed(downloadLimitResponseBody.getLimit() - downloadLimitResponseBody.getCurrentUsage());
                            return;
                        } else {
                            listener.onDenied(ErrorMapper.getFriendlyError("Daily limit reached"));
                            return;
                        }
                    }
                    if (response.code() == 401) {
                        Log.e("SubManager", "Token Expired or Invalid (401). Falling back to guest.");
                        listener.onTokenExpired();
                    } else if (response.code() == 403) {
                        listener.onDenied("لقد تجاوزت الحد اليومي للتحميل.");
                    } else {
                        Log.e("SubManager", "Server Error: " + response.code());
                        listener.onError(ErrorMapper.getFriendlyError("Server Error: " + response.code()));
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<DownloadLimitResponse> call, Throwable t) {
                    Log.e("SubManager", "Network Error", t);
                    listener.onError(ErrorMapper.getFriendlyError(t));
                }
            });
        }
    }

    private String getUserToken() {
        return this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null);
    }
}
