package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.VideoDetailResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class VideoRepository {
    private final ApiService apiService;

    public VideoRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<VideoDetailResponse> getVideoDetails(int id, String token) {
        return this.apiService.getVideoDetails(id, "Bearer " + token);
    }
}
