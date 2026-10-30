package com.stardima.ui.details.Episodes;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import com.google.android.material.card.MaterialCardView;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.ServersAdapter;
import com.stardima.extractor.LinkExtractor;
import com.stardima.extractor.callback.ExtractorCallback;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.util.ServerUtils;
import com.stardima.managers.AdsManager;
import com.stardima.managers.DownloadManage;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.managers.SubscriptionManager;
import com.stardima.managers.TraceManager;
import com.stardima.models.Episode;
import com.stardima.models.Server;
import com.stardima.repository.ProgressRepository;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.details.ContentViewModel;
import com.stardima.ui.details.ServersManager;
import com.stardima.ui.more.BuyCoinActivity;
import com.stardima.ui.subscription.SubscriptionActivity;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.ui.tools.ErrorDialog;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.ui.tools.ProgressSyncService;
import com.stardima.ui.watchparty.InviteUsersDialog;
import com.stardima.utils.ErrorMapper;
import com.stardima.utils.PlayerManager;
import java.lang.reflect.InvocationTargetException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class SingleEpisodeActivity extends BaseActivity {
    public static final String EXTRA_EPISODES_LIST = "episodes_list";
    public static final String EXTRA_INITIAL_POSITION = "initial_position";
    public static final String EXTRA_SERIES_ID = "series_id";
    public static final String EXTRA_SERIES_TITLE = "series_title";
    public static final String EXTRA_VIDEO_DETAIL_RESPOND = "video_detail_response";
    public static final String EXTRA_VIDEO_TYPE = "video_type";
    private static final String MSG_DOWNLOAD_LOGIN = "⬇️ التحميل يتطلب تسجيل دخول\n\nسجّل دخولك مجاناً لتحميل من هذا السيرفر.";
    private static final String MSG_DOWNLOAD_VIP_BACKUP = "🔒 سيرفر VIP حصري\n\nتحميل السيرفر الاحتياطي متاح فقط للمشتركين. اشترك الآن!";
    private static final String MSG_LOGIN_REQUIRED = "🔐 سجّل دخولك أولاً\n\nالمشاهدة والتحميل متاحان للأعضاء المسجلين فقط. أنشئ حساباً الآن واستمتع!";
    private static final String MSG_VIP_REQUIRED = "👑 اشتراك VIP مطلوب!\n\nهذا السيرفر حصري للمشتركين الذهبيين. قم بالترقية لفتح جميع المزايا.";
    public static final int PERMISSION_REQUEST_CODE = 101;
    private static final String TAG = "WEZEE_INTENT_DEBUG";
    private List<Episode> allEpisodes;
    private LinearLayout backButton;
    private MaterialCardView btnDownloadSeason;
    private MaterialCardView btnOpenRoom;
    private VideoDetailResponse contentResponse;
    private ContentViewModel contentViewModel;
    private int currentPosition;
    private VideoDetailResponse downloadContextContent;
    private Episode downloadContextEpisode;
    private int epeid;
    private ProgressBar episodeProgressBar;
    private TextView episodeTitleTextView;
    private MaterialCardView episode_control_card;
    private ErrorDialog errorDialog;
    private LinearLayout errorLayout;
    private TextView errorTextView;
    private LinearLayout exitButton;
    private LinkExtractor linkExtractor;
    private LinearLayout mainProgressContainer;
    private Server myserver;
    private LinearLayout nextButton;
    private Runnable pendingPermissionAction;
    private ProgressRepository progressRepository;
    private LinearLayout reloadButton;
    private SeasonBatchLoader seasonBatchLoader;
    private SecureSettingsManager secureSettingsManager;
    private int seriesId;
    private String seriesTitle;
    private TextView series_title_header;
    private ProgressBar serverLoadingProgress;
    private ServersAdapter serversAdapter;
    private RecyclerView serversRecyclerView;
    private SubscriptionManager subManager;
    private TextView tvCurrentTime;
    private TextView tvTotalDuration;
    private TextView tvWatchedStatus;
    private String videoType;
    private final String KEY_TOKEN_STR = CryptoManager.decrypt("c5nWziVd2BySDip8Y2jEuA==");
    private final String KEY_AD_NAV = CryptoManager.decrypt("pxvb8blaiEBIUUU4rpJy/A==");
    private final String KEY_AD_DL = CryptoManager.decrypt("MvnmwxjqEXwCTrLQd78VMN0NnGgxQgMkCF/QTJBFSYg=");
    private final String KEY_AD_WATCH = CryptoManager.decrypt("/OrUU8Lc3rOwOadJtDp9Vw==");
    private final String KEY_PLAYER_PKG = CryptoManager.decrypt("Lg7cClvMwgA+FrgU3Yq3Hg==");
    private final String TARGET_SYSTEM = CryptoManager.decrypt("HJ31IxUHabK4ZwcCowrXmA==");
    private final String TARGET_ADM = CryptoManager.decrypt("kMwrZ9M27ONzqhQS1dyXlQ==");
    private final String TARGET_1DM = CryptoManager.decrypt("CSND8bROePEaqN6C+jmZVhiFYFTPiPVwrvRydzN4wA4=");
    private final String KEY_GUEST_COUNT = CryptoManager.decrypt("tivy1x5RWrfu/1hKB3afdu+V54ocelmFHmdbBzXv+N8=");
    private final String KEY_GUEST_DATE = CryptoManager.decrypt("yI9pbYCXxGxh1pYQ+0tNrNvqwJ2XF2mzdRc7rrUpkP4=");
    private final String MSG_PREP = CryptoManager.decrypt("LYbLtanHzqpBsf+2lkp+3X4TRb3vFNI10lAfNa3p9hZVIm8s1D4djNsdP5MmRV+r");
    private final String MSG_NO_EPS = CryptoManager.decrypt("Z7mdFosTavi/xaWQ7+rpDCwR37ywV2Vf2XzkJdXoK+y1zzniqD2oRxqm2c09cUhzvKe0c3dp78XNYcIgokHX6w==");
    private final String MSG_ERR_FETCH = CryptoManager.decrypt("rYpmWEJACT93N6e0voPEkizdHywYJOAyOwx7RzjwdcjYyODhOeO7Jo6sSqkEq0EMDXbDTrH25C78JXVEWTR86Q==");
    private final String MSG_PERM = CryptoManager.decrypt("1CCgi9lQFmKV+4ITJpWF6yjV91c3Xeh4vKEimiQS8dpCTxiQ3LAC9jJ/j5A7zkojzCbXbMYmpbfdm2CENd/dhg==");
    private final String MSG_CHECK_SUB = CryptoManager.decrypt("0l8OQC3Kkslxvg79Qq/yz/vNYnxzX4Ko8ZLjSpl7JozLq5uddf7x39GGnOrKQexi");
    private final String MSG_VIP_ONLY = CryptoManager.decrypt("sVFyVQVTiqDz8dhNBQ4beSXxPXjNFRwPh7n2YtboGgO8ZCaRWxVh+GZA7s2y30hEgH+B8DLQxlj7geDmJxGmvA==");
    private final String MSG_EXTRACT_FAIL = CryptoManager.decrypt("IkZXEL5udpzN/325DrStRJn0qbYMsmjb/QfWyfUHbScI3HpUmMjJl8d4iVidecNN");
    private final String MSG_NO_LINKS = CryptoManager.decrypt("LMnaGP+DePB3SLrPn9SuKkkE1Ftj/15uPk34ZnjEREbaqFwDloupvwlYAd7WFAqV2Ygm0A+JlFxdERf4rK4kkQ==");
    private final String MSG_ADDED_LIST = CryptoManager.decrypt("e+tpAKP51H/oaUaf5TRSx2YymO6GiJsTW+vu7E/fs+rNP/XhRzIPFmIPam3eD7hS");
    private final String MSG_MISSING_PLAYER = CryptoManager.decrypt("lBuvt9EsiMuT1pLaDlx4ZTtBzm2VR9WAGiSoGJeJy//WVCSdxz9SnHXagzozIz7N");
    private final String MSG_LIMIT_REACHED = CryptoManager.decrypt("HjC4TM0/NzideQ3NwG5pFilP4SpUY3dRowuS6ocnONc2tsQfW+hwxcZ//d4+6VLxajRxrAEk5Rb1Dbjd60R6yA==");
    private final String MSG_SERVER_VIP = CryptoManager.decrypt("KbyVZx3a0W7zlmHw8vi4b84DtU4wbjoVrfLEV0KsteKgu4Ijnz1o4SWtGYY5Fjl8KNYnkoliGn2VKTMcMAgZFQ==");
    private final String TITLE_VIP_TRIAL = CryptoManager.decrypt("yS4bn83A3WYtbZA5DCcMKYd9h3kqXHrVGikouTjIvN8=");
    private final String MSG_VIP_TRIAL = CryptoManager.decrypt("JANm2LvoX778y0q5ur9Rhnlfq23SzRWpUlwrxs+PzxoQRunICRvWK6DpUSZpv83IdmH6/ZlYx1HexH4CzTKy6A==");
    private final String TITLE_DL_METHOD = CryptoManager.decrypt("bLYtrH1nrhVnl63K5LC7SiKPbIr5YfVMWE5JYEFAZBUPKgCATGBaHldHiczZbxrF");

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_episode);
        this.secureSettingsManager = SecureSettingsManager.getInstance(this);
        this.contentViewModel = (ContentViewModel) new ViewModelProvider(this).get(ContentViewModel.class);
        this.progressRepository = new ProgressRepository(this);
        this.linkExtractor = LinkExtractor.getInstance(this);
        this.seasonBatchLoader = new SeasonBatchLoader(this.contentViewModel);
        this.subManager = new SubscriptionManager(this);
        new ServersManager(this);
        initViews();
        getIntentData();
        setupRecyclerView();
        setupClickListeners();
        observeViewModel();
        List<Episode> list = this.allEpisodes;
        if (list != null && !list.isEmpty()) {
            this.contentResponse = (VideoDetailResponse) getIntent().getSerializableExtra("video_detail_response");
            loadEpisodeServers(this.currentPosition);
        } else {
            finish();
        }
    }

    private void initViews() {
        this.series_title_header = (TextView) findViewById(R.id.series_title_header);
        this.episodeTitleTextView = (TextView) findViewById(R.id.epetitle);
        this.episode_control_card = (MaterialCardView) findViewById(R.id.episode_control_card);
        this.backButton = (LinearLayout) findViewById(R.id.back_button);
        this.nextButton = (LinearLayout) findViewById(R.id.next_button);
        this.exitButton = (LinearLayout) findViewById(R.id.exitbtn);
        this.serversRecyclerView = (RecyclerView) findViewById(R.id.serversRecyclerView);
        this.serverLoadingProgress = (ProgressBar) findViewById(R.id.server_loading_progress);
        this.errorLayout = (LinearLayout) findViewById(R.id.error_layout);
        this.errorTextView = (TextView) findViewById(R.id.error_message);
        this.reloadButton = (LinearLayout) findViewById(R.id.reload_button);
        this.btnDownloadSeason = (MaterialCardView) findViewById(R.id.btn_download_season);
        this.btnOpenRoom = (MaterialCardView) findViewById(R.id.btn_open_room);
        this.mainProgressContainer = (LinearLayout) findViewById(R.id.mainprorgress);
        this.episodeProgressBar = (ProgressBar) findViewById(R.id.episode_progress_bar);
        this.tvCurrentTime = (TextView) findViewById(R.id.tv_current_time);
        this.tvTotalDuration = (TextView) findViewById(R.id.tv_total_duration);
        this.tvWatchedStatus = (TextView) findViewById(R.id.tv_watched_status);
        this.errorDialog = new ErrorDialog(this);
    }

    private void getIntentData() {
        if (getIntent().hasExtra("episodes_list")) {
            this.allEpisodes = (List) getIntent().getSerializableExtra("episodes_list");
            this.currentPosition = getIntent().getIntExtra(EXTRA_INITIAL_POSITION, 0);
            this.seriesTitle = getIntent().getStringExtra(EXTRA_SERIES_TITLE);
            this.seriesId = getIntent().getIntExtra(EXTRA_SERIES_ID, 0);
            this.videoType = getIntent().getStringExtra(EXTRA_VIDEO_TYPE);
            if (this.allEpisodes == null) {
                this.allEpisodes = new ArrayList();
                this.currentPosition = 0;
            }
        }
    }

    @Override // com.stardima.ui.BaseActivity
    protected int getVideoId() {
        return this.seriesId;
    }

    @Override // com.stardima.ui.BaseActivity
    protected int getEpisodeId() {
        int i;
        List<Episode> list = this.allEpisodes;
        if (list != null && !list.isEmpty() && (i = this.currentPosition) >= 0 && i < this.allEpisodes.size()) {
            return this.allEpisodes.get(this.currentPosition).getId();
        }
        return this.epeid;
    }

    private void setupClickListeners() {
        final boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(this);
        this.btnOpenRoom.setVisibility(0);
        this.btnOpenRoom.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1325x6154f15c(zIsUserSubscribed, view);
            }
        });
        final boolean z = getUserToken() != null;
        this.exitButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1326x628b443b(view);
            }
        });
        this.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1328x64f7e9f9(view);
            }
        });
        this.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1330x67648fb7(view);
            }
        });
        this.reloadButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1331x689ae296(view);
            }
        });
        this.errorDialog.setOnReloadClickListener(new ErrorDialog.OnReloadClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda10
            @Override // com.stardima.ui.tools.ErrorDialog.OnReloadClickListener
            public final void onReloadClick() {
                m1332x69d13575();
            }
        });
        if ("movie".equalsIgnoreCase(this.videoType)) {
            this.btnDownloadSeason.setVisibility(8);
            this.episode_control_card.setVisibility(8);
        } else {
            this.btnDownloadSeason.setVisibility(0);
            this.btnDownloadSeason.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1334x6c3ddb33(z, zIsUserSubscribed, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$0$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1325x6154f15c(boolean z, View view) {
        if (getUserToken() == null) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
            return;
        }
        boolean zIsWezeeShow = SplashScreen.isWezeeShow(this);
        String wezeePackage = SplashScreen.getWezeePackage(this);
        Episode episode = this.allEpisodes.get(this.currentPosition);
        if (!zIsWezeeShow || wezeePackage == null || wezeePackage.trim().isEmpty()) {
            if (!z) {
                showNotsuubDialog("هذه الميزة حصرية للمشتركين. اشترك الآن للاستمتاع بالمشاهدة الجماعية مع أصدقائك!");
                return;
            }
            Server server = this.myserver;
            if (server != null) {
                openWatchPartyInvite(server);
                return;
            } else {
                MyApp.getInstance().showCustomToast("يتم تجهيز السيرفر انتظر رجاء", R.drawable.ic_airplay_ios);
                return;
            }
        }
        Server server2 = this.myserver;
        if (server2 == null) {
            MyApp.getInstance().showCustomToast("يتم تجهيز السيرفر انتظر رجاء", R.drawable.ic_airplay_ios);
            return;
        }
        try {
            String url = server2.getUrl();
            String str = "movie".equalsIgnoreCase(this.videoType) ? this.seriesTitle : this.seriesTitle + " S" + episode.getSeason_number() + " E" + episode.getEpisodeNumber();
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("*/*");
            intent.setPackage(wezeePackage);
            intent.putExtra("android.intent.extra.TEXT", url);
            intent.putExtra("url", url);
            intent.putExtra("title", str);
            intent.putExtra("show_link", false);
            intent.addFlags(268435456);
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
                return;
            }
        } catch (Exception e) {
            Log.e("SingleEpisode", "Error sharing to Wezee", e);
        }
        try {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + wezeePackage));
            intent2.addFlags(268435456);
            startActivity(intent2);
        } catch (Exception unused) {
            Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + wezeePackage));
            intent3.addFlags(268435456);
            startActivity(intent3);
        }
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$1$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1326x628b443b(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$3$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1328x64f7e9f9(View view) {
        execAd(this.KEY_AD_NAV, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                m1327x63c1971a();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$2$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1327x63c1971a() {
        int i = this.currentPosition;
        if (i > 0) {
            int i2 = i - 1;
            this.currentPosition = i2;
            loadEpisodeServers(i2);
        }
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$5$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1330x67648fb7(View view) {
        execAd(this.KEY_AD_NAV, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m1329x662e3cd8();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$4$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1329x662e3cd8() {
        if (this.currentPosition < this.allEpisodes.size() - 1) {
            int i = this.currentPosition + 1;
            this.currentPosition = i;
            loadEpisodeServers(i);
        }
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$6$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1331x689ae296(View view) {
        this.errorLayout.setVisibility(8);
        loadEpisodeServers(this.currentPosition);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$7$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1332x69d13575() {
        loadEpisodeServers(this.currentPosition);
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$9$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1334x6c3ddb33(boolean z, boolean z2, View view) {
        if (!z) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else if (z2) {
            execAd(this.KEY_AD_DL, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    m1333x6b078854();
                }
            });
        } else {
            showNotsuubDialog(this.MSG_VIP_ONLY);
        }
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$8$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1333x6b078854() {
        checkAndRequestPermissions(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                startBatchLoadingProcess();
            }
        });
    }

    private void execAd(String configKey, Runnable action) {
        boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(this);
        boolean z = this.secureSettingsManager.getBoolean(configKey, false);
        if (zIsUserSubscribed) {
            action.run();
        } else if (z) {
            AdsManager.getInstance().showInterstitial(this, action);
        } else {
            action.run();
        }
    }

    private void checkAndRequestPermissions(Runnable onSuccess) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        }
        if (Build.VERSION.SDK_INT < 29 && ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (!arrayList.isEmpty()) {
            this.pendingPermissionAction = onSuccess;
            ActivityCompat.requestPermissions(this, (String[]) arrayList.toArray(new String[0]), 101);
        } else {
            onSuccess.run();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        boolean z;
        Runnable runnable;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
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
                Toast.makeText(this, ErrorMapper.getFriendlyError(this.MSG_PERM), 0).show();
            }
            this.pendingPermissionAction = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBatchLoadingProcess() {
        this.errorDialog.show(this.MSG_PREP, R.drawable.bakery);
        this.seasonBatchLoader.loadServersForEpisodes(this.allEpisodes, new SeasonBatchLoader.BatchLoadCallback() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity.1
            @Override // com.stardima.ui.details.Episodes.SeasonBatchLoader.BatchLoadCallback
            public void onProgress(int loaded, int total) {
            }

            @Override // com.stardima.ui.details.Episodes.SeasonBatchLoader.BatchLoadCallback
            public void onComplete(List<Episode> episodesWithServers) {
                if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                    return;
                }
                SingleEpisodeActivity.this.errorDialog.hide();
                List listFilterAndSortEpisodes = SingleEpisodeActivity.this.filterAndSortEpisodes(episodesWithServers);
                if (listFilterAndSortEpisodes.isEmpty()) {
                    SingleEpisodeActivity singleEpisodeActivity = SingleEpisodeActivity.this;
                    Toast.makeText(singleEpisodeActivity, ErrorMapper.getFriendlyError(singleEpisodeActivity.MSG_NO_EPS), 0).show();
                    return;
                }
                Intent intent = new Intent(SingleEpisodeActivity.this, (Class<?>) MultiEpisodesDownloaderActivity.class);
                intent.putExtra("episodes_list", (ArrayList) listFilterAndSortEpisodes);
                intent.putExtra(MultiEpisodesDownloaderActivity.EXTRA_SERIES_NAME, SingleEpisodeActivity.this.seriesTitle);
                intent.putExtra("video_id", SingleEpisodeActivity.this.seriesId);
                intent.putExtra("video_detail_response", SingleEpisodeActivity.this.contentResponse);
                SingleEpisodeActivity.this.startActivity(intent);
            }

            @Override // com.stardima.ui.details.Episodes.SeasonBatchLoader.BatchLoadCallback
            public void onError(String error) {
                if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                    return;
                }
                SingleEpisodeActivity.this.errorDialog.hide();
                SingleEpisodeActivity singleEpisodeActivity = SingleEpisodeActivity.this;
                Toast.makeText(singleEpisodeActivity, ErrorMapper.getFriendlyError(singleEpisodeActivity.MSG_ERR_FETCH), 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Episode> filterAndSortEpisodes(List<Episode> episodes) {
        ArrayList arrayList = new ArrayList();
        for (Episode episode : episodes) {
            if (episode.getServers() != null && !episode.getServers().isEmpty()) {
                Collections.sort(episode.getServers(), new Comparator() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda4
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return SingleEpisodeActivity.lambda$filterAndSortEpisodes$10((Server) obj, (Server) obj2);
                    }
                });
                arrayList.add(episode);
            }
        }
        return arrayList;
    }

    static /* synthetic */ int lambda$filterAndSortEpisodes$10(Server server, Server server2) {
        String lowerCase = server.getLabel().toLowerCase();
        String lowerCase2 = server2.getLabel().toLowerCase();
        boolean z = lowerCase.contains("uq") || lowerCase.contains("backup");
        boolean z2 = lowerCase2.contains("uq") || lowerCase2.contains("backup");
        if (!z || z2) {
            return (z || !z2) ? 0 : 1;
        }
        return -1;
    }

    private void setupRecyclerView() {
        final boolean zIsOpenDirectWatch = SplashScreen.isOpenDirectWatch(this);
        final boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(this);
        final boolean z = getUserToken() != null;
        ServersAdapter serversAdapter = new ServersAdapter(new ServersAdapter.OnServerClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda24
            @Override // com.stardima.adapters.ServersAdapter.OnServerClickListener
            public final void onServerClick(Server server, int i) {
                m1340x4f0ce33a(z, zIsUserSubscribed, zIsOpenDirectWatch, server, i);
            }
        }, zIsOpenDirectWatch);
        this.serversAdapter = serversAdapter;
        serversAdapter.setAuthState(z, zIsUserSubscribed);
        this.serversRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.serversRecyclerView.setItemViewCacheSize(10);
        this.serversRecyclerView.setAdapter(this.serversAdapter);
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$16$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1340x4f0ce33a(boolean z, boolean z2, boolean z3, final Server server, int i) {
        boolean zIsBackupServer = ServerUtils.isBackupServer(server);
        if (i == 0) {
            if (!zIsBackupServer) {
                execAd(this.KEY_AD_WATCH, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1336x4a3397be(server);
                    }
                });
                return;
            }
            if (!z) {
                showAuthDialog(MSG_LOGIN_REQUIRED, true);
                return;
            } else if (z2 || z3) {
                execAd(this.KEY_AD_WATCH, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda22
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1336x4a3397be(server);
                    }
                });
                return;
            } else {
                showAuthDialog(MSG_VIP_REQUIRED, false);
                return;
            }
        }
        if (i == 1) {
            if (!z) {
                showAuthDialog(MSG_DOWNLOAD_LOGIN, true);
                return;
            } else if (zIsBackupServer && !z2) {
                showAuthDialog(MSG_DOWNLOAD_VIP_BACKUP, false);
                return;
            } else {
                vDC(server.getEpisodeId(), this.seriesId, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda29
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1339x4dd6905b(server);
                    }
                });
                return;
            }
        }
        if (i != 2) {
            return;
        }
        if (!z) {
            showAuthDialog(MSG_LOGIN_REQUIRED, true);
        } else if (z2) {
            openWatchPartyInvite(server);
        } else {
            showAuthDialog(MSG_VIP_REQUIRED, false);
        }
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$15$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1339x4dd6905b(final Server server) {
        checkAndRequestPermissions(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1338x4ca03d7c(server);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$13$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1337x4b69ea9d(Server server) {
        showSingleDownloadDialog(this.allEpisodes.get(this.currentPosition), this.contentResponse, server);
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$14$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1338x4ca03d7c(final Server server) {
        execAd(this.KEY_AD_DL, new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                m1337x4b69ea9d(server);
            }
        });
    }

    private void openWatchPartyInvite(Server server) {
        if (getUserToken() == null) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else {
            new InviteUsersDialog(this, null, this.seriesId, this.allEpisodes.get(this.currentPosition).getId(), server.getUrl(), this.seriesTitle).show();
        }
    }

    private void vDC(int epeid, int videoid, final Runnable onSuccess) {
        if (SplashScreen.isUserSubscribed(this)) {
            onSuccess.run();
            return;
        }
        String userToken = getUserToken();
        if (userToken == null || userToken.isEmpty()) {
            if (cG()) {
                onSuccess.run();
                return;
            } else {
                showDailyLimitDialog();
                return;
            }
        }
        this.errorDialog.show(this.MSG_CHECK_SUB, R.drawable.bakery);
        this.subManager.checkAndLogDownload(epeid, videoid, new SubscriptionManager.OnDownloadCheckListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity.2
            @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
            public void onAllowed(int remaining) {
                if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                    return;
                }
                SingleEpisodeActivity.this.errorDialog.hide();
                onSuccess.run();
            }

            @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
            public void onDenied(String message) {
                if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                    return;
                }
                SingleEpisodeActivity.this.errorDialog.hide();
                SingleEpisodeActivity.this.showDailyLimitDialog();
            }

            @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
            public void onTokenExpired() {
                if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                    return;
                }
                SingleEpisodeActivity.this.errorDialog.hide();
                if (SingleEpisodeActivity.this.cG()) {
                    onSuccess.run();
                } else {
                    SingleEpisodeActivity.this.showDailyLimitDialog();
                }
            }

            @Override // com.stardima.managers.SubscriptionManager.OnDownloadCheckListener
            public void onError(String error) {
                if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                    return;
                }
                SingleEpisodeActivity.this.errorDialog.hide();
                Toast.makeText(SingleEpisodeActivity.this, ErrorMapper.getFriendlyError(error), 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDestroyedOrFinishing() {
        return isFinishing() || isDestroyed();
    }

    private void showSingleDownloadDialog(final Episode episode, final VideoDetailResponse content, final Server server) {
        Log.d(TAG, "=== showSingleDownloadDialog START ===");
        Log.d(TAG, "Server: " + (server != null ? server.getLabel() + " | " + server.getUrl() : "NULL"));
        boolean zIsWezeeShow = SplashScreen.isWezeeShow(this);
        final String wezeePackage = SplashScreen.getWezeePackage(this);
        Log.d(TAG, "Wezee enabled: " + zIsWezeeShow + ", Target Package: " + wezeePackage);
        IOSDialog.Builder message = new IOSDialog.Builder(this).setTitle(this.TITLE_DL_METHOD).setMessage("كيف تريد تحميل هذه الحلقة؟");
        if (server.getLabel() != null && server.getLabel().toLowerCase().contains("backup")) {
            message.setPositiveButton("تحميل داخلي", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda14
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1344x8d9f1cc7(episode, content, server, dialogInterface, i);
                }
            });
            if (zIsWezeeShow) {
                message.setNeutralButton("Wezee (أسرع)", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda15
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        m1345x8ed56fa6(wezeePackage, episode, content, server, dialogInterface, i);
                    }
                });
            }
        } else {
            message.setNeutralButton("ADM", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda16
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1346x900bc285(episode, content, server, dialogInterface, i);
                }
            }).setNegativeButton("1DM", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda17
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1347xaab6e1af(episode, content, server, dialogInterface, i);
                }
            }).setPositiveButton("تحميل داخلي", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda18
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1348xabed348e(episode, content, server, dialogInterface, i);
                }
            });
            if (zIsWezeeShow) {
                message.setNeutralButton("Wezee (أسرع)", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda19
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        m1349xad23876d(wezeePackage, episode, content, server, dialogInterface, i);
                    }
                });
            }
        }
        message.show();
    }

    /* JADX INFO: renamed from: lambda$showSingleDownloadDialog$17$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1344x8d9f1cc7(Episode episode, VideoDetailResponse videoDetailResponse, Server server, DialogInterface dialogInterface, int i) {
        pDC(this.TARGET_SYSTEM, episode, videoDetailResponse, server);
    }

    /* JADX INFO: renamed from: lambda$showSingleDownloadDialog$18$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1345x8ed56fa6(String str, Episode episode, VideoDetailResponse videoDetailResponse, Server server, DialogInterface dialogInterface, int i) {
        Log.d(TAG, "User clicked Wezee (Backup)");
        pDC(str, episode, videoDetailResponse, server);
    }

    /* JADX INFO: renamed from: lambda$showSingleDownloadDialog$19$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1346x900bc285(Episode episode, VideoDetailResponse videoDetailResponse, Server server, DialogInterface dialogInterface, int i) {
        pDC(this.TARGET_ADM, episode, videoDetailResponse, server);
    }

    /* JADX INFO: renamed from: lambda$showSingleDownloadDialog$20$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1347xaab6e1af(Episode episode, VideoDetailResponse videoDetailResponse, Server server, DialogInterface dialogInterface, int i) {
        pDC(this.TARGET_1DM, episode, videoDetailResponse, server);
    }

    /* JADX INFO: renamed from: lambda$showSingleDownloadDialog$21$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1348xabed348e(Episode episode, VideoDetailResponse videoDetailResponse, Server server, DialogInterface dialogInterface, int i) {
        pDC(this.TARGET_SYSTEM, episode, videoDetailResponse, server);
    }

    /* JADX INFO: renamed from: lambda$showSingleDownloadDialog$22$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1349xad23876d(String str, Episode episode, VideoDetailResponse videoDetailResponse, Server server, DialogInterface dialogInterface, int i) {
        Log.d(TAG, "User clicked Wezee button");
        pDC(str, episode, videoDetailResponse, server);
    }

    private void pDC(String target, Episode episode, VideoDetailResponse content, Server server) {
        Log.d(TAG, "pDC called with target: " + target);
        iGD();
        sE(target, episode, content, server);
    }

    private void sE(String target, Episode episode, VideoDetailResponse content, Server server) {
        String url = server != null ? server.getUrl() : null;
        this.downloadContextEpisode = episode;
        this.downloadContextContent = content;
        String strCleanUrl = cleanUrl(url);
        Log.d(TAG, "sE: rawUrl=" + url + " | unwrappedUrl=" + strCleanUrl + " | target=" + target);
        if (server != null) {
            try {
                server.setUrl(strCleanUrl);
            } catch (Exception unused) {
            }
        }
        String wezeePackage = SplashScreen.getWezeePackage(this);
        if (target != null && target.equals(wezeePackage)) {
            Log.d(TAG, "sE: Target IS Wezee! Bypassing link extractor and sending directly.");
            fD(target, new ExtractorLink("wezee", "wezee", strCleanUrl, "Direct", null));
        } else if (ServerUtils.isSupported(server)) {
            Log.d(TAG, "sE: Starting standard extraction for " + target);
            this.linkExtractor.extractLinks(strCleanUrl, new AnonymousClass3(target));
        } else {
            Log.d(TAG, "sE: Server not supported for extraction, sending backup link");
            fD(target, new ExtractorLink("backup", "backup", url, "Direct", null));
        }
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.Episodes.SingleEpisodeActivity$3, reason: invalid class name */
    class AnonymousClass3 implements ExtractorCallback {
        final /* synthetic */ String val$target;

        AnonymousClass3(final String val$target) {
            this.val$target = val$target;
        }

        /* JADX INFO: renamed from: lambda$onLoading$0$com-stardima-ui-details-Episodes-SingleEpisodeActivity$3, reason: not valid java name */
        /* synthetic */ void m1353x8849ca2() {
            if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                return;
            }
            SingleEpisodeActivity.this.showExtractionLoading(true);
        }

        @Override // com.stardima.extractor.callback.ExtractorCallback
        public void onLoading() {
            SingleEpisodeActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    m1353x8849ca2();
                }
            });
        }

        @Override // com.stardima.extractor.callback.ExtractorCallback
        public void onSuccess(final List<ExtractorLink> links) {
            SingleEpisodeActivity singleEpisodeActivity = SingleEpisodeActivity.this;
            final String str = this.val$target;
            singleEpisodeActivity.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$3$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    m1354xf3edac9a(links, str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSuccess$1$com-stardima-ui-details-Episodes-SingleEpisodeActivity$3, reason: not valid java name */
        /* synthetic */ void m1354xf3edac9a(List list, String str) {
            if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                return;
            }
            SingleEpisodeActivity.this.showExtractionLoading(false);
            if (list == null || list.isEmpty()) {
                Log.w(SingleEpisodeActivity.TAG, "Extraction success but links list is empty");
                SingleEpisodeActivity singleEpisodeActivity = SingleEpisodeActivity.this;
                singleEpisodeActivity.showExtractionError(singleEpisodeActivity.MSG_EXTRACT_FAIL);
            } else {
                Log.d(SingleEpisodeActivity.TAG, "Extraction success: found " + list.size() + " links");
                if (list.size() > 1) {
                    SingleEpisodeActivity.this.showQualitySelectionDialog(list, true, str);
                } else {
                    SingleEpisodeActivity.this.fD(str, (ExtractorLink) list.get(0));
                }
            }
        }

        @Override // com.stardima.extractor.callback.ExtractorCallback
        public void onError(final String msg) {
            SingleEpisodeActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1352x6569f994(msg);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onError$2$com-stardima-ui-details-Episodes-SingleEpisodeActivity$3, reason: not valid java name */
        /* synthetic */ void m1352x6569f994(String str) {
            if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                return;
            }
            Log.e(SingleEpisodeActivity.TAG, "Extraction error: " + str);
            SingleEpisodeActivity.this.showExtractionLoading(false);
            SingleEpisodeActivity.this.showExtractionError(ErrorMapper.getFriendlyError(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fD(String target, ExtractorLink link) {
        ErrorDialog errorDialog = this.errorDialog;
        if (errorDialog != null) {
            errorDialog.hide();
        }
        String strSU = sU(link != null ? link.getUrl() : null);
        Log.d(TAG, "fD: target=" + target + ", safeUrl=" + strSU);
        if (this.TARGET_SYSTEM.equals(target)) {
            try {
                if ("movie".equalsIgnoreCase(this.videoType)) {
                    DownloadManage.getInstance(this).startMovieDownload(strSU, link.getHeaders(), this.downloadContextContent);
                } else {
                    DownloadManage.getInstance(this).startSeriesEpisodeDownload(strSU, link.getHeaders(), this.downloadContextContent, this.downloadContextEpisode);
                }
                Toast.makeText(this, ErrorMapper.getFriendlyError(this.MSG_ADDED_LIST), 0).show();
            } catch (Exception e) {
                Log.e(TAG, "fD System download error", e);
                Toast.makeText(this, ErrorMapper.getFriendlyError(this.MSG_EXTRACT_FAIL), 0).show();
            }
        } else {
            lED(target, new ExtractorLink(link.getName(), link.getName(), strSU, link.getQuality(), link.getHeaders()));
        }
        this.downloadContextEpisode = null;
        this.downloadContextContent = null;
    }

    private String sU(String urlString) {
        if (urlString == null) {
            return null;
        }
        try {
            return urlString.trim().replace(" ", "%20").replace("[", "%5B").replace("]", "%5D");
        } catch (Exception unused) {
            return urlString;
        }
    }

    private void lED(String packageName, ExtractorLink link) {
        String str;
        VideoDetailResponse videoDetailResponse;
        Log.d(TAG, "=== lED (Launch External Downloader) START ===");
        Log.d(TAG, "Target Package: " + packageName);
        Log.d(TAG, "Link URL: " + (link != null ? link.getUrl() : "NULL"));
        if (packageName == null || packageName.trim().isEmpty()) {
            Log.e(TAG, "ERROR: Target package name is null or empty!");
            Toast.makeText(this, "خطأ: اسم الحزمة غير محدد", 0).show();
            return;
        }
        boolean z = packageName.equals(SplashScreen.getWezeePackage(this)) || "cc.wezee".equals(packageName);
        try {
            getPackageManager().getPackageInfo(packageName, 0);
            Log.i(TAG, "✅ Package " + packageName + " IS installed on device.");
            try {
                if ("movie".equalsIgnoreCase(this.videoType) && this.downloadContextContent != null) {
                    str = this.downloadContextContent.getTitle() + ".mp4";
                } else if (this.downloadContextEpisode != null && (videoDetailResponse = this.downloadContextContent) != null) {
                    str = String.format("%s - S%sE%s (%s)%s", videoDetailResponse.getTitle(), this.downloadContextEpisode.getSeason_number(), Integer.valueOf(this.downloadContextEpisode.getEpisodeNumber()), link.getQuality(), ".mp4");
                } else {
                    str = "video.mp4";
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (link != null && link.getUrl() != null) {
                    intent.setData(Uri.parse(link.getUrl()));
                }
                intent.setPackage(packageName);
                intent.addFlags(1);
                intent.addFlags(268435456);
                if (this.TARGET_ADM.equals(packageName)) {
                    intent.setComponent(new ComponentName(packageName, CryptoManager.decrypt("oE2N2Uo6MKZMCmBSsqNXhxg8DMhlndfB2pkwwg9WIrE=")));
                    intent.putExtra(CryptoManager.decrypt("8wLi4Lse4VuieTXtrBfVUVSutAp/JXm3NLtCD2tKG4k="), str);
                } else if (packageName.contains("idm")) {
                    intent.putExtra(CryptoManager.decrypt("bun/yKtNQjZfH8LM1GkYGQ=="), str);
                }
                intent.putExtra("secure_uri", true);
                if (z) {
                    intent.putExtra("url", link != null ? link.getUrl() : "");
                    intent.putExtra("show_link", false);
                    intent.putExtra("title", str);
                    intent.putExtra("action", "download");
                }
                if (link != null && link.getHeaders() != null) {
                    Bundle bundle = new Bundle();
                    for (Map.Entry<String, String> entry : link.getHeaders().entrySet()) {
                        bundle.putString(entry.getKey(), entry.getValue());
                    }
                    intent.putExtra("android.media.intent.extra.HTTP_HEADERS", bundle);
                    intent.putExtra("headers", bundle);
                }
                if (intent.resolveActivity(getPackageManager()) == null) {
                    Log.w(TAG, "⚠️ No Activity matched ACTION_VIEW with URI! Trying explicit MainActivity...");
                    intent.setClassName(packageName, packageName + ".MainActivity");
                }
                startActivity(intent);
                Log.i(TAG, "✅ startActivity completed successfully!");
            } catch (ActivityNotFoundException e) {
                Log.e(TAG, "❌ ActivityNotFoundException", e);
                if (z) {
                    showWezeeInstallDialog(packageName);
                } else {
                    Toast.makeText(this, ErrorMapper.getFriendlyError(this.MSG_MISSING_PLAYER), 0).show();
                }
            } catch (Exception e2) {
                Log.e(TAG, "❌ Unexpected Exception in lED", e2);
                Toast.makeText(this, ErrorMapper.getFriendlyError(this.MSG_MISSING_PLAYER), 0).show();
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "❌ Package " + packageName + " is NOT installed (or hidden by Android 11+ queries restriction)!");
            if (z) {
                showWezeeInstallDialog(packageName);
            } else {
                Toast.makeText(this, "تطبيق التحميل غير مثبت على جهازك", 0).show();
            }
        }
    }

    private void showWezeeInstallDialog(String packageName) {
        if (packageName == null || packageName.trim().isEmpty()) {
            packageName = "cc.wezee";
        }
        final String resolvedPackageName = packageName;
        new AlertDialog.Builder(this).setTitle("تطبيق Wezee غير متوفر 🚀").setMessage("تطبيق Wezee غير مثبت على جهازك.\n يُرجى تحميل التطبيق من متجر Google Play أو من موقعنا الرسمي.").setPositiveButton("Google Play", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1350xb14752cb(resolvedPackageName, dialogInterface, i);
            }
        }).setNeutralButton("الموقع الرسمي", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda21
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1351xb27da5aa(dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda23
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).show();
    }

    /* JADX INFO: renamed from: lambda$showWezeeInstallDialog$23$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1350xb14752cb(String str, DialogInterface dialogInterface, int i) {
        openPlayStore(str);
    }

    /* JADX INFO: renamed from: lambda$showWezeeInstallDialog$24$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1351xb27da5aa(DialogInterface dialogInterface, int i) {
        openWebsite("https://www.wezee.cc");
    }

    private void openPlayStore(String packageName) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
            intent.addFlags(268435456);
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            openWebsite("https://play.google.com/store/apps/details?id=" + packageName);
        }
    }

    private void openWebsite(String url) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            startActivity(intent);
        } catch (Exception e) {
            Log.e(TAG, "Failed to open URL: " + url, e);
            Toast.makeText(this, "تعذر فتح المتصفح", 0).show();
        }
    }

    private String cleanUrl(String url) {
        if (url == null) {
            return null;
        }
        String strTrim = url.trim();
        if (strTrim.contains("?id=")) {
            try {
                return URLDecoder.decode(strTrim.substring(strTrim.indexOf("?id=") + 4), "UTF-8");
            } catch (Exception e) {
                Log.e("cleanUrl", "Failed to decode wrapped URL: " + e.getMessage());
            }
        }
        return strTrim;
    }

    private String getEpisodesListAsJson() {
        List<Episode> list;
        if ("movie".equalsIgnoreCase(this.videoType) || (list = this.allEpisodes) == null || list.isEmpty()) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Episode> it = this.allEpisodes.iterator();
        while (it.hasNext()) {
            jSONArray.put(String.valueOf(it.next().getId()));
        }
        return jSONArray.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hWA, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m1336x4a3397be(Server server) {
        String strTrim = server.getLabel() != null ? server.getLabel().toLowerCase().trim() : "";
        String url = server.getUrl();
        String type = server.getType();
        List<String> providersList = SplashScreen.getProvidersList(this);
        if (type.equals("jcartoon")) {
            pE(url);
            return;
        }
        if (providersList.contains(strTrim)) {
            pE(url);
            return;
        }
        String strCleanUrl = cleanUrl(server.getUrl());
        try {
            try {
                server.setUrl(strCleanUrl);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            server.setUrl(strCleanUrl);
        }
        if (ServerUtils.isSupported(server)) {
            this.linkExtractor.extractLinks(strCleanUrl, new AnonymousClass4());
        } else if (strTrim.contains("backup")) {
            pV(new ExtractorLink("backup", "backup", server.getUrl(), "normal", null));
        } else {
            pE(server.getUrl());
        }
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.Episodes.SingleEpisodeActivity$4, reason: invalid class name */
    class AnonymousClass4 implements ExtractorCallback {
        AnonymousClass4() {
        }

        /* JADX INFO: renamed from: lambda$onLoading$0$com-stardima-ui-details-Episodes-SingleEpisodeActivity$4, reason: not valid java name */
        /* synthetic */ void m1356x8849ca3() {
            if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                return;
            }
            SingleEpisodeActivity.this.showExtractionLoading(true);
        }

        @Override // com.stardima.extractor.callback.ExtractorCallback
        public void onLoading() {
            SingleEpisodeActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    m1356x8849ca3();
                }
            });
        }

        @Override // com.stardima.extractor.callback.ExtractorCallback
        public void onSuccess(final List<ExtractorLink> links) {
            SingleEpisodeActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$4$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    m1357xf3edac9b(links);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSuccess$1$com-stardima-ui-details-Episodes-SingleEpisodeActivity$4, reason: not valid java name */
        /* synthetic */ void m1357xf3edac9b(List list) {
            if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                return;
            }
            SingleEpisodeActivity.this.showExtractionLoading(false);
            if (list != null && !list.isEmpty()) {
                if (list.size() > 1) {
                    SingleEpisodeActivity.this.showQualitySelectionDialog(list, false, null);
                    return;
                } else {
                    SingleEpisodeActivity.this.pV((ExtractorLink) list.get(0));
                    return;
                }
            }
            SingleEpisodeActivity singleEpisodeActivity = SingleEpisodeActivity.this;
            singleEpisodeActivity.showExtractionError(singleEpisodeActivity.MSG_NO_LINKS);
        }

        @Override // com.stardima.extractor.callback.ExtractorCallback
        public void onError(final String msg) {
            SingleEpisodeActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1355x6569f995(msg);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onError$2$com-stardima-ui-details-Episodes-SingleEpisodeActivity$4, reason: not valid java name */
        /* synthetic */ void m1355x6569f995(String str) {
            if (SingleEpisodeActivity.this.isDestroyedOrFinishing()) {
                return;
            }
            SingleEpisodeActivity.this.showExtractionLoading(false);
            SingleEpisodeActivity.this.showExtractionError(ErrorMapper.getFriendlyError(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pV(final ExtractorLink link) {
        PlayerManager.showPlayerSelectionDialog(this, new PlayerManager.PlayerSelectionCallback() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda25
            @Override // com.stardima.utils.PlayerManager.PlayerSelectionCallback
            public final void onPlayerSelected(String str) {
                m1324x20bab05a(link, str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$pV$26$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1324x20bab05a(ExtractorLink extractorLink, String str) {
        try {
            Episode episode = this.allEpisodes.get(this.currentPosition);
            String str2 = "movie".equalsIgnoreCase(this.videoType) ? this.seriesTitle : this.seriesTitle + " S" + episode.getSeason_number() + " E" + episode.getEpisodeNumber();
            String url = extractorLink.getUrl();
            if (url != null && !url.startsWith(ProxyConfig.MATCH_HTTP)) {
                url = "https://stardima.worldnow.top/" + url;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(url));
            intent.putExtra("video_title", str2);
            intent.putExtra(EXTRA_VIDEO_TYPE, this.videoType);
            intent.putExtra("episode_id", "movie".equalsIgnoreCase(this.videoType) ? "0" : String.valueOf(episode.getId()));
            intent.putExtra("video_id", String.valueOf(this.seriesId));
            intent.putExtra("userid", getUserToken());
            intent.putExtra("hasActiveSubscription", SplashScreen.isUserSubscribed(this));
            intent.putExtra("episodes_list", getEpisodesListAsJson());
            intent.putExtra("episode_position", this.currentPosition);
            String string = this.secureSettingsManager.getString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), "https://app.wiib.top");
            String string2 = this.secureSettingsManager.getString(CryptoManager.decrypt("q644PtQHiJKrg/2aeXNn3Q=="), "");
            intent.putExtra("server_url", string);
            intent.putExtra("api_key", string2);
            if (extractorLink.getHeaders() != null && !extractorLink.getHeaders().isEmpty()) {
                Bundle bundle = new Bundle();
                for (Map.Entry<String, String> entry : extractorLink.getHeaders().entrySet()) {
                    bundle.putString(entry.getKey(), entry.getValue());
                }
                intent.putExtra("video_headers", bundle);
                intent.putExtra("android.media.intent.extra.HTTP_HEADERS", bundle);
            }
            PlayerManager.launchPlayer(this, str, intent);
        } catch (Exception e) {
            Log.e("SingleEpisode", "Error launching player", e);
        }
    }

    private void pE(final String url) {
        PlayerManager.showPlayerSelectionDialog(this, new PlayerManager.PlayerSelectionCallback() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda33
            @Override // com.stardima.utils.PlayerManager.PlayerSelectionCallback
            public final void onPlayerSelected(String str) {
                m1323x5de6a68(url, str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$pE$27$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1323x5de6a68(String str, String str2) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.putExtra("video_url", str);
            intent.putExtra("hasActiveSubscription", SplashScreen.isUserSubscribed(this));
            intent.putExtra("userid", getUserToken());
            PlayerManager.launchPlayer(this, str2, intent);
        } catch (Exception e) {
            Log.e("SingleEpisode", "Error launching player", e);
        }
    }

    private Server getBestBackupServer(List<Server> servers) {
        if (servers != null && !servers.isEmpty()) {
            for (Server server : servers) {
                if ((server.getLabel() != null ? server.getLabel().trim().toUpperCase() : "").contains("BACKUP")) {
                    return server;
                }
            }
        }
        return null;
    }

    private String getUserToken() {
        return this.secureSettingsManager.getString(this.KEY_TOKEN_STR, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cG() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String string = this.secureSettingsManager.getString(this.KEY_GUEST_DATE, "");
        int i = this.secureSettingsManager.getInt(CryptoManager.decrypt("bmGrpPg2H0xxAlCL4VrStMt7FxJ+GQy2dK2mpRpcHxI="), 40);
        if (str.equals(string)) {
            return this.secureSettingsManager.getInt(this.KEY_GUEST_COUNT, 0) < i;
        }
        this.secureSettingsManager.putString(this.KEY_GUEST_DATE, str);
        this.secureSettingsManager.putInt(this.KEY_GUEST_COUNT, 0);
        return true;
    }

    private void iGD() {
        if (getUserToken() == null) {
            this.secureSettingsManager.putInt(this.KEY_GUEST_COUNT, this.secureSettingsManager.getInt(this.KEY_GUEST_COUNT, 0) + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showQualitySelectionDialog(final List<ExtractorLink> links, final boolean isDownload, final String targetPkg) {
        String[] strArr = new String[links.size()];
        for (int i = 0; i < links.size(); i++) {
            strArr[i] = links.get(i).getQuality() + (links.get(i).getUrl().contains(".m3u8") ? " (HLS)" : " (MP4)");
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("اختر الجودة");
        builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda35
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                m1343xf877f884(links, isDownload, targetPkg, dialogInterface, i2);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$showQualitySelectionDialog$28$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1343xf877f884(List list, boolean z, String str, DialogInterface dialogInterface, int i) {
        ExtractorLink extractorLink = (ExtractorLink) list.get(i);
        if (z) {
            fD(str, extractorLink);
        } else {
            pV(extractorLink);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showExtractionLoading(boolean show) {
        if (isDestroyedOrFinishing()) {
            return;
        }
        if (show) {
            this.errorDialog.show("جاري تحضير الرابط...", R.drawable.bakery);
        } else {
            this.errorDialog.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showExtractionError(String msg) {
        if (isDestroyedOrFinishing()) {
            return;
        }
        ErrorDialog errorDialog = this.errorDialog;
        if (msg == null) {
            msg = "";
        }
        errorDialog.show(msg, R.drawable.sad);
    }

    private void loadEpisodeServers(int position) {
        List<Episode> list = this.allEpisodes;
        if (list == null || list.isEmpty()) {
            showErrorLayout(this.MSG_NO_EPS);
            return;
        }
        if (position < 0 || position >= this.allEpisodes.size()) {
            position = Math.max(0, Math.min(position, this.allEpisodes.size() - 1));
        }
        this.currentPosition = position;
        Episode episode = this.allEpisodes.get(position);
        this.epeid = episode.getId();
        TraceManager.getInstance().trackPage(getClass().getSimpleName(), this.seriesId, this.epeid);
        this.errorLayout.setVisibility(8);
        this.serversRecyclerView.setVisibility(8);
        this.serverLoadingProgress.setVisibility(0);
        this.serversAdapter.setData(new ArrayList());
        updateNavigationUI();
        checkEpisodeProgress(episode);
        if ("movie".equalsIgnoreCase(this.videoType)) {
            this.serverLoadingProgress.setVisibility(8);
            if (episode.getServers() != null && !episode.getServers().isEmpty()) {
                Server bestBackupServer = getBestBackupServer(episode.getServers());
                if (bestBackupServer != null) {
                    this.myserver = bestBackupServer;
                }
                this.serversAdapter.setData(episode.getServers());
                this.serversRecyclerView.setVisibility(0);
                return;
            }
            showErrorLayout("لا توجد سيرفرات متاحة حالياً");
            return;
        }
        this.serverLoadingProgress.setVisibility(8);
        this.contentViewModel.fetchEpisodeServersVIP(episode.getId(), getUserToken() == null ? null : getUserToken());
    }

    private void checkEpisodeProgress(Episode episode) {
        this.mainProgressContainer.setVisibility(8);
        this.tvWatchedStatus.setVisibility(8);
        this.progressRepository.getEpisodeProgress(String.valueOf("movie".equalsIgnoreCase(this.videoType) ? this.seriesId : episode.getId()), new ProgressRepository.ProgressCallback() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda34
            @Override // com.stardima.repository.ProgressRepository.ProgressCallback
            public final void onProgressLoaded(long j, long j2) {
                m1320x197f0471(j, j2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$checkEpisodeProgress$29$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1320x197f0471(long j, long j2) {
        if (j2 <= 0 || j <= 0) {
            return;
        }
        this.mainProgressContainer.setVisibility(0);
        int i = (int) ((100 * j) / j2);
        this.episodeProgressBar.setProgress(i);
        this.tvCurrentTime.setText(formatTime(j));
        this.tvTotalDuration.setText(formatTime(j2));
        if (i >= 90) {
            this.tvWatchedStatus.setVisibility(0);
        }
    }

    private String formatTime(long millis) {
        long j = millis / 1000;
        long j2 = j / 60;
        long j3 = j2 / 60;
        long j4 = j % 60;
        long j5 = j2 % 60;
        if (j3 > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j4));
        }
        return String.format(Locale.US, "%02d:%02d", Long.valueOf(j5), Long.valueOf(j4));
    }

    private void updateNavigationUI() {
        boolean zEqualsIgnoreCase = "movie".equalsIgnoreCase(this.videoType);
        if (zEqualsIgnoreCase || this.allEpisodes.size() <= 1) {
            this.backButton.setVisibility(4);
            this.nextButton.setVisibility(4);
        } else {
            this.backButton.setVisibility(0);
            this.nextButton.setVisibility(0);
            this.backButton.setEnabled(this.currentPosition > 0);
            this.backButton.setAlpha(this.currentPosition > 0 ? 1.0f : 0.3f);
            this.nextButton.setEnabled(this.currentPosition < this.allEpisodes.size() - 1);
            this.nextButton.setAlpha(this.currentPosition >= this.allEpisodes.size() - 1 ? 0.3f : 1.0f);
        }
        Episode episode = this.allEpisodes.get(this.currentPosition);
        String str = zEqualsIgnoreCase ? this.seriesTitle : String.format("S%s : E%s", episode.getSeason_number(), Integer.valueOf(episode.getEpisodeNumber()));
        this.series_title_header.setText(this.seriesTitle);
        this.episodeTitleTextView.setText(str);
    }

    private void observeViewModel() {
        this.contentViewModel.getVipServerData().observe(this, new Observer() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda31
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1321xc5c36ac3((List) obj);
            }
        });
        this.contentViewModel.getError().observe(this, new Observer() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda32
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1322xc6f9bda2((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$30$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1321xc5c36ac3(List list) {
        String lowerCase;
        if (list == null || list.isEmpty()) {
            showErrorLayout("لا توجد سيرفرات متاحة حالياً");
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        this.allEpisodes.get(this.currentPosition).setServers(arrayList);
        boolean zIsOpenDirectWatch = SplashScreen.isOpenDirectWatch(this);
        if (!SplashScreen.isUserSubscribed(this) && !zIsOpenDirectWatch) {
            Iterator<Server> it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    Server server = new Server();
                    server.setLabel("VIP Backup");
                    server.setUrl("locked_url_subscribe_please");
                    server.setType("mp4");
                    server.setEpisodeId(this.allEpisodes.get(this.currentPosition).getId());
                    arrayList.add(0, server);
                    break;
                }
                Server next = it.next();
                lowerCase = next.getLabel() != null ? next.getLabel().toLowerCase() : "";
                if (lowerCase.contains("vip")) {
                    break;
                }
            } while (!lowerCase.contains("backup"));
        }
        Server bestBackupServer = getBestBackupServer(arrayList);
        if (bestBackupServer != null) {
            this.myserver = bestBackupServer;
        }
        this.serversAdapter.setData(arrayList);
        this.serversRecyclerView.setVisibility(0);
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$31$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1322xc6f9bda2(String str) {
        if (str != null) {
            showErrorLayout(ErrorMapper.getFriendlyError(str));
        }
    }

    private void showErrorLayout(String msg) {
        this.serversRecyclerView.setVisibility(8);
        this.errorTextView.setText(msg);
        this.errorLayout.setVisibility(0);
    }

    @Override // com.stardima.ui.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.serversAdapter != null) {
            this.serversAdapter.setAuthState(getUserToken() != null, SplashScreen.isUserSubscribed(this));
        }
        if (getUserToken() != null) {
            new ProgressSyncService(this).syncAllProgress(getUserToken(), this.secureSettingsManager.getString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), ""), this.secureSettingsManager.getString(CryptoManager.decrypt("q644PtQHiJKrg/2aeXNn3Q=="), ""));
        }
    }

    private void showAuthDialog(String message, final boolean isLoginAction) {
        if (isDestroyedOrFinishing()) {
            return;
        }
        String str = isLoginAction ? "تسجيل الدخول مطلوب 🔐" : "اشتراك VIP مطلوب 👑";
        String str2 = isLoginAction ? "تسجيل الدخول الآن" : "اشترك الآن";
        final Dialog dialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_vip_promo);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
        }
        View viewFindViewById = dialog.findViewById(R.id.btn_close_promo);
        View viewFindViewById2 = dialog.findViewById(R.id.btn_subscribe_promo);
        View viewFindViewById3 = dialog.findViewById(R.id.btn_points_promo);
        TextView textView = (TextView) dialog.findViewById(R.id.tv_promo_title);
        TextView textView2 = (TextView) dialog.findViewById(R.id.tv_promo_subtitle);
        if (textView != null) {
            textView.setText(str);
        }
        if (textView2 != null) {
            textView2.setText(message);
        }
        try {
            if (viewFindViewById2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) childAt;
                        for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                            View childAt2 = viewGroup2.getChildAt(i2);
                            if (childAt2 instanceof TextView) {
                                ((TextView) childAt2).setText(str2);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1341x8854e085(dialog, isLoginAction, view);
            }
        });
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.SingleEpisodeActivity$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1342x898b3364(dialog, isLoginAction, view);
            }
        });
        dialog.show();
    }

    /* JADX INFO: renamed from: lambda$showAuthDialog$33$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1341x8854e085(Dialog dialog, boolean z, View view) {
        dialog.dismiss();
        if (z) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(this, (Class<?>) SubscriptionActivity.class));
        }
    }

    /* JADX INFO: renamed from: lambda$showAuthDialog$34$com-stardima-ui-details-Episodes-SingleEpisodeActivity, reason: not valid java name */
    /* synthetic */ void m1342x898b3364(Dialog dialog, boolean z, View view) {
        dialog.dismiss();
        if (z) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else {
            startActivity(new Intent(this, (Class<?>) BuyCoinActivity.class));
        }
    }

    private void showNotsuubDialog(String msg) {
        if (msg == null) {
            msg = MSG_VIP_REQUIRED;
        }
        showAuthDialog(msg, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDailyLimitDialog() {
        String str;
        String userToken = getUserToken();
        if (userToken == null) {
            str = MSG_LOGIN_REQUIRED;
        } else {
            str = "⚠️ تم تجاوز الحد اليومي!\n\nلقد استهلكت جميع محاولات التحميل المجانية. اشترك في VIP للتحميل غير المحدود.";
        }
        showAuthDialog(str, userToken == null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        SeasonBatchLoader seasonBatchLoader = this.seasonBatchLoader;
        if (seasonBatchLoader != null) {
            seasonBatchLoader.shutdown();
        }
        ContentViewModel contentViewModel = this.contentViewModel;
        if (contentViewModel != null) {
            contentViewModel.cancelAllCalls();
        }
        ProgressRepository progressRepository = this.progressRepository;
        if (progressRepository != null) {
            progressRepository.close();
        }
        ErrorDialog errorDialog = this.errorDialog;
        if (errorDialog != null) {
            errorDialog.hide();
        }
        this.pendingPermissionAction = null;
        this.downloadContextContent = null;
        this.downloadContextEpisode = null;
        List<Episode> list = this.allEpisodes;
        if (list != null) {
            list.clear();
            this.allEpisodes = null;
        }
        this.contentResponse = null;
        RecyclerView recyclerView = this.serversRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        this.serversAdapter = null;
        super.onDestroy();
    }
}
