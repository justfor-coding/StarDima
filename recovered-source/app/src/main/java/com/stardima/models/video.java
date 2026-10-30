package com.stardima.models;

import androidx.core.provider.FontsContractCompat;
import com.google.gson.annotations.SerializedName;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.tools.ProgressSyncService;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class video implements Serializable {

    @SerializedName("seasons_count")
    private String SeasonCount;

    @SerializedName("category")
    private List<category> categories;

    @SerializedName("status_text")
    private String completionStatus;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("download_url")
    private String downloadUrl;

    @SerializedName("episode_id")
    private int episode_id;

    @SerializedName("episode_number")
    private int episode_number;

    @SerializedName(FontsContractCompat.Columns.FILE_ID)
    private String fileId;

    @SerializedName("is_collection")
    private boolean isCollection;

    @SerializedName("is_exclusive")
    private boolean isExclusive;

    @SerializedName("is_featured")
    private boolean isFeatured;

    @SerializedName("is_free")
    private boolean isFree;

    @SerializedName("is_movie")
    private boolean isMovie;

    @SerializedName("is_original")
    private boolean isOriginal;

    @SerializedName("is_pinned")
    private boolean isPinned;

    @SerializedName("is_series")
    private boolean isSeries;

    @SerializedName("is_slider")
    private boolean isSlider;

    @SerializedName("season_id")
    private int season_id;

    @SerializedName("season_number")
    private String season_number;

    @SerializedName(SingleEpisodeActivity.EXTRA_SERIES_TITLE)
    private String series_title;

    @SerializedName("servers")
    private List<Server> servers;

    @SerializedName("showseasonname")
    private int showseasonname;

    @SerializedName("slug")
    private String slug;

    @SerializedName(ProgressSyncService.COLUMN_UPDATED_AT)
    private String updatedAt;

    @SerializedName("video_casts")
    private String videoCasts;

    @SerializedName("poster_url")
    private String videoCover;

    @SerializedName("video_date")
    private String videoDate;

    @SerializedName("description")
    private String videoDescription;

    @SerializedName("video_director")
    private String videoDirector;

    @SerializedName("video_duration")
    private int videoDuration;

    @SerializedName("video_episode")
    private int videoEpisode;

    @SerializedName("video_genres")
    private String videoGenres;

    @SerializedName("video_hash")
    private String videoHash;

    @SerializedName("id")
    private int videoId;

    @SerializedName("video_imdb")
    private String videoImdb;

    @SerializedName("background_url")
    private String videoLandscapeCover;

    @SerializedName("video_language")
    private String videoLanguage;

    @SerializedName("logo")
    private String videoLogo;

    @SerializedName("title")
    private String videoName;

    @SerializedName("video_orgname")
    private String videoOrgName;

    @SerializedName("video_parent")
    private String videoParent;

    @SerializedName("video_quality")
    private String videoQuality;

    @SerializedName("video_rated")
    private int videoRated;

    @SerializedName("video_rating")
    private double videoRating;

    @SerializedName("year")
    private String videoRelease;

    @SerializedName("video_season")
    private int videoSeason;

    @SerializedName("video_status")
    private int videoStatus;

    @SerializedName("video_tags")
    private String videoTags;

    @SerializedName("video_title_japanese")
    private String videoTitleJapanese;

    @SerializedName("video_tmdb")
    private String videoTmdb;

    @SerializedName("video_user")
    private int videoUser;

    @SerializedName("video_views")
    private int videoViews;

    @SerializedName("watch_url")
    private String watchUrl;

    public int getVideoId() {
        return this.videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public String getVideoHash() {
        return this.videoHash;
    }

    public String getSeason_number() {
        return this.season_number;
    }

    public int getEpisode_id() {
        return this.episode_id;
    }

    public void setEpisode_id(int episode_id) {
        this.episode_id = episode_id;
    }

    public void setSeason_number(String season_number) {
        this.season_number = season_number;
    }

    public int getSeason_id() {
        return this.season_id;
    }

    public void setSeason_id(int season_id) {
        this.season_id = season_id;
    }

    public void setVideoHash(String videoHash) {
        this.videoHash = videoHash;
    }

    public String getVideoLogo() {
        return this.videoLogo;
    }

    public List<Server> getServers() {
        return this.servers;
    }

    public void setServers(List<Server> servers) {
        this.servers = servers;
    }

    public void setVideoLogo(String videoLogo) {
        this.videoLogo = videoLogo;
    }

    public String getVideoLanguage() {
        return this.videoLanguage;
    }

    public void setVideoLanguage(String videoLanguage) {
        this.videoLanguage = videoLanguage;
    }

    public int getShowseasonname() {
        return this.showseasonname;
    }

    public boolean getIsSlider() {
        return this.isSlider;
    }

    public void setIsSlider(boolean isSlider) {
        this.isSlider = isSlider;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public String getSlug() {
        return this.slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getVideoTitleJapanese() {
        return this.videoTitleJapanese;
    }

    public void setVideoTitleJapanese(String videoTitleJapanese) {
        this.videoTitleJapanese = videoTitleJapanese;
    }

    public String getVideoOrgName() {
        return this.videoOrgName;
    }

    public void setVideoOrgName(String videoOrgName) {
        this.videoOrgName = videoOrgName;
    }

    public List<category> getVideoCategory() {
        return this.categories;
    }

    public void setVideoCategory(List<category> videoCategory) {
        this.categories = videoCategory;
    }

    public String getVideoDescription() {
        return this.videoDescription;
    }

    public void setVideoDescription(String videoDescription) {
        this.videoDescription = videoDescription;
    }

    public String getCompletionStatus() {
        return this.completionStatus;
    }

    public void setCompletionStatus(String completionStatus) {
        this.completionStatus = completionStatus;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public void setVideoCover(String videoCover) {
        this.videoCover = videoCover;
    }

    public boolean getIsFeatured() {
        return this.isFeatured;
    }

    public void setIsFeatured(boolean isFeatured) {
        this.isFeatured = isFeatured;
    }

    public boolean getIsPinned() {
        return this.isPinned;
    }

    public void setIsPinned(boolean isPinned) {
        this.isPinned = isPinned;
    }

    public boolean getIsExclusive() {
        return this.isExclusive;
    }

    public void setIsExclusive(boolean isExclusive) {
        this.isExclusive = isExclusive;
    }

    public boolean getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(boolean isOriginal) {
        this.isOriginal = isOriginal;
    }

    public boolean getIsFree() {
        return this.isFree;
    }

    public void setIsFree(boolean isFree) {
        this.isFree = isFree;
    }

    public String getVideoLandscapeCover() {
        return this.videoLandscapeCover;
    }

    public void setVideoLandscapeCover(String videoLandscapeCover) {
        this.videoLandscapeCover = videoLandscapeCover;
    }

    public String getVideoGenres() {
        return this.videoGenres;
    }

    public void setVideoGenres(String videoGenres) {
        this.videoGenres = videoGenres;
    }

    public String getVideoTags() {
        return this.videoTags;
    }

    public void setVideoTags(String videoTags) {
        this.videoTags = videoTags;
    }

    public String getVideoDirector() {
        return this.videoDirector;
    }

    public void setVideoDirector(String videoDirector) {
        this.videoDirector = videoDirector;
    }

    public String getVideoCasts() {
        return this.videoCasts;
    }

    public void setVideoCasts(String videoCasts) {
        this.videoCasts = videoCasts;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public void setVideoDuration(int videoDuration) {
        this.videoDuration = videoDuration;
    }

    public String getVideoParent() {
        return this.videoParent;
    }

    public void setVideoParent(String videoParent) {
        this.videoParent = videoParent;
    }

    public int getVideoUser() {
        return this.videoUser;
    }

    public void setVideoUser(int videoUser) {
        this.videoUser = videoUser;
    }

    public double getVideoRating() {
        return this.videoRating;
    }

    public void setVideoRating(double videoRating) {
        this.videoRating = videoRating;
    }

    public String getVideoRelease() {
        return this.videoRelease;
    }

    public void setVideoRelease(String videoRelease) {
        this.videoRelease = videoRelease;
    }

    public int getVideoRated() {
        return this.videoRated;
    }

    public void setVideoRated(int videoRated) {
        this.videoRated = videoRated;
    }

    public int getVideoViews() {
        return this.videoViews;
    }

    public void setVideoViews(int videoViews) {
        this.videoViews = videoViews;
    }

    public String getVideoQuality() {
        return this.videoQuality;
    }

    public void setVideoQuality(String videoQuality) {
        this.videoQuality = videoQuality;
    }

    public String getVideoImdb() {
        return this.videoImdb;
    }

    public void setVideoImdb(String videoImdb) {
        this.videoImdb = videoImdb;
    }

    public String getVideoTmdb() {
        return this.videoTmdb;
    }

    public void setVideoTmdb(String videoTmdb) {
        this.videoTmdb = videoTmdb;
    }

    public String getVideoDate() {
        return this.videoDate;
    }

    public void setVideoDate(String videoDate) {
        this.videoDate = videoDate;
    }

    public int getVideoStatus() {
        return this.videoStatus;
    }

    public void setVideoStatus(int videoStatus) {
        this.videoStatus = videoStatus;
    }

    public String getFileId() {
        return this.fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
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

    public boolean getIsCollection() {
        return this.isCollection;
    }

    public void setIsCollection(boolean isCollection) {
        this.isCollection = isCollection;
    }

    public boolean getIsMovie() {
        return this.isMovie;
    }

    public void setIsMovie(boolean isMovie) {
        this.isMovie = isMovie;
    }

    public boolean getIsSeries() {
        return this.isSeries;
    }

    public void setIsSeries(boolean isSeries) {
        this.isSeries = isSeries;
    }

    public int getVideoSeason() {
        return this.videoSeason;
    }

    public void setVideoSeason(int videoSeason) {
        this.videoSeason = videoSeason;
    }

    public int getVideoEpisode() {
        return this.videoEpisode;
    }

    public void setVideoEpisode(int videoEpisode) {
        this.videoEpisode = videoEpisode;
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

    public String getSeasonCount() {
        return this.SeasonCount;
    }

    public void setSeasonCount(String seasonCount) {
        this.SeasonCount = seasonCount;
    }

    public boolean isSeries() {
        return this.isSeries;
    }

    public void setSeries(boolean series) {
        this.isSeries = series;
    }

    public boolean isMovie() {
        return this.isMovie;
    }

    public void setMovie(boolean movie) {
        this.isMovie = movie;
    }

    public boolean isCollection() {
        return this.isCollection;
    }

    public void setCollection(boolean collection) {
        this.isCollection = collection;
    }

    public boolean isFree() {
        return this.isFree;
    }

    public void setFree(boolean free) {
        this.isFree = free;
    }

    public boolean isOriginal() {
        return this.isOriginal;
    }

    public void setOriginal(boolean original) {
        this.isOriginal = original;
    }

    public boolean isExclusive() {
        return this.isExclusive;
    }

    public void setExclusive(boolean exclusive) {
        this.isExclusive = exclusive;
    }

    public boolean isPinned() {
        return this.isPinned;
    }

    public void setPinned(boolean pinned) {
        this.isPinned = pinned;
    }

    public boolean isFeatured() {
        return this.isFeatured;
    }

    public void setFeatured(boolean featured) {
        this.isFeatured = featured;
    }

    public boolean isSlider() {
        return this.isSlider;
    }

    public void setSlider(boolean slider) {
        this.isSlider = slider;
    }

    public List<category> getCategories() {
        return this.categories;
    }

    public void setCategories(List<category> categories) {
        this.categories = categories;
    }

    public int getEpisode_number() {
        return this.episode_number;
    }

    public void setEpisode_number(int episode_number) {
        this.episode_number = episode_number;
    }

    public String getSeries_title() {
        return this.series_title;
    }

    public void setSeries_title(String series_title) {
        this.series_title = series_title;
    }
}
