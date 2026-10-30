package com.stardima.dao;

/* JADX INFO: loaded from: classes3.dex */
public interface SettingsDao {
    void clearAll();

    String getValue(String key);

    void insert(SettingEntity setting);
}
