package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import com.stardima.ui.tools.ProgressSyncService;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Episode implements Serializable {

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("download_url")
    private String downloadUrl;

    @SerializedName("episode_number")
    private int episodeNumber;

    @SerializedName("id")
    private int id;

    @SerializedName("is_exclusive")
    private int isExclusive;

    @SerializedName("season_id")
    private int seasonId;

    @SerializedName("season_number")
    private String season_number;

    @SerializedName("servers")
    private List<Server> servers;
    private List<SkipRange> skipRanges;

    @SerializedName("title")
    private String title;

    @SerializedName("total_duration")
    private int totalDuration;

    @SerializedName(ProgressSyncService.COLUMN_UPDATED_AT)
    private String updatedAt;

    @SerializedName("watch_url")
    private String watchUrl;

    public List<SkipRange> getSkipRanges() {
        return this.skipRanges;
    }

    public void setSkipRanges(List<SkipRange> skipRanges) {
        this.skipRanges = skipRanges;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeasonId() {
        return this.seasonId;
    }

    public void setSeasonId(int seasonId) {
        this.seasonId = seasonId;
    }

    public int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public int getTotalDuration() {
        return this.totalDuration;
    }

    public void setTotalDuration(int totalDuration) {
        this.totalDuration = totalDuration;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSeason_number() {
        return this.season_number;
    }

    public void setSeason_number(String overview) {
        this.season_number = overview;
    }

    public int getIsExclusive() {
        return this.isExclusive;
    }

    public void setIsExclusive(int isExclusive) {
        this.isExclusive = isExclusive;
    }

    public String getWatchUrl() {
        return this.watchUrl;
    }

    public void setWatchUrl(String watchUrl) {
        this.watchUrl = watchUrl;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<Server> getServers() {
        return this.servers;
    }

    public void setServers(List<Server> servers) {
        this.servers = servers;
    }
}
