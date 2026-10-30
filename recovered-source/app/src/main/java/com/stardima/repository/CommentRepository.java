package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.request.CommentRequest;
import com.stardima.request.ReportRequest;
import com.stardima.response.CommentListResponse;
import com.stardima.response.CommentResponse;
import com.stardima.response.ToggleResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class CommentRepository {
    private final ApiService apiService;

    public CommentRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<CommentResponse> addComment(String token, CommentRequest request) {
        return this.apiService.addComment("Bearer " + token, request);
    }

    public Call<CommentResponse> updateComment(String token, int commentId, CommentRequest request) {
        return this.apiService.updateComment("Bearer " + token, commentId, request);
    }

    public Call<Void> deleteComment(String token, int commentId) {
        return this.apiService.deleteComment("Bearer " + token, commentId);
    }

    public Call<ToggleResponse> toggleLikeComment(String token, int commentId) {
        return this.apiService.toggleLikeComment("Bearer " + token, commentId);
    }

    public Call<ToggleResponse> reportComment(String token, int commentId, ReportRequest request) {
        return this.apiService.reportComment("Bearer " + token, commentId, request);
    }

    public Call<CommentListResponse> getCommentsByVideo(String token, int videoId, int page, int perPage, String sort) {
        return this.apiService.getCommentsByVideo("Bearer " + token, videoId, page, perPage, sort);
    }
}
