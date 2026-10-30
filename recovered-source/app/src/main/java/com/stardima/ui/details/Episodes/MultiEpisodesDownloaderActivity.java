package com.stardima.ui.details.Episodes;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.BatchDownloadAdapter;
import com.stardima.extractor.LinkExtractor;
import com.stardima.extractor.callback.ExtractorListener;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.util.ServerUtils;
import com.stardima.managers.AdsManager;
import com.stardima.managers.DownloadManage;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.managers.SubscriptionManager;
import com.stardima.models.Episode;
import com.stardima.models.Server;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.subscription.SubscriptionActivity;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.utils.ErrorMapper;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class MultiEpisodesDownloaderActivity extends BaseActivity implements BatchDownloadAdapter.OnStartDragListener {
    public static final String EXTRA_EPISODES_LIST = "episodes_list";
    public static final String EXTRA_SERIES_NAME = "series_name";
    public static final String EXTRA_VIDEO_DETAIL_RESPOND = "video_detail_response";
    public static final String EXTRA_VIDEO_ID = "video_id";
    private static final String KEY_GUEST_COUNT = "guest_download_count";
    private static final String KEY_GUEST_DATE = "guest_download_date";
    private static final int PERMISSION_REQUEST_CODE = 102;
    private BatchDownloadAdapter adapter;
    private List<Episode> allEpisodes;
    private VideoDetailResponse contentResponse;
    private View downloadBtn;
    private ExecutorService extractionExecutor;
    private ProgressBar globalProgress;
    private boolean isDownloading = false;
    private ItemTouchHelper itemTouchHelper;
    private LinkExtractor linkExtractor;
    private Handler mainHandler;
    private Runnable pendingPermissionAction;
    private TextView progressText;
    private RecyclerView recyclerView;
    private SecureSettingsManager secureSettings;
    private SubscriptionManager subscriptionManager;
    private int video_id;

    private interface PermissionCallback {
        void onAllowed();

        void onDenied(String message, boolean fatal);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multi_episodes_downloader);
        this.video_id = getIntent().getIntExtra("video_id", -1);
        this.secureSettings = SecureSettingsManager.getInstance(this);
        initViews();
        this.linkExtractor = LinkExtractor.getInstance(this);
        this.extractionExecutor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.subscriptionManager = new SubscriptionManager(this);
        if (getIntent().hasExtra("episodes_list")) {
            this.allEpisodes = (List) getIntent().getSerializableExtra("episodes_list");
            this.contentResponse = (VideoDetailResponse) getIntent().getSerializableExtra("video_detail_response");
            if (this.allEpisodes == null) {
                this.allEpisodes = new ArrayList();
            }
            setupRecyclerView();
            return;
        }
        finish();
    }

    private void initViews() {
        this.recyclerView = (RecyclerView) findViewById(R.id.serversRecyclerView);
        this.downloadBtn = findViewById(R.id.btn_download_season);
        this.globalProgress = (ProgressBar) findViewById(R.id.server_loading_progress);
        this.progressText = (TextView) findViewById(R.id.progress_text);
        ((TextView) findViewById(R.id.epetitle)).setText("ترتيب واختيار الحلقات");
        findViewById(R.id.exitbtn).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1290xc4b027c5(view);
            }
        });
        findViewById(R.id.next_button).setVisibility(4);
        findViewById(R.id.back_button).setVisibility(4);
        findViewById(R.id.error_layout).setVisibility(8);
        try {
            TextView textView = (TextView) this.downloadBtn.findViewById(R.id.btn_download_season).findViewById(R.id.btn_download_season_text);
            if (textView != null) {
                textView.setText("بدء التحميل");
            }
        } catch (Exception unused) {
        }
        this.downloadBtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1291x2edfafe4(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$0$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1290xc4b027c5(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initViews$1$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1291x2edfafe4(View view) {
        checkPermissionsAndStart();
    }

    private void setupRecyclerView() {
        this.adapter = new BatchDownloadAdapter(this);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setItemViewCacheSize(20);
        this.recyclerView.setAdapter(this.adapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity.1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isItemViewSwipeEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                return makeMovementFlags(3, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                MultiEpisodesDownloaderActivity.this.adapter.onItemMove(viewHolder.getAdapterPosition(), target.getAdapterPosition());
                return true;
            }
        });
        this.itemTouchHelper = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.recyclerView);
        this.adapter.setData(this.allEpisodes);
    }

    @Override // com.stardima.adapters.BatchDownloadAdapter.OnStartDragListener
    public void onStartDrag(RecyclerView.ViewHolder viewHolder) {
        this.itemTouchHelper.startDrag(viewHolder);
    }

    private void checkPermissionsAndStart() {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        }
        if (Build.VERSION.SDK_INT < 29 && ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (!arrayList.isEmpty()) {
            this.pendingPermissionAction = new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    startBatchExtraction();
                }
            };
            ActivityCompat.requestPermissions(this, (String[]) arrayList.toArray(new String[0]), 102);
        } else {
            startBatchExtraction();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        boolean z;
        Runnable runnable;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 102) {
            int length = grantResults.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                } else {
                    if (grantResults[i] != 0) {
                        z = false;
                        break;
                    }
                    i++;
                }
            }
            if (z && (runnable = this.pendingPermissionAction) != null) {
                runnable.run();
            } else if (!z) {
                Toast.makeText(this, ErrorMapper.getFriendlyError("يجب منح الصلاحيات للاستمرار"), 0).show();
            }
            this.pendingPermissionAction = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBatchExtraction() {
        final List<Episode> selectedEpisodes = this.adapter.getSelectedEpisodes();
        if (selectedEpisodes.isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("اختر حلقة واحدة على الأقل"), 0).show();
        } else if (this.contentResponse == null) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("بيانات المسلسل غير متوفرة"), 0).show();
        } else {
            if (this.isDownloading) {
                return;
            }
            executeWithAdCheck("ad_enable_download", new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    m1296x7fa5a08(selectedEpisodes);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$startBatchExtraction$2$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1296x7fa5a08(List list) {
        this.isDownloading = true;
        processBatch(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean canGuestDownload() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String string = this.secureSettings.getString(KEY_GUEST_DATE, "");
        int i = this.secureSettings.getInt("daily_download_limit", 40);
        if (!str.equals(string)) {
            this.secureSettings.putString(KEY_GUEST_DATE, str);
            this.secureSettings.putInt(KEY_GUEST_COUNT, 0);
            return true;
        }
        return this.secureSettings.getInt(KEY_GUEST_COUNT, 0) < i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void incrementGuestDownloadCount() {
        this.secureSettings.putInt(KEY_GUEST_COUNT, this.secureSettings.getInt(KEY_GUEST_COUNT, 0) + 1);
    }

    private void processBatch(final List<Episode> episodes) {
        this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                m1292x103ec99b();
            }
        });
        this.extractionExecutor.execute(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                m1294xe49dd9d9(episodes);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$processBatch$3$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1292x103ec99b() {
        this.globalProgress.setVisibility(0);
        TextView textView = this.progressText;
        if (textView != null) {
            textView.setVisibility(0);
            this.progressText.setText("جاري تهيئة معالجة الحلقات المحددة...");
        }
    }

    /* JADX INFO: renamed from: lambda$processBatch$5$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1294xe49dd9d9(List list) {
        boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(this);
        String string = this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null);
        boolean z = string == null || string.isEmpty();
        int size = list.size();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        int i = 0;
        while (i < list.size() && !atomicBoolean.get()) {
            Episode episode = (Episode) list.get(i);
            int i2 = i + 1;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(episode, i2, size, countDownLatch, atomicBoolean);
            boolean z2 = zIsUserSubscribed;
            AtomicBoolean atomicBoolean2 = atomicBoolean;
            int i3 = size;
            boolean z3 = z;
            checkEpisodePermission(episode, z2, z3, i2, i3, anonymousClass2);
            try {
                countDownLatch.await(20L, TimeUnit.SECONDS);
                Thread.sleep(1200L);
            } catch (Exception e) {
                Log.e("Batch", "Latch or sleep interrupted", e);
            }
            z = z3;
            size = i3;
            atomicBoolean = atomicBoolean2;
            zIsUserSubscribed = z2;
            i = i2;
        }
        final AtomicBoolean atomicBoolean3 = atomicBoolean;
        this.isDownloading = false;
        this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                m1293x7a6e51ba(atomicBoolean3);
            }
        });
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$2, reason: invalid class name */
    class AnonymousClass2 implements PermissionCallback {
        final /* synthetic */ int val$absoluteIndex;
        final /* synthetic */ Episode val$ep;
        final /* synthetic */ CountDownLatch val$episodeLatch;
        final /* synthetic */ AtomicBoolean val$stopBatch;
        final /* synthetic */ int val$totalEpisodesCount;

        AnonymousClass2(final Episode val$ep, final int val$absoluteIndex, final int val$totalEpisodesCount, final CountDownLatch val$episodeLatch, final AtomicBoolean val$stopBatch) {
            this.val$ep = val$ep;
            this.val$absoluteIndex = val$absoluteIndex;
            this.val$totalEpisodesCount = val$totalEpisodesCount;
            this.val$episodeLatch = val$episodeLatch;
            this.val$stopBatch = val$stopBatch;
        }

        @Override // com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity.PermissionCallback
        public void onAllowed() {
            Server serverFindBestServer = MultiEpisodesDownloaderActivity.this.findBestServer(this.val$ep);
            if (serverFindBestServer != null) {
                final String url = serverFindBestServer.getUrl();
                if (url != null) {
                    String lowerCase = serverFindBestServer.getLabel() != null ? serverFindBestServer.getLabel().toLowerCase() : "";
                    String lowerCase2 = serverFindBestServer.getType() != null ? serverFindBestServer.getType().toLowerCase() : "";
                    if (url.contains("worldnow.top") || lowerCase2.contains("backup") || lowerCase2.contains("direct") || lowerCase.contains("backup") || lowerCase.contains("direct") || !ServerUtils.isSupported(serverFindBestServer)) {
                        Handler handler = MultiEpisodesDownloaderActivity.this.mainHandler;
                        final Episode episode = this.val$ep;
                        final int i = this.val$absoluteIndex;
                        final int i2 = this.val$totalEpisodesCount;
                        final CountDownLatch countDownLatch = this.val$episodeLatch;
                        handler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$2$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                m1297xc9421268(url, episode, i, i2, countDownLatch);
                            }
                        });
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(url);
                MultiEpisodesDownloaderActivity.this.linkExtractor.extractLinksFromMultiple(arrayList, new AnonymousClass1());
                return;
            }
            this.val$episodeLatch.countDown();
        }

        /* JADX INFO: renamed from: lambda$onAllowed$0$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity$2, reason: not valid java name */
        /* synthetic */ void m1297xc9421268(String str, Episode episode, int i, int i2, CountDownLatch countDownLatch) {
            MultiEpisodesDownloaderActivity.this.startInternalDownload(str, episode, null);
            if (MultiEpisodesDownloaderActivity.this.progressText != null) {
                MultiEpisodesDownloaderActivity.this.progressText.setText(String.format(Locale.getDefault(), "تمت إضافة الحلقة %d من %d مباشرة للتحميل", Integer.valueOf(i), Integer.valueOf(i2)));
            }
            countDownLatch.countDown();
        }

        /* JADX INFO: renamed from: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$2$1, reason: invalid class name */
        class AnonymousClass1 implements ExtractorListener<List<List<ExtractorLink>>> {
            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onLoading() {
            }

            AnonymousClass1() {
            }

            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onSuccess(List<List<ExtractorLink>> batchResults) {
                final AnonymousClass1 anonymousClass1;
                if (batchResults == null || batchResults.isEmpty() || batchResults.get(0).isEmpty()) {
                    anonymousClass1 = this;
                } else {
                    final ExtractorLink bestQualityLink = MultiEpisodesDownloaderActivity.this.getBestQualityLink(batchResults.get(0));
                    Handler handler = MultiEpisodesDownloaderActivity.this.mainHandler;
                    final Episode episode = AnonymousClass2.this.val$ep;
                    final int i = AnonymousClass2.this.val$absoluteIndex;
                    final int i2 = AnonymousClass2.this.val$totalEpisodesCount;
                    anonymousClass1 = this;
                    handler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$2$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m1299x347c6a3a(bestQualityLink, episode, i, i2);
                        }
                    });
                }
                AnonymousClass2.this.val$episodeLatch.countDown();
            }

            /* JADX INFO: renamed from: lambda$onSuccess$0$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity$2$1, reason: not valid java name */
            /* synthetic */ void m1299x347c6a3a(ExtractorLink extractorLink, Episode episode, int i, int i2) {
                MultiEpisodesDownloaderActivity.this.startInternalDownload(extractorLink.getUrl(), episode, extractorLink);
                if (MultiEpisodesDownloaderActivity.this.progressText != null) {
                    MultiEpisodesDownloaderActivity.this.progressText.setText(String.format(Locale.getDefault(), "تم استخراج وإضافة الحلقة %d من %d بنجاح", Integer.valueOf(i), Integer.valueOf(i2)));
                }
            }

            @Override // com.stardima.extractor.callback.ExtractorListener
            public void onError(final String message) {
                Handler handler = MultiEpisodesDownloaderActivity.this.mainHandler;
                final int i = AnonymousClass2.this.val$absoluteIndex;
                handler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$2$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1298x1ddb1034(i, message);
                    }
                });
                AnonymousClass2.this.val$episodeLatch.countDown();
            }

            /* JADX INFO: renamed from: lambda$onError$1$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity$2$1, reason: not valid java name */
            /* synthetic */ void m1298x1ddb1034(int i, String str) {
                if (MultiEpisodesDownloaderActivity.this.progressText != null) {
                    MultiEpisodesDownloaderActivity.this.progressText.setText(String.format(Locale.getDefault(), "فشل استخراج روابط الحلقة %d: %s", Integer.valueOf(i), str));
                }
            }
        }

        @Override // com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity.PermissionCallback
        public void onDenied(String message, boolean fatal) {
            if (fatal) {
                this.val$stopBatch.set(true);
            }
            this.val$episodeLatch.countDown();
        }
    }

    /* JADX INFO: renamed from: lambda$processBatch$4$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1293x7a6e51ba(AtomicBoolean atomicBoolean) {
        this.globalProgress.setVisibility(8);
        TextView textView = this.progressText;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (atomicBoolean.get()) {
            return;
        }
        Toast.makeText(this, "تمت إضافة كافة الحلقات بنجاح إلى قائمة التحميل", 0).show();
    }

    private void checkEpisodePermission(Episode ep, boolean isVip, boolean isGuestMode, final int currentIndex, final int totalCount, PermissionCallback callback) {
        this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1288xd0c0bae1(currentIndex, totalCount);
            }
        });
        if (isVip) {
            callback.onAllowed();
            return;
        }
        if (isGuestMode) {
            if (canGuestDownload()) {
                incrementGuestDownloadCount();
                callback.onAllowed();
                return;
            } else {
                this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        showLimitDialog();
                    }
                });
                callback.onDenied("Guest limit reached", true);
                return;
            }
        }
        this.subscriptionManager.checkAndLogDownload(ep.getId(), this.video_id, new AnonymousClass3(callback));
    }

    /* JADX INFO: renamed from: lambda$checkEpisodePermission$6$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1288xd0c0bae1(int i, int i2) {
        TextView textView = this.progressText;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "جاري فحص الحلقة %d من %d...", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$3, reason: invalid class name */
    class AnonymousClass3 implements SubscriptionManager.OnDownloadCheckListener {
        final /* synthetic */ PermissionCallback val$callback;

        AnonymousClass3(final PermissionCallback val$callback) {
            this.val$callback = val$callback;
        }

        @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
        public void onAllowed(int remaining) {
            this.val$callback.onAllowed();
        }

        @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
        public void onDenied(final String message) {
            MultiEpisodesDownloaderActivity.this.mainHandler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    m1300x9702fcde(message);
                }
            });
            this.val$callback.onDenied(message, true);
        }

        /* JADX INFO: renamed from: lambda$onDenied$0$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity$3, reason: not valid java name */
        /* synthetic */ void m1300x9702fcde(String str) {
            Toast.makeText(MultiEpisodesDownloaderActivity.this, str, 1).show();
            MultiEpisodesDownloaderActivity.this.showLimitDialog();
        }

        @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
        public void onTokenExpired() {
            if (MultiEpisodesDownloaderActivity.this.canGuestDownload()) {
                MultiEpisodesDownloaderActivity.this.incrementGuestDownloadCount();
                this.val$callback.onAllowed();
            } else {
                Handler handler = MultiEpisodesDownloaderActivity.this.mainHandler;
                final MultiEpisodesDownloaderActivity multiEpisodesDownloaderActivity = MultiEpisodesDownloaderActivity.this;
                handler.post(new Runnable() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        multiEpisodesDownloaderActivity.showLimitDialog();
                    }
                });
                this.val$callback.onDenied("Guest limit reached", true);
            }
        }

        @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
        public void onError(String error) {
            this.val$callback.onDenied(ErrorMapper.getFriendlyError("Connection Error: " + error), false);
        }
    }

    private void executeWithAdCheck(String configKey, Runnable action) {
        boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(this);
        boolean z = this.secureSettings.getBoolean(configKey, false);
        if (!zIsUserSubscribed && z) {
            AdsManager.getInstance().showInterstitial(this, action);
        } else {
            action.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Server findBestServer(Episode ep) {
        if (ep.getServers() != null && !ep.getServers().isEmpty()) {
            if (SplashScreen.isUserSubscribed(this)) {
                for (Server server : ep.getServers()) {
                    String lowerCase = server.getLabel().toLowerCase();
                    if (lowerCase.contains("backup") || lowerCase.contains("direct") || lowerCase.contains("vip")) {
                        return server;
                    }
                }
                for (Server server2 : ep.getServers()) {
                    if (server2.getType().equalsIgnoreCase("mp4")) {
                        return server2;
                    }
                }
                return ep.getServers().get(0);
            }
            for (Server server3 : ep.getServers()) {
                String lowerCase2 = server3.getLabel().toLowerCase();
                if (!lowerCase2.contains("backup") && !lowerCase2.contains("direct") && !lowerCase2.contains("vip") && (ServerUtils.isSupported(server3) || server3.getType().equalsIgnoreCase("mp4"))) {
                    return server3;
                }
            }
            for (Server server4 : ep.getServers()) {
                String lowerCase3 = server4.getLabel().toLowerCase();
                if (!lowerCase3.contains("backup") && !lowerCase3.contains("direct")) {
                    return server4;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startInternalDownload(String url, Episode ep, ExtractorLink linkData) {
        Map<String, String> headers;
        if (linkData != null) {
            try {
                headers = linkData.getHeaders();
            } catch (Exception e) {
                Log.e("BatchDownloader", "Manager failed to queue download", e);
                return;
            }
        } else {
            headers = null;
        }
        DownloadManage.getInstance(this).startSeriesEpisodeDownload(url, headers, this.contentResponse, ep);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExtractorLink getBestQualityLink(List<ExtractorLink> links) {
        Collections.sort(links, new Comparator() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m1289x7e285e83((ExtractorLink) obj, (ExtractorLink) obj2);
            }
        });
        return links.get(0);
    }

    /* JADX INFO: renamed from: lambda$getBestQualityLink$7$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ int m1289x7e285e83(ExtractorLink extractorLink, ExtractorLink extractorLink2) {
        return getQualityScore(extractorLink2.getQuality()) - getQualityScore(extractorLink.getQuality());
    }

    private int getQualityScore(String quality) {
        if (quality == null) {
            return 0;
        }
        if (quality.contains("1080")) {
            return 4;
        }
        if (quality.contains("720")) {
            return 3;
        }
        if (quality.contains("480")) {
            return 2;
        }
        return quality.contains("360") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLimitDialog() {
        String str;
        if (this.secureSettings.getString(FirebaseAuthManager.KEY_TOKEN, null) == null) {
            str = "لقد تجاوزت الحد اليومي للتحميل المسموح به للزوار. يرجى تسجيل الدخول أو الاشتراك.";
        } else {
            str = "وصلت للحد اليومي للتحميل الخاص باشتراكك.";
        }
        new IOSDialog.Builder(this).setTitle("تنبيه").setMessage(str).setPositiveButton("ترقية / تسجيل دخول", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1295x5bbae395(dialogInterface, i);
            }
        }).setNegativeButton("إغلاق", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.MultiEpisodesDownloaderActivity$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showLimitDialog$8$com-stardima-ui-details-Episodes-MultiEpisodesDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m1295x5bbae395(DialogInterface dialogInterface, int i) {
        startActivity(new Intent(this, (Class<?>) SubscriptionActivity.class));
        dialogInterface.dismiss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ExecutorService executorService = this.extractionExecutor;
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}
