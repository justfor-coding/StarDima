package com.stardima.repository;

import android.content.Context;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.SeasonServersResponse;
import com.stardima.response.ServerResponse;
import com.stardima.response.ServerVIPResponse;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodeRepository {
    private final ApiService apiService;

    public EpisodeRepository(Context context) {
        this.apiService = (ApiService) ApiClient.getRetrofit(context).create(ApiService.class);
    }

    public Call<EpisodeResponse> getEpisodesForSeason(int seasonId, int page, int perPage, String searchQuery) {
        return this.apiService.getEpisodesForSeason(seasonId, page, perPage, searchQuery);
    }

    public Call<ServerResponse> getEpisodeServers(int episodeId) {
        return this.apiService.getEpisodeServers(episodeId);
    }

    public Call<ServerVIPResponse> getEpisodeServersVIP(int episodeId, String token) {
        return this.apiService.getEpisodeServersVIP(episodeId, (token == null || token.isEmpty()) ? null : "Bearer " + token);
    }

    public Call<SeasonServersResponse> getAllSeasonServers(int seasonId) {
        return this.apiService.getAllSeasonServers(seasonId);
    }
}
