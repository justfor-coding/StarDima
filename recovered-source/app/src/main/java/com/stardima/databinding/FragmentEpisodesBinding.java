package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentEpisodesBinding implements ViewBinding {
    public final ImageView buttonClose2;
    public final ImageButton buttonSortOrder;
    public final ImageButton clearButton;
    public final NestedScrollView contentScroll;
    public final ImageView emptyImage;
    public final LinearLayout emptyState;
    public final RecyclerView episodesRecyclerView;
    public final ShapeableImageView imageContentPoster2;
    public final ImageView imageSeriesThumbnail;
    public final RelativeLayout rootView;
    private final RelativeLayout rootView_;
    public final EditText searchBar;
    public final MaterialCardView searchcard;
    public final ChipGroup seasonChipGroup;
    public final ShimmerFrameLayout shimmerViewContainer;
    public final ImageButton stickyButtonSort;
    public final ChipGroup stickySeasonChipGroup;
    public final LinearLayout stickySeasonContainer;
    public final TextView textContentTitle2;
    public final TextView textTitle;
    public final RelativeLayout topContainer;
    public final RelativeLayout topheader;

    private FragmentEpisodesBinding(RelativeLayout rootView_, ImageView buttonClose2, ImageButton buttonSortOrder, ImageButton clearButton, NestedScrollView contentScroll, ImageView emptyImage, LinearLayout emptyState, RecyclerView episodesRecyclerView, ShapeableImageView imageContentPoster2, ImageView imageSeriesThumbnail, RelativeLayout rootView, EditText searchBar, MaterialCardView searchcard, ChipGroup seasonChipGroup, ShimmerFrameLayout shimmerViewContainer, ImageButton stickyButtonSort, ChipGroup stickySeasonChipGroup, LinearLayout stickySeasonContainer, TextView textContentTitle2, TextView textTitle, RelativeLayout topContainer, RelativeLayout topheader) {
        this.rootView_ = rootView_;
        this.buttonClose2 = buttonClose2;
        this.buttonSortOrder = buttonSortOrder;
        this.clearButton = clearButton;
        this.contentScroll = contentScroll;
        this.emptyImage = emptyImage;
        this.emptyState = emptyState;
        this.episodesRecyclerView = episodesRecyclerView;
        this.imageContentPoster2 = imageContentPoster2;
        this.imageSeriesThumbnail = imageSeriesThumbnail;
        this.rootView = rootView;
        this.searchBar = searchBar;
        this.searchcard = searchcard;
        this.seasonChipGroup = seasonChipGroup;
        this.shimmerViewContainer = shimmerViewContainer;
        this.stickyButtonSort = stickyButtonSort;
        this.stickySeasonChipGroup = stickySeasonChipGroup;
        this.stickySeasonContainer = stickySeasonContainer;
        this.textContentTitle2 = textContentTitle2;
        this.textTitle = textTitle;
        this.topContainer = topContainer;
        this.topheader = topheader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView_;
    }

    public static FragmentEpisodesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentEpisodesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_episodes, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentEpisodesBinding bind(View rootView) {
        int i = R.id.button_close2;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close2);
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
                                i = R.id.episodesRecyclerView;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.episodesRecyclerView);
                                if (recyclerView != null) {
                                    i = R.id.image_content_poster2;
                                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.image_content_poster2);
                                    if (shapeableImageView != null) {
                                        i = R.id.image_series_thumbnail;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_series_thumbnail);
                                        if (imageView3 != null) {
                                            RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                            i = R.id.search_bar;
                                            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.search_bar);
                                            if (editText != null) {
                                                i = R.id.searchcard;
                                                MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.searchcard);
                                                if (materialCardView != null) {
                                                    i = R.id.seasonChipGroup;
                                                    ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.seasonChipGroup);
                                                    if (chipGroup != null) {
                                                        i = R.id.shimmer_view_container;
                                                        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ViewBindings.findChildViewById(rootView, R.id.shimmer_view_container);
                                                        if (shimmerFrameLayout != null) {
                                                            i = R.id.sticky_button_sort;
                                                            ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.sticky_button_sort);
                                                            if (imageButton3 != null) {
                                                                i = R.id.sticky_season_chip_group;
                                                                ChipGroup chipGroup2 = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.sticky_season_chip_group);
                                                                if (chipGroup2 != null) {
                                                                    i = R.id.sticky_season_container;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.sticky_season_container);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.textContentTitle2;
                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textContentTitle2);
                                                                        if (textView != null) {
                                                                            i = R.id.text_title;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_title);
                                                                            if (textView2 != null) {
                                                                                i = R.id.topContainer;
                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topContainer);
                                                                                if (relativeLayout2 != null) {
                                                                                    i = R.id.topheader;
                                                                                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topheader);
                                                                                    if (relativeLayout3 != null) {
                                                                                        return new FragmentEpisodesBinding(relativeLayout, imageView, imageButton, imageButton2, nestedScrollView, imageView2, linearLayout, recyclerView, shapeableImageView, imageView3, relativeLayout, editText, materialCardView, chipGroup, shimmerFrameLayout, imageButton3, chipGroup2, linearLayout2, textView, textView2, relativeLayout2, relativeLayout3);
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
