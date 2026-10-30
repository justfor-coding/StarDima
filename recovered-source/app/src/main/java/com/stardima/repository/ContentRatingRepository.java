package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.request.VoteRequest;
import com.stardima.response.VoteResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class ContentRatingRepository {
    private final ApiService apiService;

    public ContentRatingRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<VoteResponse> castVote(String token, int videoId, String category, int level) {
        return this.apiService.castVote("Bearer " + token, new VoteRequest(videoId, category, level));
    }
}
