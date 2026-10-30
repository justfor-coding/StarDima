package com.stardima.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.firebase.messaging.Constants;
import com.stardima.db.AppDatabase;
import com.stardima.db.AppExecutors;
import com.stardima.db.Entity.DownloadEntity;
import com.stardima.db.Entity.EpisodeEntity;
import com.stardima.db.Entity.SeasonEntity;
import com.stardima.db.Entity.VideoEntity;
import com.stardima.managers.DownloadManage;
import com.stardima.models.EpisodeWithDownload;
import com.stardima.ui.tools.FileUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes3.dex */
public class MediaRepository {
    private final AppDatabase dbHelper;
    private final AppExecutors executors = AppExecutors.getInstance();

    public MediaRepository(Context context) {
        this.dbHelper = new AppDatabase(context);
    }

    public void insertVideo(final VideoEntity video) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                m1130lambda$insertVideo$0$comstardimarepositoryMediaRepository(video);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$insertVideo$0$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1130lambda$insertVideo$0$comstardimarepositoryMediaRepository(VideoEntity videoEntity) {
        if (videoEntity == null) {
            return;
        }
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("videoId", Integer.valueOf(videoEntity.getVideoId()));
        contentValues.put("videoName", videoEntity.getVideoName());
        contentValues.put("videoType", videoEntity.getVideoType());
        contentValues.put("videoPoster", videoEntity.getVideoPoster());
        contentValues.put("description", videoEntity.getDescription());
        contentValues.put("rating", Float.valueOf(videoEntity.getRating()));
        contentValues.put("status", videoEntity.getStatus());
        contentValues.put("releaseDate", videoEntity.getReleaseDate());
        writableDatabase.insertWithOnConflict("videos", null, contentValues, 5);
    }

    public void getAllMovies(final Consumer<List<VideoEntity>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                m1118lambda$getAllMovies$2$comstardimarepositoryMediaRepository(callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getAllMovies$2$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1118lambda$getAllMovies$2$comstardimarepositoryMediaRepository(final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM videos WHERE videoType='movie'", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(cursorToVideo(cursorRawQuery));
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getAllMovies$1(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getAllMovies$1(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void getAllSeries(final Consumer<List<VideoEntity>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                m1119lambda$getAllSeries$4$comstardimarepositoryMediaRepository(callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getAllSeries$4$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1119lambda$getAllSeries$4$comstardimarepositoryMediaRepository(final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM videos WHERE videoType='series'", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(cursorToVideo(cursorRawQuery));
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getAllSeries$3(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getAllSeries$3(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    private VideoEntity cursorToVideo(Cursor c) {
        VideoEntity videoEntity = new VideoEntity();
        videoEntity.setVideoId(c.getInt(c.getColumnIndexOrThrow("videoId")));
        videoEntity.setVideoName(c.getString(c.getColumnIndexOrThrow("videoName")));
        videoEntity.setVideoType(c.getString(c.getColumnIndexOrThrow("videoType")));
        videoEntity.setVideoPoster(c.getString(c.getColumnIndexOrThrow("videoPoster")));
        videoEntity.setDescription(c.getString(c.getColumnIndexOrThrow("description")));
        videoEntity.setRating(c.getFloat(c.getColumnIndexOrThrow("rating")));
        videoEntity.setStatus(c.getString(c.getColumnIndexOrThrow("status")));
        videoEntity.setReleaseDate(c.getString(c.getColumnIndexOrThrow("releaseDate")));
        return videoEntity;
    }

    public void insertSeason(final SeasonEntity season) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                m1129lambda$insertSeason$5$comstardimarepositoryMediaRepository(season);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$insertSeason$5$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1129lambda$insertSeason$5$comstardimarepositoryMediaRepository(SeasonEntity seasonEntity) {
        if (seasonEntity == null) {
            return;
        }
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("seasonId", Integer.valueOf(seasonEntity.getSeasonId()));
        contentValues.put("seriesId", Integer.valueOf(seasonEntity.getSeriesId()));
        contentValues.put("seasonNumber", Integer.valueOf(seasonEntity.getSeasonNumber()));
        writableDatabase.insertWithOnConflict("seasons", null, contentValues, 5);
    }

    public void getSeasonsBySeries(final int seriesId, final Consumer<List<SeasonEntity>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                m1126x498d8c75(seriesId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getSeasonsBySeries$7$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1126x498d8c75(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM seasons WHERE seriesId=?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                SeasonEntity seasonEntity = new SeasonEntity();
                seasonEntity.setSeasonId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("seasonId")));
                seasonEntity.setSeriesId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("seriesId")));
                seasonEntity.setSeasonNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("seasonNumber")));
                arrayList.add(seasonEntity);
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getSeasonsBySeries$6(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getSeasonsBySeries$6(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void insertEpisode(final EpisodeEntity episode) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                m1128lambda$insertEpisode$8$comstardimarepositoryMediaRepository(episode);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$insertEpisode$8$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1128lambda$insertEpisode$8$comstardimarepositoryMediaRepository(EpisodeEntity episodeEntity) {
        if (episodeEntity == null) {
            return;
        }
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("episodeId", Integer.valueOf(episodeEntity.getEpisodeId()));
        contentValues.put("seasonId", Integer.valueOf(episodeEntity.getSeasonId()));
        contentValues.put("episodeNumber", Integer.valueOf(episodeEntity.getEpisodeNumber()));
        contentValues.put("episodeName", episodeEntity.getEpisodeName());
        contentValues.put("duration", episodeEntity.getDuration());
        contentValues.put("filePath", episodeEntity.getFilePath());
        contentValues.put("status", episodeEntity.getStatus());
        writableDatabase.insertWithOnConflict("episodes", null, contentValues, 5);
    }

    public void getEpisodesBySeason(final int seasonId, final Consumer<List<EpisodeEntity>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                m1124x828e1d5(seasonId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getEpisodesBySeason$10$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1124x828e1d5(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM episodes WHERE seasonId=?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                EpisodeEntity episodeEntity = new EpisodeEntity();
                episodeEntity.setEpisodeId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("episodeId")));
                episodeEntity.setSeasonId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("seasonId")));
                episodeEntity.setEpisodeNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("episodeNumber")));
                episodeEntity.setEpisodeName(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("episodeName")));
                episodeEntity.setDuration(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("duration")));
                episodeEntity.setFilePath(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("filePath")));
                episodeEntity.setStatus(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("status")));
                arrayList.add(episodeEntity);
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getEpisodesBySeason$9(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getEpisodesBySeason$9(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void insertDownload(final DownloadEntity d) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m1127lambda$insertDownload$11$comstardimarepositoryMediaRepository(d);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$insertDownload$11$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1127lambda$insertDownload$11$comstardimarepositoryMediaRepository(DownloadEntity downloadEntity) {
        if (downloadEntity == null) {
            return;
        }
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadId", Integer.valueOf(downloadEntity.getDownloadId()));
        contentValues.put("videoId", downloadEntity.getVideoId());
        contentValues.put("episodeId", downloadEntity.getEpisodeId());
        contentValues.put("file", downloadEntity.getFile());
        contentValues.put("progress", Integer.valueOf(downloadEntity.getProgress()));
        contentValues.put("url", downloadEntity.getUrl());
        contentValues.put("status", downloadEntity.getStatus());
        writableDatabase.insertWithOnConflict("downloads", null, contentValues, 5);
    }

    public void getDownloadsByVideo(final int videoId, final Consumer<List<DownloadEntity>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                m1122xeb351591(videoId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getDownloadsByVideo$13$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1122xeb351591(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM downloads WHERE videoId=?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(cursorToDownload(cursorRawQuery));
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getDownloadsByVideo$12(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getDownloadsByVideo$12(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void getDownloadsByEpisode(final int episodeId, final Consumer<List<DownloadEntity>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                m1121xbba573d3(episodeId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getDownloadsByEpisode$15$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1121xbba573d3(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM downloads WHERE episodeId=?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(cursorToDownload(cursorRawQuery));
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getDownloadsByEpisode$14(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getDownloadsByEpisode$14(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public DownloadEntity getDownloadForVideoSync(int videoId, Integer episodeId) {
        Cursor cursorRawQuery;
        SQLiteDatabase readableDatabase = this.dbHelper.getReadableDatabase();
        if (episodeId != null) {
            cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM downloads WHERE videoId=? AND episodeId=?", new String[]{String.valueOf(videoId), String.valueOf(episodeId)});
        } else {
            cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM downloads WHERE videoId=? AND episodeId IS NULL", new String[]{String.valueOf(videoId)});
        }
        DownloadEntity downloadEntityCursorToDownload = cursorRawQuery.moveToFirst() ? cursorToDownload(cursorRawQuery) : null;
        cursorRawQuery.close();
        return downloadEntityCursorToDownload;
    }

    private DownloadEntity cursorToDownload(Cursor c) {
        DownloadEntity downloadEntity = new DownloadEntity();
        downloadEntity.setDownloadId(c.getInt(c.getColumnIndexOrThrow("downloadId")));
        if (!c.isNull(c.getColumnIndexOrThrow("videoId"))) {
            downloadEntity.setVideoId(Integer.valueOf(c.getInt(c.getColumnIndexOrThrow("videoId"))));
        }
        if (!c.isNull(c.getColumnIndexOrThrow("episodeId"))) {
            downloadEntity.setEpisodeId(Integer.valueOf(c.getInt(c.getColumnIndexOrThrow("episodeId"))));
        }
        downloadEntity.setFile(c.getString(c.getColumnIndexOrThrow("file")));
        downloadEntity.setUrl(c.getString(c.getColumnIndexOrThrow("url")));
        downloadEntity.setProgress(c.getInt(c.getColumnIndexOrThrow("progress")));
        downloadEntity.setStatus(c.getString(c.getColumnIndexOrThrow("status")));
        int columnIndex = c.getColumnIndex("downloadedBytes");
        if (columnIndex != -1) {
            downloadEntity.setDownloadedBytes(c.getLong(columnIndex));
        }
        int columnIndex2 = c.getColumnIndex("totalBytes");
        if (columnIndex2 != -1) {
            downloadEntity.setTotalBytes(c.getLong(columnIndex2));
        }
        int columnIndex3 = c.getColumnIndex("createdAt");
        if (columnIndex3 != -1) {
            downloadEntity.setCreatedAt(c.getLong(columnIndex3));
        }
        int columnIndex4 = c.getColumnIndex("autoRetryAttempts");
        if (columnIndex4 != -1) {
            downloadEntity.setAutoRetryAttempts(c.getInt(columnIndex4));
        }
        int columnIndex5 = c.getColumnIndex(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        if (columnIndex5 != -1) {
            downloadEntity.setError(c.getString(columnIndex5));
        }
        return downloadEntity;
    }

    public SeasonEntity getSeasonById(int seasonId) {
        SeasonEntity seasonEntity;
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("seasons", null, "seasonId=?", new String[]{String.valueOf(seasonId)}, null, null, null);
        try {
            if (cursorQuery.moveToFirst()) {
                seasonEntity = new SeasonEntity();
                seasonEntity.setSeasonId(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("seasonId")));
                seasonEntity.setSeriesId(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("seriesId")));
                seasonEntity.setSeasonNumber(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("seasonNumber")));
            } else {
                seasonEntity = null;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return seasonEntity;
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

    public void saveDownload(final DownloadEntity d) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                m1131lambda$saveDownload$16$comstardimarepositoryMediaRepository(d);
            }
        });
    }

    public DownloadEntity getDownloadById(int downloadId) {
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM downloads WHERE downloadId=?", new String[]{String.valueOf(downloadId)});
        try {
            DownloadEntity downloadEntityCursorToDownload = cursorRawQuery.moveToFirst() ? cursorToDownload(cursorRawQuery) : null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return downloadEntityCursorToDownload;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: insertOrUpdateDownload, reason: merged with bridge method [inline-methods] */
    public void m1131lambda$saveDownload$16$comstardimarepositoryMediaRepository(DownloadEntity d) {
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadId", Integer.valueOf(d.getDownloadId()));
        contentValues.put("videoId", d.getVideoId());
        contentValues.put("episodeId", d.getEpisodeId());
        contentValues.put("file", d.getFile());
        contentValues.put("url", d.getUrl());
        contentValues.put("progress", Integer.valueOf(d.getProgress()));
        contentValues.put("status", d.getStatus());
        contentValues.put("downloadedBytes", Long.valueOf(d.getDownloadedBytes()));
        contentValues.put("totalBytes", Long.valueOf(d.getTotalBytes()));
        contentValues.put("createdAt", Long.valueOf(d.getCreatedAt()));
        contentValues.put("autoRetryAttempts", Integer.valueOf(d.getAutoRetryAttempts()));
        contentValues.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, d.getError());
        writableDatabase.insertWithOnConflict("downloads", null, contentValues, 5);
    }

    public void deleteDownload(final DownloadEntity d) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1112lambda$deleteDownload$17$comstardimarepositoryMediaRepository(d);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteDownload$17$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1112lambda$deleteDownload$17$comstardimarepositoryMediaRepository(DownloadEntity downloadEntity) {
        this.dbHelper.getWritableDatabase().delete("downloads", "downloadId=?", new String[]{String.valueOf(downloadEntity.getDownloadId())});
    }

    public void getDownloadForVideo(final int videoId, final Integer episodeId, final Consumer<DownloadEntity> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                m1120xd590da16(episodeId, videoId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getDownloadForVideo$19$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1120xd590da16(Integer num, int i, final Consumer consumer) {
        Cursor cursorRawQuery;
        SQLiteDatabase readableDatabase = this.dbHelper.getReadableDatabase();
        if (num != null) {
            cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM downloads WHERE videoId=? AND episodeId=?", new String[]{String.valueOf(i), String.valueOf(num)});
        } else {
            cursorRawQuery = readableDatabase.rawQuery("SELECT * FROM downloads WHERE videoId=? AND episodeId IS NULL", new String[]{String.valueOf(i)});
        }
        final DownloadEntity downloadEntityCursorToDownload = cursorRawQuery.moveToFirst() ? cursorToDownload(cursorRawQuery) : null;
        cursorRawQuery.close();
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getDownloadForVideo$18(consumer, downloadEntityCursorToDownload);
            }
        });
    }

    static /* synthetic */ void lambda$getDownloadForVideo$18(Consumer consumer, DownloadEntity downloadEntity) {
        if (consumer != null) {
            consumer.accept(downloadEntity);
        }
    }

    public VideoEntity getVideoById(int videoId) {
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("videos", null, "videoId=?", new String[]{String.valueOf(videoId)}, null, null, null);
        try {
            VideoEntity videoEntityCursorToVideo = cursorQuery.moveToFirst() ? cursorToVideo(cursorQuery) : null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return videoEntityCursorToVideo;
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

    public EpisodeEntity getEpisodeById(int episodeId) {
        Cursor cursorQuery = this.dbHelper.getReadableDatabase().query("episodes", null, "episodeId=?", new String[]{String.valueOf(episodeId)}, null, null, null);
        try {
            EpisodeEntity episodeEntityCursorToEpisode = cursorQuery.moveToFirst() ? cursorToEpisode(cursorQuery) : null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return episodeEntityCursorToEpisode;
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

    public void getEpisodesWithDownloadsForSeason(final int seasonId, final Consumer<List<EpisodeWithDownload>> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                m1125xdd3d87e8(seasonId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getEpisodesWithDownloadsForSeason$21$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1125xdd3d87e8(int i, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT * FROM episodes e LEFT JOIN downloads d ON e.episodeId = d.episodeId WHERE e.seasonId = ?", new String[]{String.valueOf(i)});
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(new EpisodeWithDownload(cursorToEpisode(cursorRawQuery), cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("downloadId")) != 0 ? cursorToDownload(cursorRawQuery) : null));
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
        this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                MediaRepository.lambda$getEpisodesWithDownloadsForSeason$20(consumer, arrayList);
            }
        });
    }

    static /* synthetic */ void lambda$getEpisodesWithDownloadsForSeason$20(Consumer consumer, List list) {
        if (consumer != null) {
            consumer.accept(list);
        }
    }

    public void deleteMovieAndAssociatedData(final int downloadId, final int videoId, final String filePath) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                m1114xd5045622(downloadId, videoId, filePath);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteMovieAndAssociatedData$22$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1114xd5045622(int i, int i2, String str) {
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            writableDatabase.delete("downloads", "downloadId=?", new String[]{String.valueOf(i)});
            writableDatabase.delete("videos", "videoId=?", new String[]{String.valueOf(i2)});
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            FileUtils.deleteFile(str);
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    public void deleteEpisodeAndCascade(final int episodeId, final int seasonId, final int seriesId) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                m1113xa75add12(episodeId, seasonId, seriesId);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteEpisodeAndCascade$23$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1113xa75add12(int i, int i2, int i3) {
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        String episodeFilePath = getEpisodeFilePath(writableDatabase, i);
        writableDatabase.beginTransaction();
        try {
            writableDatabase.delete("downloads", "episodeId=?", new String[]{String.valueOf(i)});
            writableDatabase.delete("episodes", "episodeId=?", new String[]{String.valueOf(i)});
            if (getEpisodeCountForSeason(writableDatabase, i2) == 0) {
                writableDatabase.delete("seasons", "seasonId=?", new String[]{String.valueOf(i2)});
                if (getSeasonCountForSeries(writableDatabase, i3) == 0) {
                    writableDatabase.delete("videos", "videoId=?", new String[]{String.valueOf(i3)});
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            FileUtils.deleteFile(episodeFilePath);
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    private String getEpisodeFilePath(SQLiteDatabase db, int episodeId) {
        Cursor cursorQuery = db.query("episodes", new String[]{"filePath"}, "episodeId=?", new String[]{String.valueOf(episodeId)}, null, null, null);
        try {
            String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("filePath")) : null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return string;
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

    private int getEpisodeCountForSeason(SQLiteDatabase db, int seasonId) {
        Cursor cursorRawQuery = db.rawQuery("SELECT COUNT(*) FROM episodes WHERE seasonId=?", new String[]{String.valueOf(seasonId)});
        try {
            int i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return i;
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

    private int getSeasonCountForSeries(SQLiteDatabase db, int seriesId) {
        Cursor cursorRawQuery = db.rawQuery("SELECT COUNT(*) FROM seasons WHERE seriesId=?", new String[]{String.valueOf(seriesId)});
        try {
            int i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return i;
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

    public void deleteOrphanedVideo(final int videoId) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                m1116xd7cc0237(videoId);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteOrphanedVideo$24$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1116xd7cc0237(int i) {
        this.dbHelper.getWritableDatabase().delete("videos", "videoId=?", new String[]{String.valueOf(i)});
    }

    public void deleteOrphanedEpisode(final int episodeId) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                m1115x3d6b2bf8(episodeId);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteOrphanedEpisode$25$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1115x3d6b2bf8(int i) {
        this.dbHelper.getWritableDatabase().delete("episodes", "episodeId=?", new String[]{String.valueOf(i)});
    }

    public void deleteSeriesAndAllData(final int seriesId, final Context ctx) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                m1117x9a688cf2(seriesId, ctx);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteSeriesAndAllData$26$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1117x9a688cf2(int i, Context context) {
        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
        List<DownloadEntity> downloadsForSeries = getDownloadsForSeries(writableDatabase, i);
        writableDatabase.beginTransaction();
        try {
            writableDatabase.delete("downloads", "episodeId IN (SELECT episodeId FROM episodes WHERE seasonId IN (SELECT seasonId FROM seasons WHERE seriesId=?))", new String[]{String.valueOf(i)});
            writableDatabase.delete("episodes", "seasonId IN (SELECT seasonId FROM seasons WHERE seriesId=?)", new String[]{String.valueOf(i)});
            writableDatabase.delete("seasons", "seriesId=?", new String[]{String.valueOf(i)});
            writableDatabase.delete("videos", "videoId=?", new String[]{String.valueOf(i)});
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            for (DownloadEntity downloadEntity : downloadsForSeries) {
                DownloadManage.getInstance(context).getFetch().remove(downloadEntity.getDownloadId());
                FileUtils.deleteFile(downloadEntity.getFile());
            }
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    private List<DownloadEntity> getDownloadsForSeries(SQLiteDatabase db, int seriesId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = db.rawQuery("SELECT d.* FROM downloads d JOIN episodes e ON d.episodeId = e.episodeId JOIN seasons s ON e.seasonId = s.seasonId WHERE s.seriesId = ?", new String[]{String.valueOf(seriesId)});
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayList.add(cursorToDownload(cursorRawQuery));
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
        return arrayList;
    }

    public void getEpisodeCountForSeries(final int seriesId, final Consumer<Integer> callback) {
        this.executors.diskIO().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                m1123xe20c6174(seriesId, callback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getEpisodeCountForSeries$28$com-stardima-repository-MediaRepository, reason: not valid java name */
    /* synthetic */ void m1123xe20c6174(int i, final Consumer consumer) {
        Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM episodes e JOIN seasons s ON e.seasonId = s.seasonId WHERE s.seriesId = ?", new String[]{String.valueOf(i)});
        try {
            final int i2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            this.executors.mainThread().execute(new Runnable() { // from class: com.stardima.repository.MediaRepository$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MediaRepository.lambda$getEpisodeCountForSeries$27(consumer, i2);
                }
            });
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

    static /* synthetic */ void lambda$getEpisodeCountForSeries$27(Consumer consumer, int i) {
        if (consumer != null) {
            consumer.accept(Integer.valueOf(i));
        }
    }

    private EpisodeEntity cursorToEpisode(Cursor c) {
        EpisodeEntity episodeEntity = new EpisodeEntity();
        episodeEntity.setEpisodeId(c.getInt(c.getColumnIndexOrThrow("episodeId")));
        episodeEntity.setSeasonId(c.getInt(c.getColumnIndexOrThrow("seasonId")));
        episodeEntity.setEpisodeNumber(c.getInt(c.getColumnIndexOrThrow("episodeNumber")));
        episodeEntity.setEpisodeName(c.getString(c.getColumnIndexOrThrow("episodeName")));
        return episodeEntity;
    }
}
