package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.video;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ContinueWatchingResponse {

    @SerializedName("data")
    private List<Item> data;

    @SerializedName("meta")
    private Pagination meta;

    @SerializedName("status")
    private String status;

    public String getStatus() {
        return this.status;
    }

    public List<Item> getData() {
        return this.data;
    }

    public Pagination getMeta() {
        return this.meta;
    }

    public static class Item {

        @SerializedName("episode_id")
        private int episodeId;

        @SerializedName("episode_title")
        private String episodeTitle;

        @SerializedName("id")
        private int id;

        @SerializedName("is_finished")
        private int isFinished;

        @SerializedName("last_duration")
        private long lastDuration;

        @SerializedName("season_title")
        private String seasonTitle;

        @SerializedName("season_id")
        private int season_id;

        @SerializedName("total_duration")
        private long totalDuration;

        @SerializedName("video")
        private video video;

        public int getId() {
            return this.id;
        }

        public int getEpisodeId() {
            return this.episodeId;
        }

        public int getSeason_id() {
            return this.season_id;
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

        public String getEpisodeTitle() {
            return this.episodeTitle;
        }

        public String getSeasonTitle() {
            return this.seasonTitle;
        }

        public video getVideo() {
            return this.video;
        }
    }

    public static class Pagination {

        @SerializedName("current_page")
        private int currentPage;

        @SerializedName("last_page")
        private int lastPage;

        @SerializedName("per_page")
        private int perPage;

        @SerializedName("total")
        private int total;

        public int getCurrentPage() {
            return this.currentPage;
        }

        public int getLastPage() {
            return this.lastPage;
        }

        public int getPerPage() {
            return this.perPage;
        }

        public int getTotal() {
            return this.total;
        }
    }
}
