package com.stardima.models;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Section {
    private int id;
    private String subtitle;
    private String title;
    private List<video> videos;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public List<video> getVideos() {
        return this.videos;
    }

    public void setVideos(List<video> videos) {
        this.videos = videos;
    }
}
