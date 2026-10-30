package com.stardima.models;

/* JADX INFO: loaded from: classes3.dex */
public class TabItem {
    private final String imageRes;
    private final String title;

    public TabItem(String title, String imageRes) {
        this.title = title;
        this.imageRes = imageRes;
    }

    public String getTitle() {
        return this.title;
    }

    public String getImageRes() {
        return this.imageRes;
    }
}
