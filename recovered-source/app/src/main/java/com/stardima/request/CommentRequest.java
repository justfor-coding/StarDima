package com.stardima.request;

/* JADX INFO: loaded from: classes3.dex */
public class CommentRequest {
    private String body;
    private Integer parent_id;
    private Integer video_id;

    public CommentRequest(String body, Integer video_id, Integer parent_id) {
        this.body = body;
        this.video_id = video_id;
        this.parent_id = parent_id;
    }

    public CommentRequest() {
    }

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public Integer getVideo_id() {
        return this.video_id;
    }

    public void setVideo_id(Integer video_id) {
        this.video_id = video_id;
    }

    public Integer getParent_id() {
        return this.parent_id;
    }

    public void setParent_id(Integer parent_id) {
        this.parent_id = parent_id;
    }
}
