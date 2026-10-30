package com.stardima.request;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleLoginRequest {
    private String avatar;
    private String email;
    private String google_id;
    private String name;

    public GoogleLoginRequest(String google_id, String email, String name, String avatar) {
        this.google_id = google_id;
        this.email = email;
        this.name = name;
        this.avatar = avatar;
    }

    public String getGoogle_id() {
        return this.google_id;
    }

    public void setGoogle_id(String google_id) {
        this.google_id = google_id;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
