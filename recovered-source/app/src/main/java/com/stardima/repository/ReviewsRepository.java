package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.request.WriteReviewRequest;
import com.stardima.response.ReviewListResponse;
import com.stardima.response.ToggleResponse;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewsRepository {
    private final ApiService apiService;

    public ReviewsRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<ReviewListResponse> getReviews(String token, int videoId, int page, String sort) {
        return this.apiService.getReviews(token != null ? "Bearer " + token : null, videoId, page, sort);
    }

    public Call<ResponseBody> addReview(String token, int videoId, float rating, String title, String body, boolean spoiler) {
        return this.apiService.addReview("Bearer " + token, new WriteReviewRequest(videoId, rating, title, body, spoiler));
    }

    public Call<ToggleResponse> likeReview(String token, int reviewId) {
        return this.apiService.likeReview("Bearer " + token, reviewId);
    }

    public Call<Void> deleteReview(String token, int reviewId) {
        return this.apiService.deleteReview("Bearer " + token, reviewId);
    }
}
