package com.stardima.repository;

import android.content.Context;
import com.stardima.models.ReviewStats;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.request.ReviewRequest;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class RatingRepository {
    private final ApiService apiService;

    public RatingRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<ResponseBody> submitReview(String token, int videoId, int story, int characters, int art, int sound, String comment) {
        return this.apiService.submitReview("Bearer " + token, new ReviewRequest(videoId, story, characters, art, sound, comment));
    }

    public Call<ReviewStats> getRatingStats(int videoId) {
        return this.apiService.getVideoRatingStats(videoId);
    }
}
