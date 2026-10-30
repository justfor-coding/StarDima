package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.HomeResponse;
import com.stardima.response.SearchByOptionResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class HomeRepository {
    private final ApiService apiService;

    public HomeRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<HomeResponse> getTabs(Boolean includ) {
        return this.apiService.getTabs(includ.booleanValue());
    }

    public Call<SearchByOptionResponse> searchByOption(String type, String query, String options, Integer perPage, Integer page, Boolean subscriptionUser) {
        return this.apiService.searchByOption(type, query, options, perPage, page, subscriptionUser);
    }
}
