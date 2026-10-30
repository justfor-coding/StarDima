package com.stardima.ui.more.library;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.ContinueWatchingAdapter;
import com.stardima.adapters.LibraryHorizontalAdapter;
import com.stardima.databinding.FragmentLibraryBinding;
import com.stardima.databinding.LayoutSectionHeaderBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Episode;
import com.stardima.models.Library;
import com.stardima.models.video;
import com.stardima.repository.ProgressRepository;
import com.stardima.response.ContinueWatchingResponse;
import com.stardima.response.LibraryResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.home.HomeViewModel;
import com.stardima.ui.tools.IOSDialog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class LibraryFragment extends Fragment {
    private static final String TAG = "LibraryFragment";
    private FragmentLibraryBinding binding;
    private video clickedContent;
    private Episode clickedEpisode;
    private ContinueWatchingAdapter continueWatchingAdapter;
    private LibraryHorizontalAdapter favoritesAdapter;
    private LibraryHorizontalAdapter historyAdapter;
    private HomeViewModel homeViewModel;
    private LibraryViewModel libraryViewModel;
    private AlertDialog loadingDialog;
    private RecyclerView.RecycledViewPool sharedViewPool;
    private LibraryHorizontalAdapter watchLaterAdapter;
    private LibraryHorizontalAdapter watchingNowAdapter;
    private final Map<String, Integer> currentPageMap = new HashMap();
    private final Map<String, Boolean> isLoadingMap = new HashMap();
    private final Map<String, Boolean> isLastPageMap = new HashMap();
    private final String TYPE_CONTINUE_WATCHING = "continue_watching";
    private final String TYPE_WATCHING_NOW = "watching_now";
    private final String TYPE_WATCH_LATER = "watch_later";
    private final String TYPE_FAVORITES = "favorites";
    private final String TYPE_HISTORY = "history";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FragmentLibraryBinding fragmentLibraryBindingInflate = FragmentLibraryBinding.inflate(inflater, container, false);
        this.binding = fragmentLibraryBindingInflate;
        return fragmentLibraryBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.sharedViewPool = new RecyclerView.RecycledViewPool();
        initViewModels();
        setupAllRecyclerViews();
        setupHeaders();
        observeViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        fetchAllInitialData();
    }

    private void initViewModels() {
        this.libraryViewModel = (LibraryViewModel) new ViewModelProvider(requireActivity()).get(LibraryViewModel.class);
        this.homeViewModel = (HomeViewModel) new ViewModelProvider(this).get(HomeViewModel.class);
        this.binding.libraryScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                m1644x199b18c0(view, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViewModels$0$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1644x199b18c0(View view, int i, int i2, int i3, int i4) {
        int i5 = i2 - i4;
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            if (i5 > 15) {
                mainActivity.hideBottomNav();
            } else if (i5 < -15) {
                mainActivity.showBottomNav();
            }
        }
    }

    private void setupHeaders() {
        setHeader(this.binding.headerContinueWatching, "أكمل المشاهدة الآن", "تابع من حيث توقفت");
        setHeader(this.binding.headerWatchingNow, "اتابعه", "المسلسلات والأفلام التي تتابعها حالياً");
        setHeader(this.binding.headerWatchLater, "سأشاهده لاحقاً", "قائمتك للمشاهدة في المستقبل");
        setHeader(this.binding.headerFavorites, "المفضلة", "أعمالك التي قمت بتفضيلها");
        setHeader(this.binding.headerHistory, "سجل المشاهدة", "كل ما شاهدته مؤخراً");
    }

    private void setHeader(LayoutSectionHeaderBinding headerView, String title, String subtitle) {
        headerView.sectionTitle.setText(title);
        headerView.sectionSubtitle.setText(subtitle);
    }

    private void setupAllRecyclerViews() {
        ContinueWatchingAdapter continueWatchingAdapter = new ContinueWatchingAdapter(this.homeViewModel, requireContext());
        this.continueWatchingAdapter = continueWatchingAdapter;
        continueWatchingAdapter.setOnItemClickListener(new ContinueWatchingAdapter.OnItemClickListener() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda5
            @Override // com.stardima.adapters.ContinueWatchingAdapter.OnItemClickListener
            public final void onItemClick(ContinueWatchingResponse.Item item) {
                m1650x99f7646d(item);
            }
        });
        this.continueWatchingAdapter.setOnLibraryItemLongClickListener(new ContinueWatchingAdapter.OnLibraryItemLongClickListener() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda6
            @Override // com.stardima.adapters.ContinueWatchingAdapter.OnLibraryItemLongClickListener
            public final void onItemLongPressed(ContinueWatchingResponse.Item item, int i) {
                m1652xc65e0d4a(item, i);
            }
        });
        setupRecyclerView(this.binding.continueWatchingRecyclerView, this.continueWatchingAdapter, "continue_watching", null);
        this.watchingNowAdapter = new LibraryHorizontalAdapter(requireContext());
        setupRecyclerView(this.binding.watchingNowRecyclerView, this.watchingNowAdapter, "watching_now", this.sharedViewPool);
        addLibraryItemListeners(this.watchingNowAdapter, "watching_now");
        this.watchLaterAdapter = new LibraryHorizontalAdapter(requireContext());
        setupRecyclerView(this.binding.watchLaterRecyclerView, this.watchLaterAdapter, "watch_later", this.sharedViewPool);
        addLibraryItemListeners(this.watchLaterAdapter, "watch_later");
        this.favoritesAdapter = new LibraryHorizontalAdapter(requireContext());
        setupRecyclerView(this.binding.favoritesRecyclerView, this.favoritesAdapter, "favorites", this.sharedViewPool);
        addLibraryItemListeners(this.favoritesAdapter, "favorites");
        this.historyAdapter = new LibraryHorizontalAdapter(requireContext());
        setupRecyclerView(this.binding.historyRecyclerView, this.historyAdapter, "history", this.sharedViewPool);
        addLibraryItemListeners(this.historyAdapter, "history");
    }

    /* JADX INFO: renamed from: lambda$setupAllRecyclerViews$1$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1650x99f7646d(ContinueWatchingResponse.Item item) {
        showLoadingDialog();
        if (!item.getVideo().isSeries()) {
            MainActivity.openContentPage(item.getVideo().getVideoId(), requireContext());
            hideLoadingDialog();
            return;
        }
        this.clickedContent = item.getVideo();
        Episode episodeConvertVideoToEpisode = convertVideoToEpisode(item.getVideo(), item.getEpisodeId());
        this.clickedEpisode = episodeConvertVideoToEpisode;
        episodeConvertVideoToEpisode.setSeason_number(item.getSeasonTitle());
        this.homeViewModel.fetchAllEpisodesForSeason(item.getVideo().getSeason_id());
    }

    /* JADX INFO: renamed from: lambda$setupAllRecyclerViews$4$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1652xc65e0d4a(final ContinueWatchingResponse.Item item, final int i) {
        String videoName;
        if (item.getVideo().isSeries()) {
            videoName = item.getVideo().getVideoName() + " - الموسم " + item.getSeasonTitle() + " - الحلقة " + item.getEpisodeTitle();
        } else {
            videoName = item.getVideo().getVideoName();
        }
        new IOSDialog.Builder(requireContext()).setTitle("حذف من إكمال المشاهدة").setMessage("هل أنت متأكد أنك تريد حذف '" + videoName + "'؟").setPositiveButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                m1651x536ef20c(item, i, dialogInterface, i2);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$setupAllRecyclerViews$2$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1651x536ef20c(final ContinueWatchingResponse.Item item, final int i, final DialogInterface dialogInterface, int i2) {
        String userToken = getUserToken();
        if (userToken == null) {
            Toast.makeText(requireContext(), "المرجو تسجيل الدخول أولاً", 0).show();
        } else {
            this.homeViewModel.deleteContinueWatchingItem(item.getId(), userToken, new Callback<Void>() { // from class: com.stardima.ui.more.library.LibraryFragment.1
                @Override // retrofit2.Callback
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(LibraryFragment.this.requireContext(), "تم الحذف بنجاح", 0).show();
                        LibraryFragment.this.continueWatchingAdapter.removeItem(i);
                        ProgressRepository progressRepository = new ProgressRepository(LibraryFragment.this.requireContext());
                        if (item.getVideo().isMovie()) {
                            progressRepository.deleteVideoProgress(String.valueOf(item.getVideo().getVideoId()), null);
                        } else {
                            progressRepository.deleteEpisodeProgress(String.valueOf(item.getEpisodeId()), null);
                        }
                        LibraryFragment.this.homeViewModel.fetchContinueWatching(1, 30, LibraryFragment.this.getUserToken());
                    } else {
                        Toast.makeText(LibraryFragment.this.requireContext(), "حدث خطأ أثناء الحذف", 0).show();
                    }
                    dialogInterface.dismiss();
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<Void> call, Throwable t) {
                    Toast.makeText(LibraryFragment.this.requireContext(), "فشل الاتصال بالخادم", 0).show();
                    dialogInterface.dismiss();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.stardima.ui.more.library.LibraryFragment$2, reason: invalid class name */
    class AnonymousClass2 implements LibraryHorizontalAdapter.OnItemClickListener {
        final /* synthetic */ LibraryHorizontalAdapter val$adapter;

        AnonymousClass2(final LibraryHorizontalAdapter val$adapter) {
            this.val$adapter = val$adapter;
        }

        @Override // com.stardima.adapters.LibraryHorizontalAdapter.OnItemClickListener
        public void onItemClick(Library item) {
            MainActivity.openContentPage(item.getId(), LibraryFragment.this.requireContext());
        }

        @Override // com.stardima.adapters.LibraryHorizontalAdapter.OnItemClickListener
        public void onItemLongClick(final Library item, final int position) {
            IOSDialog.Builder message = new IOSDialog.Builder(LibraryFragment.this.requireContext()).setTitle("حذف من مكتبتي").setMessage("هل أنت متأكد أنك تريد حذف '" + item.getTitle() + "'؟");
            final LibraryHorizontalAdapter libraryHorizontalAdapter = this.val$adapter;
            message.setPositiveButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.library.LibraryFragment$2$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1653xf1b0746d(item, libraryHorizontalAdapter, position, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", (DialogInterface.OnClickListener) null).show();
        }

        /* JADX INFO: renamed from: lambda$onItemLongClick$0$com-stardima-ui-more-library-LibraryFragment$2, reason: not valid java name */
        /* synthetic */ void m1653xf1b0746d(Library library, final LibraryHorizontalAdapter libraryHorizontalAdapter, final int i, DialogInterface dialogInterface, int i2) {
            String userToken = LibraryFragment.this.getUserToken();
            if (userToken == null) {
                return;
            }
            LibraryFragment.this.libraryViewModel.deleteLibraryItem(userToken, library.getUserLibraryId(), new Callback<Void>() { // from class: com.stardima.ui.more.library.LibraryFragment.2.1
                @Override // retrofit2.Callback
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if (response.isSuccessful()) {
                        libraryHorizontalAdapter.removeItem(i);
                        Toast.makeText(LibraryFragment.this.getContext(), "تم الحذف", 0).show();
                    } else {
                        Toast.makeText(LibraryFragment.this.getContext(), "فشل الحذف", 0).show();
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<Void> call, Throwable t) {
                    Toast.makeText(LibraryFragment.this.getContext(), "خطأ في الشبكة", 0).show();
                }
            });
        }
    }

    private void addLibraryItemListeners(LibraryHorizontalAdapter adapter, String type) {
        adapter.setOnItemClickListener(new AnonymousClass2(adapter));
    }

    private void setupRecyclerView(RecyclerView recyclerView, RecyclerView.Adapter adapter, final String type, RecyclerView.RecycledViewPool pool) {
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        linearLayoutManager.setInitialPrefetchItemCount(4);
        recyclerView.setItemViewCacheSize(10);
        recyclerView.setHasFixedSize(true);
        if (pool != null) {
            recyclerView.setRecycledViewPool(pool);
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(adapter);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.more.library.LibraryFragment.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                super.onScrolled(recyclerView2, dx, dy);
                if (dx <= 0) {
                    return;
                }
                int childCount = linearLayoutManager.getChildCount();
                int itemCount = linearLayoutManager.getItemCount();
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                boolean zBooleanValue = ((Boolean) LibraryFragment.this.isLoadingMap.getOrDefault(type, false)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) LibraryFragment.this.isLastPageMap.getOrDefault(type, false)).booleanValue();
                if (zBooleanValue || zBooleanValue2 || childCount + iFindFirstVisibleItemPosition < itemCount - 3) {
                    return;
                }
                LibraryFragment.this.loadMoreData(type);
            }
        });
    }

    private void observeViewModel() {
        this.libraryViewModel.getLibraryData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1645x5e976dd2((LibraryResponse) obj);
            }
        });
        this.homeViewModel.getContinueWatchingData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1646x180efb71((ContinueWatchingResponse) obj);
            }
        });
        this.homeViewModel.getFullEpisodeList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1647xd1868910((List) obj);
            }
        });
        this.homeViewModel.getIsLoadingFullEpisodeList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1648x8afe16af((Boolean) obj);
            }
        });
        this.libraryViewModel.getError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1649x4475a44e((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$5$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1645x5e976dd2(LibraryResponse libraryResponse) {
        if (libraryResponse == null || this.binding == null) {
            return;
        }
        String type = libraryResponse.getType();
        List<Library> data = libraryResponse.getData();
        int iIntValue = this.currentPageMap.getOrDefault(type, 1).intValue();
        this.isLoadingMap.put(type, false);
        setSectionProgressBarVisibility(type, false);
        if (data == null) {
            if (iIntValue == 1) {
                setSectionVisibility(type, false);
                return;
            }
            return;
        }
        LibraryHorizontalAdapter adapterForType = getAdapterForType(type);
        if (adapterForType != null) {
            if (iIntValue == 1) {
                adapterForType.setData(data);
            } else {
                adapterForType.addData(data);
            }
            checkIfLibraryIsEmpty();
            setSectionVisibility(type, adapterForType.getItemCount() > 0);
        }
        if (iIntValue >= libraryResponse.getLastPage()) {
            this.isLastPageMap.put(type, true);
        }
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$6$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1646x180efb71(ContinueWatchingResponse continueWatchingResponse) {
        if (this.binding == null) {
            return;
        }
        this.isLoadingMap.put("continue_watching", false);
        setSectionProgressBarVisibility("continue_watching", false);
        if (continueWatchingResponse == null || continueWatchingResponse.getData() == null) {
            return;
        }
        int iIntValue = this.currentPageMap.getOrDefault("continue_watching", 1).intValue();
        checkIfLibraryIsEmpty();
        if (iIntValue == 1) {
            this.continueWatchingAdapter.submitList(new ArrayList(continueWatchingResponse.getData()));
        } else {
            this.continueWatchingAdapter.submitList(continueWatchingResponse.getData());
        }
        setSectionVisibility("continue_watching", this.continueWatchingAdapter.getItemCount() > 0);
        if (continueWatchingResponse.getMeta() == null || iIntValue < continueWatchingResponse.getMeta().getLastPage()) {
            return;
        }
        this.isLastPageMap.put("continue_watching", true);
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$7$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1647xd1868910(List list) {
        if (this.binding == null || list == null || list.isEmpty() || this.clickedContent == null || this.clickedEpisode == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                i = -1;
                break;
            } else if (((Episode) list.get(i)).getId() == this.clickedEpisode.getId()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            launchPlayer(this.clickedEpisode, this.clickedContent, list, i);
        } else {
            Episode episode = this.clickedEpisode;
            launchPlayer(episode, this.clickedContent, Collections.singletonList(episode), 0);
        }
        this.clickedContent = null;
        this.clickedEpisode = null;
        this.homeViewModel.clearFullEpisodeListData();
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$8$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1648x8afe16af(Boolean bool) {
        if (this.binding == null) {
            return;
        }
        if (bool.booleanValue()) {
            showLoadingDialog();
        } else {
            hideLoadingDialog();
        }
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$9$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1649x4475a44e(String str) {
        if (this.binding == null || str == null) {
            return;
        }
        SplashScreen.showApiErrorDialog(requireContext(), str);
        setAllSectionsProgressBarVisibility(false);
    }

    private void launchPlayer(Episode episode, video content, List<Episode> episodeList, int selectedPosition) {
        if (getContext() == null || content == null || episodeList == null || episodeList.isEmpty()) {
            return;
        }
        VideoDetailResponse videoDetailResponseConvertVideoToResponse = convertVideoToResponse(content);
        Intent intent = new Intent(getContext(), (Class<?>) SingleEpisodeActivity.class);
        intent.putExtra("episodes_list", new ArrayList(episodeList));
        intent.putExtra(SingleEpisodeActivity.EXTRA_INITIAL_POSITION, selectedPosition);
        intent.putExtra("video_detail_response", videoDetailResponseConvertVideoToResponse);
        intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, content.getVideoName());
        intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, content.getVideoId());
        intent.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, videoDetailResponseConvertVideoToResponse.getType());
        getContext().startActivity(intent);
    }

    private VideoDetailResponse convertVideoToResponse(video v) {
        String str;
        VideoDetailResponse videoDetailResponse = new VideoDetailResponse();
        videoDetailResponse.setId(v.getVideoId());
        videoDetailResponse.setTitle(v.getVideoName());
        videoDetailResponse.setDescription(v.getVideoDescription());
        videoDetailResponse.setYear(v.getVideoRelease());
        videoDetailResponse.setPosterUrl(v.getVideoCover());
        videoDetailResponse.setBackgroundUrl(v.getVideoLandscapeCover());
        videoDetailResponse.setVideoParent(v.getVideoParent());
        videoDetailResponse.setVideoQuality(v.getVideoQuality());
        videoDetailResponse.setStatusText(v.getCompletionStatus());
        videoDetailResponse.setSeasons_count(v.getSeasonCount());
        videoDetailResponse.setVideoCasts(v.getVideoCasts());
        videoDetailResponse.setTags(v.getVideoTags());
        videoDetailResponse.setCategories(v.getCategories());
        if (v.isSeries()) {
            str = "series";
        } else {
            str = v.isMovie() ? "movie" : "unknown";
        }
        videoDetailResponse.setType(str);
        return videoDetailResponse;
    }

    private void checkIfLibraryIsEmpty() {
        FragmentLibraryBinding fragmentLibraryBinding = this.binding;
        if (fragmentLibraryBinding == null) {
            return;
        }
        fragmentLibraryBinding.emptyLibraryLayout.setVisibility(8);
        ContinueWatchingAdapter continueWatchingAdapter = this.continueWatchingAdapter;
        if (continueWatchingAdapter == null || this.watchingNowAdapter == null || this.watchLaterAdapter == null || this.favoritesAdapter == null || this.historyAdapter == null) {
            return;
        }
        boolean z = (((continueWatchingAdapter.getItemCount() + this.watchingNowAdapter.getItemCount()) + this.watchLaterAdapter.getItemCount()) + this.favoritesAdapter.getItemCount()) + this.historyAdapter.getItemCount() == 0;
        this.binding.libraryScrollView.setVisibility(z ? 8 : 0);
        this.binding.emptyLibraryLayout.setVisibility(z ? 0 : 8);
        if (z) {
            this.binding.browseContentButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1642x3e851995(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$checkIfLibraryIsEmpty$10$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1642x3e851995(View view) {
        MainActivity.openSearchFragment(getContext());
    }

    private void fetchAllInitialData() {
        FragmentLibraryBinding fragmentLibraryBinding = this.binding;
        if (fragmentLibraryBinding == null) {
            return;
        }
        fragmentLibraryBinding.progressBar.setVisibility(0);
        fetchDataForType("watching_now", 1);
        fetchDataForType("watch_later", 1);
        fetchDataForType("favorites", 1);
        fetchDataForType("history", 1);
        fetchDataForType("continue_watching", 1);
        this.binding.getRoot().postDelayed(new Runnable() { // from class: com.stardima.ui.more.library.LibraryFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1643xcee90d4e();
            }
        }, 1500L);
    }

    /* JADX INFO: renamed from: lambda$fetchAllInitialData$11$com-stardima-ui-more-library-LibraryFragment, reason: not valid java name */
    /* synthetic */ void m1643xcee90d4e() {
        FragmentLibraryBinding fragmentLibraryBinding = this.binding;
        if (fragmentLibraryBinding != null) {
            fragmentLibraryBinding.progressBar.setVisibility(8);
        }
    }

    private void fetchDataForType(String type, int page) {
        String userToken = getUserToken();
        if (userToken == null) {
            return;
        }
        this.currentPageMap.put(type, Integer.valueOf(page));
        this.isLoadingMap.put(type, true);
        this.isLastPageMap.put(type, false);
        setSectionProgressBarVisibility(type, true);
        if (type.equals("continue_watching")) {
            this.homeViewModel.fetchContinueWatching(page, 30, userToken);
        } else {
            this.libraryViewModel.fetchLibraryByType(userToken, type, page);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadMoreData(String type) {
        fetchDataForType(type, this.currentPageMap.getOrDefault(type, 1).intValue() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUserToken() {
        if (getContext() == null) {
            return null;
        }
        return SecureSettingsManager.getInstance(requireContext()).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    private LibraryHorizontalAdapter getAdapterForType(String type) {
        type.hashCode();
        switch (type) {
            case "favorites":
                return this.favoritesAdapter;
            case "watching_now":
                return this.watchingNowAdapter;
            case "history":
                return this.historyAdapter;
            case "watch_later":
                return this.watchLaterAdapter;
            default:
                return null;
        }
    }

    private void setSectionVisibility(String type, boolean isVisible) {
        View sectionViewForType = getSectionViewForType(type);
        if (sectionViewForType != null) {
            sectionViewForType.setVisibility(isVisible ? 0 : 8);
        }
    }

    private View getSectionViewForType(String type) {
        if (this.binding == null) {
            return null;
        }
        type.hashCode();
        switch (type) {
            case "favorites":
                return this.binding.favoritesSection;
            case "continue_watching":
                return this.binding.continueWatchingSection;
            case "watching_now":
                return this.binding.watchingNowSection;
            case "history":
                return this.binding.historySection;
            case "watch_later":
                return this.binding.watchLaterSection;
            default:
                return null;
        }
    }

    private void setSectionProgressBarVisibility(String type, boolean isVisible) {
        LayoutSectionHeaderBinding headerViewForType = getHeaderViewForType(type);
        if (headerViewForType != null) {
            headerViewForType.sectionProgressBar.setVisibility(isVisible ? 0 : 8);
        }
    }

    private void setAllSectionsProgressBarVisibility(boolean isVisible) {
        setSectionProgressBarVisibility("continue_watching", isVisible);
        setSectionProgressBarVisibility("watching_now", isVisible);
        setSectionProgressBarVisibility("watch_later", isVisible);
        setSectionProgressBarVisibility("favorites", isVisible);
        setSectionProgressBarVisibility("history", isVisible);
    }

    private LayoutSectionHeaderBinding getHeaderViewForType(String type) {
        if (this.binding == null) {
            return null;
        }
        type.hashCode();
        switch (type) {
            case "favorites":
                return this.binding.headerFavorites;
            case "continue_watching":
                return this.binding.headerContinueWatching;
            case "watching_now":
                return this.binding.headerWatchingNow;
            case "history":
                return this.binding.headerHistory;
            case "watch_later":
                return this.binding.headerWatchLater;
            default:
                return null;
        }
    }

    private void showLoadingDialog() {
        AlertDialog alertDialog = this.loadingDialog;
        if ((alertDialog == null || !alertDialog.isShowing()) && getContext() != null) {
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_loading, (ViewGroup) null);
            AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
            builder.setView(viewInflate);
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            this.loadingDialog = alertDialogCreate;
            if (alertDialogCreate.getWindow() != null) {
                this.loadingDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            this.loadingDialog.show();
        }
    }

    private void hideLoadingDialog() {
        AlertDialog alertDialog = this.loadingDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.loadingDialog.dismiss();
    }

    public static Episode convertVideoToEpisode(video v, int episodeId) {
        Episode episode = new Episode();
        episode.setId(episodeId);
        episode.setTitle(v.getVideoName());
        episode.setEpisodeNumber(v.getEpisode_number());
        episode.setSeason_number(String.valueOf(v.getVideoSeason()));
        episode.setSeasonId(v.getSeason_id());
        episode.setServers(v.getServers());
        return episode;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        hideLoadingDialog();
        this.loadingDialog = null;
        FragmentLibraryBinding fragmentLibraryBinding = this.binding;
        if (fragmentLibraryBinding != null) {
            fragmentLibraryBinding.continueWatchingRecyclerView.setAdapter(null);
            this.binding.watchingNowRecyclerView.setAdapter(null);
            this.binding.watchLaterRecyclerView.setAdapter(null);
            this.binding.favoritesRecyclerView.setAdapter(null);
            this.binding.historyRecyclerView.setAdapter(null);
        }
        this.binding = null;
    }
}
