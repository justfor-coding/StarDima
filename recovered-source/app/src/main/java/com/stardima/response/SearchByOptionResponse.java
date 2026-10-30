package com.stardima.response;

import com.stardima.models.video;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SearchByOptionResponse {
    private Pagination pagination;
    private List<video> videos;

    public List<video> getVideos() {
        return this.videos;
    }

    public Pagination getPagination() {
        return this.pagination;
    }

    public static class Pagination {
        private int current_page;
        private int last_page;
        private int per_page;
        private int total;

        public int getCurrentPage() {
            return this.current_page;
        }

        public int getLastPage() {
            return this.last_page;
        }

        public int getPerPage() {
            return this.per_page;
        }

        public int getTotal() {
            return this.total;
        }
    }
}
