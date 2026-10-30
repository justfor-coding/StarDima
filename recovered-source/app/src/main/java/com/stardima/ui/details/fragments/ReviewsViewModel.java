package com.stardima.ui.details.fragments;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.stardima.models.Review;
import com.stardima.repository.ReviewsRepository;
import com.stardima.response.ReviewListResponse;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewsViewModel extends AndroidViewModel {
    private final MutableLiveData<Boolean> loading;
    private final ReviewsRepository repository;
    private final MutableLiveData<List<Review>> reviewsList;

    public ReviewsViewModel(Application application) {
        super(application);
        this.reviewsList = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.repository = new ReviewsRepository(application);
    }

    public LiveData<List<Review>> getReviewsList() {
        return this.reviewsList;
    }

    public LiveData<Boolean> getLoading() {
        return this.loading;
    }

    public void fetchReviews(String token, int videoId, int page) {
        this.loading.setValue(true);
        this.repository.getReviews(token, videoId, page, "newest").enqueue(new Callback<ReviewListResponse>() { // from class: com.stardima.ui.details.fragments.ReviewsViewModel.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ReviewListResponse> call, Response<ReviewListResponse> response) {
                ReviewsViewModel.this.loading.setValue(false);
                if (!response.isSuccessful() || response.body() == null) {
                    return;
                }
                ReviewsViewModel.this.reviewsList.setValue(response.body().data);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ReviewListResponse> call, Throwable t) {
                ReviewsViewModel.this.loading.setValue(false);
            }
        });
    }

    public ReviewsRepository getRepo() {
        return this.repository;
    }
}
