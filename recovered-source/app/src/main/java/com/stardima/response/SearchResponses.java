package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.video;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SearchResponses {

    @SerializedName("pagination")
    private Pagination pagination;

    @SerializedName("videos")
    private List<video> videos;

    public List<video> getVideos() {
        return this.videos;
    }

    public Pagination getPagination() {
        return this.pagination;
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
