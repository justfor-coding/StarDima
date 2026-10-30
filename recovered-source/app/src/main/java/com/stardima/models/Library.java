package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Library {

    @SerializedName("background_url")
    private String backgroundUrl;
    private List<category> category;

    @SerializedName("content_type")
    private String contentType;
    private String date;
    private String description;
    private int id;

    @SerializedName("is_finished")
    private int isFinished;

    @SerializedName("is_series")
    private boolean isSeries;

    @SerializedName("poster_url")
    private String posterUrl;

    @SerializedName("seasons_count")
    private String seasonsCount;

    @SerializedName("status_text")
    private String statusText;
    private String title;

    @SerializedName("user_library_id")
    private int userLibraryId;

    @SerializedName("video_parent")
    private String videoParent;

    @SerializedName("video_quality")
    private String videoQuality;

    @SerializedName("watched_duration")
    private int watchedDuration;
    private String year;

    public int getUserLibraryId() {
        return this.userLibraryId;
    }

    public String getContentType() {
        return this.contentType;
    }

    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getPosterUrl() {
        return this.posterUrl;
    }

    public String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public String getYear() {
        return this.year;
    }

    public int getWatchedDuration() {
        return this.watchedDuration;
    }

    public int isFinished() {
        return this.isFinished;
    }

    public List<category> getCategory() {
        return this.category;
    }

    public String getDate() {
        return this.date;
    }

    public String getVideoParent() {
        return this.videoParent;
    }

    public String getVideoQuality() {
        return this.videoQuality;
    }

    public String getStatusText() {
        return this.statusText;
    }

    public boolean isSeries() {
        return this.isSeries;
    }

    public String getSeasonsCount() {
        return this.seasonsCount;
    }

    public void setUserLibraryId(int userLibraryId) {
        this.userLibraryId = userLibraryId;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public void setBackgroundUrl(String backgroundUrl) {
        this.backgroundUrl = backgroundUrl;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setWatchedDuration(int watchedDuration) {
        this.watchedDuration = watchedDuration;
    }

    public void setFinished(int finished) {
        this.isFinished = finished;
    }

    public void setCategory(List<category> category) {
        this.category = category;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setVideoParent(String videoParent) {
        this.videoParent = videoParent;
    }

    public void setVideoQuality(String videoQuality) {
        this.videoQuality = videoQuality;
    }

    public void setStatusText(String statusText) {
        this.statusText = statusText;
    }

    public void setSeries(boolean series) {
        this.isSeries = series;
    }

    public void setSeasonsCount(String seasonsCount) {
        this.seasonsCount = seasonsCount;
    }
}
