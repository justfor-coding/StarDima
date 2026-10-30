package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.ContentRatingItem;
import com.stardima.models.ReviewStats;
import com.stardima.models.Season;
import com.stardima.models.Server;
import com.stardima.models.category;
import com.stardima.models.video;
import com.tonyodev.fetch2core.server.FileResponse;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VideoDetailResponse implements Serializable {

    @SerializedName("background_url")
    private String backgroundUrl;

    @SerializedName("category")
    private List<category> categories;

    @SerializedName("comment_count")
    private int comment_count;

    @SerializedName("content_ratings")
    private List<ContentRatingItem> contentRatings;

    @SerializedName(FileResponse.FIELD_DATE)
    private String date;
    private String description;
    private int id;

    @SerializedName("poster_url")
    private String posterUrl;
    private List<video> recommendations;

    @SerializedName("recommendations_count")
    private int recommendations_count;

    @SerializedName("review_stats")
    private ReviewStats reviewStats;
    private List<Season> seasons;

    @SerializedName("seasons_count")
    private String seasons_count;
    private List<Server> servers;

    @SerializedName("status_text")
    private String statusText;

    @SerializedName("tags")
    private String tags;
    private String title;

    @SerializedName("tmdbid")
    private String tmdbid;
    private String type;

    @SerializedName("cast")
    private String videoCasts;

    @SerializedName("video_parent")
    private String videoParent;

    @SerializedName("video_quality")
    private String videoQuality;
    private String video_note;
    private String year;

    public ReviewStats getReviewStats() {
        return this.reviewStats;
    }

    public void setReviewStats(ReviewStats reviewStats) {
        this.reviewStats = reviewStats;
    }

    public List<ContentRatingItem> getContentRatings() {
        return this.contentRatings;
    }

    public void setContentRatings(List<ContentRatingItem> contentRatings) {
        this.contentRatings = contentRatings;
    }

    public String getStatusText() {
        return this.statusText;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatusText(String statusText) {
        this.statusText = statusText;
    }

    public int getId() {
        return this.id;
    }

    public String getVideo_note() {
        return this.video_note;
    }

    public String getSeasons_count() {
        return this.seasons_count;
    }

    public String getTags() {
        return this.tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getTmdbid() {
        return this.tmdbid;
    }

    public void setTmdbid(String tmdbid) {
        this.tmdbid = tmdbid;
    }

    public void setVideo_note(String video_note) {
        this.video_note = video_note;
    }

    public int getComment_count() {
        return this.comment_count;
    }

    public void setComment_count(int comment_count) {
        this.comment_count = comment_count;
    }

    public void setSeasons_count(String seasons_count) {
        this.seasons_count = seasons_count;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public List<category> getCategories() {
        return this.categories;
    }

    public void setCategories(List<category> categories) {
        this.categories = categories;
    }

    public String getVideoCasts() {
        return this.videoCasts;
    }

    public void setVideoCasts(String videoCasts) {
        this.videoCasts = videoCasts;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRecommendations_count() {
        return this.recommendations_count;
    }

    public void setRecommendations_count(int recommendations_count) {
        this.recommendations_count = recommendations_count;
    }

    public List<Server> getServers() {
        return this.servers;
    }

    public void setServers(List<Server> servers) {
        this.servers = servers;
    }

    public String getYear() {
        return this.year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getPosterUrl() {
        return this.posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getVideoParent() {
        return this.videoParent;
    }

    public void setVideoParent(String videoParent) {
        this.videoParent = videoParent;
    }

    public String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public void setBackgroundUrl(String backgroundUrl) {
        this.backgroundUrl = backgroundUrl;
    }

    public String getVideoQuality() {
        return this.videoQuality;
    }

    public void setVideoQuality(String videoQuality) {
        this.videoQuality = videoQuality;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Season> getSeasons() {
        return this.seasons;
    }

    public void setSeasons(List<Season> seasons) {
        this.seasons = seasons;
    }

    public List<video> getRecommendations() {
        return this.recommendations;
    }

    public void setRecommendations(List<video> recommendations) {
        this.recommendations = recommendations;
    }
}
