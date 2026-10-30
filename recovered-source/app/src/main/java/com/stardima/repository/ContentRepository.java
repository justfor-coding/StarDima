package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.ContinueVIDEOResponse;
import com.stardima.response.ContinueWatchingResponse;
import com.stardima.response.SearchResponses;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class ContentRepository {
    private final ApiService apiService;

    public ContentRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<ContinueWatchingResponse> getCountinuwatching(int page, int perPage, String token) {
        return this.apiService.getCountinuwatching("Bearer " + token, page, perPage);
    }

    public Call<Void> deleteCountinuwatching(int id, String token) {
        return this.apiService.deleteCountinuwatching("Bearer " + token, id);
    }

    public Call<Void> deleteAllContinueWatching(String token) {
        return this.apiService.deleteAllContinueWatching("Bearer " + token);
    }

    public Call<ContinueVIDEOResponse> getCountinuwatchingByVideoID(int videoId, String token) {
        return this.apiService.getCountinuwatchingByVideoID("Bearer " + token, videoId);
    }

    public Call<SearchResponses> getMovies(int page, int perPage) {
        return this.apiService.getMovies(page, perPage);
    }

    public Call<SearchResponses> getSeries(int page, int perPage) {
        return this.apiService.getSeries(page, perPage);
    }

    public Call<SearchResponses> getEpisodes(int page, int perPage) {
        return this.apiService.getEpisodes(page, perPage);
    }
}
