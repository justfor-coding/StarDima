package com.stardima.ui.home;

import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.stardima.models.Episode;
import com.stardima.repository.ContentRepository;
import com.stardima.repository.EpisodeRepository;
import com.stardima.repository.HomeRepository;
import com.stardima.response.ContinueVIDEOResponse;
import com.stardima.response.ContinueWatchingResponse;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.HomeResponse;
import com.stardima.response.SearchByOptionResponse;
import com.stardima.response.SearchResponses;
import com.unity3d.services.core.network.core.OkHttp3Client;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class HomeViewModel extends AndroidViewModel {
    private static final int ITEMS_PER_PAGE = 12;
    private static final String TAG = "HomeViewModel";
    private final ContentRepository contentRepository;
    private final MutableLiveData<ContinueVIDEOResponse> continueVideoData;
    private final MutableLiveData<ContinueWatchingResponse> continueWatchingData;
    private final MutableLiveData<String> episodeListError;
    private final EpisodeRepository episodeRepository;
    private final MutableLiveData<String> error;
    private final MutableLiveData<List<Episode>> fullEpisodeList;
    private final MutableLiveData<SearchResponses> gridData;
    private final MutableLiveData<HomeResponse> homeData;
    private final HomeRepository homeRepository;
    private final MutableLiveData<Boolean> isLoadingFullEpisodeList;
    private final MutableLiveData<Boolean> loading;
    private final MutableLiveData<SearchByOptionResponse> searchOptionData;

    public HomeViewModel(Application application) {
        super(application);
        this.homeData = new MutableLiveData<>();
        this.gridData = new MutableLiveData<>();
        this.continueWatchingData = new MutableLiveData<>();
        this.continueVideoData = new MutableLiveData<>();
        this.searchOptionData = new MutableLiveData<>();
        this.fullEpisodeList = new MutableLiveData<>();
        this.isLoadingFullEpisodeList = new MutableLiveData<>();
        this.episodeListError = new MutableLiveData<>();
        this.error = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.homeRepository = new HomeRepository(application.getApplicationContext());
        this.contentRepository = new ContentRepository(application.getApplicationContext());
        this.episodeRepository = new EpisodeRepository(application.getApplicationContext());
    }

    public LiveData<HomeResponse> getHomeData() {
        return this.homeData;
    }

    public LiveData<SearchByOptionResponse> getSearchOptionData() {
        return this.searchOptionData;
    }

    public LiveData<SearchResponses> getGridData() {
        return this.gridData;
    }

    public LiveData<ContinueWatchingResponse> getContinueWatchingData() {
        return this.continueWatchingData;
    }

    public LiveData<ContinueVIDEOResponse> getcontinueVideoData() {
        return this.continueVideoData;
    }

    public LiveData<String> getError() {
        return this.error;
    }

    public LiveData<Boolean> isLoading() {
        return this.loading;
    }

    public LiveData<List<Episode>> getFullEpisodeList() {
        return this.fullEpisodeList;
    }

    public LiveData<Boolean> getIsLoadingFullEpisodeList() {
        return this.isLoadingFullEpisodeList;
    }

    public LiveData<String> getEpisodeListError() {
        return this.episodeListError;
    }

    public void fetchHomeData(Boolean include) {
        this.loading.setValue(true);
        this.homeRepository.getTabs(include).enqueue(new Callback<HomeResponse>() { // from class: com.stardima.ui.home.HomeViewModel.1
            @Override // retrofit2.Callback
            public void onResponse(Call<HomeResponse> call, Response<HomeResponse> response) {
                HomeViewModel.this.handleHomeResponse(response);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<HomeResponse> call, Throwable t) {
                HomeViewModel.this.handleFailure(t);
            }
        });
    }

    public void fetchSearchByOption(String type, String query, String options, final int page, boolean subscriptionUser) {
        this.loading.setValue(true);
        Log.d(TAG, "Fetching search data for type: " + type + ", page: " + page);
        this.homeRepository.searchByOption(type, query, options, 12, Integer.valueOf(page), Boolean.valueOf(subscriptionUser)).enqueue(new Callback<SearchByOptionResponse>() { // from class: com.stardima.ui.home.HomeViewModel.2
            @Override // retrofit2.Callback
            public void onResponse(Call<SearchByOptionResponse> call, Response<SearchByOptionResponse> response) {
                HomeViewModel.this.loading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(HomeViewModel.TAG, "Successfully loaded " + (response.body().getVideos() != null ? response.body().getVideos().size() : 0) + " videos for page " + page);
                    HomeViewModel.this.searchOptionData.setValue(response.body());
                } else {
                    HomeViewModel.this.handleApiError(response);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<SearchByOptionResponse> call, Throwable t) {
                HomeViewModel.this.handleFailure(t);
            }
        });
    }

    public void fetchGridData(String category, int page) {
        Call<SearchResponses> movies;
        byte b = 1;
        this.loading.setValue(true);
        String lowerCase = category.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase.hashCode()) {
            case -1068259517:
                b = !lowerCase.equals("movies") ? (byte) -1 : (byte) 0;
                break;
            case -905838985:
                if (!lowerCase.equals("series")) {
                    b = -1;
                }
                break;
            case -632946216:
                b = !lowerCase.equals("episodes") ? (byte) -1 : (byte) 2;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                movies = this.contentRepository.getMovies(page, 12);
                break;
            case 1:
                movies = this.contentRepository.getSeries(page, 12);
                break;
            case 2:
                movies = this.contentRepository.getEpisodes(page, 12);
                break;
            default:
                this.error.setValue("Unknown category: " + category);
                this.loading.setValue(false);
                return;
        }
        movies.enqueue(new Callback<SearchResponses>() { // from class: com.stardima.ui.home.HomeViewModel.3
            @Override // retrofit2.Callback
            public void onResponse(Call<SearchResponses> call, Response<SearchResponses> response) {
                HomeViewModel.this.handleGridResponse(response);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<SearchResponses> call, Throwable t) {
                HomeViewModel.this.handleFailure(t);
            }
        });
    }

    public void deleteContinueWatchingItem(int id, String token, Callback<Void> callback) {
        this.contentRepository.deleteCountinuwatching(id, token).enqueue(callback);
    }

    public void deleteAllContinueWatching(String token, Callback<Void> callback) {
        this.contentRepository.deleteAllContinueWatching(token).enqueue(callback);
    }

    public void fetchContinueWatching(int page, int perPage, String token, final Callback<ContinueWatchingResponse> callback) {
        this.loading.setValue(true);
        this.contentRepository.getCountinuwatching(page, perPage, token).enqueue(new Callback<ContinueWatchingResponse>() { // from class: com.stardima.ui.home.HomeViewModel.4
            @Override // retrofit2.Callback
            public void onResponse(Call<ContinueWatchingResponse> call, Response<ContinueWatchingResponse> response) {
                HomeViewModel.this.loading.setValue(false);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onResponse(call, response);
                } else if (response.isSuccessful() && response.body() != null) {
                    HomeViewModel.this.continueWatchingData.setValue(response.body());
                } else {
                    HomeViewModel.this.handleApiError(response);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ContinueWatchingResponse> call, Throwable t) {
                HomeViewModel.this.loading.setValue(false);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onFailure(call, t);
                } else {
                    HomeViewModel.this.handleFailure(t);
                }
            }
        });
    }

    public void fetchContinueWatching(int page, int perPage, String token) {
        this.loading.setValue(true);
        this.contentRepository.getCountinuwatching(page, perPage, token).enqueue(new Callback<ContinueWatchingResponse>() { // from class: com.stardima.ui.home.HomeViewModel.5
            @Override // retrofit2.Callback
            public void onResponse(Call<ContinueWatchingResponse> call, Response<ContinueWatchingResponse> response) {
                HomeViewModel.this.loading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    HomeViewModel.this.continueWatchingData.setValue(response.body());
                } else {
                    HomeViewModel.this.handleApiError(response);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ContinueWatchingResponse> call, Throwable t) {
                HomeViewModel.this.handleFailure(t);
            }
        });
    }

    public void fetchCountinuwatchingByVideoID(int videoId, String token) {
        this.loading.setValue(true);
        this.contentRepository.getCountinuwatchingByVideoID(videoId, token).enqueue(new Callback<ContinueVIDEOResponse>() { // from class: com.stardima.ui.home.HomeViewModel.6
            @Override // retrofit2.Callback
            public void onResponse(Call<ContinueVIDEOResponse> call, Response<ContinueVIDEOResponse> response) {
                HomeViewModel.this.loading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    HomeViewModel.this.continueVideoData.setValue(response.body());
                } else {
                    HomeViewModel.this.handleApiError(response);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ContinueVIDEOResponse> call, Throwable t) {
                HomeViewModel.this.handleFailure(t);
            }
        });
    }

    public void fetchAllEpisodesForSeason(int seasonId) {
        this.isLoadingFullEpisodeList.setValue(true);
        fetchEpisodePage(seasonId, 1, new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchEpisodePage(final int seasonId, final int page, final List<Episode> aggregatedList) {
        this.episodeRepository.getEpisodesForSeason(seasonId, page, 12, null).enqueue(new Callback<EpisodeResponse>() { // from class: com.stardima.ui.home.HomeViewModel.7
            @Override // retrofit2.Callback
            public void onResponse(Call<EpisodeResponse> call, Response<EpisodeResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    EpisodeResponse episodeResponseBody = response.body();
                    if (episodeResponseBody.getData() != null) {
                        aggregatedList.addAll(episodeResponseBody.getData());
                    }
                    if (episodeResponseBody.getCurrent_page() < episodeResponseBody.getPages()) {
                        HomeViewModel.this.fetchEpisodePage(seasonId, page + 1, aggregatedList);
                        return;
                    } else {
                        HomeViewModel.this.fullEpisodeList.postValue(aggregatedList);
                        HomeViewModel.this.isLoadingFullEpisodeList.postValue(false);
                        return;
                    }
                }
                HomeViewModel.this.episodeListError.postValue("Error fetching episodes: " + response.code());
                HomeViewModel.this.isLoadingFullEpisodeList.postValue(false);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<EpisodeResponse> call, Throwable t) {
                if (!call.isCanceled()) {
                    HomeViewModel.this.episodeListError.postValue("Network Failure: ");
                }
                HomeViewModel.this.isLoadingFullEpisodeList.postValue(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleHomeResponse(Response<HomeResponse> response) {
        this.loading.setValue(false);
        if (response.isSuccessful() && response.body() != null) {
            Log.d(TAG, response.body().getTabs().size() + "");
            this.homeData.setValue(response.body());
        } else {
            handleApiError(response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGridResponse(Response<SearchResponses> response) {
        this.loading.setValue(false);
        if (response.isSuccessful() && response.body() != null) {
            Log.d(TAG, "Grid data loaded successfully.");
            this.gridData.setValue(response.body());
        } else {
            handleApiError(response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleApiError(Response<?> response) {
        try {
            if (response.errorBody() != null) {
                response.errorBody().string();
            }
        } catch (Exception unused) {
        }
        this.error.setValue("Error: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFailure(Throwable t) {
        this.loading.setValue(false);
        Log.e(TAG, OkHttp3Client.MSG_CONNECTION_FAILED, t);
        if (t instanceof IOException) {
            this.error.setValue("No Internet Connection");
        } else {
            this.error.setValue("An error occurred: ");
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.homeData.setValue(null);
        this.gridData.setValue(null);
        this.continueWatchingData.setValue(null);
        this.error.setValue(null);
        this.loading.setValue(null);
        this.searchOptionData.setValue(null);
    }

    public void clearFullEpisodeListData() {
        this.fullEpisodeList.setValue(null);
        this.episodeListError.setValue(null);
    }

    public void clearError() {
        this.error.setValue(null);
    }
}
