package com.stardima.ui.dashboard;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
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
import com.stardima.databinding.ActivitySearchBinding;
import com.stardima.models.category;
import com.stardima.models.video;
import com.stardima.ui.BaseActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SearchActivity extends BaseActivity {
    private static final int PAGE_SIZE = 12;
    private static final String TAG = "SearchFragment";
    private GridAdapter adapter;
    private ActivitySearchBinding binding;
    private ImageButton clearButton;
    private ImageButton filterButton;
    private GridLayoutManager gridLayoutManager;
    private LinearProgressIndicator progressBottom;
    private ProgressBar progressTop;
    private RecyclerView recyclerView;
    private EditText searchBar;
    private SearchViewModel viewModel;
    private int currentPage = 1;
    private boolean isLoading = false;
    private boolean hasMoreResults = true;
    private String currentQuery = "أ";
    private List<String> currentCategories = new ArrayList(Collections.singletonList("all"));
    private String currentLanguage = "all";
    private String currentMedia = "all";
    private String currentStatus = "all";
    private String currentPremium = "all";

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySearchBinding activitySearchBindingInflate = ActivitySearchBinding.inflate(getLayoutInflater());
        this.binding = activitySearchBindingInflate;
        setContentView(activitySearchBindingInflate.getRoot());
        initializeViews(this.binding.getRoot());
        this.viewModel = (SearchViewModel) new ViewModelProvider(this).get(SearchViewModel.class);
        setupRecyclerView();
        setupObservers(this.binding.getRoot());
        setupSearchListener();
        setupPagination();
        this.filterButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1169lambda$onCreate$0$comstardimauidashboardSearchActivity(view);
            }
        });
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("search_query")) {
            String stringExtra = intent.getStringExtra("search_query");
            this.currentQuery = stringExtra;
            this.searchBar.setText(stringExtra);
            resetAndSearch();
            return;
        }
        if (this.adapter.getCurrentList().isEmpty()) {
            fetchResults(true);
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-dashboard-SearchActivity, reason: not valid java name */
    /* synthetic */ void m1169lambda$onCreate$0$comstardimauidashboardSearchActivity(View view) {
        showFilterDialog();
    }

    private void initializeViews(View view) {
        this.searchBar = (EditText) view.findViewById(R.id.search_bar);
        this.filterButton = (ImageButton) view.findViewById(R.id.filter_button);
        this.clearButton = (ImageButton) view.findViewById(R.id.clear_button);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.search_recycler_view);
        this.progressTop = (ProgressBar) view.findViewById(R.id.progress_top);
        this.progressBottom = (LinearProgressIndicator) view.findViewById(R.id.progress_bottom_linear);
    }

    private void setupRecyclerView() {
        this.adapter = new GridAdapter(this, new GridAdapter.OnEpisodeActionListener() { // from class: com.stardima.ui.dashboard.SearchActivity.1
            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onDownloadEpisode(video videoItem) {
            }

            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onWatchEpisode(video videoItem) {
            }

            @Override // com.stardima.adapters.GridAdapter.OnEpisodeActionListener
            public void onShowDetails(video videoItem) {
                MainActivity.openContentPage(videoItem.getVideoId(), SearchActivity.this);
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        this.recyclerView.setLayoutManager(gridLayoutManager);
        this.recyclerView.addItemDecoration(new GridSpacingItemDecoration(3, (int) (getResources().getDisplayMetrics().density * 5.0f), false));
        this.recyclerView.setHasFixedSize(true);
        this.recyclerView.setLayoutManager(gridLayoutManager);
        this.recyclerView.setAdapter(this.adapter);
    }

    private void setupObservers(final View view) {
        this.viewModel.getVideos().observe(this, new Observer() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1170lambda$setupObservers$1$comstardimauidashboardSearchActivity(view, (List) obj);
            }
        });
        this.viewModel.getError().observe(this, new Observer() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1171lambda$setupObservers$2$comstardimauidashboardSearchActivity((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupObservers$1$com-stardima-ui-dashboard-SearchActivity, reason: not valid java name */
    /* synthetic */ void m1170lambda$setupObservers$1$comstardimauidashboardSearchActivity(View view, List list) {
        if (list == null) {
            return;
        }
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
        hideLoading();
        this.isLoading = false;
    }

    /* JADX INFO: renamed from: lambda$setupObservers$2$com-stardima-ui-dashboard-SearchActivity, reason: not valid java name */
    /* synthetic */ void m1171lambda$setupObservers$2$comstardimauidashboardSearchActivity(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Log.e(TAG, "API Error observed: " + str);
        Toast.makeText(this, "Error: " + str, 0).show();
        hideLoading();
        this.isLoading = false;
    }

    private void setupSearchListener() {
        this.searchBar.addTextChangedListener(new TextWatcher() { // from class: com.stardima.ui.dashboard.SearchActivity.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                SearchActivity.this.clearButton.setVisibility(s.length() > 0 ? 0 : 8);
            }
        });
        this.searchBar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return m1172xca51238c(textView, i, keyEvent);
            }
        });
        this.clearButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1173xd1b658ab(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSearchListener$3$com-stardima-ui-dashboard-SearchActivity, reason: not valid java name */
    /* synthetic */ boolean m1172xca51238c(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3 && (keyEvent == null || keyEvent.getKeyCode() != 66)) {
            return false;
        }
        String strTrim = this.searchBar.getText().toString().trim();
        if (!strTrim.isEmpty() && !strTrim.equals(this.currentQuery)) {
            this.currentQuery = strTrim;
            resetAndSearch();
        }
        hideKeyboard();
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupSearchListener$4$com-stardima-ui-dashboard-SearchActivity, reason: not valid java name */
    /* synthetic */ void m1173xd1b658ab(View view) {
        this.searchBar.setText("");
        this.currentQuery = "أ";
        resetAndSearch();
        hideKeyboard();
    }

    private void resetAndSearch() {
        this.currentPage = 1;
        this.hasMoreResults = true;
        this.recyclerView.scrollToPosition(0);
        fetchResults(true);
    }

    private void setupPagination() {
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.dashboard.SearchActivity.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView rv, int dx, int dy) {
                RecyclerView.LayoutManager layoutManager;
                int iFindLastVisibleItemPosition;
                super.onScrolled(rv, dx, dy);
                if (SearchActivity.this.isLoading || !SearchActivity.this.hasMoreResults || (layoutManager = rv.getLayoutManager()) == null) {
                    return;
                }
                int itemCount = layoutManager.getItemCount();
                if (layoutManager instanceof LinearLayoutManager) {
                    iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).findLastVisibleItemPosition() : 0;
                }
                if (itemCount <= iFindLastVisibleItemPosition + 5) {
                    SearchActivity.this.currentPage++;
                    Log.d(SearchActivity.TAG, "Pagination triggered. Loading page: " + SearchActivity.this.currentPage);
                    SearchActivity.this.fetchResults(false);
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
        this.progressTop.setVisibility(isNewSearch ? 0 : 8);
        this.progressBottom.setVisibility(isNewSearch ? 8 : 0);
        ArrayList arrayList = new ArrayList(this.currentCategories);
        if (arrayList.contains("all") && arrayList.size() > 1) {
            arrayList.remove("all");
        }
        this.viewModel.fetchSearchResults(arrayList, this.currentQuery, this.currentLanguage, this.currentMedia, this.currentStatus, this.currentPremium, 12, Integer.valueOf(this.currentPage), "all", "newest", "");
    }

    private void showFilterDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.layout_bottom_filter);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().setLayout(-1, -2);
        }
        final ChipGroup chipGroup = (ChipGroup) dialog.findViewById(R.id.filter_language_chips);
        final ChipGroup chipGroup2 = (ChipGroup) dialog.findViewById(R.id.filter_media_chips);
        final ChipGroup chipGroup3 = (ChipGroup) dialog.findViewById(R.id.filter_status_chips);
        final ChipGroup chipGroup4 = (ChipGroup) dialog.findViewById(R.id.filter_categories_chips);
        chipGroup4.removeAllViews();
        addSelectableChip(chipGroup4, "الكل", "all", this.currentCategories.contains("all"));
        for (category categoryVar : SplashScreen.getSavedCategories(this)) {
            addSelectableChip(chipGroup4, categoryVar.getName(), categoryVar.getSlug(), this.currentCategories.contains(categoryVar.getSlug()));
        }
        chipGroup4.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda2
            @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
            public final void onCheckedChanged(ChipGroup chipGroup5, List list) {
                SearchActivity.lambda$showFilterDialog$5(chipGroup5, list);
            }
        });
        restoreChipFilterState(dialog);
        dialog.findViewById(R.id.apply_filters_button).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1174x78abd46b(chipGroup, chipGroup2, chipGroup3, chipGroup4, dialog, view);
            }
        });
        dialog.findViewById(R.id.cancel_button).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.dashboard.SearchActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    static /* synthetic */ void lambda$showFilterDialog$5(ChipGroup chipGroup, List list) {
        Chip chip = (Chip) chipGroup.findViewWithTag("all");
        if (chip == null || !list.contains(Integer.valueOf(chip.getId())) || list.size() <= 1) {
            return;
        }
        chip.setChecked(false);
    }

    /* JADX INFO: renamed from: lambda$showFilterDialog$6$com-stardima-ui-dashboard-SearchActivity, reason: not valid java name */
    /* synthetic */ void m1174x78abd46b(ChipGroup chipGroup, ChipGroup chipGroup2, ChipGroup chipGroup3, ChipGroup chipGroup4, Dialog dialog, View view) {
        this.currentLanguage = getApiValueFromChip(chipGroup.getCheckedChipId());
        this.currentMedia = getApiValueFromChip(chipGroup2.getCheckedChipId());
        this.currentStatus = getApiValueFromChip(chipGroup3.getCheckedChipId());
        this.currentCategories = getSelectedCategories(chipGroup4);
        resetAndSearch();
        dialog.dismiss();
    }

    private void addSelectableChip(ChipGroup group, String text, String valueTag, boolean checked) {
        Chip chip = new Chip(this);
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
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.searchBar.getWindowToken(), 0);
        }
    }

    public static class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {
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
