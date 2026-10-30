package com.stardima.models;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadItem {
    public long downloadedBytes;
    public String filePath;
    public int id;
    public int progress;
    public String speed;
    public Status status = Status.UNKNOWN;
    public String thumbnail;
    public String title;
    public long totalBytes;
    public String url;

    public enum Status {
        PENDING,
        RUNNING,
        PAUSED,
        COMPLETED,
        CANCELED,
        UNKNOWN
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o != null && getClass() == o.getClass() && this.id == ((DownloadItem) o).id;
    }

    public int hashCode() {
        return this.id;
    }
}
