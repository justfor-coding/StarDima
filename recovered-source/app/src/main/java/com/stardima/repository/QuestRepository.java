package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.ClaimRewardResponse;
import com.stardima.response.QuestListResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class QuestRepository {
    private final ApiService apiService;

    public QuestRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<QuestListResponse> getDailyQuests(String token) {
        return this.apiService.getDailyQuests("Bearer " + token);
    }

    public Call<ClaimRewardResponse> claimReward(String token, int progressId) {
        return this.apiService.claimQuestReward("Bearer " + token, progressId);
    }
}
