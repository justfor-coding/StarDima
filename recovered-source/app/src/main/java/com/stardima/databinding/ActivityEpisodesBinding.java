package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityEpisodesBinding implements ViewBinding {
    public final ImageView buttonClose;
    public final ImageButton buttonSortOrder;
    public final ImageButton clearButton;
    public final NestedScrollView contentScroll;
    public final ImageView emptyImage;
    public final LinearLayout emptyState;
    public final TextView emptyText;
    public final RecyclerView episodesRecyclerView;
    public final ImageView imageSeriesThumbnail;
    public final ProgressBar progressBar;
    private final RelativeLayout rootView;
    public final EditText searchBar;
    public final MaterialCardView searchBarContainer;
    public final ImageView searchIcon;
    public final ChipGroup seasonChipGroup;
    public final TextView textSeasons;
    public final TextView textTitle;
    public final RelativeLayout topContainer;

    private ActivityEpisodesBinding(RelativeLayout rootView, ImageView buttonClose, ImageButton buttonSortOrder, ImageButton clearButton, NestedScrollView contentScroll, ImageView emptyImage, LinearLayout emptyState, TextView emptyText, RecyclerView episodesRecyclerView, ImageView imageSeriesThumbnail, ProgressBar progressBar, EditText searchBar, MaterialCardView searchBarContainer, ImageView searchIcon, ChipGroup seasonChipGroup, TextView textSeasons, TextView textTitle, RelativeLayout topContainer) {
        this.rootView = rootView;
        this.buttonClose = buttonClose;
        this.buttonSortOrder = buttonSortOrder;
        this.clearButton = clearButton;
        this.contentScroll = contentScroll;
        this.emptyImage = emptyImage;
        this.emptyState = emptyState;
        this.emptyText = emptyText;
        this.episodesRecyclerView = episodesRecyclerView;
        this.imageSeriesThumbnail = imageSeriesThumbnail;
        this.progressBar = progressBar;
        this.searchBar = searchBar;
        this.searchBarContainer = searchBarContainer;
        this.searchIcon = searchIcon;
        this.seasonChipGroup = seasonChipGroup;
        this.textSeasons = textSeasons;
        this.textTitle = textTitle;
        this.topContainer = topContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityEpisodesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityEpisodesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_episodes, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityEpisodesBinding bind(View rootView) {
        int i = R.id.button_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close);
        if (imageView != null) {
            i = R.id.button_sort_order;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.button_sort_order);
            if (imageButton != null) {
                i = R.id.clear_button;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.clear_button);
                if (imageButton2 != null) {
                    i = R.id.content_scroll;
                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
                    if (nestedScrollView != null) {
                        i = R.id.empty_image;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.empty_image);
                        if (imageView2 != null) {
                            i = R.id.empty_state;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_state);
                            if (linearLayout != null) {
                                i = R.id.empty_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.empty_text);
                                if (textView != null) {
                                    i = R.id.episodesRecyclerView;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.episodesRecyclerView);
                                    if (recyclerView != null) {
                                        i = R.id.image_series_thumbnail;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_series_thumbnail);
                                        if (imageView3 != null) {
                                            i = R.id.progress_bar;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                                            if (progressBar != null) {
                                                i = R.id.search_bar;
                                                EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.search_bar);
                                                if (editText != null) {
                                                    i = R.id.search_bar_container;
                                                    MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.search_bar_container);
                                                    if (materialCardView != null) {
                                                        i = R.id.search_icon;
                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.search_icon);
                                                        if (imageView4 != null) {
                                                            i = R.id.seasonChipGroup;
                                                            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.seasonChipGroup);
                                                            if (chipGroup != null) {
                                                                i = R.id.text_seasons;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_seasons);
                                                                if (textView2 != null) {
                                                                    i = R.id.text_title;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_title);
                                                                    if (textView3 != null) {
                                                                        i = R.id.topContainer;
                                                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topContainer);
                                                                        if (relativeLayout != null) {
                                                                            return new ActivityEpisodesBinding((RelativeLayout) rootView, imageView, imageButton, imageButton2, nestedScrollView, imageView2, linearLayout, textView, recyclerView, imageView3, progressBar, editText, materialCardView, imageView4, chipGroup, textView2, textView3, relativeLayout);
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
