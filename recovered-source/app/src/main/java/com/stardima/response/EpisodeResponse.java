package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.Episode;
import com.stardima.models.SkipRange;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodeResponse {
    private int current_page;
    private List<Episode> data;
    private String first_page_url;
    private int from;
    private int last_page;
    private String last_page_url;
    private String next_page_url;
    private String path;
    private int per_page;
    private String prev_page_url;
    private int requestedPage;

    @SerializedName("skip_ranges")
    private List<SkipRange> skipRanges;
    private int to;
    private int total;

    public int getCurrent_page() {
        return this.current_page;
    }

    public void setCurrent_page(int current_page) {
        this.current_page = current_page;
    }

    public List<Episode> getData() {
        return this.data;
    }

    public void setData(List<Episode> data) {
        this.data = data;
    }

    public String getFirst_page_url() {
        return this.first_page_url;
    }

    public void setFirst_page_url(String first_page_url) {
        this.first_page_url = first_page_url;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int from) {
        this.from = from;
    }

    public int getRequestedPage() {
        return this.requestedPage;
    }

    public void setRequestedPage(int requestedPage) {
        this.requestedPage = requestedPage;
    }

    public int getPages() {
        return this.last_page;
    }

    public String getLast_page_url() {
        return this.last_page_url;
    }

    public void setLast_page_url(String last_page_url) {
        this.last_page_url = last_page_url;
    }

    public int getLast_page() {
        return this.last_page;
    }

    public void setLast_page(int last_page) {
        this.last_page = last_page;
    }

    public List<SkipRange> getSkipRanges() {
        return this.skipRanges;
    }

    public void setSkipRanges(List<SkipRange> skipRanges) {
        this.skipRanges = skipRanges;
    }

    public String getNext_page_url() {
        return this.next_page_url;
    }

    public void setNext_page_url(String next_page_url) {
        this.next_page_url = next_page_url;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getPer_page() {
        return this.per_page;
    }

    public void setPer_page(int per_page) {
        this.per_page = per_page;
    }

    public String getPrev_page_url() {
        return this.prev_page_url;
    }

    public void setPrev_page_url(String prev_page_url) {
        this.prev_page_url = prev_page_url;
    }

    public int getTo() {
        return this.to;
    }

    public void setTo(int to) {
        this.to = to;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
