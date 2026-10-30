package com.stardima.response;

import com.stardima.models.User;

/* JADX INFO: loaded from: classes3.dex */
public class LoginResponse {
    private String message;
    private String token;
    private User user;

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
