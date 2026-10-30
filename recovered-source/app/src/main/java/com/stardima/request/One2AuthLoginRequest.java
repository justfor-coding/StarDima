package com.stardima.request;

/* JADX INFO: loaded from: classes3.dex */
public class One2AuthLoginRequest {
    private String avatar;
    private String email;
    private String name;
    private String one2auth_id;

    public One2AuthLoginRequest(String one2auth_id, String email, String name, String avatar) {
        this.one2auth_id = one2auth_id;
        this.email = email;
        this.name = name;
        this.avatar = avatar;
    }
}
