package com.stardima.response;

import com.stardima.models.User;

/* JADX INFO: loaded from: classes3.dex */
public class RegisterResponse {
    private String message;
    private String token;
    private User user;

    public User getUser() {
        return this.user;
    }

    public String getToken() {
        return this.token;
    }

    public String getMessage() {
        return this.message;
    }
}
