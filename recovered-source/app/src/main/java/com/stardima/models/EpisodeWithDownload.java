package com.stardima.models;

import com.stardima.db.Entity.DownloadEntity;
import com.stardima.db.Entity.EpisodeEntity;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodeWithDownload {
    public final DownloadEntity download;
    public final EpisodeEntity episode;

    public EpisodeWithDownload(EpisodeEntity episode, DownloadEntity download) {
        this.episode = episode;
        this.download = download;
    }
}
