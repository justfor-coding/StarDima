package com.stardima.ui.details.Episodes;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;
import com.stardima.adapters.EpisodeAdapter;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.Episode;
import com.stardima.models.Season;
import com.stardima.models.Server;
import com.stardima.repository.EpisodeSeenRepository;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.ServerResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.details.ContentViewModel;
import com.stardima.ui.details.ServersManager;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.utils.ErrorMapper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodesActivity extends AppCompatActivity {
    private static final String KEY_SKIP_WARNING = "skip_content_warning";
    private static final String PREFS_NAME = "app_prefs";
    private ImageButton clearButton;
    private VideoDetailResponse content;
    private ContentViewModel contentViewModel;
    private LinearLayout emptyState;
    private EpisodeAdapter episodeAdapter;
    private RecyclerView episodesRecyclerView;
    private ImageView imageSeriesThumbnail;
    private ProgressBar progressBar;
    private EditText searchBar;
    private ChipGroup seasonChipGroup;
    private int seriesId;
    private String seriesImage;
    private String seriesSeasons;
    private String seriesStatus;
    private String seriesTitle;
    private String seriesYear;
    private ImageButton sortOrderButton;
    private TextView textSeasons;
    private TextView textTitle;
    private VideoDetailResponse videodetails;
    private List<Episode> allEpisodes = new ArrayList();
    private List<Season> seasons = new ArrayList();
    private int currentSeasonId = 0;
    private int currentPage = 1;
    private String currentSearchQuery = "";
    private boolean isLoadingMore = false;
    private boolean isAscendingOrder = true;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_episodes);
        if (!getSharedPreferences("app_prefs", 0).getBoolean(KEY_SKIP_WARNING, false)) {
            showContentWarningDialog();
        }
        if (getIntent() != null) {
            this.seriesId = getIntent().getIntExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, 0);
            this.seriesTitle = getIntent().getStringExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE);
            this.seriesImage = getIntent().getStringExtra("series_image");
            this.seriesYear = getIntent().getStringExtra("series_year");
            this.seriesSeasons = getIntent().getStringExtra("series_seasons");
            this.seriesStatus = getIntent().getStringExtra("series_status");
            this.videodetails = (VideoDetailResponse) getIntent().getSerializableExtra("video_detail_response");
        }
        initViews();
        setupRecyclerView();
        setupSearchBar();
        setupClickListeners();
        setupScrollListener();
        loadSeriesData();
        loadVideoDetails();
    }

    private void showContentWarningDialog() {
        new IOSDialog.Builder(this).setTitle("تنبيه مهم").setMessage(getString(R.string.content_warning)).setPositiveButton(getString(R.string.btn_continue), new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setNegativeButton(getString(R.string.btn_dont_show_again), new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1276xb785dabc(dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: renamed from: lambda$showContentWarningDialog$1$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1276xb785dabc(DialogInterface dialogInterface, int i) {
        getSharedPreferences("app_prefs", 0).edit().putBoolean(KEY_SKIP_WARNING, true).apply();
        Toast.makeText(this, "لن يظهر هذا التنبيه مرة أخرى", 0).show();
        dialogInterface.dismiss();
    }

    private void initViews() {
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        this.emptyState = (LinearLayout) findViewById(R.id.empty_state);
        this.episodesRecyclerView = (RecyclerView) findViewById(R.id.episodesRecyclerView);
        this.searchBar = (EditText) findViewById(R.id.search_bar);
        this.clearButton = (ImageButton) findViewById(R.id.clear_button);
        this.sortOrderButton = (ImageButton) findViewById(R.id.button_sort_order);
        this.seasonChipGroup = (ChipGroup) findViewById(R.id.seasonChipGroup);
        this.textTitle = (TextView) findViewById(R.id.text_title);
        this.textSeasons = (TextView) findViewById(R.id.text_seasons);
        this.imageSeriesThumbnail = (ImageView) findViewById(R.id.image_series_thumbnail);
        ((ImageView) findViewById(R.id.button_close)).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1263xc3404839(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$2$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1263xc3404839(View view) {
        finish();
    }

    private void setupRecyclerView() {
        EpisodeAdapter episodeAdapter = new EpisodeAdapter(this);
        this.episodeAdapter = episodeAdapter;
        episodeAdapter.setOnEpisodeClickListener(new EpisodeAdapter.OnEpisodeClickListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda11
            @Override // com.stardima.adapters.EpisodeAdapter.OnEpisodeClickListener
            public final void onEpisodeClick(Episode episode) {
                m1274xf5aeb89e(episode);
            }
        });
        this.episodesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.episodesRecyclerView.setAdapter(this.episodeAdapter);
        this.episodeAdapter.setPoster(this.seriesImage);
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$4$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1274xf5aeb89e(final Episode episode) {
        int iIndexOf = this.episodeAdapter.getCurrentList().indexOf(episode);
        Intent intent = new Intent(this, (Class<?>) SingleEpisodeActivity.class);
        intent.putExtra("episodes_list", (Serializable) this.episodeAdapter.getCurrentList());
        intent.putExtra(SingleEpisodeActivity.EXTRA_INITIAL_POSITION, iIndexOf);
        intent.putExtra("video_detail_response", this.videodetails);
        intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, this.seriesTitle);
        intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, this.seriesId);
        intent.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, this.content.getType());
        startActivity(intent);
        final EpisodeSeenRepository episodeSeenRepository = EpisodeSeenRepository.getInstance(this);
        episodeSeenRepository.isEpisodeSeen(episode.getId(), new Consumer() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                m1273xb2239add(episodeSeenRepository, episode, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$3$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1273xb2239add(EpisodeSeenRepository episodeSeenRepository, Episode episode, Boolean bool) {
        if (!bool.booleanValue()) {
            episodeSeenRepository.markEpisodeAsSeen(episode.getId());
            int iIndexOf = this.episodeAdapter.getCurrentList().indexOf(episode);
            if (iIndexOf != -1) {
                this.episodeAdapter.notifyItemChanged(iIndexOf);
            }
            Log.d("EPISODE_CLICK", "Marked episode " + episode.getId() + " as seen.");
            return;
        }
        Log.d("EPISODE_CLICK", "Episode " + episode.getId() + " already marked as seen.");
    }

    private void setupSearchBar() {
        this.searchBar.addTextChangedListener(new TextWatcher() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                EpisodesActivity.this.currentSearchQuery = s.toString();
                EpisodesActivity.this.currentPage = 1;
                EpisodesActivity.this.allEpisodes.clear();
                EpisodesActivity.this.episodeAdapter.setData(new ArrayList());
                if (EpisodesActivity.this.currentSeasonId > 0) {
                    EpisodesActivity.this.contentViewModel.fetchEpisodesFromSeason(EpisodesActivity.this.currentSeasonId, EpisodesActivity.this.currentPage, EpisodesActivity.this.currentSearchQuery);
                }
                EpisodesActivity.this.clearButton.setVisibility(s.length() > 0 ? 0 : 8);
            }
        });
        this.clearButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1275x825157a6(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSearchBar$5$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1275x825157a6(View view) {
        this.searchBar.setText("");
        this.clearButton.setVisibility(8);
    }

    private void setupClickListeners() {
        this.sortOrderButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1271x1c23ceb3(view);
            }
        });
        this.seasonChipGroup.setOnCheckedChangeListener(new ChipGroup.OnCheckedChangeListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda2
            @Override // com.google.android.material.chip.ChipGroup.OnCheckedChangeListener
            public final void onCheckedChanged(ChipGroup chipGroup, int i) {
                m1272x5faeec74(chipGroup, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$6$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1271x1c23ceb3(View view) {
        this.isAscendingOrder = !this.isAscendingOrder;
        updateSortOrderIcon();
        reverseEpisodeList();
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$7$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1272x5faeec74(ChipGroup chipGroup, int i) {
        if (i != -1) {
            this.currentSeasonId = ((Integer) ((Chip) chipGroup.findViewById(i)).getTag()).intValue();
            this.currentPage = 1;
            this.allEpisodes.clear();
            this.episodeAdapter.setData(new ArrayList());
            this.progressBar.setVisibility(0);
            this.contentViewModel.fetchEpisodesFromSeason(this.currentSeasonId, this.currentPage, this.currentSearchQuery);
        }
    }

    private void updateSortOrderIcon() {
        if (this.isAscendingOrder) {
            this.sortOrderButton.setImageResource(R.drawable.ic_sort_ascending);
        } else {
            this.sortOrderButton.setImageResource(R.drawable.ic_sort_descending);
        }
    }

    private void reverseEpisodeList() {
        if (this.allEpisodes.isEmpty()) {
            return;
        }
        Collections.reverse(this.allEpisodes);
        this.episodeAdapter.setData(new ArrayList(this.allEpisodes));
    }

    private void setupScrollListener() {
        this.episodesRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (linearLayoutManager != null) {
                    int childCount = linearLayoutManager.getChildCount();
                    int itemCount = linearLayoutManager.getItemCount();
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    if (EpisodesActivity.this.isLoadingMore || childCount + iFindFirstVisibleItemPosition < itemCount || iFindFirstVisibleItemPosition < 0 || itemCount < 20) {
                        return;
                    }
                    EpisodesActivity.this.isLoadingMore = true;
                    EpisodesActivity.this.currentPage++;
                    if (EpisodesActivity.this.currentSeasonId > 0) {
                        EpisodesActivity.this.contentViewModel.fetchEpisodesFromSeason(EpisodesActivity.this.currentSeasonId, EpisodesActivity.this.currentPage, EpisodesActivity.this.currentSearchQuery);
                    }
                }
            }
        });
    }

    private void loadSeriesData() {
        this.textTitle.setText(this.seriesTitle);
        this.textSeasons.setText(this.seriesSeasons);
        Glide.with((FragmentActivity) this).load(this.seriesImage).placeholder(R.drawable.jcartoonlogotow).error(R.drawable.jcartoonlogotow).into(this.imageSeriesThumbnail);
    }

    private String getUserToken() {
        return getSharedPreferences("app_prefs", 0).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    private void loadVideoDetails() {
        this.progressBar.setVisibility(0);
        this.emptyState.setVisibility(8);
        ContentViewModel contentViewModel = (ContentViewModel) new ViewModelProvider(this).get(ContentViewModel.class);
        this.contentViewModel = contentViewModel;
        contentViewModel.fetchVideoDetails(this.seriesId, getUserToken());
        this.contentViewModel.getVideoData().observe(this, new Observer() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1269xc173aa28((VideoDetailResponse) obj);
            }
        });
        this.contentViewModel.getEpisodeData().observe(this, new Observer() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1270x4fec7e9((EpisodeResponse) obj);
            }
        });
        this.contentViewModel.getServerData().observe(this, new Observer() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1267x586a7486((ServerResponse) obj);
            }
        });
        this.contentViewModel.getError().observe(this, new Observer() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1268x9bf59247((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$8$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1269xc173aa28(VideoDetailResponse videoDetailResponse) {
        if (videoDetailResponse == null) {
            showEmptyState();
            return;
        }
        this.content = videoDetailResponse;
        if (videoDetailResponse.getSeasons() == null || videoDetailResponse.getSeasons().isEmpty()) {
            this.seasonChipGroup.setVisibility(8);
            showEmptyState();
        } else {
            this.seasons = videoDetailResponse.getSeasons();
            setupSeasonChips();
        }
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$9$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1270x4fec7e9(EpisodeResponse episodeResponse) {
        this.progressBar.setVisibility(8);
        this.isLoadingMore = false;
        if (episodeResponse != null && episodeResponse.getData() != null) {
            List<Episode> data = episodeResponse.getData();
            if (episodeResponse.getRequestedPage() == 1) {
                this.allEpisodes.clear();
                this.allEpisodes.addAll(data);
                if (!this.isAscendingOrder) {
                    Collections.reverse(this.allEpisodes);
                }
                this.episodeAdapter.setData(new ArrayList(this.allEpisodes));
            } else {
                this.allEpisodes.addAll(data);
                if (!this.isAscendingOrder) {
                    Collections.reverse(this.allEpisodes);
                }
                this.episodeAdapter.setData(new ArrayList(this.allEpisodes));
            }
            if (this.allEpisodes.isEmpty()) {
                showEmptyState();
                return;
            } else {
                this.emptyState.setVisibility(8);
                return;
            }
        }
        if (this.allEpisodes.isEmpty()) {
            showEmptyState();
        }
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$13$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1267x586a7486(final ServerResponse serverResponse) {
        if (serverResponse == null || serverResponse.getServers() == null) {
            Log.w("EPISODE_SERVERS", "Server response or servers list is null!");
            return;
        }
        List<Server> servers = serverResponse.getServers();
        final ArrayList<Server> arrayList = new ArrayList();
        for (Server server : servers) {
            if ("mp4".equalsIgnoreCase(server.getType()) || "backup".equalsIgnoreCase(server.getType())) {
                arrayList.add(server);
            }
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("الحلقة لا تتوفر على رابط مشاهدة"), 0).show();
            return;
        }
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                m1266x14df56c5(serverResponse, arrayList);
            }
        });
        Log.d("EPISODE_SERVERS", "عدد السيرفرات الكلية: " + servers.size());
        Log.d("EPISODE_SERVERS", "عدد سيرفرات MP4 فقط: " + arrayList.size());
        for (Server server2 : arrayList) {
            Log.d("EPISODE_SERVERS", "Server MP4: " + server2.getLabel() + " - " + server2.getUrl());
        }
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$12$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1266x14df56c5(final ServerResponse serverResponse, final List list) {
        try {
            String string = "";
            if ("series".equals(this.content.getType())) {
                string = buildEpisodesJson(this.allEpisodes).toString();
            }
            final String finalString = string;
            runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    m1264x8dc91b43(serverResponse, list, finalString);
                }
            });
        } catch (Exception e) {
            Log.e("ContentValues", "Error preparing data for player: " + e.getMessage(), e);
            runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.Episodes.EpisodesActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    m1265xd1543904();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$10$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1264x8dc91b43(ServerResponse serverResponse, List list, String str) {
        String title;
        if ("series".equals(this.content.getType())) {
            title = this.content.getTitle() + " - الموسم " + serverResponse.getSeasonNumber() + " - الحلقة " + serverResponse.getEpisodeNumber();
        } else {
            title = this.content.getTitle();
        }
        new ServersManager(this).show(list, title, this.content.getType(), String.valueOf(serverResponse.getId()), String.valueOf(this.content.getId()), serverResponse.getSeasonId(), str, this.allEpisodes.indexOf(serverResponse), false);
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$11$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1265xd1543904() {
        Toast.makeText(this, ErrorMapper.getFriendlyError("Error preparing data."), 0).show();
    }

    /* JADX INFO: renamed from: lambda$loadVideoDetails$14$com-stardima-ui-details-Episodes-EpisodesActivity, reason: not valid java name */
    /* synthetic */ void m1268x9bf59247(String str) {
        if (str != null) {
            this.progressBar.setVisibility(8);
            this.isLoadingMore = false;
            if (this.allEpisodes.isEmpty()) {
                showEmptyState();
            }
            Toast.makeText(this, ErrorMapper.getFriendlyError(str), 0).show();
        }
    }

    private JSONArray buildEpisodesJson(List<Episode> episodes) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Episode episode : episodes) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", episode.getId());
            jSONObject.put("season", episode.getSeason_number());
            jSONObject.put("episode", episode.getEpisodeNumber());
            jSONObject.put("title", episode.getTitle());
            JSONArray jSONArray2 = new JSONArray();
            if (episode.getServers() != null) {
                for (Server server : episode.getServers()) {
                    if ("mp4".equalsIgnoreCase(server.getType()) || "backup".equalsIgnoreCase(server.getType())) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", server.getLabel());
                        jSONObject2.put("url", server.getUrl());
                        jSONArray2.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("servers", jSONArray2);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private void setupSeasonChips() {
        List<Season> list = this.seasons;
        if (list != null && !list.isEmpty()) {
            this.seasonChipGroup.setVisibility(0);
            this.seasonChipGroup.removeAllViews();
            int i = 0;
            while (i < this.seasons.size()) {
                this.seasonChipGroup.addView(createSingleChip(this.seasons.get(i), i == 0));
                i++;
            }
            loadFirstSeason();
            return;
        }
        this.seasonChipGroup.setVisibility(8);
    }

    private void loadFirstSeason() {
        List<Season> list = this.seasons;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.progressBar.setVisibility(0);
        int id = this.seasons.get(0).getId();
        this.currentSeasonId = id;
        this.contentViewModel.fetchEpisodesFromSeason(id, 1, "");
    }

    private Chip createSingleChip(Season season, boolean isFirst) {
        Chip chip = new Chip(this);
        chip.setText(season.getName());
        chip.setCheckable(true);
        chip.setClickable(true);
        chip.setTag(Integer.valueOf(season.getId()));
        chip.setAllCaps(false);
        chip.setCheckedIcon(null);
        chip.setShapeAppearanceModel(chip.getShapeAppearanceModel().withCornerSize(TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics())));
        chip.setTextAppearance(R.style.TextAppearanceActive);
        chip.setChipBackgroundColor(ContextCompat.getColorStateList(this, R.color.chip_background_selector));
        chip.setTextColor(ContextCompat.getColorStateList(this, R.color.chip_text_selector));
        chip.setChecked(isFirst);
        return chip;
    }

    private void showEmptyState() {
        this.emptyState.setVisibility(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ContentViewModel contentViewModel = this.contentViewModel;
        if (contentViewModel != null) {
            contentViewModel.cancelAllCalls();
        }
    }
}
