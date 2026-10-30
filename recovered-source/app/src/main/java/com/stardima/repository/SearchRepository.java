package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.SearchResponses;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class SearchRepository {
    private final ApiService apiService;

    public SearchRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<SearchResponses> searchVideos(List<String> categories, String query, String language, String media, String status, String premium, Integer perPage, Integer page, String gener, String sort, String year) {
        if (categories == null || categories.isEmpty()) {
            categories = new ArrayList<>();
            categories.add("all");
        }
        return this.apiService.searchVideos(categories, query, language, media, status, premium, perPage, page, gener, sort, year);
    }
}
