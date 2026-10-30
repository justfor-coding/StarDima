package com.stardima.dao;

/* JADX INFO: loaded from: classes3.dex */
public class TabEntity {
    private int id;
    private String image;
    private boolean isSelected;
    private String options;
    private int orderIndex;
    private String title;
    private String type;

    public TabEntity(String title, String image, String type, String options, boolean isSelected, int orderIndex) {
        this.title = title;
        this.image = image;
        this.type = type;
        this.options = options;
        this.isSelected = isSelected;
        this.orderIndex = orderIndex;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImage() {
        return this.image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOptions() {
        return this.options;
    }

    public void setOptions(String options) {
        this.options = options;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public int getOrderIndex() {
        return this.orderIndex;
    }

    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }
}
