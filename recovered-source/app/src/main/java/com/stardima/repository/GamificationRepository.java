package com.stardima.repository;

import android.content.Context;
import com.stardima.models.RedeemOptionsResponse;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.RedeemResponse;
import com.stardima.response.UserStatsResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class GamificationRepository {
    private final ApiService apiService;

    public GamificationRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<UserStatsResponse> getUserStats(String token) {
        return this.apiService.getUserStats("Bearer " + token);
    }

    public Call<RedeemOptionsResponse> getRedeemOptions(String token) {
        return this.apiService.getRedeemOptions("Bearer " + token);
    }

    public Call<RedeemResponse> redeemCoins(String token, String optionKey) {
        return this.apiService.redeemCoins("Bearer " + token, optionKey);
    }
}
