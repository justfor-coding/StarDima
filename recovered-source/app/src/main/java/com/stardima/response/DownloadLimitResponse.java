package com.stardima.response;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadLimitResponse {
    private boolean allowed;
    private int current_usage;
    private int limit;
    private String message;

    public boolean isAllowed() {
        return this.allowed;
    }

    public String getMessage() {
        return this.message;
    }

    public int getCurrentUsage() {
        return this.current_usage;
    }

    public int getLimit() {
        return this.limit;
    }
}
