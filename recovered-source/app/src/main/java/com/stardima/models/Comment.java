package com.stardima.models;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Comment {
    private String body;
    private String created_at;
    private int id;
    private boolean is_liked_by_auth;
    private int likes_count;
    private boolean most_liked;
    private Integer parent_id;
    private List<Comment> replies;
    private String updated_at;
    private User user;
    private int user_id;
    private int video_id;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return this.user_id;
    }

    public boolean isMost_liked() {
        return this.most_liked;
    }

    public void setMost_liked(boolean most_liked) {
        this.most_liked = most_liked;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getVideo_id() {
        return this.video_id;
    }

    public void setVideo_id(int video_id) {
        this.video_id = video_id;
    }

    public Integer getParent_id() {
        return this.parent_id;
    }

    public void setParent_id(Integer parent_id) {
        this.parent_id = parent_id;
    }

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public int getLikes_count() {
        return this.likes_count;
    }

    public void setLikes_count(int likes_count) {
        this.likes_count = likes_count;
    }

    public boolean isIs_liked_by_auth() {
        return this.is_liked_by_auth;
    }

    public void setIs_liked_by_auth(boolean is_liked_by_auth) {
        this.is_liked_by_auth = is_liked_by_auth;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Comment> getReplies() {
        return this.replies;
    }

    public void setReplies(List<Comment> replies) {
        this.replies = replies;
    }
}
