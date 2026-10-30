package com.stardima.repository;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.stardima.utils.PlayerManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressRepository {
    private static final String COLUMN_EPISODE_ID = "episode_id";
    private static final String COLUMN_POSITION = "position";
    private static final String COLUMN_TOTAL_DURATION = "total_duration";
    private static final String COLUMN_VIDEO_ID = "video_id";
    private static final String[] PLAYER_PACKAGES = {PlayerManager.PLAYER_PRO, PlayerManager.PLAYER_LITE};
    private static final String TAG = "ProgressRepository";
    private final ContentResolver contentResolver;
    private final Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public interface ProgressCallback {
        void onProgressLoaded(long position, long duration);
    }

    public ProgressRepository(Context context) {
        this.contentResolver = context.getContentResolver();
    }

    private Uri getContentUri(String packageName) {
        return Uri.parse("content://" + packageName + ".progressprovider/progress");
    }

    public void getEpisodeProgress(final String episodeId, final ProgressCallback callback) {
        if (episodeId == null) {
            callback.onProgressLoaded(0L, 0L);
        } else {
            this.executorService.execute(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    m1135x30da344c(episodeId, callback);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$getEpisodeProgress$1$com-stardima-repository-ProgressRepository, reason: not valid java name */
    /* synthetic */ void m1135x30da344c(String str, final ProgressCallback progressCallback) {
        long j = 0;
        long j2 = 0;
        for (String str2 : PLAYER_PACKAGES) {
            try {
                Cursor cursorQuery = this.contentResolver.query(getContentUri(str2), new String[]{COLUMN_POSITION, COLUMN_TOTAL_DURATION}, "episode_id = ?", new String[]{str}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex(COLUMN_POSITION);
                            int columnIndex2 = cursorQuery.getColumnIndex(COLUMN_TOTAL_DURATION);
                            if (columnIndex != -1) {
                                j = cursorQuery.getLong(columnIndex);
                            }
                            if (columnIndex2 != -1) {
                                j2 = cursorQuery.getLong(columnIndex2);
                            }
                            if (j > 0) {
                                if (cursorQuery == null) {
                                    break;
                                }
                                cursorQuery.close();
                                break;
                            }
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
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception unused) {
                Log.v(TAG, "Provider not found or error for " + str2);
            }
        }
        final long j3 = j;
        final long j4 = j2;
        this.mainThreadHandler.post(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                progressCallback.onProgressLoaded(j3, j4);
            }
        });
    }

    public void getVideoProgress(final String videoId, final ProgressCallback callback) {
        if (videoId == null) {
            callback.onProgressLoaded(0L, 0L);
        } else {
            this.executorService.execute(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    m1136xd77052ca(videoId, callback);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$getVideoProgress$3$com-stardima-repository-ProgressRepository, reason: not valid java name */
    /* synthetic */ void m1136xd77052ca(String str, final ProgressCallback progressCallback) {
        long j = 0;
        long j2 = 0;
        for (String str2 : PLAYER_PACKAGES) {
            try {
                Cursor cursorQuery = this.contentResolver.query(getContentUri(str2), new String[]{COLUMN_POSITION, COLUMN_TOTAL_DURATION}, "video_id = ? AND episode_id IS NULL", new String[]{str}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex(COLUMN_POSITION);
                            int columnIndex2 = cursorQuery.getColumnIndex(COLUMN_TOTAL_DURATION);
                            if (columnIndex != -1) {
                                j = cursorQuery.getLong(columnIndex);
                            }
                            if (columnIndex2 != -1) {
                                j2 = cursorQuery.getLong(columnIndex2);
                            }
                            if (j > 0) {
                                if (cursorQuery == null) {
                                    break;
                                }
                                cursorQuery.close();
                                break;
                            }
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
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception unused) {
                Log.v(TAG, "Provider not found or error for " + str2);
            }
        }
        final long j3 = j;
        final long j4 = j2;
        this.mainThreadHandler.post(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                progressCallback.onProgressLoaded(j3, j4);
            }
        });
    }

    public void deleteVideoProgress(final String videoId, final Runnable onComplete) {
        if (videoId != null) {
            this.executorService.execute(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    m1134xd05e5798(videoId, onComplete);
                }
            });
        } else if (onComplete != null) {
            onComplete.run();
        }
    }

    /* JADX INFO: renamed from: lambda$deleteVideoProgress$4$com-stardima-repository-ProgressRepository, reason: not valid java name */
    /* synthetic */ void m1134xd05e5798(String str, Runnable runnable) {
        for (String str2 : PLAYER_PACKAGES) {
            try {
                this.contentResolver.delete(getContentUri(str2), "video_id = ?", new String[]{str});
            } catch (Exception unused) {
                Log.v(TAG, "Delete failed for " + str2);
            }
        }
        if (runnable != null) {
            this.mainThreadHandler.post(runnable);
        }
    }

    public void deleteEpisodeProgress(final String episodeId, final Runnable onComplete) {
        if (episodeId != null) {
            this.executorService.execute(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    m1133xf8945577(episodeId, onComplete);
                }
            });
        } else if (onComplete != null) {
            onComplete.run();
        }
    }

    /* JADX INFO: renamed from: lambda$deleteEpisodeProgress$5$com-stardima-repository-ProgressRepository, reason: not valid java name */
    /* synthetic */ void m1133xf8945577(String str, Runnable runnable) {
        for (String str2 : PLAYER_PACKAGES) {
            try {
                this.contentResolver.delete(getContentUri(str2), "episode_id = ?", new String[]{str});
            } catch (Exception unused) {
                Log.v(TAG, "Delete failed for " + str2);
            }
        }
        if (runnable != null) {
            this.mainThreadHandler.post(runnable);
        }
    }

    public void deleteAllProgress(final Runnable onComplete) {
        this.executorService.execute(new Runnable() { // from class: com.stardima.repository.ProgressRepository$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m1132x6a3fe2f0(onComplete);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteAllProgress$6$com-stardima-repository-ProgressRepository, reason: not valid java name */
    /* synthetic */ void m1132x6a3fe2f0(Runnable runnable) {
        for (String str : PLAYER_PACKAGES) {
            try {
                this.contentResolver.delete(getContentUri(str), null, null);
            } catch (Exception unused) {
                Log.v(TAG, "Delete all failed for " + str);
            }
        }
        if (runnable != null) {
            this.mainThreadHandler.post(runnable);
        }
    }

    public void close() {
        ExecutorService executorService = this.executorService;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.executorService.shutdown();
    }
}
