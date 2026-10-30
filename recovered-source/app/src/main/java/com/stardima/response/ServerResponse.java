package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.Server;
import com.stardima.models.SkipRange;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ServerResponse {

    @SerializedName("download_url")
    private String downloadUrl;
    private String duration;

    @SerializedName("episode_number")
    private int episodeNumber;
    private int id;
    private String overview;

    @SerializedName("season_id")
    private int seasonId;

    @SerializedName("season_number")
    private int seasonNumber;
    private List<Server> servers;

    @SerializedName("skip_ranges")
    private List<SkipRange> skipRanges;
    private String title;

    @SerializedName("watch_url")
    private String watchUrl;

    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public int getSeasonNumber() {
        return this.seasonNumber;
    }

    public int getSeasonId() {
        return this.seasonId;
    }

    public String getOverview() {
        return this.overview;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getWatchUrl() {
        return this.watchUrl;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public List<Server> getServers() {
        return this.servers;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public void setSeasonNumber(int seasonNumber) {
        this.seasonNumber = seasonNumber;
    }

    public void setSeasonId(int seasonId) {
        this.seasonId = seasonId;
    }

    public List<SkipRange> getSkipRanges() {
        return this.skipRanges;
    }

    public void setSkipRanges(List<SkipRange> skipRanges) {
        this.skipRanges = skipRanges;
    }

    public void setServers(List<Server> servers) {
        this.servers = servers;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setWatchUrl(String watchUrl) {
        this.watchUrl = watchUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }
}
