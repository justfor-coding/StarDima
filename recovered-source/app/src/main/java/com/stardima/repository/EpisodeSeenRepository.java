package com.stardima.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.stardima.db.AppDatabase;
import com.stardima.db.AppExecutors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodeSeenRepository {
    private static volatile EpisodeSeenRepository instance;
    private final AppDatabase dbHelper;
    private final AppExecutors executors = AppExecutors.getInstance();

    public EpisodeSeenRepository(Context context) {
        this.dbHelper = AppDatabase.getInstance(context);
    }

    public static EpisodeSeenRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (AppExecutors.class) {
                if (instance == null) {
                    instance = new EpisodeSeenRepository(context);
                }
            }
        }
        return instance;
    }

    public void markEpisodeAsSeen(final int episodeId) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                m1110x5213b6d9(episodeId);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$markEpisodeAsSeen$0$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1110x5213b6d9(int i) {
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("episodeId", Integer.valueOf(i));
        contentValues.put("seenAt", Long.valueOf(System.currentTimeMillis()));
        writableDatabase.insertWithOnConflict("seen_episodes", null, contentValues, 5);
    }

    public void markEpisodeAsUnseen(final int episodeId) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                m1111xe7d59c73(episodeId);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$markEpisodeAsUnseen$1$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1111xe7d59c73(int i) {
        this.dbHelper.getWritableDatabase().delete("seen_episodes", "episodeId = ?", new String[]{String.valueOf(i)});
    }

    public void isEpisodeSeen(final int episodeId, final Consumer<Boolean> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                m1109x4872ecd(episodeId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$isEpisodeSeen$3$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1109x4872ecd(int i, final Consumer consumer) {
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("seen_episodes", new String[]{"episodeId"}, "episodeId = ?", new String[]{String.valueOf(i)}, null, null, null);
        final boolean z = cursorQuery.getCount() > 0;
        cursorQuery.close();
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                EpisodeSeenRepository.lambda$isEpisodeSeen$2(consumer, z);
            }
        });
    }

    static /* synthetic */ void lambda$isEpisodeSeen$2(Consumer consumer, boolean z) {
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(z));
        }
    }

    public boolean isEpisodeSeenSync(int episodeId) {
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("seen_episodes", new String[]{"episodeId"}, "episodeId = ?", new String[]{String.valueOf(episodeId)}, null, null, null);
        boolean z = cursorQuery.getCount() > 0;
        cursorQuery.close();
        return z;
    }

    public void getAllSeenEpisodes(final Consumer<List<Integer>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                m1104xa4a3755b(callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getAllSeenEpisodes$5$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1104xa4a3755b(final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("seen_episodes", new String[]{"episodeId"}, null, null, null, null, "seenAt DESC");
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("episodeId"))));
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EpisodeSeenRepository.lambda$getAllSeenEpisodes$4(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getAllSeenEpisodes$4(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void getSeenEpisodesCount(final Consumer<Integer> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                m1106xcdb5d5c5(callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getSeenEpisodesCount$7$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1106xcdb5d5c5(final Consumer consumer) {
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM seen_episodes", null);
        try {
            if (cursorRawQuery.moveToFirst()) {
                final int i = cursorRawQuery.getInt(0);
                this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        EpisodeSeenRepository.lambda$getSeenEpisodesCount$6(consumer, i);
                    }
                });
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static /* synthetic */ void lambda$getSeenEpisodesCount$6(Consumer consumer, int i) {
        if (consumer != null) {
            consumer.accept(Integer.valueOf(i));
        }
    }

    public void getEpisodeSeenTimestamp(final int episodeId, final Consumer<Long> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                m1105xdd07ecf9(episodeId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getEpisodeSeenTimestamp$10$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1105xdd07ecf9(int i, final Consumer consumer) {
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("seen_episodes", new String[]{"seenAt"}, "episodeId = ?", new String[]{String.valueOf(i)}, null, null, null);
        try {
            if (cursorQuery.moveToFirst()) {
                final long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("seenAt"));
                this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        EpisodeSeenRepository.lambda$getEpisodeSeenTimestamp$8(consumer, j);
                    }
                });
            } else {
                this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        EpisodeSeenRepository.lambda$getEpisodeSeenTimestamp$9(consumer);
                    }
                });
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            try {
                cursorQuery.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static /* synthetic */ void lambda$getEpisodeSeenTimestamp$8(Consumer consumer, long j) {
        if (consumer != null) {
            consumer.accept(Long.valueOf(j));
        }
    }

    static /* synthetic */ void lambda$getEpisodeSeenTimestamp$9(Consumer consumer) {
        if (consumer != null) {
            consumer.accept(null);
        }
    }

    public void clearAllSeenEpisodes() {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                m1103x4044a36f();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$clearAllSeenEpisodes$11$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1103x4044a36f() {
        this.dbHelper.getWritableDatabase().delete("seen_episodes", null, null);
    }

    public void getSeenEpisodesForSeason(final int seasonId, final Consumer<List<Integer>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                m1107x2cda4675(seasonId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getSeenEpisodesForSeason$13$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1107x2cda4675(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT se.episodeId FROM seen_episodes se JOIN episodes e ON se.episodeId = e.episodeId WHERE e.seasonId = ?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("episodeId"))));
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                EpisodeSeenRepository.lambda$getSeenEpisodesForSeason$12(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getSeenEpisodesForSeason$12(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void getSeenEpisodesForSeries(final int seriesId, final Consumer<List<Integer>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                m1108xc31f69e3(seriesId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getSeenEpisodesForSeries$15$com-stardima-repository-EpisodeSeenRepository, reason: not valid java name */
    /* synthetic */ void m1108xc31f69e3(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT se.episodeId FROM seen_episodes se JOIN episodes e ON se.episodeId = e.episodeId JOIN seasons s ON e.seasonId = s.seasonId WHERE s.seriesId = ?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("episodeId"))));
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.EpisodeSeenRepository$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                EpisodeSeenRepository.lambda$getSeenEpisodesForSeries$14(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getSeenEpisodesForSeries$14(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }
}
