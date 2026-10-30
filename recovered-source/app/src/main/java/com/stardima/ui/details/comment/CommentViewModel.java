package com.stardima.ui.details.comment;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.stardima.repository.CommentRepository;
import com.stardima.request.CommentRequest;
import com.stardima.request.ReportRequest;
import com.stardima.response.CommentListResponse;
import com.stardima.response.CommentResponse;
import com.stardima.response.ToggleResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class CommentViewModel extends AndroidViewModel {
    private final MutableLiveData<CommentListResponse> commentsData;
    private final MutableLiveData<String> error;
    private final MutableLiveData<Boolean> loading;
    private final CommentRepository repository;

    public CommentViewModel(Application application) {
        super(application);
        this.commentsData = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.error = new MutableLiveData<>();
        this.repository = new CommentRepository(application.getApplicationContext());
    }

    public LiveData<CommentListResponse> getCommentsData() {
        return this.commentsData;
    }

    public LiveData<Boolean> isLoading() {
        return this.loading;
    }

    public LiveData<String> getError() {
        return this.error;
    }

    public void fetchComments(String token, int videoId, int page, int perPage, String sort) {
        this.loading.setValue(true);
        this.repository.getCommentsByVideo(token, videoId, page, perPage, sort).enqueue(new Callback<CommentListResponse>() { // from class: com.stardima.ui.details.comment.CommentViewModel.1
            @Override // retrofit2.Callback
            public void onResponse(Call<CommentListResponse> call, Response<CommentListResponse> response) {
                CommentViewModel.this.loading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    CommentViewModel.this.commentsData.setValue(response.body());
                } else {
                    CommentViewModel.this.error.setValue("Error " + response.code() + ": " + response.message());
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<CommentListResponse> call, Throwable t) {
                CommentViewModel.this.loading.setValue(false);
                CommentViewModel.this.error.setValue("Network error: " + t.getMessage());
            }
        });
    }

    public void addComment(String token, CommentRequest request, Callback<CommentResponse> callback) {
        this.repository.addComment(token, request).enqueue(callback);
    }

    public void toggleLikeComment(String token, int commentId, Callback<ToggleResponse> callback) {
        this.repository.toggleLikeComment(token, commentId).enqueue(callback);
    }

    public void reportComment(String token, int commentId, ReportRequest request, Callback<ToggleResponse> callback) {
        this.repository.reportComment(token, commentId, request).enqueue(callback);
    }

    public void deleteComment(String userToken, int id, Callback<Void> callback) {
        this.repository.deleteComment(userToken, id).enqueue(callback);
    }

    public void editComment(String userToken, int id, CommentRequest erw, Callback<CommentResponse> callback) {
        this.repository.updateComment(userToken, id, erw).enqueue(callback);
    }
}
