package com.stardima.ui.home;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.ArtistTabsAdapter;
import com.stardima.adapters.GridAdapter;
import com.stardima.adapters.SliderAdapter;
import com.stardima.databinding.FragmentHomeBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.Tab;
import com.stardima.models.video;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.repository.TabRepository;
import com.stardima.response.HomeResponse;
import com.stardima.response.NotificationResponse;
import com.stardima.response.SearchByOptionResponse;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.dashboard.SearchActivity;
import com.stardima.ui.home.notification.NotificationsActivity;
import com.stardima.ui.tools.AutoSlider;
import com.stardima.ui.tools.IOSDialog;
import com.tonyodev.fetch2.util.FetchDefaults;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class HomeFragment extends Fragment implements ArtistTabsAdapter.OnTabClickListener {
    private static final String DEFAULT_TAB_TYPE = "trending";
    private static final long NOTIFICATION_CHECK_INTERVAL = 120000;
    private static final String PREFS_NAME = "app_prefs";
    private static final String PREF_SHOW_TABS = "pref_show_tabs";
    private static final String PREF_TABS_INITIALIZED = "tabs_initialized";
    private static final String PREF_TABS_POSITION = "pref_tabs_pos";
    private ArtistTabsAdapter artistTabsAdapter;
    private AutoSlider autoSlider;
    private FragmentHomeBinding binding;
    private View gradientHeader;
    private GridAdapter gridAdapter;
    private HomeViewModel homeViewModel;
    private ViewPager2.OnPageChangeCallback pageChangeCallback;
    private SliderAdapter sliderAdapter;
    private TabRepository tabRepository;
    private long lastNotificationCheckTime = 0;
    private Boolean includealltabs = false;
    private boolean isLoading = false;
    private boolean isLastPage = false;
    private int currentPage = 1;
    private Tab currentTab = null;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FragmentHomeBinding fragmentHomeBindingInflate = FragmentHomeBinding.inflate(inflater, container, false);
        this.binding = fragmentHomeBindingInflate;
        return fragmentHomeBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.homeViewModel = (HomeViewModel) new ViewModelProvider(requireActivity()).get(HomeViewModel.class);
        this.tabRepository = new TabRepository(requireContext());
        this.gradientHeader = view.findViewById(R.id.gradientHeader);
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) requireActivity()).hideStatusBar();
        }
        setupArtistTabsRecyclerView();
        setupRecyclerView();
        startGradientAnimation();
        applyTabSettings();
        observeViewModel();
        observeErrors();
        loadTabsFromDb();
        updateNotificationCount();
        if (areTabsInitialized()) {
            return;
        }
        this.homeViewModel.fetchHomeData(this.includealltabs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void applyTabSettings() {
        if (this.binding == null) {
            return;
        }
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("app_prefs", 0);
        boolean z = sharedPreferences.getBoolean(PREF_SHOW_TABS, true);
        String string = sharedPreferences.getString(PREF_TABS_POSITION, "TOP");
        ArtistTabsAdapter artistTabsAdapter = this.artistTabsAdapter;
        if (artistTabsAdapter != null && artistTabsAdapter.getItemCount() > 0 && z) {
            this.binding.tabsRecyclerView.setVisibility(0);
        } else {
            this.binding.tabsRecyclerView.setVisibility(8);
        }
        RecyclerView recyclerView = this.binding.tabsRecyclerView;
        RelativeLayout relativeLayout = this.binding.gridContainer;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.removeRule(10);
        layoutParams.removeRule(12);
        layoutParams2.removeRule(3);
        layoutParams2.removeRule(2);
        if ("BOTTOM".equals(string)) {
            layoutParams.addRule(12);
            layoutParams2.addRule(2, R.id.tabsRecyclerView);
            layoutParams2.addRule(10);
            recyclerView.setPadding(0, 0, 0, (int) (getResources().getDisplayMetrics().density * 8.0f));
        } else {
            layoutParams.addRule(10);
            layoutParams2.addRule(3, R.id.tabsRecyclerView);
            layoutParams2.addRule(12);
            recyclerView.setPadding(0, 0, 0, 0);
        }
        recyclerView.setLayoutParams(layoutParams);
        relativeLayout.setLayoutParams(layoutParams2);
        this.binding.contentContainer.requestLayout();
    }

    private void updateNotificationCount() {
        String userToken = FirebaseAuthManager.getUserToken(requireContext());
        if (userToken == null) {
            this.binding.txtBadgeCount.setVisibility(8);
        } else {
            ((ApiService) ApiClient.getRetrofit(requireContext()).create(ApiService.class)).getUnreadCount("Bearer " + userToken).enqueue(new Callback<NotificationResponse>() { // from class: com.stardima.ui.home.HomeFragment.1
                @Override // retrofit2.Callback
                public void onResponse(Call<NotificationResponse> call, Response<NotificationResponse> response) {
                    if (HomeFragment.this.binding == null || !response.isSuccessful() || response.body() == null) {
                        return;
                    }
                    int unreadCount = response.body().getUnreadCount();
                    if (unreadCount > 0) {
                        HomeFragment.this.binding.txtBadgeCount.setVisibility(0);
                        if (unreadCount > 99) {
                            HomeFragment.this.binding.txtBadgeCount.setText("99+");
                        } else {
                            HomeFragment.this.binding.txtBadgeCount.setText(String.valueOf(unreadCount));
                        }
                    } else {
                        HomeFragment.this.binding.txtBadgeCount.setVisibility(8);
                    }
                    HomeFragment.this.lastNotificationCheckTime = System.currentTimeMillis();
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<NotificationResponse> call, Throwable t) {
                    Log.e("ContentValues", "Failed to fetch notification count", t);
                }
            });
        }
    }

    private void setupRecyclerView() {
        this.binding.recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        this.binding.recyclerView.addItemDecoration(new SearchActivity.GridSpacingItemDecoration(3, (int) (getResources().getDisplayMetrics().density * 5.0f), true));
        this.binding.recyclerView.setHasFixedSize(true);
        this.gridAdapter = new GridAdapter(requireContext(), new GridAdapter.OnEpisodeActionListener() { // from class: com.stardima.ui.home.HomeFragment.2
            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onDownloadEpisode(video videoItem) {
            }

            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onWatchEpisode(video videoItem) {
            }

            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onShowDetails(video videoItem) {
                MainActivity.openContentPage(videoItem.getVideoId(), HomeFragment.this.requireContext());
            }
        });
        this.binding.recyclerView.setAdapter(this.gridAdapter);
        this.binding.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.home.HomeFragment.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                GridLayoutManager gridLayoutManager;
                super.onScrolled(recyclerView, dx, dy);
                if (HomeFragment.this.getActivity() instanceof MainActivity) {
                    MainActivity mainActivity = (MainActivity) HomeFragment.this.getActivity();
                    if (dy > 15) {
                        mainActivity.hideBottomNav();
                    } else if (dy < -15) {
                        mainActivity.showBottomNav();
                    }
                }
                if (dy > 0 && (gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager()) != null) {
                    int childCount = gridLayoutManager.getChildCount();
                    int itemCount = gridLayoutManager.getItemCount();
                    int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
                    if (HomeFragment.this.isLoading || HomeFragment.this.isLastPage || childCount + iFindFirstVisibleItemPosition < itemCount - 3) {
                        return;
                    }
                    HomeFragment.this.loadNextPage();
                }
            }
        });
    }

    private void startGradientAnimation() {
        Random random = new Random();
        final float[] fArr = {random.nextInt(360), 0.6f, (random.nextFloat() * 0.2f) + 0.3f};
        final float[] fArr2 = {random.nextInt(360), 0.6f, (random.nextFloat() * 0.2f) + 0.3f};
        int iHSVToColor = Color.HSVToColor(fArr);
        Color.HSVToColor(fArr2);
        this.gradientHeader.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iHSVToColor, ViewCompat.MEASURED_STATE_MASK}));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(4000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda14
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                m1511xd807d891(fArr, fArr2, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: lambda$startGradientAnimation$0$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1511xd807d891(float[] fArr, float[] fArr2, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = fArr[0];
        float f2 = f + ((fArr2[0] - f) * animatedFraction);
        float f3 = fArr[2];
        this.gradientHeader.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.HSVToColor(new float[]{f2, 0.6f, f3 + (animatedFraction * (fArr2[2] - f3))}), ViewCompat.MEASURED_STATE_MASK}));
    }

    private void setupArtistTabsRecyclerView() {
        final RecyclerView recyclerView = this.binding.tabsRecyclerView;
        ArtistTabsAdapter artistTabsAdapter = new ArtistTabsAdapter(requireContext(), new ArrayList(), this, new ArtistTabsAdapter.OnTabLongClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda2
            @Override // com.stardima.adapters.ArtistTabsAdapter.OnTabLongClickListener
            public final void onArtistTabLongClick(Tab tab, int i) {
                m1507x3797026e(tab, i);
            }
        });
        this.artistTabsAdapter = artistTabsAdapter;
        recyclerView.setAdapter(artistTabsAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        new LinearSnapHelper().attachToRecyclerView(recyclerView);
        recyclerView.post(new Runnable() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                m1508x9e6fc22f(recyclerView);
            }
        });
        this.binding.addnewtabsbtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1509x54881f0(view);
            }
        });
        this.binding.btnNotifications.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1510x6c2141b1(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupArtistTabsRecyclerView$3$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1507x3797026e(final Tab tab, int i) {
        new IOSDialog.Builder(requireContext()).setTitle("حذف التبويب").setMessage("هل أنت متأكد أنك تريد حذف '" + tab.getTitle() + "'؟").setPositiveButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                m1506x69e582ec(tab, dialogInterface, i2);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$setupArtistTabsRecyclerView$1$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1506x69e582ec(Tab tab, DialogInterface dialogInterface, int i) {
        this.tabRepository.deleteTab(tab.getTitle());
        ArrayList arrayList = new ArrayList(this.artistTabsAdapter.getTabs());
        arrayList.remove(tab);
        m1498lambda$loadTabsFromDb$11$comstardimauihomeHomeFragment(arrayList);
        if (arrayList.isEmpty()) {
            setTabsInitialized(false);
        }
    }

    /* JADX INFO: renamed from: lambda$setupArtistTabsRecyclerView$5$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1509x54881f0(View view) {
        AddTabBottomSheet addTabBottomSheet = new AddTabBottomSheet();
        addTabBottomSheet.setOnTabAddedListener(new AnonymousClass4());
        addTabBottomSheet.show(getParentFragmentManager(), "AddTabBottomSheet");
    }

    /* JADX INFO: renamed from: com.stardima.ui.home.HomeFragment$4, reason: invalid class name */
    class AnonymousClass4 implements AddTabBottomSheet.OnTabAddedListener {
        AnonymousClass4() {
        }

        @Override // com.stardima.ui.home.AddTabBottomSheet.OnTabAddedListener
        public void onTabsAdded(List<Tab> addedTabs) {
            Iterator<Tab> it = addedTabs.iterator();
            while (it.hasNext()) {
                HomeFragment.this.tabRepository.insertTab(it.next());
            }
            HomeFragment.this.loadTabsFromDb();
            Toast.makeText(HomeFragment.this.requireContext(), "تم التحديث", 0).show();
        }

        /* JADX INFO: renamed from: lambda$onSettingsChanged$0$com-stardima-ui-home-HomeFragment$4, reason: not valid java name */
        /* synthetic */ void m1514lambda$onSettingsChanged$0$comstardimauihomeHomeFragment$4() {
            HomeFragment.this.applyTabSettings();
        }

        @Override // com.stardima.ui.home.AddTabBottomSheet.OnTabAddedListener
        public void onSettingsChanged() {
            HomeFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.stardima.ui.home.HomeFragment$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1514lambda$onSettingsChanged$0$comstardimauihomeHomeFragment$4();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setupArtistTabsRecyclerView$6$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1510x6c2141b1(View view) {
        if (FirebaseAuthManager.getUserToken(requireContext()) != null) {
            startActivity(new Intent(requireContext(), (Class<?>) NotificationsActivity.class));
        } else {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateTabsPadding, reason: merged with bridge method [inline-methods] */
    public void m1508x9e6fc22f(RecyclerView recyclerView) {
        int measuredWidth;
        int itemCount = this.artistTabsAdapter.getItemCount();
        if (itemCount == 0) {
            return;
        }
        int width = recyclerView.getWidth();
        if (recyclerView.getLayoutManager() != null) {
            measuredWidth = 0;
            for (int i = 0; i < itemCount; i++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition != null && viewHolderFindViewHolderForAdapterPosition.itemView != null) {
                    viewHolderFindViewHolderForAdapterPosition.itemView.measure(0, 0);
                    viewHolderFindViewHolderForAdapterPosition.itemView.layout(0, 0, viewHolderFindViewHolderForAdapterPosition.itemView.getMeasuredWidth(), viewHolderFindViewHolderForAdapterPosition.itemView.getMeasuredHeight());
                    measuredWidth += viewHolderFindViewHolderForAdapterPosition.itemView.getMeasuredWidth();
                }
            }
        } else {
            measuredWidth = 0;
        }
        if (measuredWidth > 0 && measuredWidth < width) {
            int i2 = (width - measuredWidth) / 2;
            recyclerView.setPadding(i2, 0, i2, 0);
        } else {
            recyclerView.setPadding(0, 0, 0, 0);
        }
        recyclerView.setClipToPadding(false);
    }

    private void observeViewModel() {
        this.homeViewModel.getHomeData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda15
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1504lambda$observeViewModel$8$comstardimauihomeHomeFragment((HomeResponse) obj);
            }
        });
        this.homeViewModel.getSearchOptionData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda16
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1505lambda$observeViewModel$9$comstardimauihomeHomeFragment((SearchByOptionResponse) obj);
            }
        });
        this.homeViewModel.getError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1502lambda$observeViewModel$10$comstardimauihomeHomeFragment((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$8$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1504lambda$observeViewModel$8$comstardimauihomeHomeFragment(final HomeResponse homeResponse) {
        if (this.binding == null || homeResponse == null || areTabsInitialized() || homeResponse.getTabs() == null || homeResponse.getTabs().isEmpty()) {
            return;
        }
        this.tabRepository.getAllTabs(new TabRepository.TabCallback() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda10
            @Override // com.stardima.repository.TabRepository.TabCallback
            public final void onTabsLoaded(List list) {
                m1503lambda$observeViewModel$7$comstardimauihomeHomeFragment(homeResponse, list);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$7$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1503lambda$observeViewModel$7$comstardimauihomeHomeFragment(HomeResponse homeResponse, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Tab) it.next()).getTitle());
        }
        boolean z = false;
        for (Tab tab : homeResponse.getTabs()) {
            if (!arrayList.contains(tab.getTitle())) {
                this.tabRepository.insertTab(tab);
                z = true;
            }
        }
        if (z || list.isEmpty()) {
            setTabsInitialized(true);
            loadTabsFromDb();
        }
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$9$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1505lambda$observeViewModel$9$comstardimauihomeHomeFragment(SearchByOptionResponse searchByOptionResponse) {
        this.isLoading = false;
        hideLoadingAnimation();
        if (searchByOptionResponse == null || searchByOptionResponse.getVideos() == null) {
            this.isLastPage = true;
            return;
        }
        List<video> videos = searchByOptionResponse.getVideos();
        if (videos.isEmpty() && this.currentPage == 1) {
            this.isLastPage = true;
            this.gridAdapter.submitList(Collections.emptyList());
        } else {
            if (videos.isEmpty()) {
                this.isLastPage = true;
                return;
            }
            if (this.currentPage == 1) {
                this.gridAdapter.submitList(new ArrayList(videos));
            } else {
                ArrayList arrayList = new ArrayList(this.gridAdapter.getCurrentList());
                arrayList.addAll(videos);
                this.gridAdapter.submitList(arrayList);
            }
            this.isLastPage = searchByOptionResponse.getPagination().getCurrentPage() >= searchByOptionResponse.getPagination().getLastPage();
        }
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$10$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1502lambda$observeViewModel$10$comstardimauihomeHomeFragment(String str) {
        if (str == null || !isVisible()) {
            return;
        }
        hideLoadingAnimation();
        SplashScreen.showApiErrorDialog(requireContext(), str);
        this.homeViewModel.clearError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadTabsFromDb() {
        this.tabRepository.getAllTabs(new TabRepository.TabCallback() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda11
            @Override // com.stardima.repository.TabRepository.TabCallback
            public final void onTabsLoaded(List list) {
                m1499lambda$loadTabsFromDb$12$comstardimauihomeHomeFragment(list);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadTabsFromDb$12$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1499lambda$loadTabsFromDb$12$comstardimauihomeHomeFragment(final List list) {
        requireActivity().runOnUiThread(new Runnable() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                m1498lambda$loadTabsFromDb$11$comstardimauihomeHomeFragment(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateTabsUI, reason: merged with bridge method [inline-methods] */
    public void m1498lambda$loadTabsFromDb$11$comstardimauihomeHomeFragment(List<Tab> tabs) {
        if (this.binding == null) {
            return;
        }
        boolean z = requireContext().getSharedPreferences("app_prefs", 0).getBoolean(PREF_SHOW_TABS, true);
        if (tabs != null && !tabs.isEmpty()) {
            Tab tab = this.currentTab;
            String title = tab != null ? tab.getTitle() : null;
            this.artistTabsAdapter.setTabs(tabs);
            this.binding.tabsRecyclerView.setVisibility(z ? 0 : 8);
            this.binding.noTabsLayout.setVisibility(8);
            this.binding.recyclerView.setVisibility(0);
            if (this.artistTabsAdapter.getSelectedPosition() >= tabs.size()) {
                this.artistTabsAdapter.setSelectedPosition(Math.max(0, tabs.size() - 1));
            } else if (this.artistTabsAdapter.getSelectedPosition() < 0 && !tabs.isEmpty()) {
                this.artistTabsAdapter.setSelectedPosition(0);
            }
            Tab tab2 = tabs.get(this.artistTabsAdapter.getSelectedPosition());
            this.binding.tabsRecyclerView.post(new Runnable() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    m1512lambda$updateTabsUI$13$comstardimauihomeHomeFragment();
                }
            });
            this.binding.noTabsLayout.setVisibility(8);
            this.binding.tabsRecyclerView.setVisibility(0);
            this.binding.recyclerView.setVisibility(0);
            if (this.currentTab == null || !tab2.getTitle().equals(title)) {
                loadTabContent(tab2);
            }
            applyTabSettings();
        } else {
            this.binding.noTabsLayout.setVisibility(0);
            this.binding.tabsRecyclerView.setVisibility(8);
            this.binding.recyclerView.setVisibility(8);
            setTabsInitialized(false);
            this.currentTab = null;
            this.gridAdapter.submitList(Collections.emptyList());
            this.binding.reloadTabsButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1513lambda$updateTabsUI$14$comstardimauihomeHomeFragment(view);
                }
            });
        }
        this.artistTabsAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: lambda$updateTabsUI$13$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1512lambda$updateTabsUI$13$comstardimauihomeHomeFragment() {
        m1508x9e6fc22f(this.binding.tabsRecyclerView);
    }

    /* JADX INFO: renamed from: lambda$updateTabsUI$14$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1513lambda$updateTabsUI$14$comstardimauihomeHomeFragment(View view) {
        this.binding.noTabsLayout.setVisibility(8);
        this.homeViewModel.fetchHomeData(this.includealltabs);
    }

    private void loadTabContent(Tab tab) {
        this.currentTab = tab;
        this.currentPage = 1;
        this.isLastPage = false;
        this.gridAdapter.submitList(Collections.emptyList());
        this.binding.recyclerView.scrollToPosition(0);
        this.binding.centerProgressBar.setVisibility(8);
        fetchPage(this.currentPage, tab.getType(), tab.getOptions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadNextPage() {
        if (this.isLoading || this.isLastPage) {
            return;
        }
        this.currentPage++;
        Log.d("ContentValues", "Loading next page: " + this.currentPage);
        Tab tab = this.currentTab;
        String type = tab != null ? tab.getType() : DEFAULT_TAB_TYPE;
        Tab tab2 = this.currentTab;
        fetchPage(this.currentPage, type, tab2 != null ? tab2.getOptions() : getOptionsForTabType(type));
    }

    private void fetchPage(int page, String type, String options) {
        this.isLoading = true;
        if (page == 1) {
            showCenterLoading();
            this.binding.loadingMoreAnimation.setVisibility(8);
        } else {
            showLoadingAnimation();
            this.binding.centerProgressBar.setVisibility(8);
        }
        this.homeViewModel.fetchSearchByOption(type, "", options, page, false);
    }

    private void showLoadingAnimation() {
        FragmentHomeBinding fragmentHomeBinding = this.binding;
        if (fragmentHomeBinding != null) {
            fragmentHomeBinding.loadingMoreAnimation.setVisibility(0);
            this.binding.loadingMoreAnimation.playAnimation();
        }
    }

    private void showCenterLoading() {
        FragmentHomeBinding fragmentHomeBinding = this.binding;
        if (fragmentHomeBinding != null) {
            fragmentHomeBinding.centerProgressBar.setVisibility(0);
        }
    }

    private void hideLoadingAnimation() {
        FragmentHomeBinding fragmentHomeBinding = this.binding;
        if (fragmentHomeBinding != null) {
            fragmentHomeBinding.loadingMoreAnimation.cancelAnimation();
            this.binding.loadingMoreAnimation.setVisibility(8);
            this.binding.centerProgressBar.setVisibility(8);
        }
    }

    private String getOptionsForTabType(String type) {
        type.hashCode();
        switch (type) {
            case "movies":
                return "{\"query\":\"\",\"language\":\"\",\"media\":\"movies\",\"status\":\"\",\"premium\":\"\",\"tag\":\"\"}";
            case "tawsia":
                return "{\"query\":\"\",\"language\":\"\",\"media\":\"\",\"status\":\"\",\"premium\":\"\",\"tag\":\"\"}";
            case "last_episodes":
                return "{\"query\":\"\",\"language\":\"\",\"media\":\"series\",\"status\":\"\",\"premium\":\"\",\"tag\":\"\"}";
            case "trending":
                return "{\"query\":\"\",\"language\":\"\",\"media\":\"\",\"status\":\"\",\"premium\":\"\",\"tag\":\"\"}";
            default:
                return FetchDefaults.EMPTY_JSON_OBJECT_STRING;
        }
    }

    private void observeErrors() {
        this.homeViewModel.getError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1501lambda$observeErrors$16$comstardimauihomeHomeFragment((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeErrors$16$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1501lambda$observeErrors$16$comstardimauihomeHomeFragment(String str) {
        if (str == null || !isVisible()) {
            return;
        }
        SplashScreen.showApiErrorDialog(requireContext(), str);
        this.binding.errorLayout.setVisibility(0);
        this.binding.reloadButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.HomeFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1500lambda$observeErrors$15$comstardimauihomeHomeFragment(view);
            }
        });
        this.homeViewModel.clearError();
    }

    /* JADX INFO: renamed from: lambda$observeErrors$15$com-stardima-ui-home-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1500lambda$observeErrors$15$comstardimauihomeHomeFragment(View view) {
        this.binding.errorLayout.setVisibility(8);
        this.homeViewModel.fetchHomeData(this.includealltabs);
    }

    @Override // com.stardima.adapters.ArtistTabsAdapter.OnTabClickListener
    public void onArtistTabClick(Tab tab, int position) {
        if (this.artistTabsAdapter.getItemViewType(position) != 0 || this.artistTabsAdapter.getSelectedPosition() == position) {
            return;
        }
        int selectedPosition = this.artistTabsAdapter.getSelectedPosition();
        this.artistTabsAdapter.setSelectedPosition(position);
        this.artistTabsAdapter.notifyItemChanged(selectedPosition);
        this.artistTabsAdapter.notifyItemChanged(position);
        this.binding.tabsRecyclerView.smoothScrollToPosition(position);
        loadTabContent(tab);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AutoSlider autoSlider = this.autoSlider;
        if (autoSlider != null) {
            autoSlider.start();
        }
        loadTabsFromDb();
        if (System.currentTimeMillis() - this.lastNotificationCheckTime > 120000) {
            updateNotificationCount();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        AutoSlider autoSlider = this.autoSlider;
        if (autoSlider != null) {
            autoSlider.stop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AutoSlider autoSlider = this.autoSlider;
        if (autoSlider != null) {
            autoSlider.stop();
            this.autoSlider = null;
        }
        FragmentHomeBinding fragmentHomeBinding = this.binding;
        if (fragmentHomeBinding != null) {
            fragmentHomeBinding.recyclerView.setAdapter(null);
        }
        this.binding = null;
    }

    private boolean areTabsInitialized() {
        return requireContext().getSharedPreferences("app_prefs", 0).getBoolean(PREF_TABS_INITIALIZED, false);
    }

    private void setTabsInitialized(boolean initialized) {
        requireContext().getSharedPreferences("app_prefs", 0).edit().putBoolean(PREF_TABS_INITIALIZED, initialized).apply();
    }
}
