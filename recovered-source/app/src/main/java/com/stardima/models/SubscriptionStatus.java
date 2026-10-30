package com.stardima.models;

/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionStatus {
    public String ends_at;
    public boolean is_subscribed;
    public String message;
    public String plan;
    public String starts_at;
    public String status;

    public boolean isIs_subscribed() {
        return this.is_subscribed;
    }

    public void setIs_subscribed(boolean is_subscribed) {
        this.is_subscribed = is_subscribed;
    }

    public String getPlan() {
        return this.plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEnds_at() {
        return this.ends_at;
    }

    public String getStarts_at() {
        return this.starts_at;
    }

    public void setStarts_at(String starts_at) {
        this.starts_at = starts_at;
    }

    public void setEnds_at(String ends_at) {
        this.ends_at = ends_at;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
