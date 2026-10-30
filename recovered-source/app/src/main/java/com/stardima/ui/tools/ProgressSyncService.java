package com.stardima.ui.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.stardima.db.Entity.DownloadEntity;
import com.stardima.db.Entity.EpisodeEntity;
import com.stardima.db.Entity.SeasonEntity;
import com.stardima.db.Entity.VideoEntity;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.repository.MediaRepository;
import com.stardima.request.WatchProgressRequest;
import com.stardima.response.SyncResponse;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.utils.PlayerManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressSyncService {
    private static final String COLUMN_EPISODE_ID = "episode_id";
    private static final String COLUMN_POSITION = "position";
    private static final String COLUMN_TOTAL_DURATION = "total_duration";
    public static final String COLUMN_UPDATED_AT = "updated_at";
    public static final String COLUMN_VIDEO_ID = "video_id";
    private static final String KEY_LAST_SYNC_TIMESTAMP = "last_sync_timestamp_string";
    private static final String[] PLAYER_PACKAGES = {PlayerManager.PLAYER_PRO, PlayerManager.PLAYER_LITE};
    private static final String PREF_SYNC = "sync_prefs";
    private static final String TAG = "ProgressSyncService";
    private final ContentResolver contentResolver;
    private final Context context;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final SharedPreferences syncPrefs;

    public ProgressSyncService(Context context) {
        this.context = context.getApplicationContext();
        this.contentResolver = context.getContentResolver();
        this.syncPrefs = context.getSharedPreferences(PREF_SYNC, 0);
    }

    private Uri getContentUri(String packageName) {
        return Uri.parse("content://" + packageName + ".progressprovider/progress");
    }

    public void syncAllProgress(final String userToken, String serverUrl, String apiKey) {
        if (userToken == null || serverUrl == null) {
            Log.w(TAG, "User token or server URL is null. Skipping sync.");
        } else {
            this.executorService.execute(new Runnable() { // from class: com.stardima.ui.tools.ProgressSyncService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1717xe4ceb696(userToken);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #2 {all -> 0x0184, blocks: (B:69:0x0142, B:72:0x014a), top: B:131:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Code duplicated, block: B:77:0x0158 A[Catch: all -> 0x01a3, TryCatch #1 {all -> 0x01a3, blocks: (B:87:0x018c, B:74:0x0150, B:78:0x015a, B:80:0x016e, B:82:0x017c, B:83:0x0180, B:77:0x0158), top: B:129:0x018c }] */
    /* JADX INFO: renamed from: lambda$syncAllProgress$0$com-stardima-ui-tools-ProgressSyncService, reason: not valid java name */
    /* synthetic */ void m1717xe4ceb696(String str) {
        String[] strArr;
        int i = 0;
        int i2 = 0;
        String str2 = null;
        Throwable th;
        String string;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        Integer numValueOf = null;
        String str3 = null;
        JSONObject jSONObject;
        Object obj;
        ProgressSyncService progressSyncService = this;
        String string2 = progressSyncService.syncPrefs.getString(KEY_LAST_SYNC_TIMESTAMP, null);
        String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        HashMap map = new HashMap();
        String[] strArr2 = PLAYER_PACKAGES;
        int length = strArr2.length;
        int i7 = 0;
        while (true) {
            String str5 = TAG;
            if (i7 >= length) {
                if (map.isEmpty()) {
                    Log.i(TAG, "No new local progress to sync since last check.");
                    return;
                }
                JSONArray jSONArray = new JSONArray(map.values());
                Log.d(TAG, "Found " + jSONArray.length() + " entries to sync from all players.");
                sendProgressToServer(jSONArray, str, str4);
                return;
            }
            String str6 = strArr2[i7];
            try {
                Cursor cursorQuery = progressSyncService.contentResolver.query(progressSyncService.getContentUri(str6), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex(COLUMN_EPISODE_ID);
                            int columnIndex2 = cursorQuery.getColumnIndex(COLUMN_POSITION);
                            strArr = strArr2;
                            try {
                                int columnIndex3 = cursorQuery.getColumnIndex(COLUMN_TOTAL_DURATION);
                                i = length;
                                try {
                                    int columnIndex4 = cursorQuery.getColumnIndex("video_id");
                                    i2 = i7;
                                    try {
                                        int columnIndex5 = cursorQuery.getColumnIndex(COLUMN_UPDATED_AT);
                                        while (true) {
                                            if (columnIndex5 != -1) {
                                                try {
                                                    string = cursorQuery.getString(columnIndex5);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    string2 = string2;
                                                    cursorQuery = cursorQuery;
                                                    str2 = str5;
                                                    if (cursorQuery != null) {
                                                        try {
                                                            cursorQuery.close();
                                                        } catch (Throwable th3) {
                                                            th.addSuppressed(th3);
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                string = "";
                                            }
                                            if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string) || string.compareTo(string2) > 0) {
                                                String string3 = cursorQuery.getString(columnIndex);
                                                String string4 = cursorQuery.getString(columnIndex4);
                                                i3 = columnIndex5;
                                                str2 = str5;
                                                try {
                                                    long j = cursorQuery.getLong(columnIndex2);
                                                    i4 = columnIndex4;
                                                    i5 = columnIndex2;
                                                    long j2 = cursorQuery.getLong(columnIndex3);
                                                    try {
                                                        i6 = columnIndex;
                                                        if (TextUtils.isEmpty(string3)) {
                                                            numValueOf = null;
                                                        } else {
                                                            try {
                                                                try {
                                                                    if (string3.equals("0")) {
                                                                        numValueOf = null;
                                                                    } else {
                                                                        numValueOf = Integer.valueOf(Integer.parseInt(string3));
                                                                    }
                                                                } catch (NumberFormatException unused) {
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                string2 = string2;
                                                                cursorQuery = cursorQuery;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                        Object objValueOf = !TextUtils.isEmpty(string4) ? Integer.valueOf(Integer.parseInt(string4)) : null;
                                                        if (objValueOf == null && numValueOf == null) {
                                                            string2 = string2;
                                                            cursorQuery = cursorQuery;
                                                        } else {
                                                            Integer num = numValueOf;
                                                            String str7 = (objValueOf != null ? objValueOf : "0") + "_" + (num != null ? num : "0");
                                                            try {
                                                                if (j2 > 0) {
                                                                    str3 = string2;
                                                                    cursorQuery = cursorQuery;
                                                                    boolean z = ((double) j) >= ((double) j2) * 0.95d;
                                                                    jSONObject = new JSONObject();
                                                                    if (objValueOf != null) {
                                                                        objValueOf = JSONObject.NULL;
                                                                    }
                                                                    string2 = str3;
                                                                    jSONObject.put("video_id", objValueOf);
                                                                    if (num != null) {
                                                                        obj = num;
                                                                    } else {
                                                                        obj = JSONObject.NULL;
                                                                    }
                                                                    jSONObject.put(COLUMN_EPISODE_ID, obj);
                                                                    jSONObject.put("last_duration", j);
                                                                    jSONObject.put(COLUMN_TOTAL_DURATION, j2);
                                                                    jSONObject.put("is_finished", ((double) j) >= ((double) j2) * 0.95d);
                                                                    if (map.containsKey(str7) || j > ((JSONObject) map.get(str7)).getLong("last_duration")) {
                                                                        map.put(str7, jSONObject);
                                                                    }
                                                                } else {
                                                                    str3 = string2;
                                                                    cursorQuery = cursorQuery;
                                                                }
                                                                jSONObject = new JSONObject();
                                                                if (objValueOf != null) {
                                                                    objValueOf = JSONObject.NULL;
                                                                }
                                                                string2 = str3;
                                                                jSONObject.put("video_id", objValueOf);
                                                                if (num != null) {
                                                                    obj = num;
                                                                } else {
                                                                    obj = JSONObject.NULL;
                                                                }
                                                                jSONObject.put(COLUMN_EPISODE_ID, obj);
                                                                jSONObject.put("last_duration", j);
                                                                jSONObject.put(COLUMN_TOTAL_DURATION, j2);
                                                                jSONObject.put("is_finished", ((double) j) >= ((double) j2) * 0.95d);
                                                                if (map.containsKey(str7)) {
                                                                    map.put(str7, jSONObject);
                                                                } else {
                                                                    map.put(str7, jSONObject);
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                string2 = str3;
                                                                th = th;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                        i6 = columnIndex;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    string2 = string2;
                                                    cursorQuery = cursorQuery;
                                                }
                                            } else {
                                                i6 = columnIndex;
                                                string2 = string2;
                                                cursorQuery = cursorQuery;
                                                i4 = columnIndex4;
                                                i5 = columnIndex2;
                                                i3 = columnIndex5;
                                                str2 = str5;
                                            }
                                            try {
                                                if (!cursorQuery.moveToNext()) {
                                                    break;
                                                }
                                                str5 = str2;
                                                columnIndex5 = i3;
                                                columnIndex2 = i5;
                                                columnIndex4 = i4;
                                                cursorQuery = cursorQuery;
                                                columnIndex = i6;
                                                string2 = string2;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                th = th;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        string2 = string2;
                                        cursorQuery = cursorQuery;
                                        str2 = str5;
                                        th = th;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    string2 = string2;
                                    cursorQuery = cursorQuery;
                                    i2 = i7;
                                    str2 = str5;
                                    th = th;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                i = length;
                                i2 = i7;
                                str2 = str5;
                                th = th;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        } else {
                            string2 = string2;
                            cursorQuery = cursorQuery;
                            strArr = strArr2;
                            i = length;
                            i2 = i7;
                            str2 = TAG;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        strArr = strArr2;
                    }
                } else {
                    string2 = string2;
                    cursorQuery = cursorQuery;
                    strArr = strArr2;
                    i = length;
                    i2 = i7;
                    str2 = TAG;
                }
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused3) {
                        Log.v(str2, "Provider not found or error for " + str6);
                    }
                }
            } catch (Exception unused4) {
                string2 = string2;
                strArr = strArr2;
                i = length;
                i2 = i7;
                str2 = TAG;
            }
            i7 = i2 + 1;
            progressSyncService = this;
            strArr2 = strArr;
            length = i;
            string2 = string2;
        }
    }

    private void sendProgressToServer(JSONArray data, String userToken, final String syncTimestamp) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < data.length(); i++) {
            try {
                JSONObject jSONObject = data.getJSONObject(i);
                Integer numValueOf = null;
                Integer numValueOf2 = (!jSONObject.has("video_id") || jSONObject.isNull("video_id")) ? null : Integer.valueOf(jSONObject.getInt("video_id"));
                if (jSONObject.has(COLUMN_EPISODE_ID) && !jSONObject.isNull(COLUMN_EPISODE_ID)) {
                    numValueOf = Integer.valueOf(jSONObject.getInt(COLUMN_EPISODE_ID));
                }
                arrayList.add(new WatchProgressRequest(numValueOf2, numValueOf, jSONObject.getLong("last_duration"), jSONObject.getLong(COLUMN_TOTAL_DURATION), jSONObject.getBoolean("is_finished")));
            } catch (JSONException e) {
                Log.e(TAG, "JSON Parsing error", e);
                return;
            }
        }
        ((ApiService) ApiClient.getRetrofit(this.context).create(ApiService.class)).syncWatchProgress("Bearer " + userToken, arrayList).enqueue(new Callback<SyncResponse>() { // from class: com.stardima.ui.tools.ProgressSyncService.1
            @Override // retrofit2.Callback
            public void onResponse(Call<SyncResponse> call, Response<SyncResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Log.d(ProgressSyncService.TAG, "Sync successful.");
                    ProgressSyncService.this.syncPrefs.edit().putString(ProgressSyncService.KEY_LAST_SYNC_TIMESTAMP, syncTimestamp).apply();
                } else {
                    Log.e(ProgressSyncService.TAG, "Server error during sync.");
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<SyncResponse> call, Throwable t) {
                Log.e(ProgressSyncService.TAG, "Network failed to sync progress", t);
            }
        });
    }

    public void syncCloudDownloads(String userToken) {
        if (userToken == null || userToken.isEmpty()) {
            return;
        }
        if (!userToken.startsWith("Bearer")) {
            userToken = "Bearer " + userToken;
        }
        ((ApiService) ApiClient.getRetrofit(this.context).create(ApiService.class)).getCloudDownloads(userToken).enqueue(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.stardima.ui.tools.ProgressSyncService$2, reason: invalid class name */
    class AnonymousClass2 implements Callback<ResponseBody> {
        @Override // retrofit2.Callback
        public void onFailure(Call<ResponseBody> call, Throwable t) {
        }

        AnonymousClass2() {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<ResponseBody> call, final Response<ResponseBody> response) {
            if (!response.isSuccessful() || response.body() == null) {
                return;
            }
            ProgressSyncService.this.executorService.execute(new Runnable() { // from class: com.stardima.ui.tools.ProgressSyncService$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1720lambda$onResponse$2$comstardimauitoolsProgressSyncService$2(response);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onResponse$2$com-stardima-ui-tools-ProgressSyncService$2, reason: not valid java name */
        /* synthetic */ void m1720lambda$onResponse$2$comstardimauitoolsProgressSyncService$2(Response response) {
            try {
                JSONArray jSONArray = new JSONObject(((ResponseBody) response.body()).string()).getJSONArray("data");
                final MediaRepository mediaRepository = new MediaRepository(ProgressSyncService.this.context);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    final int i2 = jSONObject.getInt("video_id");
                    String strOptString = jSONObject.optString(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, "movie");
                    if (mediaRepository.getVideoById(i2) == null) {
                        VideoEntity videoEntity = new VideoEntity();
                        videoEntity.setVideoId(i2);
                        videoEntity.setVideoName(jSONObject.optString("video_name", "غير معروف"));
                        videoEntity.setVideoPoster(jSONObject.optString("video_poster", ""));
                        videoEntity.setVideoType(strOptString);
                        videoEntity.setDescription(jSONObject.optString("description", ""));
                        mediaRepository.insertVideo(videoEntity);
                    }
                    if (jSONObject.has(ProgressSyncService.COLUMN_EPISODE_ID) && !jSONObject.isNull(ProgressSyncService.COLUMN_EPISODE_ID)) {
                        final int i3 = jSONObject.getInt(ProgressSyncService.COLUMN_EPISODE_ID);
                        int iOptInt = jSONObject.optInt("season_id", 0);
                        if (iOptInt > 0 && mediaRepository.getSeasonById(iOptInt) == null) {
                            SeasonEntity seasonEntity = new SeasonEntity();
                            seasonEntity.setSeasonId(iOptInt);
                            seasonEntity.setSeriesId(i2);
                            seasonEntity.setSeasonNumber(jSONObject.optInt("season_number", 1));
                            mediaRepository.insertSeason(seasonEntity);
                        }
                        if (mediaRepository.getEpisodeById(i3) == null) {
                            EpisodeEntity episodeEntity = new EpisodeEntity();
                            episodeEntity.setEpisodeId(i3);
                            episodeEntity.setSeasonId(iOptInt);
                            episodeEntity.setEpisodeNumber(jSONObject.optInt("episode_number", 0));
                            episodeEntity.setEpisodeName(jSONObject.optString("episode_name", ""));
                            mediaRepository.insertEpisode(episodeEntity);
                        }
                        mediaRepository.getDownloadForVideo(i2, Integer.valueOf(i3), new Consumer() { // from class: com.stardima.ui.tools.ProgressSyncService$2$$ExternalSyntheticLambda1
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                m1718lambda$onResponse$0$comstardimauitoolsProgressSyncService$2(i3, i2, mediaRepository, (DownloadEntity) obj);
                            }
                        });
                    } else {
                        mediaRepository.getDownloadForVideo(i2, null, new Consumer() { // from class: com.stardima.ui.tools.ProgressSyncService$2$$ExternalSyntheticLambda2
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                m1719lambda$onResponse$1$comstardimauitoolsProgressSyncService$2(i2, mediaRepository, (DownloadEntity) obj);
                            }
                        });
                    }
                }
                Log.d(ProgressSyncService.TAG, "Cloud downloads synced successfully.");
            } catch (Exception e) {
                Log.e(ProgressSyncService.TAG, "Failed to parse cloud downloads", e);
            }
        }

        /* JADX INFO: renamed from: lambda$onResponse$0$com-stardima-ui-tools-ProgressSyncService$2, reason: not valid java name */
        /* synthetic */ void m1718lambda$onResponse$0$comstardimauitoolsProgressSyncService$2(int i, int i2, MediaRepository mediaRepository, DownloadEntity downloadEntity) {
            if (downloadEntity == null) {
                DownloadEntity downloadEntity2 = new DownloadEntity();
                downloadEntity2.setDownloadId(i * 99);
                downloadEntity2.setVideoId(Integer.valueOf(i2));
                downloadEntity2.setEpisodeId(Integer.valueOf(i));
                downloadEntity2.setStatus("completed");
                downloadEntity2.setFile(ProgressSyncService.this.findPhysicalFile(i2, Integer.valueOf(i)));
                mediaRepository.saveDownload(downloadEntity2);
            }
        }

        /* JADX INFO: renamed from: lambda$onResponse$1$com-stardima-ui-tools-ProgressSyncService$2, reason: not valid java name */
        /* synthetic */ void m1719lambda$onResponse$1$comstardimauitoolsProgressSyncService$2(int i, MediaRepository mediaRepository, DownloadEntity downloadEntity) {
            if (downloadEntity == null) {
                DownloadEntity downloadEntity2 = new DownloadEntity();
                downloadEntity2.setDownloadId(i * 99);
                downloadEntity2.setVideoId(Integer.valueOf(i));
                downloadEntity2.setEpisodeId(null);
                downloadEntity2.setStatus("completed");
                downloadEntity2.setFile(ProgressSyncService.this.findPhysicalFile(i, null));
                mediaRepository.saveDownload(downloadEntity2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String findPhysicalFile(int videoId, Integer episodeId) {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "stardima_Videos");
        if (!file.exists()) {
            file = this.context.getExternalFilesDir("stardima_Videos_Fallback");
        }
        File file2 = new File(file, (episodeId != null ? new StringBuilder("series_").append(videoId).append("_ep_").append(episodeId) : new StringBuilder("movie_").append(videoId)).append(".mp4").toString());
        if (file2.exists() && file2.length() > 0) {
            return file2.getAbsolutePath();
        }
        return "";
    }
}
