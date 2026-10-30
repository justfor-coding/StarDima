package com.stardima.adapters;

import com.stardima.db.Entity.DownloadEntity;
import com.stardima.db.Entity.VideoEntity;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class VideoWithDownload {
    public final DownloadEntity download;
    public final VideoEntity video;

    public VideoWithDownload(VideoEntity video, DownloadEntity download) {
        this.video = video;
        this.download = download;
    }

    public boolean equals(Object o) {
        DownloadEntity downloadEntity;
        if (this == o) {
            return true;
        }
        if (!(o instanceof VideoWithDownload)) {
            return false;
        }
        VideoWithDownload videoWithDownload = (VideoWithDownload) o;
        return Objects.equals(Integer.valueOf(this.video.getVideoId()), Integer.valueOf(videoWithDownload.video.getVideoId())) && (((downloadEntity = this.download) == null && videoWithDownload.download == null) || (downloadEntity != null && videoWithDownload.download != null && downloadEntity.getProgress() == videoWithDownload.download.getProgress() && this.download.getStatus().equals(videoWithDownload.download.getStatus())));
    }
}
