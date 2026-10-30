package com.stardima.db.Entity;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadEntity {
    private int autoRetryAttempts;
    private long createdAt;
    private int downloadId;
    private long downloadedBytes;
    private Integer episodeId;
    private String error;
    private String file;
    private int progress;
    private String status;
    private long totalBytes;
    private String url;
    private Integer videoId;

    public int getDownloadId() {
        return this.downloadId;
    }

    public void setDownloadId(int downloadId) {
        this.downloadId = downloadId;
    }

    public Integer getVideoId() {
        return this.videoId;
    }

    public void setVideoId(Integer videoId) {
        this.videoId = videoId;
    }

    public Integer getEpisodeId() {
        return this.episodeId;
    }

    public void setEpisodeId(Integer episodeId) {
        this.episodeId = episodeId;
    }

    public String getFile() {
        return this.file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    public void setDownloadedBytes(long downloadedBytes) {
        this.downloadedBytes = downloadedBytes;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public void setTotalBytes(long totalBytes) {
        this.totalBytes = totalBytes;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public int getAutoRetryAttempts() {
        return this.autoRetryAttempts;
    }

    public void setAutoRetryAttempts(int autoRetryAttempts) {
        this.autoRetryAttempts = autoRetryAttempts;
    }

    public String getError() {
        return this.error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String toString() {
        return "DownloadEntity{downloadId=" + this.downloadId + ", videoId=" + this.videoId + ", episodeId=" + this.episodeId + ", url='" + this.url + "', file='" + this.file + "', progress=" + this.progress + ", status='" + this.status + "', downloadedBytes=" + this.downloadedBytes + ", totalBytes=" + this.totalBytes + ", createdAt=" + this.createdAt + ", autoRetryAttempts=" + this.autoRetryAttempts + ", error='" + this.error + "'}";
    }
}
