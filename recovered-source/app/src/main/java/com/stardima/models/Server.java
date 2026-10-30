package com.stardima.models;

import com.google.gson.annotations.SerializedName;
import com.stardima.ui.tools.ProgressSyncService;
import com.unity3d.ads.metadata.PlayerMetaData;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Server implements Serializable {

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("episode_id")
    private int episodeId;

    @SerializedName("label")
    private String label;

    @SerializedName(PlayerMetaData.KEY_SERVER_ID)
    private int serverId;

    @SerializedName("size")
    private String size;

    @SerializedName("type")
    private String type;

    @SerializedName(ProgressSyncService.COLUMN_UPDATED_AT)
    private String updatedAt;

    @SerializedName("url")
    private String url;

    @SerializedName("video_id")
    private int videoId;

    public int getServerId() {
        return this.serverId;
    }

    public void setServerId(int serverId) {
        this.serverId = serverId;
    }

    public String getSize() {
        return this.size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getVideoId() {
        return this.videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public int getEpisodeId() {
        return this.episodeId;
    }

    public void setEpisodeId(int episodeId) {
        this.episodeId = episodeId;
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
}
