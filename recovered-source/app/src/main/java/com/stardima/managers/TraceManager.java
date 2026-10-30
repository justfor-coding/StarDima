package com.stardima.managers;

import android.util.Log;
import com.stardima.SplashScreen;
import com.stardima.network.ApiService;
import com.stardima.request.TraceRequest;
import com.stardima.response.TraceResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class TraceManager {
    private static TraceManager instance;
    private ApiService apiService;
    private String userToken;
    private String lastPageName = "";
    private int lastVideoId = 0;
    private int lastEpisodeId = 0;
    private long lastPageStartTime = 0;

    public static synchronized TraceManager getInstance() {
        if (instance == null) {
            instance = new TraceManager();
        }
        return instance;
    }

    public void setSession(String token, ApiService apiService) {
        this.userToken = "Bearer " + token;
        this.apiService = apiService;
    }

    public void trackPage(String currentPageName, int currentVideoId, int currentEpisodeId) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.lastPageName.isEmpty()) {
            long j = this.lastPageStartTime;
            if (j > 0) {
                long j2 = (jCurrentTimeMillis - j) / 1000;
                if (j2 >= 1) {
                    sendPayload("page_view", this.lastPageName, j2, this.lastVideoId, this.lastEpisodeId);
                }
            }
        }
        this.lastPageName = currentPageName;
        this.lastVideoId = currentVideoId;
        this.lastEpisodeId = currentEpisodeId;
        this.lastPageStartTime = jCurrentTimeMillis;
        Log.d("TraceManager", "User is now on: " + currentPageName + " (Video: " + currentVideoId + ")");
    }

    public void flushIfMatch(String activityName) {
        TraceManager traceManager;
        if (!this.lastPageName.equals(activityName) || this.lastPageStartTime <= 0) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.lastPageStartTime) / 1000;
        if (jCurrentTimeMillis >= 1) {
            traceManager = this;
            traceManager.sendPayload("page_view", this.lastPageName, jCurrentTimeMillis, this.lastVideoId, this.lastEpisodeId);
        } else {
            traceManager = this;
        }
        traceManager.lastPageName = "";
        traceManager.lastPageStartTime = 0L;
    }

    private void sendPayload(String eventType, final String pageName, final long stayDuration, int vId, int eId) {
        if (this.apiService == null || this.userToken == null) {
            return;
        }
        this.apiService.trackActivity(this.userToken, new TraceRequest(eventType, SplashScreen.APP_NAME, pageName, vId, eId, 0L, 0L, stayDuration)).enqueue(new Callback<TraceResponse>() { // from class: com.stardima.managers.TraceManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<TraceResponse> call, Response<TraceResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("TraceManager", "✅ Page Tracked: " + pageName + " | Duration: " + stayDuration + "ss");
                    return;
                }
                Log.e("TraceManager", "❌ Server Error: " + response.code() + " " + response.message());
                try {
                    if (response.errorBody() != null) {
                        Log.e("TraceManager", "Error Body: " + response.errorBody().string());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<TraceResponse> call, Throwable t) {
                Log.e("TraceManager", "❌ Network Fail: " + t.getMessage());
            }
        });
    }
}
