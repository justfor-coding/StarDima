package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentReviewsBinding implements ViewBinding {
    public final FrameLayout btnAddReviewContainer;
    public final LinearLayout btnSurfaceAdd;
    public final ImageView buttonAddSticky;
    public final ImageView buttonClose2;
    public final NestedScrollView contentScroll;
    public final ProgressBar progressBar;
    public final RecyclerView reviewsRecyclerView;
    private final RelativeLayout rootView;
    public final TextView stickyTitle;
    public final TextView textTitle;
    public final LinearLayout topInfoArea;
    public final RelativeLayout topheader;

    private FragmentReviewsBinding(RelativeLayout rootView, FrameLayout btnAddReviewContainer, LinearLayout btnSurfaceAdd, ImageView buttonAddSticky, ImageView buttonClose2, NestedScrollView contentScroll, ProgressBar progressBar, RecyclerView reviewsRecyclerView, TextView stickyTitle, TextView textTitle, LinearLayout topInfoArea, RelativeLayout topheader) {
        this.rootView = rootView;
        this.btnAddReviewContainer = btnAddReviewContainer;
        this.btnSurfaceAdd = btnSurfaceAdd;
        this.buttonAddSticky = buttonAddSticky;
        this.buttonClose2 = buttonClose2;
        this.contentScroll = contentScroll;
        this.progressBar = progressBar;
        this.reviewsRecyclerView = reviewsRecyclerView;
        this.stickyTitle = stickyTitle;
        this.textTitle = textTitle;
        this.topInfoArea = topInfoArea;
        this.topheader = topheader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentReviewsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentReviewsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_reviews, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentReviewsBinding bind(View rootView) {
        int i = R.id.btn_add_review_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.btn_add_review_container);
        if (frameLayout != null) {
            i = R.id.btn_surface_add;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_surface_add);
            if (linearLayout != null) {
                i = R.id.button_add_sticky;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_add_sticky);
                if (imageView != null) {
                    i = R.id.button_close2;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close2);
                    if (imageView2 != null) {
                        i = R.id.content_scroll;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
                        if (nestedScrollView != null) {
                            i = R.id.progress_bar;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                            if (progressBar != null) {
                                i = R.id.reviewsRecyclerView;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.reviewsRecyclerView);
                                if (recyclerView != null) {
                                    i = R.id.sticky_title;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.sticky_title);
                                    if (textView != null) {
                                        i = R.id.text_title;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_title);
                                        if (textView2 != null) {
                                            i = R.id.top_info_area;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.top_info_area);
                                            if (linearLayout2 != null) {
                                                i = R.id.topheader;
                                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topheader);
                                                if (relativeLayout != null) {
                                                    return new FragmentReviewsBinding((RelativeLayout) rootView, frameLayout, linearLayout, imageView, imageView2, nestedScrollView, progressBar, recyclerView, textView, textView2, linearLayout2, relativeLayout);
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
