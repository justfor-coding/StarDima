package com.stardima.ui.details.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;
import com.stardima.adapters.EpisodeAdapter;
import com.stardima.databinding.FragmentEpisodesBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Episode;
import com.stardima.models.Season;
import com.stardima.repository.EpisodeSeenRepository;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.details.ContentViewModel;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.details.HolderActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodesFragment extends Fragment {
    public static final String ARG_CONTENT_ID = "content_id";
    private FragmentEpisodesBinding binding;
    private VideoDetailResponse contentDetails;
    private int contentId;
    private EpisodeAdapter episodeAdapter;
    private ContentViewModel viewModel;
    private List<Episode> allEpisodes = new ArrayList();
    private List<Season> seasons = new ArrayList();
    private int currentSeasonId = 0;
    private int currentPage = 1;
    private String currentSearchQuery = "";
    private boolean isLoadingMore = false;
    private boolean isAscendingOrder = true;
    private boolean isMovie = false;

    public static EpisodesFragment newInstance(int contentId) {
        EpisodesFragment episodesFragment = new EpisodesFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("content_id", contentId);
        episodesFragment.setArguments(bundle);
        return episodesFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.contentId = getArguments().getInt("content_id", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FragmentEpisodesBinding fragmentEpisodesBindingInflate = FragmentEpisodesBinding.inflate(inflater, container, false);
        this.binding = fragmentEpisodesBindingInflate;
        return fragmentEpisodesBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewModel();
        handleSafeAreas();
        setupRecyclerView();
        setupSearchAndSort();
        observeData();
        initScrollBehavior();
        fetchInitialData();
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda8
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1451xf685ce84(view, windowInsetsCompat);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topContainer, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda9
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return EpisodesFragment.lambda$handleSafeAreas$1(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$0$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1451xf685ce84(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        view.getLayoutParams().height = insets.top + iApplyDimension;
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    static /* synthetic */ WindowInsetsCompat lambda$handleSafeAreas$1(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top + 20, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    private void initScrollBehavior() {
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 150.0f, getResources().getDisplayMetrics());
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda11
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1453xdd2a0109(iApplyDimension, nestedScrollView, i, i2, i3, i4);
            }
        });
        this.binding.buttonClose2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1454xb029b68(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$3$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1453xdd2a0109(int i, NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        float fMin = Math.min(1.0f, i3 / i);
        this.binding.topheader.setAlpha(fMin);
        if (fMin > 0.6f) {
            float f = (fMin - 0.6f) / 0.4f;
            this.binding.imageContentPoster2.setAlpha(f);
            float f2 = 1.0f - f;
            this.binding.imageContentPoster2.setTranslationY(10.0f * f2);
            this.binding.textContentTitle2.setAlpha(f);
            this.binding.textContentTitle2.setTranslationY(f2 * 5.0f);
        } else {
            this.binding.imageContentPoster2.setAlpha(0.0f);
            this.binding.textContentTitle2.setAlpha(0.0f);
        }
        if (getActivity() instanceof HolderActivity) {
            HolderActivity holderActivity = (HolderActivity) getActivity();
            if (i3 <= 0) {
                holderActivity.setBottomToggleVisible(true);
            } else if (i3 > i5 && i3 > 100) {
                holderActivity.setBottomToggleVisible(false);
            } else if (i3 < i5) {
                holderActivity.setBottomToggleVisible(true);
            }
        }
        if (this.isMovie) {
            return;
        }
        int[] iArr = new int[2];
        this.binding.seasonChipGroup.getLocationOnScreen(iArr);
        if (iArr[1] >= this.binding.topheader.getHeight() + this.binding.topheader.getTop()) {
            if (this.binding.stickySeasonContainer.getVisibility() == 0) {
                this.binding.stickySeasonContainer.animate().alpha(0.0f).setDuration(150L).withEndAction(new Runnable() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1452xaf5166aa();
                    }
                }).start();
            }
        } else if (this.binding.stickySeasonContainer.getVisibility() != 0) {
            this.binding.stickySeasonContainer.setVisibility(0);
            this.binding.stickySeasonContainer.animate().alpha(1.0f).setDuration(200L).start();
        }
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$2$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1452xaf5166aa() {
        this.binding.stickySeasonContainer.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$4$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1454xb029b68(View view) {
        requireActivity().finish();
    }

    private void initViewModel() {
        this.viewModel = (ContentViewModel) new ViewModelProvider(requireActivity()).get(ContentViewModel.class);
    }

    private void fetchInitialData() {
        this.binding.shimmerViewContainer.setVisibility(0);
        this.binding.shimmerViewContainer.startShimmer();
        this.binding.emptyState.setVisibility(8);
        this.binding.episodesRecyclerView.setVisibility(8);
        this.viewModel.fetchVideoDetails(this.contentId, getUserToken());
    }

    private void setupRecyclerView() {
        EpisodeAdapter episodeAdapter = new EpisodeAdapter(requireContext());
        this.episodeAdapter = episodeAdapter;
        episodeAdapter.setOnEpisodeClickListener(new EpisodeAdapter.OnEpisodeClickListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda7
            @Override // com.stardima.adapters.EpisodeAdapter.OnEpisodeClickListener
            public final void onEpisodeClick(Episode episode) {
                m1458x9016bb2f(episode);
            }
        });
        this.binding.episodesRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.binding.episodesRecyclerView.setAdapter(this.episodeAdapter);
        this.binding.episodesRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                if (EpisodesFragment.this.isMovie) {
                    return;
                }
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (linearLayoutManager != null) {
                    int childCount = linearLayoutManager.getChildCount();
                    int itemCount = linearLayoutManager.getItemCount();
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    if (EpisodesFragment.this.isLoadingMore || childCount + iFindFirstVisibleItemPosition < itemCount || iFindFirstVisibleItemPosition < 0 || itemCount < 20) {
                        return;
                    }
                    EpisodesFragment.this.isLoadingMore = true;
                    EpisodesFragment.this.currentPage++;
                    if (EpisodesFragment.this.currentSeasonId > 0) {
                        EpisodesFragment.this.viewModel.fetchEpisodesFromSeason(EpisodesFragment.this.currentSeasonId, EpisodesFragment.this.currentPage, EpisodesFragment.this.currentSearchQuery);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$5$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1458x9016bb2f(Episode episode) {
        if (this.contentDetails == null) {
            return;
        }
        int iIndexOf = this.episodeAdapter.getCurrentList().indexOf(episode);
        Intent intent = new Intent(requireContext(), (Class<?>) SingleEpisodeActivity.class);
        intent.putExtra("episodes_list", (Serializable) this.episodeAdapter.getCurrentList());
        intent.putExtra(SingleEpisodeActivity.EXTRA_INITIAL_POSITION, iIndexOf);
        intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, this.contentDetails.getTitle());
        intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, this.contentId);
        intent.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, this.contentDetails.getType());
        intent.putExtra("video_detail_response", this.contentDetails);
        startActivity(intent);
        markEpisodeAsSeen(episode);
    }

    private void observeData() {
        this.viewModel.getVideoData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1456x523f6429((VideoDetailResponse) obj);
            }
        });
        this.viewModel.getEpisodeData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1457x8017fe88((EpisodeResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeData$6$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1456x523f6429(VideoDetailResponse videoDetailResponse) {
        if (videoDetailResponse != null) {
            this.contentDetails = videoDetailResponse;
            this.binding.textTitle.setText(videoDetailResponse.getTitle());
            this.binding.textContentTitle2.setText(videoDetailResponse.getTitle());
            Glide.with(this).load(videoDetailResponse.getBackgroundUrl()).into(this.binding.imageSeriesThumbnail);
            Glide.with(this).load(videoDetailResponse.getPosterUrl()).into(this.binding.imageContentPoster2);
            this.episodeAdapter.setPoster(videoDetailResponse.getBackgroundUrl());
            if ("movie".equalsIgnoreCase(videoDetailResponse.getType())) {
                setupMovieUI(videoDetailResponse);
            } else {
                setupSeriesUI(videoDetailResponse);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$observeData$7$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1457x8017fe88(EpisodeResponse episodeResponse) {
        if (this.isMovie) {
            return;
        }
        this.binding.shimmerViewContainer.stopShimmer();
        this.binding.shimmerViewContainer.setVisibility(8);
        this.binding.episodesRecyclerView.setVisibility(0);
        this.isLoadingMore = false;
        if (episodeResponse != null && episodeResponse.getData() != null) {
            List<Episode> data = episodeResponse.getData();
            if (episodeResponse.getRequestedPage() == 1) {
                this.allEpisodes.clear();
            }
            this.allEpisodes.addAll(data);
            sortEpisodes();
            if (this.allEpisodes.isEmpty()) {
                showEmptyState();
                return;
            } else {
                this.binding.emptyState.setVisibility(8);
                return;
            }
        }
        if (this.allEpisodes.isEmpty()) {
            showEmptyState();
        }
    }

    private void setupMovieUI(VideoDetailResponse movieDetails) {
        this.isMovie = true;
        this.binding.searchcard.setVisibility(8);
        this.binding.searchBar.setVisibility(8);
        this.binding.clearButton.setVisibility(8);
        this.binding.buttonSortOrder.setVisibility(8);
        this.binding.seasonChipGroup.setVisibility(8);
        this.binding.stickySeasonContainer.setVisibility(8);
        this.binding.shimmerViewContainer.stopShimmer();
        this.binding.shimmerViewContainer.setVisibility(8);
        this.binding.episodesRecyclerView.setVisibility(0);
        Episode episode = new Episode();
        episode.setId(movieDetails.getId());
        episode.setTitle("الفيلم");
        episode.setEpisodeNumber(1);
        episode.setServers(movieDetails.getServers());
        this.allEpisodes.clear();
        this.allEpisodes.add(episode);
        this.episodeAdapter.setData(this.allEpisodes);
        if (movieDetails.getServers() == null || movieDetails.getServers().isEmpty()) {
            showEmptyState();
        } else {
            this.binding.emptyState.setVisibility(8);
        }
    }

    private void setupSeriesUI(VideoDetailResponse seriesDetails) {
        this.isMovie = false;
        this.binding.searchcard.setVisibility(0);
        this.binding.searchBar.setVisibility(0);
        this.binding.buttonSortOrder.setVisibility(0);
        if (seriesDetails.getSeasons() != null && !seriesDetails.getSeasons().isEmpty()) {
            this.seasons = seriesDetails.getSeasons();
            setupSeasonChips();
        } else {
            this.binding.seasonChipGroup.setVisibility(8);
            showEmptyState();
        }
    }

    private void setupSearchAndSort() {
        this.binding.searchBar.addTextChangedListener(new TextWatcher() { // from class: com.stardima.ui.details.fragments.EpisodesFragment.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (EpisodesFragment.this.isMovie) {
                    return;
                }
                EpisodesFragment.this.currentSearchQuery = s.toString();
                EpisodesFragment.this.binding.clearButton.setVisibility(s.length() > 0 ? 0 : 8);
                EpisodesFragment.this.currentPage = 1;
                EpisodesFragment.this.allEpisodes.clear();
                EpisodesFragment.this.episodeAdapter.setData(new ArrayList());
                if (EpisodesFragment.this.currentSeasonId > 0) {
                    EpisodesFragment.this.viewModel.fetchEpisodesFromSeason(EpisodesFragment.this.currentSeasonId, EpisodesFragment.this.currentPage, EpisodesFragment.this.currentSearchQuery);
                }
            }
        });
        this.binding.clearButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1459xf6702723(view);
            }
        });
        this.binding.buttonSortOrder.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1460x2448c182(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSearchAndSort$8$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1459xf6702723(View view) {
        this.binding.searchBar.setText("");
    }

    /* JADX INFO: renamed from: lambda$setupSearchAndSort$9$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1460x2448c182(View view) {
        if (this.isMovie) {
            return;
        }
        this.isAscendingOrder = !this.isAscendingOrder;
        this.binding.buttonSortOrder.setImageResource(this.isAscendingOrder ? R.drawable.ic_sort_descending : R.drawable.ic_sort_ascending);
        sortEpisodes();
    }

    private void setupSeasonChips() {
        List<Season> list = this.seasons;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.binding.seasonChipGroup.setVisibility(0);
        this.binding.seasonChipGroup.removeAllViews();
        this.binding.stickySeasonContainer.setVisibility(8);
        this.binding.stickySeasonChipGroup.removeAllViews();
        int i = 0;
        while (i < this.seasons.size()) {
            Season season = this.seasons.get(i);
            boolean z = i == 0;
            this.binding.seasonChipGroup.addView(createSingleChip(season, z, false));
            this.binding.stickySeasonChipGroup.addView(createSingleChip(season, z, true));
            i++;
        }
        this.binding.stickyButtonSort.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1461x724f1bc5(view);
            }
        });
        loadSeason(this.seasons.get(0).getId());
    }

    /* JADX INFO: renamed from: lambda$setupSeasonChips$10$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1461x724f1bc5(View view) {
        this.binding.buttonSortOrder.performClick();
    }

    private void loadSeason(int seasonId) {
        this.currentSeasonId = seasonId;
        this.currentPage = 1;
        this.allEpisodes.clear();
        this.episodeAdapter.setData(new ArrayList());
        this.binding.shimmerViewContainer.setVisibility(0);
        this.viewModel.fetchEpisodesFromSeason(this.currentSeasonId, 1, this.currentSearchQuery);
    }

    private Chip createSingleChip(final Season season, boolean isSelected, final boolean isSticky) {
        final Chip chip = new Chip(requireContext());
        chip.setText(season.getName());
        chip.setCheckable(true);
        chip.setClickable(true);
        chip.setTag(Integer.valueOf(season.getId()));
        chip.setAllCaps(false);
        chip.setCheckedIcon(null);
        chip.setChecked(isSelected);
        chip.setTextAppearance(R.style.TextAppearanceActive);
        chip.setChipBackgroundColor(ContextCompat.getColorStateList(requireContext(), R.color.chip_background_selector));
        chip.setTextColor(ContextCompat.getColorStateList(requireContext(), R.color.chip_text_selector));
        chip.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1450x427bb26d(chip, season, isSticky, view);
            }
        });
        return chip;
    }

    /* JADX INFO: renamed from: lambda$createSingleChip$11$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1450x427bb26d(Chip chip, Season season, boolean z, View view) {
        if (!chip.isChecked()) {
            chip.setChecked(true);
            return;
        }
        loadSeason(season.getId());
        FragmentEpisodesBinding fragmentEpisodesBinding = this.binding;
        updateOtherGroupSelection(z ? fragmentEpisodesBinding.seasonChipGroup : fragmentEpisodesBinding.stickySeasonChipGroup, season.getId());
    }

    private void updateOtherGroupSelection(ChipGroup group, int seasonId) {
        for (int i = 0; i < group.getChildCount(); i++) {
            Chip chip = (Chip) group.getChildAt(i);
            if (chip.getTag() != null && ((Integer) chip.getTag()).intValue() == seasonId) {
                chip.setChecked(true);
                View view = (View) group.getParent();
                if (view instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) view).smoothScrollTo(chip.getLeft() - view.getPaddingLeft(), 0);
                    return;
                }
                return;
            }
        }
    }

    private void sortEpisodes() {
        if (this.allEpisodes.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.allEpisodes);
        if (!this.isAscendingOrder) {
            Collections.reverse(arrayList);
        }
        this.episodeAdapter.setData(arrayList);
    }

    private void markEpisodeAsSeen(final Episode episode) {
        final EpisodeSeenRepository episodeSeenRepository = EpisodeSeenRepository.getInstance(requireContext());
        episodeSeenRepository.isEpisodeSeen(episode.getId(), new Consumer() { // from class: com.stardima.ui.details.fragments.EpisodesFragment$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                m1455x5df19a3d(episodeSeenRepository, episode, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$markEpisodeAsSeen$12$com-stardima-ui-details-fragments-EpisodesFragment, reason: not valid java name */
    /* synthetic */ void m1455x5df19a3d(EpisodeSeenRepository episodeSeenRepository, Episode episode, Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        episodeSeenRepository.markEpisodeAsSeen(episode.getId());
        int iIndexOf = this.episodeAdapter.getCurrentList().indexOf(episode);
        if (iIndexOf != -1) {
            this.episodeAdapter.notifyItemChanged(iIndexOf);
        }
    }

    private void showEmptyState() {
        this.binding.shimmerViewContainer.setVisibility(8);
        this.binding.emptyState.setVisibility(0);
    }

    public String getUserToken() {
        return SecureSettingsManager.getInstance(requireContext()).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }
}
