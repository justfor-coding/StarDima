package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentLibraryBinding implements ViewBinding {
    public final LinearLayout browseContentButton;
    public final RecyclerView continueWatchingRecyclerView;
    public final LinearLayout continueWatchingSection;
    public final ImageView emptyLibraryImage;
    public final LinearLayout emptyLibraryLayout;
    public final TextView emptyLibraryText;
    public final LinearLayout errorLayout;
    public final TextView errorMessage;
    public final RecyclerView favoritesRecyclerView;
    public final LinearLayout favoritesSection;
    public final LayoutSectionHeaderBinding headerContinueWatching;
    public final LayoutSectionHeaderBinding headerFavorites;
    public final LayoutSectionHeaderBinding headerHistory;
    public final LayoutSectionHeaderBinding headerWatchLater;
    public final LayoutSectionHeaderBinding headerWatchingNow;
    public final RecyclerView historyRecyclerView;
    public final LinearLayout historySection;
    public final ScrollView libraryScrollView;
    public final ProgressBar progressBar;
    public final LinearLayout reloadButton;
    private final CoordinatorLayout rootView;
    public final RecyclerView watchLaterRecyclerView;
    public final LinearLayout watchLaterSection;
    public final RecyclerView watchingNowRecyclerView;
    public final LinearLayout watchingNowSection;

    private FragmentLibraryBinding(CoordinatorLayout rootView, LinearLayout browseContentButton, RecyclerView continueWatchingRecyclerView, LinearLayout continueWatchingSection, ImageView emptyLibraryImage, LinearLayout emptyLibraryLayout, TextView emptyLibraryText, LinearLayout errorLayout, TextView errorMessage, RecyclerView favoritesRecyclerView, LinearLayout favoritesSection, LayoutSectionHeaderBinding headerContinueWatching, LayoutSectionHeaderBinding headerFavorites, LayoutSectionHeaderBinding headerHistory, LayoutSectionHeaderBinding headerWatchLater, LayoutSectionHeaderBinding headerWatchingNow, RecyclerView historyRecyclerView, LinearLayout historySection, ScrollView libraryScrollView, ProgressBar progressBar, LinearLayout reloadButton, RecyclerView watchLaterRecyclerView, LinearLayout watchLaterSection, RecyclerView watchingNowRecyclerView, LinearLayout watchingNowSection) {
        this.rootView = rootView;
        this.browseContentButton = browseContentButton;
        this.continueWatchingRecyclerView = continueWatchingRecyclerView;
        this.continueWatchingSection = continueWatchingSection;
        this.emptyLibraryImage = emptyLibraryImage;
        this.emptyLibraryLayout = emptyLibraryLayout;
        this.emptyLibraryText = emptyLibraryText;
        this.errorLayout = errorLayout;
        this.errorMessage = errorMessage;
        this.favoritesRecyclerView = favoritesRecyclerView;
        this.favoritesSection = favoritesSection;
        this.headerContinueWatching = headerContinueWatching;
        this.headerFavorites = headerFavorites;
        this.headerHistory = headerHistory;
        this.headerWatchLater = headerWatchLater;
        this.headerWatchingNow = headerWatchingNow;
        this.historyRecyclerView = historyRecyclerView;
        this.historySection = historySection;
        this.libraryScrollView = libraryScrollView;
        this.progressBar = progressBar;
        this.reloadButton = reloadButton;
        this.watchLaterRecyclerView = watchLaterRecyclerView;
        this.watchLaterSection = watchLaterSection;
        this.watchingNowRecyclerView = watchingNowRecyclerView;
        this.watchingNowSection = watchingNowSection;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLibraryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentLibraryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_library, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentLibraryBinding bind(View rootView) {
        int i = R.id.browseContentButton;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.browseContentButton);
        if (linearLayout != null) {
            i = R.id.continueWatchingRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.continueWatchingRecyclerView);
            if (recyclerView != null) {
                i = R.id.continueWatchingSection;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.continueWatchingSection);
                if (linearLayout2 != null) {
                    i = R.id.emptyLibraryImage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.emptyLibraryImage);
                    if (imageView != null) {
                        i = R.id.emptyLibraryLayout;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.emptyLibraryLayout);
                        if (linearLayout3 != null) {
                            i = R.id.emptyLibraryText;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.emptyLibraryText);
                            if (textView != null) {
                                i = R.id.error_layout;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.error_layout);
                                if (linearLayout4 != null) {
                                    i = R.id.error_message;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_message);
                                    if (textView2 != null) {
                                        i = R.id.favoritesRecyclerView;
                                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.favoritesRecyclerView);
                                        if (recyclerView2 != null) {
                                            i = R.id.favoritesSection;
                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.favoritesSection);
                                            if (linearLayout5 != null) {
                                                i = R.id.headerContinueWatching;
                                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.headerContinueWatching);
                                                if (viewFindChildViewById != null) {
                                                    LayoutSectionHeaderBinding layoutSectionHeaderBindingBind = LayoutSectionHeaderBinding.bind(viewFindChildViewById);
                                                    i = R.id.headerFavorites;
                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.headerFavorites);
                                                    if (viewFindChildViewById2 != null) {
                                                        LayoutSectionHeaderBinding layoutSectionHeaderBindingBind2 = LayoutSectionHeaderBinding.bind(viewFindChildViewById2);
                                                        i = R.id.headerHistory;
                                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.headerHistory);
                                                        if (viewFindChildViewById3 != null) {
                                                            LayoutSectionHeaderBinding layoutSectionHeaderBindingBind3 = LayoutSectionHeaderBinding.bind(viewFindChildViewById3);
                                                            i = R.id.headerWatchLater;
                                                            View viewFindChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.headerWatchLater);
                                                            if (viewFindChildViewById4 != null) {
                                                                LayoutSectionHeaderBinding layoutSectionHeaderBindingBind4 = LayoutSectionHeaderBinding.bind(viewFindChildViewById4);
                                                                i = R.id.headerWatchingNow;
                                                                View viewFindChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.headerWatchingNow);
                                                                if (viewFindChildViewById5 != null) {
                                                                    LayoutSectionHeaderBinding layoutSectionHeaderBindingBind5 = LayoutSectionHeaderBinding.bind(viewFindChildViewById5);
                                                                    i = R.id.historyRecyclerView;
                                                                    RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.historyRecyclerView);
                                                                    if (recyclerView3 != null) {
                                                                        i = R.id.historySection;
                                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.historySection);
                                                                        if (linearLayout6 != null) {
                                                                            i = R.id.libraryScrollView;
                                                                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(rootView, R.id.libraryScrollView);
                                                                            if (scrollView != null) {
                                                                                i = R.id.progress_bar;
                                                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                                                                                if (progressBar != null) {
                                                                                    i = R.id.reload_button;
                                                                                    LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.reload_button);
                                                                                    if (linearLayout7 != null) {
                                                                                        i = R.id.watchLaterRecyclerView;
                                                                                        RecyclerView recyclerView4 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.watchLaterRecyclerView);
                                                                                        if (recyclerView4 != null) {
                                                                                            i = R.id.watchLaterSection;
                                                                                            LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.watchLaterSection);
                                                                                            if (linearLayout8 != null) {
                                                                                                i = R.id.watchingNowRecyclerView;
                                                                                                RecyclerView recyclerView5 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.watchingNowRecyclerView);
                                                                                                if (recyclerView5 != null) {
                                                                                                    i = R.id.watchingNowSection;
                                                                                                    LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.watchingNowSection);
                                                                                                    if (linearLayout9 != null) {
                                                                                                        return new FragmentLibraryBinding((CoordinatorLayout) rootView, linearLayout, recyclerView, linearLayout2, imageView, linearLayout3, textView, linearLayout4, textView2, recyclerView2, linearLayout5, layoutSectionHeaderBindingBind, layoutSectionHeaderBindingBind2, layoutSectionHeaderBindingBind3, layoutSectionHeaderBindingBind4, layoutSectionHeaderBindingBind5, recyclerView3, linearLayout6, scrollView, progressBar, linearLayout7, recyclerView4, linearLayout8, recyclerView5, linearLayout9);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
