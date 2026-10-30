package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import com.stardima.ui.tools.ProgressSyncService;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Season implements Serializable {

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("episodes")
    private List<Episode> episodes;

    @SerializedName("hyperwatching_id")
    private String hyperwatchingId;

    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("season_number")
    private int seasonNumber;

    @SerializedName("sort_order")
    private int sortOrder;

    @SerializedName("tmdb_id")
    private String tmdbId;

    @SerializedName(ProgressSyncService.COLUMN_UPDATED_AT)
    private String updatedAt;

    @SerializedName("video_id")
    private int videoId;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVideoId() {
        return this.videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public String getHyperwatchingId() {
        return this.hyperwatchingId;
    }

    public void setHyperwatchingId(String hyperwatchingId) {
        this.hyperwatchingId = hyperwatchingId;
    }

    public int getSeasonNumber() {
        return this.seasonNumber;
    }

    public void setSeasonNumber(int seasonNumber) {
        this.seasonNumber = seasonNumber;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTmdbId() {
        return this.tmdbId;
    }

    public void setTmdbId(String tmdbId) {
        this.tmdbId = tmdbId;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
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

    public List<Episode> getEpisodes() {
        return this.episodes;
    }

    public void setEpisodes(List<Episode> episodes) {
        this.episodes = episodes;
    }
}
