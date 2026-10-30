package com.stardima.managers;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.db.Entity.DownloadEntity;
import com.stardima.db.Entity.EpisodeEntity;
import com.stardima.db.Entity.SeasonEntity;
import com.stardima.db.Entity.VideoEntity;
import com.stardima.models.Episode;
import com.stardima.models.Server;
import com.stardima.repository.MediaRepository;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.tools.Utils;
import com.tonyodev.fetch2.AbstractFetchListener;
import com.tonyodev.fetch2.Download;
import com.tonyodev.fetch2.Error;
import com.tonyodev.fetch2.Fetch;
import com.tonyodev.fetch2.FetchConfiguration;
import com.tonyodev.fetch2.FetchListener;
import com.tonyodev.fetch2.NetworkType;
import com.tonyodev.fetch2.Priority;
import com.tonyodev.fetch2.Status;
import com.tonyodev.fetch2.util.FetchDefaults;
import com.tonyodev.fetch2core.DownloadBlock;
import com.tonyodev.fetch2core.Func;
import com.tonyodev.fetch2okhttp.OkHttpDownloader;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadManage {
    private static final int AUTO_RETRY_ATTEMPTS = 3;
    private static final int DEFAULT_BATCH_THROTTLE_MS = 800;
    private static final int DEFAULT_CONCURRENT_LIMIT = 2;
    private static final String KEY_BATCH_THROTTLE_MS = "batch_throttle_ms";
    private static final String KEY_CONCURRENT_LIMIT = "concurrent_limit";
    private static final String KEY_STORAGE_LOCATION = "storage_location";
    private static final String KEY_WIFI_ONLY = "wifi_only";
    public static final int LOCATION_INTERNAL = 0;
    public static final int LOCATION_SD_CARD = 1;
    private static final int MAX_CONCURRENT_LIMIT = 3;
    private static final String PREFS_NAME = "download_settings";
    private static final String TAG = "DownloadManage";
    private static volatile DownloadManage instance;
    private final Context context;
    private Fetch fetch;
    private final NotificationManagerCompat nmc;
    private final MediaRepository repository;
    private final SharedPreferences settingsPrefs;
    private final ExecutorService backgroundExecutor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final FetchListener fetchListener = new AbstractFetchListener() { // from class: com.stardima.managers.DownloadManage.3
        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onQueued(Download d, boolean b) {
            DownloadManage.this.update(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onProgress(Download d, long e, long s) {
            DownloadManage.this.update(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onCompleted(Download d) {
            DownloadManage.this.update(d);
            DownloadManage.this.scan(d);
            DownloadManage.this.stopForegroundServiceIfNeeded();
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onError(Download d, Error e, Throwable t) {
            DownloadManage.this.update(d);
            Log.e(DownloadManage.TAG, "Download error: " + e.toString() + " for " + d.getFile());
            d.getStatus();
            Status status = Status.FAILED;
            DownloadManage.this.stopForegroundServiceIfNeeded();
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onPaused(Download d) {
            DownloadManage.this.update(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onResumed(Download d) {
            DownloadManage.this.update(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onCancelled(Download d) {
            DownloadManage.this.cleanupDownloadData(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onRemoved(Download d) {
            DownloadManage.this.cleanupDownloadData(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onDeleted(Download d) {
            DownloadManage.this.cleanupDownloadData(d);
        }

        @Override // com.tonyodev.fetch2.AbstractFetchListener, com.tonyodev.fetch2.FetchListener
        public void onStarted(Download download, List<? extends DownloadBlock> list, int i) {
            DownloadManage.this.startForegroundServiceIfNeeded();
            DownloadManage.this.update(download);
        }
    };

    public static class BatchDownloadItem {
        public EpisodeEntity episode;
        public Map<String, String> headers;
        public String url;
        public VideoEntity video;
    }

    public interface BatchProgressCallback {
        void onProgress(int completed, int total, int failed, String message);
    }

    public interface Callback<T> {
        void onResult(T result);
    }

    public interface DownloadCheckCallback {
        void onResult(boolean isEnqueued);
    }

    static /* synthetic */ boolean lambda$getUnsafeOkHttpClient$0(String str, SSLSession sSLSession) {
        return true;
    }

    private DownloadManage(Context ctx) {
        Context applicationContext = ctx.getApplicationContext();
        this.context = applicationContext;
        this.nmc = NotificationManagerCompat.from(applicationContext);
        this.repository = new MediaRepository(applicationContext);
        this.settingsPrefs = applicationContext.getSharedPreferences(PREFS_NAME, 0);
        createNotificationChannel();
        configureFetch();
    }

    public static DownloadManage getInstance(Context ctx) {
        if (instance == null) {
            synchronized (DownloadManage.class) {
                if (instance == null) {
                    instance = new DownloadManage(ctx);
                }
            }
        }
        return instance;
    }

    private OkHttpClient getUnsafeOkHttpClient() {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.stardima.managers.DownloadManage.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            Dispatcher dispatcher = new Dispatcher();
            dispatcher.setMaxRequests(10);
            dispatcher.setMaxRequestsPerHost(4);
            ConnectionPool connectionPool = new ConnectionPool(5, 3L, TimeUnit.MINUTES);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.dispatcher(dispatcher);
            builder.connectionPool(connectionPool);
            builder.sslSocketFactory(socketFactory, (X509TrustManager) trustManagerArr[0]);
            builder.hostnameVerifier(new HostnameVerifier() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda15
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return DownloadManage.lambda$getUnsafeOkHttpClient$0(str, sSLSession);
                }
            });
            builder.addInterceptor(new Interceptor() { // from class: com.stardima.managers.DownloadManage.2
                @Override // okhttp3.Interceptor
                public Response intercept(Interceptor.Chain chain) throws IOException {
                    Request request = chain.request();
                    Response responseProceed = chain.proceed(request);
                    int i = 0;
                    while (true) {
                        if ((responseProceed.code() != 429 && responseProceed.code() != 503 && responseProceed.code() != 502) || i >= 4) {
                            break;
                        }
                        i++;
                        responseProceed.close();
                        try {
                            Thread.sleep(((long) i) * C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                            responseProceed = chain.proceed(request);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    return responseProceed;
                }
            });
            builder.connectTimeout(45L, TimeUnit.SECONDS).readTimeout(90L, TimeUnit.MINUTES).writeTimeout(90L, TimeUnit.MINUTES).retryOnConnectionFailure(true);
            return builder.build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void configureFetch() {
        int i = this.settingsPrefs.getInt(KEY_CONCURRENT_LIMIT, 2);
        if (i > 3) {
            i = 3;
        }
        if (i < 1) {
            i = 1;
        }
        FetchConfiguration fetchConfigurationBuild = new FetchConfiguration.Builder(this.context).setDownloadConcurrentLimit(i).setHttpDownloader(new OkHttpDownloader(getUnsafeOkHttpClient())).setNamespace(FetchDefaults.DEFAULT_INSTANCE_NAMESPACE).enableAutoStart(true).enableRetryOnNetworkGain(true).setAutoRetryMaxAttempts(3).build();
        Fetch fetch = this.fetch;
        if (fetch != null && !fetch.isClosed()) {
            this.fetch.close();
        }
        Fetch companion = Fetch.Impl.getInstance(fetchConfigurationBuild);
        this.fetch = companion;
        companion.addListener(this.fetchListener);
    }

    public void addBatchDownloads(final List<BatchDownloadItem> items, final BatchProgressCallback callback) {
        if (items.isEmpty()) {
            return;
        }
        startForegroundServiceIfNeeded();
        final int i = this.settingsPrefs.getInt(KEY_BATCH_THROTTLE_MS, DEFAULT_BATCH_THROTTLE_MS);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        this.backgroundExecutor.execute(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                m1069lambda$addBatchDownloads$6$comstardimamanagersDownloadManage(items, i, atomicInteger, callback, atomicInteger2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$addBatchDownloads$6$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1069lambda$addBatchDownloads$6$comstardimamanagersDownloadManage(List list, int i, AtomicInteger atomicInteger, BatchProgressCallback batchProgressCallback, AtomicInteger atomicInteger2) {
        int i2 = 0;
        while (i2 < list.size()) {
            final BatchDownloadItem batchDownloadItem = (BatchDownloadItem) list.get(i2);
            final int size = list.size();
            final AtomicInteger atomicInteger3 = atomicInteger;
            final BatchProgressCallback batchProgressCallback2 = batchProgressCallback;
            final AtomicInteger atomicInteger4 = atomicInteger2;
            if (i2 > 0) {
                try {
                    Thread.sleep(i);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (checkExistingDownloadSync(batchDownloadItem.video.getVideoId(), batchDownloadItem.episode != null ? Integer.valueOf(batchDownloadItem.episode.getEpisodeId()) : null)) {
                atomicInteger.incrementAndGet();
                if (batchProgressCallback != null) {
                    this.mainHandler.post(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            m1064lambda$addBatchDownloads$1$comstardimamanagersDownloadManage(batchProgressCallback2, atomicInteger3, size, atomicInteger4, batchDownloadItem);
                        }
                    });
                } else {
                }
            } else {
                File fileGenerateUniqueFile = generateUniqueFile(batchDownloadItem.video, batchDownloadItem.episode);
                if (fileGenerateUniqueFile == null) {
                    atomicInteger4.incrementAndGet();
                } else {
                    com.tonyodev.fetch2.Request request = new com.tonyodev.fetch2.Request(sanitizeUrl(batchDownloadItem.url), fileGenerateUniqueFile.getAbsolutePath());
                    request.setPriority(Priority.NORMAL);
                    request.setNetworkType(isWifiOnlyMode() ? NetworkType.WIFI_ONLY : NetworkType.ALL);
                    request.setTag(String.valueOf(batchDownloadItem.episode != null ? batchDownloadItem.episode.getEpisodeId() : batchDownloadItem.video.getVideoId()));
                    request.setAutoRetryMaxAttempts(3);
                    if (batchDownloadItem.headers != null && !batchDownloadItem.headers.isEmpty()) {
                        for (Map.Entry<String, String> entry : batchDownloadItem.headers.entrySet()) {
                            request.addHeader(entry.getKey(), entry.getValue());
                        }
                    }
                    Fetch fetch = this.fetch;
                    Func<com.tonyodev.fetch2.Request> func = new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda4
                        @Override // com.tonyodev.fetch2core.Func
                        public final void call(Object obj) {
                            m1066lambda$addBatchDownloads$3$comstardimamanagersDownloadManage(batchDownloadItem, atomicInteger3, batchProgressCallback2, size, atomicInteger4, (com.tonyodev.fetch2.Request) obj);
                        }
                    };
                    Func<Error> func2 = new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda5
                        @Override // com.tonyodev.fetch2core.Func
                        public final void call(Object obj) {
                            m1068lambda$addBatchDownloads$5$comstardimamanagersDownloadManage(atomicInteger4, batchProgressCallback2, atomicInteger3, size, batchDownloadItem, (Error) obj);
                        }
                    };
                    fetch.enqueue(request, func, func2);
                }
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: lambda$addBatchDownloads$1$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1064lambda$addBatchDownloads$1$comstardimamanagersDownloadManage(BatchProgressCallback batchProgressCallback, AtomicInteger atomicInteger, int i, AtomicInteger atomicInteger2, BatchDownloadItem batchDownloadItem) {
        batchProgressCallback.onProgress(atomicInteger.get(), i, atomicInteger2.get(), "Already exists: " + getDisplayName(batchDownloadItem));
    }

    /* JADX INFO: renamed from: lambda$addBatchDownloads$3$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1066lambda$addBatchDownloads$3$comstardimamanagersDownloadManage(final BatchDownloadItem batchDownloadItem, AtomicInteger atomicInteger, final BatchProgressCallback batchProgressCallback, int i, AtomicInteger atomicInteger2, com.tonyodev.fetch2.Request request) {
        final AtomicInteger atomicInteger3;
        final int i2;
        final AtomicInteger atomicInteger4;
        DownloadEntity downloadEntity = new DownloadEntity();
        downloadEntity.setDownloadId(request.getId());
        downloadEntity.setUrl(request.getUrl());
        downloadEntity.setFile(request.getFile());
        downloadEntity.setStatus(Status.QUEUED.name());
        downloadEntity.setProgress(0);
        downloadEntity.setVideoId(Integer.valueOf(batchDownloadItem.video.getVideoId()));
        if (batchDownloadItem.episode != null) {
            downloadEntity.setEpisodeId(Integer.valueOf(batchDownloadItem.episode.getEpisodeId()));
        }
        this.repository.saveDownload(downloadEntity);
        atomicInteger.incrementAndGet();
        if (batchProgressCallback != null) {
            atomicInteger3 = atomicInteger;
            i2 = i;
            atomicInteger4 = atomicInteger2;
            this.mainHandler.post(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    m1065lambda$addBatchDownloads$2$comstardimamanagersDownloadManage(batchProgressCallback, atomicInteger3, i2, atomicInteger4, batchDownloadItem);
                }
            });
        } else {
            atomicInteger3 = atomicInteger;
            i2 = i;
            atomicInteger4 = atomicInteger2;
        }
        if (atomicInteger3.get() + atomicInteger4.get() >= i2) {
            postToast("تمت إضافة " + atomicInteger3.get() + " من " + i2 + " إلى قائمة التحميل");
        }
    }

    /* JADX INFO: renamed from: lambda$addBatchDownloads$2$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1065lambda$addBatchDownloads$2$comstardimamanagersDownloadManage(BatchProgressCallback batchProgressCallback, AtomicInteger atomicInteger, int i, AtomicInteger atomicInteger2, BatchDownloadItem batchDownloadItem) {
        batchProgressCallback.onProgress(atomicInteger.get(), i, atomicInteger2.get(), "Queued: " + getDisplayName(batchDownloadItem));
    }

    /* JADX INFO: renamed from: lambda$addBatchDownloads$5$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1068lambda$addBatchDownloads$5$comstardimamanagersDownloadManage(final AtomicInteger atomicInteger, final BatchProgressCallback batchProgressCallback, final AtomicInteger atomicInteger2, final int i, final BatchDownloadItem batchDownloadItem, Error error) {
        atomicInteger.incrementAndGet();
        Log.e(TAG, "Batch enqueue failed: " + error.getValue());
        if (batchProgressCallback != null) {
            this.mainHandler.post(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    m1067lambda$addBatchDownloads$4$comstardimamanagersDownloadManage(batchProgressCallback, atomicInteger2, i, atomicInteger, batchDownloadItem);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$addBatchDownloads$4$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1067lambda$addBatchDownloads$4$comstardimamanagersDownloadManage(BatchProgressCallback batchProgressCallback, AtomicInteger atomicInteger, int i, AtomicInteger atomicInteger2, BatchDownloadItem batchDownloadItem) {
        batchProgressCallback.onProgress(atomicInteger.get(), i, atomicInteger2.get(), "Failed: " + getDisplayName(batchDownloadItem));
    }

    public void restartFailedDownloads(final int seriesId) {
        this.fetch.getDownloadsWithStatus(Status.FAILED, new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda12
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                m1073x394810f3(seriesId, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$restartFailedDownloads$7$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1073x394810f3(int i, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Download download = (Download) it.next();
            DownloadEntity downloadById = this.repository.getDownloadById(download.getId());
            if (downloadById != null && downloadById.getVideoId().intValue() == i) {
                this.fetch.retry(download.getId());
                i2++;
            }
        }
        postToast("تمت إعادة محاولة " + i2 + " تحميل فاشل");
    }

    public void restartAllFailedDownloads() {
        this.fetch.getDownloadsWithStatus(Status.FAILED, new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda8
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                m1072x24b56daf((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$restartAllFailedDownloads$8$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1072x24b56daf(List list) {
        if (list == null || list.isEmpty()) {
            postToast("لا توجد تحميلات فاشلة لإعادة المحاولة");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.fetch.retry(((Download) it.next()).getId());
        }
        postToast("جاري إعادة محاولة " + list.size() + " تحميل...");
    }

    public void pauseAllDownloads() {
        this.fetch.pauseAll();
    }

    public void resumeAllDownloads() {
        this.fetch.resumeAll();
        startForegroundServiceIfNeeded();
    }

    public void getActiveDownloadCount(final Callback<Integer> callback) {
        this.fetch.getDownloadsWithStatus(Arrays.asList(Status.DOWNLOADING, Status.QUEUED), new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda0
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                List list = (List) obj;
                callback.onResult(Integer.valueOf(list != null ? list.size() : 0));
            }
        });
    }

    public void addDownload(String url, Map<String, String> headers, VideoEntity video, SeasonEntity season, EpisodeEntity episode) {
        ArrayList arrayList = new ArrayList();
        BatchDownloadItem batchDownloadItem = new BatchDownloadItem();
        batchDownloadItem.url = url;
        batchDownloadItem.headers = headers;
        batchDownloadItem.video = video;
        batchDownloadItem.episode = episode;
        arrayList.add(batchDownloadItem);
        addBatchDownloads(arrayList, null);
    }

    private boolean checkExistingDownloadSync(int videoId, Integer episodeId) {
        DownloadEntity downloadForVideoSync = this.repository.getDownloadForVideoSync(videoId, episodeId);
        return downloadForVideoSync != null && new File(downloadForVideoSync.getFile()).exists();
    }

    private String getDisplayName(BatchDownloadItem item) {
        if (item.episode != null) {
            return item.video.getVideoName() + " - EP" + item.episode.getEpisodeNumber();
        }
        return item.video.getVideoName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update(final Download d) {
        if (d == null) {
            return;
        }
        this.backgroundExecutor.execute(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                m1077lambda$update$10$comstardimamanagersDownloadManage(d);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$update$10$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1077lambda$update$10$comstardimamanagersDownloadManage(Download download) {
        DownloadEntity downloadById = this.repository.getDownloadById(download.getId());
        if (downloadById != null) {
            downloadById.setProgress(download.getProgress());
            downloadById.setStatus(download.getStatus().name());
            downloadById.setDownloadedBytes(download.getDownloaded());
            downloadById.setTotalBytes(download.getTotal());
            this.repository.saveDownload(downloadById);
        }
        updateNotification(download);
    }

    private void updateNotification(Download d) {
        if (Build.VERSION.SDK_INT < 33 || ActivityCompat.checkSelfPermission(this.context, "android.permission.POST_NOTIFICATIONS") == 0) {
            Intent intent = new Intent(this.context, (Class<?>) MainActivity.class);
            intent.putExtra("open_fragment", "downloads");
            intent.setFlags(335544320);
            NotificationCompat.Builder onlyAlertOnce = new NotificationCompat.Builder(this.context, "stardima_CHANNEL").setSmallIcon(R.drawable.download).setContentTitle(Utils.limitString(getDisplayNameForDownload(d), 35)).setContentIntent(PendingIntent.getActivity(this.context, 0, intent, 201326592)).setOnlyAlertOnce(true);
            int i = AnonymousClass4.$SwitchMap$com$tonyodev$fetch2$Status[d.getStatus().ordinal()];
            if (i == 1) {
                onlyAlertOnce.setContentText(d.getProgress() + "% • " + Utils.SpeedCal(d.getDownloadedBytesPerSecond()) + " • " + formatEta(d.getEtaInMilliSeconds())).setProgress(100, d.getProgress(), false).setOngoing(true);
            } else if (i == 2) {
                onlyAlertOnce.setContentText("في الانتظار...").setProgress(100, 0, true).setOngoing(true);
            } else if (i == 3) {
                onlyAlertOnce.setContentText("✓ تم التحميل بنجاح").setProgress(0, 0, false).setOngoing(false).setAutoCancel(true);
            } else if (i == 4) {
                onlyAlertOnce.setContentText("⏸ متوقف مؤقتاً").setProgress(100, d.getProgress(), false).setOngoing(false);
            } else if (i == 5) {
                onlyAlertOnce.setContentText("✗ فشل. اضغط لإعادة المحاولة").setProgress(0, 0, false).setOngoing(false).setAutoCancel(true);
            } else {
                this.nmc.cancel(d.getId());
                return;
            }
            this.nmc.notify(d.getId(), onlyAlertOnce.build());
        }
    }

    /* JADX INFO: renamed from: com.stardima.managers.DownloadManage$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$tonyodev$fetch2$Status;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$com$tonyodev$fetch2$Status = iArr;
            try {
                iArr[Status.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tonyodev$fetch2$Status[Status.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tonyodev$fetch2$Status[Status.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tonyodev$fetch2$Status[Status.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tonyodev$fetch2$Status[Status.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private String formatEta(long etaMs) {
        if (etaMs <= 0) {
            return "جاري الحساب...";
        }
        long j = etaMs / 1000;
        if (j < 60) {
            return j + "ث";
        }
        long j2 = j / 60;
        if (j2 < 60) {
            return j2 + "د";
        }
        return (j2 / 60) + "س " + (j2 % 60) + "د";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startForegroundServiceIfNeeded() {
        try {
            this.context.startForegroundService(new Intent(this.context, (Class<?>) DownloadForegroundService.class));
        } catch (Exception e) {
            Log.e(TAG, "Failed to start foreground service", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopForegroundServiceIfNeeded() {
        this.fetch.getDownloadsWithStatus(Arrays.asList(Status.DOWNLOADING, Status.QUEUED), new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda6
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                m1076x87942943((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$stopForegroundServiceIfNeeded$11$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1076x87942943(List list) {
        if (list == null || list.isEmpty()) {
            try {
                this.context.stopService(new Intent(this.context, (Class<?>) DownloadForegroundService.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void retryDownload(int fetchDownloadId) {
        this.fetch.retry(fetchDownloadId);
        postToast("تتم إعادة محاولة التحميل...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanupDownloadData(final Download download) {
        this.backgroundExecutor.execute(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                m1070x77ef1356(download);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$cleanupDownloadData$12$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1070x77ef1356(Download download) {
        DownloadEntity downloadById = this.repository.getDownloadById(download.getId());
        if (downloadById != null) {
            this.repository.deleteDownload(downloadById);
        }
        this.nmc.cancel(download.getId());
        stopForegroundServiceIfNeeded();
    }

    private File generateUniqueFile(VideoEntity video, EpisodeEntity episode) {
        String str;
        File downloadDirectory = getDownloadDirectory();
        if (downloadDirectory == null) {
            return null;
        }
        if (episode != null) {
            str = String.format("series_%d_ep_%d.mp4", Integer.valueOf(video.getVideoId()), Integer.valueOf(episode.getEpisodeId()));
        } else {
            str = String.format("movie_%d.mp4", Integer.valueOf(video.getVideoId()));
        }
        return new File(downloadDirectory, str);
    }

    public void setConcurrentDownloads(int limit) {
        if (limit < 1) {
            limit = 1;
        }
        if (limit > 3) {
            limit = 3;
        }
        this.fetch.setDownloadConcurrentLimit(limit);
        this.settingsPrefs.edit().putInt(KEY_CONCURRENT_LIMIT, limit).apply();
    }

    public void setBatchThrottleMs(int ms) {
        if (ms < 100) {
            ms = 100;
        }
        this.settingsPrefs.edit().putInt(KEY_BATCH_THROTTLE_MS, ms).apply();
    }

    public void setWifiOnlyMode(boolean isWifiOnly) {
        this.settingsPrefs.edit().putBoolean(KEY_WIFI_ONLY, isWifiOnly).apply();
    }

    public boolean isWifiOnlyMode() {
        return this.settingsPrefs.getBoolean(KEY_WIFI_ONLY, false);
    }

    public void setStorageLocation(int location) {
        this.settingsPrefs.edit().putInt(KEY_STORAGE_LOCATION, location).apply();
    }

    public int getStorageLocation() {
        return this.settingsPrefs.getInt(KEY_STORAGE_LOCATION, 0);
    }

    private void createNotificationChannel() {
        ((NotificationManager) this.context.getSystemService("notification")).createNotificationChannel(new NotificationChannel("stardima_CHANNEL", "stardima Downloads", 2));
    }

    private File getDownloadDirectory() {
        File externalStorageDirectory;
        if (Build.VERSION.SDK_INT >= 29) {
            externalStorageDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        } else {
            externalStorageDirectory = Environment.getExternalStorageDirectory();
        }
        File file = new File(externalStorageDirectory, "stardima_Videos");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            return file;
        }
        File externalFilesDir = this.context.getExternalFilesDir("stardima_Videos_Fallback");
        postToast("تحذير: فشل الوصول إلى التخزين العام، يتم التحميل إلى التخزين الخاص للتطبيق.");
        return externalFilesDir;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scan(Download d) {
        if (Build.VERSION.SDK_INT < 29) {
            MediaScannerConnection.scanFile(this.context, new String[]{d.getFile()}, new String[]{MimeTypes.VIDEO_MP4}, null);
        }
    }

    private void postToast(final String msg) {
        this.mainHandler.post(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                m1071lambda$postToast$13$comstardimamanagersDownloadManage(msg);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$postToast$13$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1071lambda$postToast$13$comstardimamanagersDownloadManage(String str) {
        Toast.makeText(this.context, str, 0).show();
    }

    public Fetch getFetch() {
        return this.fetch;
    }

    public MediaRepository getRepository() {
        return this.repository;
    }

    private String sanitizeUrl(String rawUrl) {
        try {
            URL url = new URL(URLDecoder.decode(rawUrl, "UTF-8"));
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toASCIIString();
        } catch (Exception e) {
            Log.e(TAG, "URL Sanitization failed for: " + rawUrl, e);
            return rawUrl.replace(" ", "%20");
        }
    }

    public void startSeriesEpisodeDownload(final String videoUrl, final Map<String, String> headers, final VideoDetailResponse seriesDetails, final Episode episode) {
        this.backgroundExecutor.execute(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m1075x9acf5c2(seriesDetails, episode, videoUrl, headers);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startSeriesEpisodeDownload$14$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1075x9acf5c2(VideoDetailResponse videoDetailResponse, Episode episode, String str, Map map) {
        VideoEntity videoEntity = new VideoEntity();
        videoEntity.setVideoId(videoDetailResponse.getId());
        videoEntity.setVideoType("series");
        videoEntity.setVideoName(videoDetailResponse.getTitle());
        videoEntity.setVideoPoster(videoDetailResponse.getPosterUrl());
        videoEntity.setDescription(videoDetailResponse.getDescription());
        this.repository.insertVideo(videoEntity);
        SeasonEntity seasonEntity = new SeasonEntity();
        seasonEntity.setSeasonId(episode.getSeasonId());
        seasonEntity.setSeriesId(videoEntity.getVideoId());
        try {
            seasonEntity.setSeasonNumber(Integer.parseInt(episode.getSeason_number()));
        } catch (NumberFormatException unused) {
            seasonEntity.setSeasonNumber(1);
        }
        this.repository.insertSeason(seasonEntity);
        EpisodeEntity episodeEntity = new EpisodeEntity();
        episodeEntity.setEpisodeId(episode.getId());
        episodeEntity.setSeasonId(seasonEntity.getSeasonId());
        episodeEntity.setEpisodeNumber(episode.getEpisodeNumber());
        episodeEntity.setEpisodeName(episode.getTitle());
        this.repository.insertEpisode(episodeEntity);
        addDownload(str, map, videoEntity, seasonEntity, episodeEntity);
    }

    public void startMovieDownload(final String videoUrl, final Map<String, String> headers, final VideoDetailResponse movieDetails) {
        this.backgroundExecutor.execute(new Runnable() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                m1074xb8f0c10d(movieDetails, videoUrl, headers);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startMovieDownload$15$com-stardima-managers-DownloadManage, reason: not valid java name */
    /* synthetic */ void m1074xb8f0c10d(VideoDetailResponse videoDetailResponse, String str, Map map) {
        VideoEntity videoEntity = new VideoEntity();
        videoEntity.setVideoId(videoDetailResponse.getId());
        videoEntity.setVideoType("movie");
        videoEntity.setVideoName(videoDetailResponse.getTitle());
        videoEntity.setVideoPoster(videoDetailResponse.getPosterUrl());
        videoEntity.setDescription(videoDetailResponse.getDescription());
        this.repository.insertVideo(videoEntity);
        addDownload(str, map, videoEntity, null, null);
    }

    public String findServerUrlForQuality(List<Server> servers, String preferredQuality) {
        if (servers == null || servers.isEmpty()) {
            return null;
        }
        ArrayList<Server> arrayList = new ArrayList();
        for (Server server : servers) {
            if ("backup".equalsIgnoreCase(server.getType())) {
                arrayList.add(server);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        for (Server server2 : arrayList) {
            if (preferredQuality.equalsIgnoreCase(server2.getLabel())) {
                return server2.getUrl();
            }
        }
        for (Server server3 : arrayList) {
            if (server3.getLabel() != null && server3.getLabel().contains(preferredQuality)) {
                return server3.getUrl();
            }
        }
        return ((Server) arrayList.get(0)).getUrl();
    }

    public Set<String> getAvailableQualities(List<Episode> episodes) {
        HashSet hashSet = new HashSet();
        if (episodes != null) {
            for (Episode episode : episodes) {
                if (episode.getServers() != null) {
                    for (Server server : episode.getServers()) {
                        if ("backup".equalsIgnoreCase(server.getType()) && server.getLabel() != null && !server.getLabel().isEmpty()) {
                            hashSet.add(server.getLabel());
                        }
                    }
                }
            }
        }
        return hashSet;
    }

    public void isDownloadEnqueued(int episodeId, final DownloadCheckCallback callback) {
        final List listAsList = Arrays.asList(Status.DOWNLOADING, Status.QUEUED, Status.PAUSED, Status.COMPLETED);
        this.fetch.getDownloadsByTag(String.valueOf(episodeId), new Func() { // from class: com.stardima.managers.DownloadManage$$ExternalSyntheticLambda9
            @Override // com.tonyodev.fetch2core.Func
            public final void call(Object obj) {
                DownloadManage.lambda$isDownloadEnqueued$16(callback, listAsList, (List) obj);
            }
        });
    }

    static /* synthetic */ void lambda$isDownloadEnqueued$16(DownloadCheckCallback downloadCheckCallback, List list, List list2) {
        boolean z = false;
        if (list2 == null || list2.isEmpty()) {
            downloadCheckCallback.onResult(false);
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (list.contains(((Download) it.next()).getStatus())) {
                z = true;
                break;
            }
        }
        downloadCheckCallback.onResult(z);
    }

    private String getDisplayNameForDownload(Download download) {
        VideoEntity videoById;
        EpisodeEntity episodeById;
        DownloadEntity downloadById = this.repository.getDownloadById(download.getId());
        if (downloadById != null && (videoById = this.repository.getVideoById(downloadById.getVideoId().intValue())) != null) {
            if (downloadById.getEpisodeId() != null && (episodeById = this.repository.getEpisodeById(downloadById.getEpisodeId().intValue())) != null) {
                return String.format("%s - ح%d", videoById.getVideoName(), Integer.valueOf(episodeById.getEpisodeNumber()));
            }
            return videoById.getVideoName();
        }
        return new File(download.getFile()).getName().replace(".mp4", "");
    }
}
