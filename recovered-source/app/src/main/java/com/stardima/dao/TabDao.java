package com.stardima.dao;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface TabDao {
    void deleteAllTabs();

    void deleteTab(TabEntity tab);

    List<TabEntity> getAllTabs();

    TabEntity getTabById(int id);

    long insertTab(TabEntity tab);

    void updateTab(TabEntity tab);
}
