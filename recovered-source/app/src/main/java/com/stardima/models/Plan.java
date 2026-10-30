package com.stardima.models;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Plan implements Serializable {
    private String description;
    private int duration_in_days;
    private int id;
    private String name;
    private String paypal_plan_id;
    private String price;

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getPrice() {
        return this.price;
    }

    public int getDuration() {
        return this.duration_in_days;
    }

    public String getDescription() {
        return this.description;
    }

    public String getPaypalPlanId() {
        return this.paypal_plan_id;
    }
}
