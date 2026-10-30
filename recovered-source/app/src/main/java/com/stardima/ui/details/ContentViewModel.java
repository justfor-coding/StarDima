package com.stardima.ui.details;

import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.stardima.models.Episode;
import com.stardima.models.Server;
import com.stardima.repository.EpisodeRepository;
import com.stardima.repository.VideoRepository;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.SeasonServersResponse;
import com.stardima.response.ServerResponse;
import com.stardima.response.ServerVIPResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.utils.ErrorMapper;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ContentViewModel extends AndroidViewModel {
    private static final int ITEMS_PER_PAGE = 20;
    private final List<Call<?>> activeCalls;
    private Call<EpisodeResponse> episodeCall;
    private final MutableLiveData<EpisodeResponse> episodeData;
    private final EpisodeRepository episodeRepository;
    private final MutableLiveData<List<Episode>> episodesWithServersData;
    private final MutableLiveData<String> error;
    public boolean isLoadingEpisodes;
    private final MutableLiveData<Boolean> loading;
    private final MutableLiveData<ServerResponse> serverData;
    private int totalEpisodePages;
    private final MutableLiveData<VideoDetailResponse> videoData;
    private final VideoRepository videoRepository;
    private final MutableLiveData<List<Server>> vipServerData;

    public LiveData<ServerResponse> getServerData() {
        return this.serverData;
    }

    public LiveData<List<Server>> getVipServerData() {
        return this.vipServerData;
    }

    public ContentViewModel(Application application) {
        super(application);
        this.videoData = new MutableLiveData<>();
        this.episodeData = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.error = new MutableLiveData<>();
        this.serverData = new MutableLiveData<>();
        this.vipServerData = new MutableLiveData<>();
        this.totalEpisodePages = 1;
        this.isLoadingEpisodes = false;
        this.activeCalls = new ArrayList();
        this.episodesWithServersData = new MutableLiveData<>();
        this.videoRepository = new VideoRepository(application.getApplicationContext());
        this.episodeRepository = new EpisodeRepository(application.getApplicationContext());
    }

    public LiveData<VideoDetailResponse> getVideoData() {
        return this.videoData;
    }

    public LiveData<EpisodeResponse> getEpisodeData() {
        return this.episodeData;
    }

    public LiveData<Boolean> isLoading() {
        return this.loading;
    }

    public LiveData<String> getError() {
        return this.error;
    }

    public void fetchVideoDetails(int id, String token) {
        this.loading.setValue(true);
        Call<VideoDetailResponse> videoDetails = this.videoRepository.getVideoDetails(id, token);
        this.activeCalls.add(videoDetails);
        videoDetails.enqueue(new Callback<VideoDetailResponse>() { // from class: com.stardima.ui.details.ContentViewModel.1
            @Override // retrofit2.Callback
            public void onResponse(Call<VideoDetailResponse> call, Response<VideoDetailResponse> response) {
                ContentViewModel.this.loading.setValue(false);
                ContentViewModel.this.activeCalls.remove(call);
                if (response.isSuccessful() && response.body() != null) {
                    ContentViewModel.this.videoData.setValue(response.body());
                } else {
                    ContentViewModel.this.error.setValue(ErrorMapper.getFriendlyError("Error " + response.code()));
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<VideoDetailResponse> call, Throwable t) {
                ContentViewModel.this.loading.setValue(false);
                ContentViewModel.this.activeCalls.remove(call);
                if (call.isCanceled()) {
                    return;
                }
                ContentViewModel.this.error.setValue(ErrorMapper.getFriendlyError(t));
            }
        });
    }

    public void fetchEpisodesFromSeason(int seasonId, final int page, String searchQuery) {
        if (page == 1) {
            this.totalEpisodePages = 1;
        } else if (this.isLoadingEpisodes || page > this.totalEpisodePages) {
            return;
        }
        this.isLoadingEpisodes = true;
        this.loading.setValue(true);
        Call<EpisodeResponse> call = this.episodeCall;
        if (call != null) {
            call.cancel();
        }
        Call<EpisodeResponse> episodesForSeason = this.episodeRepository.getEpisodesForSeason(seasonId, page, 20, searchQuery);
        this.episodeCall = episodesForSeason;
        this.activeCalls.add(episodesForSeason);
        this.episodeCall.enqueue(new Callback<EpisodeResponse>() { // from class: com.stardima.ui.details.ContentViewModel.2
            @Override // retrofit2.Callback
            public void onResponse(Call<EpisodeResponse> call2, Response<EpisodeResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    EpisodeResponse episodeResponseBody = response.body();
                    ContentViewModel.this.totalEpisodePages = episodeResponseBody.getPages();
                    episodeResponseBody.setRequestedPage(page);
                    ContentViewModel.this.episodeData.setValue(episodeResponseBody);
                } else {
                    ContentViewModel.this.error.setValue(ErrorMapper.getFriendlyError("Error fetching episodes: " + response.code()));
                }
                ContentViewModel.this.loading.setValue(false);
                ContentViewModel.this.isLoadingEpisodes = false;
                ContentViewModel.this.activeCalls.remove(call2);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<EpisodeResponse> call2, Throwable t) {
                if (!call2.isCanceled()) {
                    ContentViewModel.this.error.setValue(ErrorMapper.getFriendlyError(t));
                }
                ContentViewModel.this.loading.setValue(false);
                ContentViewModel.this.isLoadingEpisodes = false;
                ContentViewModel.this.activeCalls.remove(call2);
            }
        });
    }

    public Call<ServerResponse> getServerCall(int episodeId) {
        return this.episodeRepository.getEpisodeServers(episodeId);
    }

    public void fetchEpisodeServersVIP(int episodeId, String token) {
        Call<ServerVIPResponse> episodeServersVIP = this.episodeRepository.getEpisodeServersVIP(episodeId, token);
        this.activeCalls.add(episodeServersVIP);
        episodeServersVIP.enqueue(new Callback<ServerVIPResponse>() { // from class: com.stardima.ui.details.ContentViewModel.3
            @Override // retrofit2.Callback
            public void onResponse(Call<ServerVIPResponse> call, Response<ServerVIPResponse> response) {
                String encryptedPayload;
                String strDecrypt;
                ContentViewModel.this.activeCalls.remove(call);
                if (!response.isSuccessful() || response.body() == null || (encryptedPayload = response.body().getEncryptedPayload()) == null || encryptedPayload.isEmpty() || (strDecrypt = CryptoManager.decrypt(encryptedPayload)) == null || strDecrypt.isEmpty()) {
                    return;
                }
                try {
                    ContentViewModel.this.vipServerData.postValue((List) new Gson().fromJson(new JSONObject(strDecrypt).getJSONArray("servers").toString(), new TypeToken<List<Server>>() { // from class: com.stardima.ui.details.ContentViewModel.3.1
                    }.getType()));
                } catch (Exception e) {
                    Log.e("ContentViewModel", "Error parsing VIP servers: " + e.getMessage());
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ServerVIPResponse> call, Throwable t) {
                ContentViewModel.this.activeCalls.remove(call);
            }
        });
    }

    public LiveData<List<Episode>> getEpisodesWithServersData() {
        return this.episodesWithServersData;
    }

    public Call<SeasonServersResponse> getAllSeasonServersCall(int seasonId) {
        return this.episodeRepository.getAllSeasonServers(seasonId);
    }

    public void cancelAllCalls() {
        for (Call call : (java.util.List<Call>) (java.util.List) new ArrayList<>(this.activeCalls)) {
            if (call != null && !call.isCanceled()) {
                call.cancel();
            }
        }
        this.activeCalls.clear();
    }
}
