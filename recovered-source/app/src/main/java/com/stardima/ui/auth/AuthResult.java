package com.stardima.ui.auth;

/* JADX INFO: loaded from: classes3.dex */
public class AuthResult {
    private final String errorMessage;
    private final boolean isSuccess;

    public AuthResult(boolean isSuccess, String errorMessage) {
        this.isSuccess = isSuccess;
        this.errorMessage = errorMessage;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }
}
