package com.stardima.ui.dashboard;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.GridAdapter;
import com.stardima.models.category;
import com.stardima.models.video;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SearchFragment extends Fragment {
    private static final int PAGE_SIZE = 12;
    private static final String TAG = "SearchFragment";
    private GridAdapter adapter;
    private View btnRetry;
    private ImageButton clearButton;
    private View errorLayout;
    private TextView errorTextView;
    private ImageButton filterButton;
    private Handler loadingHandler;
    private View loadingLayout;
    private Runnable loadingRunnable;
    private TextView loadingTextView;
    private LinearProgressIndicator progressBottom;
    private ProgressBar progressTop;
    private RecyclerView recyclerView;
    private EditText searchBar;
    private ImageButton sort_button;
    private SearchViewModel viewModel;
    private int currentPage = 1;
    private boolean isLoading = false;
    private boolean hasMoreResults = true;
    private String currentQuery = "";
    private List<String> currentCategories = new ArrayList(Collections.singletonList("all"));
    private String currentLanguage = "all";
    private String currentMedia = "all";
    private String currentStatus = "all";
    private String currentPremium = "all";
    private String currentSort = "newest";
    private String currentYear = "all";
    private int loadingPhraseIndex = 0;
    private final String[] waitingPhrases = {"جاري الاتصال بقاعدة بيانات ستارديمة...", "جاري البحث عن الفيديوهات والحلقات المتوافقة...", "ثوانٍ من فضلك، جاري فك تشفير وتصفية المخرجات...", "جاري تحضير مصفوفة العرض بدقة ميكروثانية...", "جاري التحقق من تحديثات الأفلام الحصرية..."};

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) requireActivity()).showStatusBar();
        }
        initializeViews(view);
        this.viewModel = (SearchViewModel) new ViewModelProvider(this).get(SearchViewModel.class);
        setupRecyclerView();
        setupObservers(view);
        setupSearchListener();
        setupPagination();
        this.filterButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1187lambda$onViewCreated$0$comstardimauidashboardSearchFragment(view2);
            }
        });
        this.sort_button.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1188lambda$onViewCreated$1$comstardimauidashboardSearchFragment(view2);
            }
        });
        this.btnRetry.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1189lambda$onViewCreated$2$comstardimauidashboardSearchFragment(view2);
            }
        });
        if (this.adapter.getCurrentList().isEmpty()) {
            fetchResults(true);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("search_query")) {
            return;
        }
        String string = arguments.getString("search_query");
        this.currentQuery = string;
        if (string == null) {
            this.currentQuery = "";
        }
        this.searchBar.setText(this.currentQuery);
        resetAndSearch();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1187lambda$onViewCreated$0$comstardimauidashboardSearchFragment(View view) {
        showFilterDialog();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1188lambda$onViewCreated$1$comstardimauidashboardSearchFragment(View view) {
        showSortDialog();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1189lambda$onViewCreated$2$comstardimauidashboardSearchFragment(View view) {
        resetAndSearch();
    }

    private void initializeViews(View view) {
        this.searchBar = (EditText) view.findViewById(R.id.search_bar);
        this.filterButton = (ImageButton) view.findViewById(R.id.filter_button);
        this.sort_button = (ImageButton) view.findViewById(R.id.sort_button);
        this.clearButton = (ImageButton) view.findViewById(R.id.clear_button);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.search_recycler_view);
        this.progressTop = (ProgressBar) view.findViewById(R.id.progress_top);
        this.progressBottom = (LinearProgressIndicator) view.findViewById(R.id.progress_bottom_linear);
        this.loadingLayout = view.findViewById(R.id.loading_layout);
        this.loadingTextView = (TextView) view.findViewById(R.id.loading_text);
        this.errorLayout = view.findViewById(R.id.error_layout);
        this.errorTextView = (TextView) view.findViewById(R.id.error_text);
        this.btnRetry = view.findViewById(R.id.btn_retry);
    }

    private void setupRecyclerView() {
        this.adapter = new GridAdapter(requireContext(), new GridAdapter.OnEpisodeActionListener() { // from class: com.stardima.ui.dashboard.SearchFragment.1
            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onDownloadEpisode(video videoItem) {
            }

            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onWatchEpisode(video videoItem) {
            }

            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onShowDetails(video videoItem) {
                MainActivity.openContentPage(videoItem.getVideoId(), SearchFragment.this.requireContext());
            }
        });
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.recyclerView.addItemDecoration(new GridSpacingItemDecoration(3, (int) (getResources().getDisplayMetrics().density * 5.0f), false));
        this.recyclerView.setHasFixedSize(true);
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.dashboard.SearchFragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (SearchFragment.this.getActivity() instanceof MainActivity) {
                    MainActivity mainActivity = (MainActivity) SearchFragment.this.getActivity();
                    if (dy > 15) {
                        mainActivity.hideBottomNav();
                    } else if (dy < -15) {
                        mainActivity.showBottomNav();
                    }
                }
            }
        });
        this.recyclerView.setAdapter(this.adapter);
    }

    private void setupObservers(final View view) {
        this.viewModel.getVideos().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1190lambda$setupObservers$3$comstardimauidashboardSearchFragment(view, (List) obj);
            }
        });
        this.viewModel.getError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1191lambda$setupObservers$4$comstardimauidashboardSearchFragment(view, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupObservers$3$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1190lambda$setupObservers$3$comstardimauidashboardSearchFragment(View view, List list) {
        if (list == null) {
            return;
        }
        hideLoading();
        this.errorLayout.setVisibility(8);
        if (this.currentPage == 1 && list.isEmpty()) {
            this.recyclerView.setVisibility(8);
            view.findViewById(R.id.empty_layout).setVisibility(0);
        } else {
            this.recyclerView.setVisibility(0);
            view.findViewById(R.id.empty_layout).setVisibility(8);
            if (this.currentPage == 1) {
                this.adapter.submitList(new ArrayList(list));
            } else {
                appendResults(list);
            }
            this.hasMoreResults = list.size() >= 12;
        }
        this.isLoading = false;
    }

    /* JADX INFO: renamed from: lambda$setupObservers$4$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1191lambda$setupObservers$4$comstardimauidashboardSearchFragment(View view, String str) {
        hideLoading();
        this.recyclerView.setVisibility(8);
        view.findViewById(R.id.empty_layout).setVisibility(8);
        TextView textView = this.errorTextView;
        if (str == null) {
            str = "حدث خطأ غير متوقع أثناء الاتصال بالخادم.";
        }
        textView.setText(str);
        this.errorLayout.setVisibility(0);
        this.isLoading = false;
    }

    private void setupSearchListener() {
        this.searchBar.addTextChangedListener(new TextWatcher() { // from class: com.stardima.ui.dashboard.SearchFragment.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                SearchFragment.this.clearButton.setVisibility(s.length() > 0 ? 0 : 8);
            }
        });
        this.searchBar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda7
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return m1192xd9727d0b(textView, i, keyEvent);
            }
        });
        this.clearButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1193xe0d7b22a(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSearchListener$5$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ boolean m1192xd9727d0b(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3 && (keyEvent == null || keyEvent.getKeyCode() != 66)) {
            return false;
        }
        String strTrim = this.searchBar.getText().toString().trim();
        if (!strTrim.equals(this.currentQuery)) {
            this.currentQuery = strTrim;
            resetAndSearch();
        }
        hideKeyboard();
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupSearchListener$6$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1193xe0d7b22a(View view) {
        this.searchBar.setText("");
        this.currentQuery = "";
        resetAndSearch();
        hideKeyboard();
    }

    private void showSortDialog() {
        int i = 0;
        String[] strArr = {"تاريخ الاضافة الاحدث", "تاريخ الاضافة الاقدم", "الاسم", "السنة تصاعدي", "السنة تنازلي"};
        final String[] strArr2 = {"newest", "oldest", "name", "year_asc", "year_desc"};
        for (int i2 = 0; i2 < 5; i2++) {
            if (strArr2[i2].equals(this.currentSort)) {
                i = i2;
                break;
            }
        }
        new AlertDialog.Builder(requireContext()).setTitle("ترتيب النتائج حسب").setSingleChoiceItems(strArr, i, new DialogInterface.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                m1195lambda$showSortDialog$7$comstardimauidashboardSearchFragment(strArr2, dialogInterface, i3);
            }
        }).setNegativeButton("إلغاء", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: lambda$showSortDialog$7$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1195lambda$showSortDialog$7$comstardimauidashboardSearchFragment(String[] strArr, DialogInterface dialogInterface, int i) {
        this.currentSort = strArr[i];
        resetAndSearch();
        dialogInterface.dismiss();
    }

    private void resetAndSearch() {
        this.currentPage = 1;
        this.hasMoreResults = true;
        this.recyclerView.scrollToPosition(0);
        fetchResults(true);
    }

    private void setupPagination() {
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.dashboard.SearchFragment.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView rv, int dx, int dy) {
                RecyclerView.LayoutManager layoutManager;
                int iFindLastVisibleItemPosition;
                super.onScrolled(rv, dx, dy);
                if (SearchFragment.this.isLoading || !SearchFragment.this.hasMoreResults || (layoutManager = rv.getLayoutManager()) == null) {
                    return;
                }
                int itemCount = layoutManager.getItemCount();
                if (layoutManager instanceof LinearLayoutManager) {
                    iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).findLastVisibleItemPosition() : 0;
                }
                if (itemCount <= iFindLastVisibleItemPosition + 5) {
                    SearchFragment.this.currentPage++;
                    Log.d(SearchFragment.TAG, "Pagination triggered. Loading page: " + SearchFragment.this.currentPage);
                    SearchFragment.this.fetchResults(false);
                }
            }
        });
    }

    private void appendResults(List<video> newResults) {
        ArrayList arrayList = new ArrayList(this.adapter.getCurrentList());
        arrayList.addAll(newResults);
        this.adapter.submitList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchResults(boolean isNewSearch) {
        this.isLoading = true;
        this.errorLayout.setVisibility(8);
        if (isNewSearch) {
            this.progressTop.setVisibility(0);
            this.loadingLayout.setVisibility(0);
            this.recyclerView.setVisibility(8);
            if (getView() != null) {
                getView().findViewById(R.id.empty_layout).setVisibility(8);
            }
            startLoadingTextAnimation();
        } else {
            this.progressBottom.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList(this.currentCategories);
        if (arrayList.contains("all") && arrayList.size() > 1) {
            arrayList.remove("all");
        }
        this.viewModel.fetchSearchResults(arrayList, this.currentQuery, this.currentLanguage, this.currentMedia, this.currentStatus, this.currentPremium, 12, Integer.valueOf(this.currentPage), "all", this.currentSort, this.currentYear);
    }

    private void startLoadingTextAnimation() {
        if (this.loadingHandler == null) {
            this.loadingHandler = new Handler(Looper.getMainLooper());
        }
        stopLoadingTextAnimation();
        this.loadingPhraseIndex = 0;
        this.loadingTextView.setText(this.waitingPhrases[0]);
        Runnable runnable = new Runnable() { // from class: com.stardima.ui.dashboard.SearchFragment.5
            @Override // java.lang.Runnable
            public void run() {
                if (SearchFragment.this.loadingLayout.getVisibility() == 0) {
                    SearchFragment searchFragment = SearchFragment.this;
                    searchFragment.loadingPhraseIndex = (searchFragment.loadingPhraseIndex + 1) % SearchFragment.this.waitingPhrases.length;
                    SearchFragment.this.loadingTextView.setText(SearchFragment.this.waitingPhrases[SearchFragment.this.loadingPhraseIndex]);
                    SearchFragment.this.loadingHandler.postDelayed(this, 1500L);
                }
            }
        };
        this.loadingRunnable = runnable;
        this.loadingHandler.postDelayed(runnable, 1500L);
    }

    private void stopLoadingTextAnimation() {
        Runnable runnable;
        Handler handler = this.loadingHandler;
        if (handler == null || (runnable = this.loadingRunnable) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    private void showFilterDialog() {
        final Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(R.layout.layout_bottom_filter);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().setLayout(-1, -2);
        }
        final ChipGroup chipGroup = (ChipGroup) dialog.findViewById(R.id.filter_language_chips);
        final ChipGroup chipGroup2 = (ChipGroup) dialog.findViewById(R.id.filter_media_chips);
        final ChipGroup chipGroup3 = (ChipGroup) dialog.findViewById(R.id.filter_status_chips);
        final ChipGroup chipGroup4 = (ChipGroup) dialog.findViewById(R.id.filter_categories_chips);
        final ChipGroup chipGroup5 = (ChipGroup) dialog.findViewById(R.id.filter_year_chips);
        chipGroup4.removeAllViews();
        addSelectableChip(chipGroup4, "الكل", "all", this.currentCategories.contains("all"));
        for (category categoryVar : SplashScreen.getSavedCategories(requireContext())) {
            addSelectableChip(chipGroup4, categoryVar.getName(), categoryVar.getSlug(), this.currentCategories.contains(categoryVar.getSlug()));
        }
        chipGroup4.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
            public final void onCheckedChanged(ChipGroup chipGroup6, List list) {
                SearchFragment.lambda$showFilterDialog$8(chipGroup6, list);
            }
        });
        setupYearChips(chipGroup5);
        restoreChipFilterState(dialog);
        dialog.findViewById(R.id.apply_filters_button).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1194x8f326309(chipGroup, chipGroup2, chipGroup3, chipGroup4, chipGroup5, dialog, view);
            }
        });
        dialog.findViewById(R.id.cancel_button).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    static /* synthetic */ void lambda$showFilterDialog$8(ChipGroup chipGroup, List list) {
        Chip chip = (Chip) chipGroup.findViewWithTag("all");
        if (chip == null || !list.contains(Integer.valueOf(chip.getId())) || list.size() <= 1) {
            return;
        }
        chip.setChecked(false);
    }

    /* JADX INFO: renamed from: lambda$showFilterDialog$9$com-stardima-ui-dashboard-SearchFragment, reason: not valid java name */
    /* synthetic */ void m1194x8f326309(ChipGroup chipGroup, ChipGroup chipGroup2, ChipGroup chipGroup3, ChipGroup chipGroup4, ChipGroup chipGroup5, Dialog dialog, View view) {
        this.currentLanguage = getApiValueFromChip(chipGroup.getCheckedChipId());
        this.currentMedia = getApiValueFromChip(chipGroup2.getCheckedChipId());
        this.currentStatus = getApiValueFromChip(chipGroup3.getCheckedChipId());
        this.currentCategories = getSelectedCategories(chipGroup4);
        this.currentYear = getSelectedYear(chipGroup5);
        resetAndSearch();
        dialog.dismiss();
    }

    private void setupYearChips(ChipGroup chipGroup) {
        chipGroup.removeAllViews();
        chipGroup.setSingleSelection(true);
        addSelectableChip(chipGroup, "الكل", "all", this.currentYear.equals("all"));
        for (int i = Calendar.getInstance().get(1) + 2; i >= 1917; i--) {
            String strValueOf = String.valueOf(i);
            addSelectableChip(chipGroup, strValueOf, strValueOf, this.currentYear.equals(strValueOf));
        }
    }

    private String getSelectedYear(ChipGroup group) {
        Chip chip;
        int checkedChipId = group.getCheckedChipId();
        if (checkedChipId != -1 && (chip = (Chip) group.findViewById(checkedChipId)) != null && chip.getTag() != null) {
            return chip.getTag().toString();
        }
        return "all";
    }

    private void addSelectableChip(ChipGroup group, String text, String valueTag, boolean checked) {
        Chip chip = new Chip(requireContext());
        chip.setText(text);
        chip.setTag(valueTag);
        chip.setId(View.generateViewId());
        chip.setCheckable(true);
        chip.setClickable(true);
        chip.setChecked(checked);
        chip.setChipBackgroundColorResource(R.color.chip_background_selector);
        chip.setTextColor(-1);
        group.addView(chip);
    }

    private List<String> getSelectedCategories(ChipGroup group) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < group.getChildCount(); i++) {
            Chip chip = (Chip) group.getChildAt(i);
            if (chip.isChecked()) {
                arrayList.add(chip.getTag().toString());
            }
        }
        if (arrayList.isEmpty() || (arrayList.contains("all") && arrayList.size() == 1)) {
            return new ArrayList(Collections.singletonList("all"));
        }
        arrayList.remove("all");
        return arrayList;
    }

    private void restoreChipFilterState(Dialog dialog) {
        checkChipForValue((ChipGroup) dialog.findViewById(R.id.filter_language_chips), this.currentLanguage);
        checkChipForValue((ChipGroup) dialog.findViewById(R.id.filter_media_chips), this.currentMedia);
        checkChipForValue((ChipGroup) dialog.findViewById(R.id.filter_status_chips), this.currentStatus);
        checkChipForValue((ChipGroup) dialog.findViewById(R.id.filter_year_chips), this.currentYear);
        ChipGroup chipGroup = (ChipGroup) dialog.findViewById(R.id.filter_categories_chips);
        for (int i = 0; i < chipGroup.getChildCount(); i++) {
            Chip chip = (Chip) chipGroup.getChildAt(i);
            if (this.currentCategories.contains(chip.getTag().toString())) {
                chip.setChecked(true);
            }
        }
    }

    private void checkChipForValue(ChipGroup group, String value) {
        if ("all".equals(value)) {
            group.check(group.getChildAt(0).getId());
            return;
        }
        for (int i = 0; i < group.getChildCount(); i++) {
            Chip chip = (Chip) group.getChildAt(i);
            if (value.equals(getApiValueFromChip(chip.getId()))) {
                chip.setChecked(true);
                return;
            }
        }
    }

    private String getApiValueFromChip(int chipId) {
        if (chipId == R.id.chip_lang_sub) {
            return "sub";
        }
        if (chipId == R.id.chip_lang_dub) {
            return "dub";
        }
        if (chipId == R.id.chip_media_series) {
            return "series";
        }
        if (chipId == R.id.chip_media_movies) {
            return "movies";
        }
        if (chipId == R.id.chip_status_complete) {
            return "complete";
        }
        if (chipId == R.id.chip_status_incomplete) {
            return "incomplete";
        }
        if (chipId == R.id.chip_status_continu) {
            return "continu";
        }
        if (chipId == R.id.chip_status_coming_soon) {
            return "coming_soon";
        }
        return "all";
    }

    private void hideLoading() {
        this.progressTop.setVisibility(8);
        this.progressBottom.setVisibility(8);
        this.loadingLayout.setVisibility(8);
        stopLoadingTextAnimation();
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) requireActivity().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.searchBar.getWindowToken(), 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        stopLoadingTextAnimation();
        this.loadingHandler = null;
        this.loadingRunnable = null;
    }

    public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {
        private final boolean includeEdge;
        private final int spacing;
        private final int spanCount;

        public GridSpacingItemDecoration(int spanCount, int spacing, boolean includeEdge) {
            this.spanCount = spanCount;
            this.spacing = spacing;
            this.includeEdge = includeEdge;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int i = this.spanCount;
            int i2 = childAdapterPosition % i;
            if (this.includeEdge) {
                int i3 = this.spacing;
                outRect.left = i3 - ((i2 * i3) / i);
                outRect.right = ((i2 + 1) * this.spacing) / this.spanCount;
                if (childAdapterPosition < this.spanCount) {
                    outRect.top = this.spacing;
                }
                outRect.bottom = this.spacing;
                return;
            }
            outRect.left = this.spacing;
            int i4 = this.spacing;
            outRect.right = i4 - (((i2 + 1) * i4) / this.spanCount);
            if (childAdapterPosition >= this.spanCount) {
                outRect.top = this.spacing;
            }
        }
    }
}
