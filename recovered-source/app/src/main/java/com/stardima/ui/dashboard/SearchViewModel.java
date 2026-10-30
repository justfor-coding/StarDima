package com.stardima.ui.dashboard;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.stardima.models.video;
import com.stardima.repository.SearchRepository;
import com.stardima.response.SearchResponses;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SearchViewModel extends AndroidViewModel {
    private final MutableLiveData<String> error;
    private final SearchRepository repository;
    private final MutableLiveData<List<video>> videos;

    public SearchViewModel(Application application) {
        super(application);
        this.videos = new MutableLiveData<>();
        this.error = new MutableLiveData<>();
        this.repository = new SearchRepository(application.getApplicationContext());
    }

    public LiveData<List<video>> getVideos() {
        return this.videos;
    }

    public LiveData<String> getError() {
        return this.error;
    }

    public void fetchSearchResults(List<String> categories, String query, String language, String media, String status, String premium, Integer perPage, Integer page, String gener, String sort, String year) {
        this.repository.searchVideos(categories, query, language, media, status, premium, perPage, page, gener, sort, year).enqueue(new Callback<SearchResponses>() { // from class: com.stardima.ui.dashboard.SearchViewModel.1
            @Override // retrofit2.Callback
            public void onResponse(Call<SearchResponses> call, Response<SearchResponses> response) {
                if (response.isSuccessful() && response.body() != null) {
                    SearchViewModel.this.videos.setValue(response.body().getVideos());
                    return;
                }
                String strString = "Unknown error";
                try {
                    if (response.errorBody() != null) {
                        strString = response.errorBody().string();
                    }
                } catch (Exception unused) {
                }
                SearchViewModel.this.error.setValue(strString);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<SearchResponses> call, Throwable t) {
                SearchViewModel.this.error.setValue(t.getMessage());
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.videos.setValue(null);
        this.error.setValue(null);
    }
}
