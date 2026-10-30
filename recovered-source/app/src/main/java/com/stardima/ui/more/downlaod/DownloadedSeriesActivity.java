package com.stardima.ui.more.downlaod;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.DownloadedEpisodesAdapter;
import com.stardima.db.Entity.SeasonEntity;
import com.stardima.managers.DownloadManage;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.EpisodeWithDownload;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.repository.MediaRepository;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.utils.PlayerManager;
import com.tonyodev.fetch2.Download;
import com.tonyodev.fetch2.Error;
import com.tonyodev.fetch2.FetchListener;
import com.tonyodev.fetch2core.DownloadBlock;
import java.io.File;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadedSeriesActivity extends BaseActivity {
    private DownloadedEpisodesAdapter adapter;
    private RecyclerView episodesRecyclerView;
    private FetchListener fetchListener;
    private View gradientHeader;
    private LinearLayout mainContainer;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    SharedPreferences prefs;
    private MediaRepository repository;
    private ChipGroup seasonChipGroup;
    private int seriesId;
    private String seriesName;
    private String seriesPoster;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(512, 512);
        setContentView(R.layout.activity_downloaded_series);
        this.seriesId = getIntent().getIntExtra("SERIES_ID", -1);
        this.seriesName = getIntent().getStringExtra("SERIES_NAME");
        this.seriesPoster = getIntent().getStringExtra("SERIES_POSTER");
        this.prefs = getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0);
        if (this.seriesId == -1) {
            Toast.makeText(this, "Error: Series not found", 0).show();
            finish();
            return;
        }
        this.repository = new MediaRepository(this);
        this.gradientHeader = findViewById(R.id.gradientHeader);
        this.mainContainer = (LinearLayout) findViewById(R.id.mainContainer);
        TextView textView = (TextView) findViewById(R.id.seriesTitle);
        ImageView imageView = (ImageView) findViewById(R.id.backArrow);
        ImageView imageView2 = (ImageView) findViewById(R.id.infoIcon);
        this.seasonChipGroup = (ChipGroup) findViewById(R.id.seasonChipGroup);
        this.episodesRecyclerView = (RecyclerView) findViewById(R.id.epeandmorerv);
        textView.setText(this.seriesName);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1607xeef78879(view);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1608xf02ddb58(view);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(this.mainContainer, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return DownloadedSeriesActivity.lambda$onCreate$2(view, windowInsetsCompat);
            }
        });
        startGradientAnimation();
        setupRecyclerView();
        loadSeasons();
        setupFetchListener();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1607xeef78879(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1608xf02ddb58(View view) {
        MainActivity.openContentPage(this.seriesId, this);
    }

    static /* synthetic */ WindowInsetsCompat lambda$onCreate$2(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(0, insets.top, 0, insets.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    private void setupRecyclerView() {
        this.adapter = new DownloadedEpisodesAdapter(this, new DownloadedEpisodesAdapter.OnEpisodeClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity.1
            @Override // com.stardima.adapters.DownloadedEpisodesAdapter.OnEpisodeClickListener
            public void onEpisodeClick(EpisodeWithDownload item) {
                if (item.download != null && "completed".equalsIgnoreCase(item.download.getStatus())) {
                    DownloadedSeriesActivity.this.openDownloadedEpisodeInPlayer(item);
                } else {
                    Toast.makeText(DownloadedSeriesActivity.this, "الحلقة لم تكتمل بعد", 0).show();
                }
            }

            @Override // com.stardima.adapters.DownloadedEpisodesAdapter.OnEpisodeClickListener
            public boolean onEpisodeLongClick(EpisodeWithDownload item) {
                DownloadedSeriesActivity.this.handleEpisodeLongClick(item);
                return false;
            }
        }, this.seriesPoster);
        this.episodesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.episodesRecyclerView.setAdapter(this.adapter);
    }

    private void loadSeasons() {
        this.repository.getSeasonsBySeries(this.seriesId, new Consumer() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda11
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                m1606xdd6c15e1((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadSeasons$3$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1606xdd6c15e1(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.seasonChipGroup.setVisibility(0);
        this.seasonChipGroup.removeAllViews();
        int i = 0;
        while (i < list.size()) {
            this.seasonChipGroup.addView(createSeasonChip((SeasonEntity) list.get(i), i == 0));
            i++;
        }
        if (list.isEmpty()) {
            return;
        }
        loadEpisodesForSeason(((SeasonEntity) list.get(0)).getSeasonId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadEpisodesForSeason(int seasonId) {
        this.repository.getEpisodesWithDownloadsForSeason(seasonId, new Consumer() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda10
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                m1605xe35de95c((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadEpisodesForSeason$4$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1605xe35de95c(List list) {
        this.adapter.submitList(list);
    }

    private Chip createSeasonChip(SeasonEntity season, boolean isFirst) {
        Chip chip = new Chip(this);
        chip.setText("الموسم " + season.getSeasonNumber());
        chip.setCheckable(true);
        chip.setTag(Integer.valueOf(season.getSeasonId()));
        chip.setTextAlignment(4);
        chip.setTypeface(getResources().getFont(R.font.jazera));
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[]{-16842912}};
        int[] iArr2 = {-1, Color.parseColor("#333333")};
        int[] iArr3 = {ViewCompat.MEASURED_STATE_MASK, -1};
        chip.setChipBackgroundColor(new ColorStateList(iArr, iArr2));
        chip.setTextColor(new ColorStateList(iArr, iArr3));
        chip.setChipStrokeWidth(0.0f);
        chip.setEnsureMinTouchTargetSize(false);
        if (isFirst) {
            chip.setChecked(true);
        }
        chip.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1602x4fe3a5a4(view);
            }
        });
        return chip;
    }

    /* JADX INFO: renamed from: lambda$createSeasonChip$5$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1602x4fe3a5a4(View view) {
        loadEpisodesForSeason(((Integer) view.getTag()).intValue());
    }

    private void startGradientAnimation() {
        Random random = new Random();
        int iArgb = Color.argb(255, random.nextInt(100), random.nextInt(100), random.nextInt(256));
        int iArgb2 = Color.argb(255, random.nextInt(100), random.nextInt(256), random.nextInt(100));
        this.gradientHeader.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArgb, ViewCompat.MEASURED_STATE_MASK}));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(iArgb), Integer.valueOf(iArgb2));
        valueAnimatorOfObject.setDuration(4000L);
        valueAnimatorOfObject.setRepeatCount(-1);
        valueAnimatorOfObject.setRepeatMode(2);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                m1610x82ed5a1c(valueAnimator);
            }
        });
        valueAnimatorOfObject.start();
    }

    /* JADX INFO: renamed from: lambda$startGradientAnimation$6$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1610x82ed5a1c(ValueAnimator valueAnimator) {
        this.gradientHeader.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{((Integer) valueAnimator.getAnimatedValue()).intValue(), ViewCompat.MEASURED_STATE_MASK}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEpisodeLongClick(final EpisodeWithDownload item) {
        if (item.download == null) {
            new IOSDialog.Builder(this).setTitle("تنظيف السجل").setMessage("هذه الحلقة ليس لها ملف تنزيل. هل تريد إزالتها؟").setPositiveButton("إزالة", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1603xffc8c9d4(item, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        } else {
            new IOSDialog.Builder(this).setTitle("حذف الحلقة").setMessage("هل أنت متأكد أنك تريد حذف هذه الحلقة؟").setPositiveButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1604x2356f92(item, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }
    }

    /* JADX INFO: renamed from: lambda$handleEpisodeLongClick$7$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1603xffc8c9d4(EpisodeWithDownload episodeWithDownload, DialogInterface dialogInterface, int i) {
        this.repository.deleteOrphanedEpisode(episodeWithDownload.episode.getEpisodeId());
        deleteFromCloud(this.seriesId, episodeWithDownload.episode.getEpisodeId());
        dialogInterface.dismiss();
        loadEpisodesForSeason(episodeWithDownload.episode.getSeasonId());
    }

    /* JADX INFO: renamed from: lambda$handleEpisodeLongClick$9$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1604x2356f92(EpisodeWithDownload episodeWithDownload, DialogInterface dialogInterface, int i) {
        this.repository.deleteEpisodeAndCascade(episodeWithDownload.episode.getEpisodeId(), episodeWithDownload.episode.getSeasonId(), this.seriesId);
        deleteFromCloud(this.seriesId, episodeWithDownload.episode.getEpisodeId());
        Toast.makeText(this, "تم حذف الحلقة", 0).show();
        dialogInterface.dismiss();
        loadEpisodesForSeason(episodeWithDownload.episode.getSeasonId());
    }

    private void deleteFromCloud(int videoId, int episodeId) {
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null || userToken.isEmpty()) {
            return;
        }
        ((ApiService) ApiClient.getRetrofit(this).create(ApiService.class)).deleteCloudDownload("Bearer " + userToken, videoId, Integer.valueOf(episodeId)).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity.2
            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
            }
        });
    }

    /* JADX INFO: renamed from: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$3, reason: invalid class name */
    class AnonymousClass3 implements FetchListener {
        @Override // com.tonyodev.fetch2.FetchListener
        public void onDownloadBlockUpdated(Download download, DownloadBlock downloadBlock, int i) {
        }

        AnonymousClass3() {
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onAdded(Download download) {
            refreshIfMatch(download);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onQueued(Download d, boolean b) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onWaitingNetwork(Download download) {
            refreshIfMatch(download);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onStarted(Download download, List<? extends DownloadBlock> list, int i) {
            refreshIfMatch(download);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onProgress(Download d, long e, long s) {
            updateEpisodeInPlace(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onPaused(Download d) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onResumed(Download d) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onCancelled(Download d) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onCompleted(Download d) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onError(Download d, Error error, Throwable throwable) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onDeleted(Download d) {
            refreshIfMatch(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onRemoved(Download d) {
            refreshIfMatch(d);
        }

        private void updateEpisodeInPlace(Download download) {
            if (DownloadedSeriesActivity.this.isFinishing() || DownloadedSeriesActivity.this.isDestroyed() || DownloadedSeriesActivity.this.adapter == null) {
                return;
            }
            List<EpisodeWithDownload> currentList = DownloadedSeriesActivity.this.adapter.getCurrentList();
            for (int i = 0; i < currentList.size(); i++) {
                final int index = i;
                EpisodeWithDownload episodeWithDownload = currentList.get(i);
                if (episodeWithDownload.download != null && episodeWithDownload.download.getDownloadId() == download.getId()) {
                    episodeWithDownload.download.setStatus(download.getStatus().name());
                    episodeWithDownload.download.setProgress(download.getProgress());
                    episodeWithDownload.download.setDownloadedBytes(download.getDownloaded());
                    episodeWithDownload.download.setTotalBytes(download.getTotal());
                    DownloadedSeriesActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$3$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m1612xe3d98f53(index);
                        }
                    });
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: lambda$updateEpisodeInPlace$0$com-stardima-ui-more-downlaod-DownloadedSeriesActivity$3, reason: not valid java name */
        /* synthetic */ void m1612xe3d98f53(int i) {
            DownloadedSeriesActivity.this.adapter.notifyItemChanged(i);
        }

        private void refreshIfMatch(Download download) {
            if (DownloadedSeriesActivity.this.isFinishing() || DownloadedSeriesActivity.this.isDestroyed()) {
                return;
            }
            updateEpisodeInPlace(download);
            DownloadedSeriesActivity.this.mainHandler.postDelayed(new Runnable() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    m1611x9e71c8d5();
                }
            }, 500L);
        }

        /* JADX INFO: renamed from: lambda$refreshIfMatch$1$com-stardima-ui-more-downlaod-DownloadedSeriesActivity$3, reason: not valid java name */
        /* synthetic */ void m1611x9e71c8d5() {
            int currentSelectedSeasonId;
            if (DownloadedSeriesActivity.this.isFinishing() || DownloadedSeriesActivity.this.isDestroyed() || (currentSelectedSeasonId = DownloadedSeriesActivity.this.getCurrentSelectedSeasonId()) == -1) {
                return;
            }
            DownloadedSeriesActivity.this.loadEpisodesForSeason(currentSelectedSeasonId);
        }
    }

    private void setupFetchListener() {
        this.fetchListener = new AnonymousClass3();
        DownloadManage.getInstance(this).getFetch().addListener(this.fetchListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentSelectedSeasonId() {
        if (this.seasonChipGroup == null) {
            return -1;
        }
        for (int i = 0; i < this.seasonChipGroup.getChildCount(); i++) {
            View childAt = this.seasonChipGroup.getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                return ((Integer) childAt.getTag()).intValue();
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    public void openDownloadedEpisodeInPlayer(EpisodeWithDownload clickedEpisode) {
        boolean z;
        if (clickedEpisode.download == null) {
            z = false;
        } else {
            File file = new File(clickedEpisode.download.getFile() != null ? clickedEpisode.download.getFile() : "");
            if (!file.exists() || file.length() == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (clickedEpisode.download == null || !"completed".equalsIgnoreCase(clickedEpisode.download.getStatus()) || z) {
            Toast.makeText(this, "هذه الحلقة تم حذفها من هاتفك. تم توجيهك لصفحة المسلسل لإعادة تحميلها.", 1).show();
            MainActivity.openContentPage(this.seriesId, this);
            return;
        }
        File file2 = new File(clickedEpisode.download.getFile());
        if (!file2.exists()) {
            Toast.makeText(this, "الملف غير موجود", 0).show();
            return;
        }
        try {
            Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".provider", file2);
            final Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, "video/*");
            SeasonEntity seasonById = this.repository.getSeasonById(clickedEpisode.episode.getSeasonId());
            intent.putExtra("video_title", String.format("%s - موسم %d الحلقة %d", this.seriesName, Integer.valueOf(seasonById != null ? seasonById.getSeasonNumber() : 0), Integer.valueOf(clickedEpisode.episode.getEpisodeNumber())));
            intent.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, "series");
            intent.putExtra("video_id", AbstractJsonLexerKt.NULL);
            intent.putExtra("episode_id", String.valueOf(clickedEpisode.episode.getEpisodeId()));
            intent.putExtra("season_id", clickedEpisode.episode.getSeasonId());
            intent.putExtra("hasActiveSubscription", SplashScreen.isUserSubscribed(this));
            intent.putExtra("userid", FirebaseAuthManager.getUserToken(this));
            String string = this.prefs.getString("server_url", "");
            String string2 = this.prefs.getString("api_key", "");
            intent.putExtra("server_url", string);
            intent.putExtra("api_key", string2);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "normal");
            jSONObject.put("url", uriForFile.toString());
            jSONArray.put(jSONObject);
            intent.putExtra("servers_list", jSONArray.toString());
            intent.putExtra("server_position", 0);
            PlayerManager.showPlayerSelectionDialog(this, new PlayerManager.PlayerSelectionCallback() { // from class: com.stardima.ui.more.downlaod.DownloadedSeriesActivity$$ExternalSyntheticLambda1
                @Override // com.stardima.utils.PlayerManager.PlayerSelectionCallback
                public final void onPlayerSelected(String str) {
                    m1609xfb879a0c(intent, str);
                }
            });
        } catch (Exception e) {
            Log.e("DownloadsActivity", "Error opening custom player for series", e);
            Toast.makeText(this, "لا يمكن فتح الملف", 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$openDownloadedEpisodeInPlayer$11$com-stardima-ui-more-downlaod-DownloadedSeriesActivity, reason: not valid java name */
    /* synthetic */ void m1609xfb879a0c(Intent intent, String str) {
        PlayerManager.launchPlayer(this, str, intent);
    }

    private void retryAllFailedInSeries() {
        DownloadManage.getInstance(this).restartFailedDownloads(this.seriesId);
        Toast.makeText(this, "جاري إعادة محاولة التحميلات الفاشلة...", 0).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.fetchListener != null) {
            DownloadManage.getInstance(this).getFetch().removeListener(this.fetchListener);
        }
    }
}
