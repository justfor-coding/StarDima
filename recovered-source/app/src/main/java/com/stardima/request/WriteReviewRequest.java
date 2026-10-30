package com.stardima.request;

/* JADX INFO: loaded from: classes3.dex */
public class WriteReviewRequest {
    public String body;
    public float rating;
    public boolean spoiler;
    public String title;
    public int video_id;

    public WriteReviewRequest(int video_id, float rating, String title, String body, boolean spoiler) {
        this.video_id = video_id;
        this.rating = rating;
        this.title = title;
        this.body = body;
        this.spoiler = spoiler;
    }
}
