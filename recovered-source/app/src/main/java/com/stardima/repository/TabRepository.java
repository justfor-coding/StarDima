package com.stardima.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.stardima.db.AppDatabase;
import com.stardima.db.AppExecutors;
import com.stardima.models.Tab;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TabRepository {
    private final AppDatabase dbHelper;
    private final AppExecutors executors = AppExecutors.getInstance();

    public interface TabCallback {
        void onTabsLoaded(List<Tab> tabs);
    }

    public TabRepository(Context context) {
        this.dbHelper = AppDatabase.getInstance(context);
    }

    public void insertTab(final Tab tab) {
        if (tab == null) {
            return;
        }
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.TabRepository$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                m1139lambda$insertTab$0$comstardimarepositoryTabRepository(tab);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$insertTab$0$com-stardima-repository-TabRepository, reason: not valid java name */
    /* synthetic */ void m1139lambda$insertTab$0$comstardimarepositoryTabRepository(Tab tab) {
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", tab.getTitle());
        contentValues.put("image", tab.getImage());
        contentValues.put("type", tab.getType());
        contentValues.put("options", tab.getOptions());
        contentValues.put("isSelected", (Integer) 0);
        contentValues.put("orderIndex", Integer.valueOf(getTabsCount(this.dbHelper.getReadableDatabase())));
        writableDatabase.insertWithOnConflict("tabs", null, contentValues, 5);
    }

    public void getAllTabs(final TabCallback callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.TabRepository$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                m1138lambda$getAllTabs$2$comstardimarepositoryTabRepository(callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getAllTabs$2$com-stardima-repository-TabRepository, reason: not valid java name */
    /* synthetic */ void m1138lambda$getAllTabs$2$comstardimarepositoryTabRepository(final TabCallback tabCallback) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM tabs ORDER BY orderIndex ASC", null);
            if (cursorRawQuery.moveToFirst()) {
                do {
                    Tab tab = new Tab();
                    tab.setTitle(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("title")));
                    tab.setImage(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("image")));
                    tab.setType(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("type")));
                    tab.setOptions(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("options")));
                    arrayList.add(tab);
                } while (cursorRawQuery.moveToNext());
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.TabRepository$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    tabCallback.onTabsLoaded(arrayList);
                }
            });
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public void deleteTab(final String title) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.TabRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1137lambda$deleteTab$3$comstardimarepositoryTabRepository(title);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteTab$3$com-stardima-repository-TabRepository, reason: not valid java name */
    /* synthetic */ void m1137lambda$deleteTab$3$comstardimarepositoryTabRepository(String str) {
        this.dbHelper.getWritableDatabase().delete("tabs", "title=?", new String[]{str});
    }

    private int getTabsCount(SQLiteDatabase db) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = db.rawQuery("SELECT COUNT(*) FROM tabs", null);
            return cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }
}
