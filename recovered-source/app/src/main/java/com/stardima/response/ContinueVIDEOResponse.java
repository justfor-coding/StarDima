package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.Server;
import com.stardima.models.video;
import com.stardima.ui.tools.ProgressSyncService;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ContinueVIDEOResponse {

    @SerializedName("info")
    private Info info;

    @SerializedName("status")
    private String status;

    @SerializedName("type")
    private String type;

    @SerializedName("video")
    private video video;

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public video getVideo() {
        return this.video;
    }

    public Info getInfo() {
        return this.info;
    }

    public static class Info {

        @SerializedName("episode_id")
        private int episodeId;

        @SerializedName("episode_number")
        private int episodeNumber;

        @SerializedName("formatted")
        private String formatted;

        @SerializedName("is_finished")
        private int isFinished;

        @SerializedName("last_duration")
        private long lastDuration;

        @SerializedName("season_id")
        private int seasonId;

        @SerializedName("season_number")
        private int seasonNumber;

        @SerializedName("servers")
        private List<Server> servers;

        @SerializedName("total_duration")
        private long totalDuration;

        @SerializedName(ProgressSyncService.COLUMN_UPDATED_AT)
        private String updatedAt;

        public int getEpisodeId() {
            return this.episodeId;
        }

        public int getSeasonNumber() {
            return this.seasonNumber;
        }

        public int getSeasonId() {
            return this.seasonId;
        }

        public int getEpisodeNumber() {
            return this.episodeNumber;
        }

        public String getFormatted() {
            return this.formatted;
        }

        public long getLastDuration() {
            return this.lastDuration;
        }

        public long getTotalDuration() {
            return this.totalDuration;
        }

        public int getIsFinished() {
            return this.isFinished;
        }

        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public List<Server> getServers() {
            return this.servers;
        }
    }
}
