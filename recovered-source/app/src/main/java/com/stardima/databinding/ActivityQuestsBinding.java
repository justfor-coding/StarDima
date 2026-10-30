package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public final class ActivityQuestsBinding implements ViewBinding {
    public final ImageView btnBack;
    public final NestedScrollView contentScroll;
    public final LinearLayout emptyState;
    public final LinearLayout largeHeaderContainer;
    public final ProgressBar loadingRooms;
    public final RelativeLayout mainRoot;
    private final RelativeLayout rootView;
    public final RecyclerView rvQuests;
    public final TextView stickyTitle;
    public final RelativeLayout topheader;

    private ActivityQuestsBinding(RelativeLayout rootView, ImageView btnBack, NestedScrollView contentScroll, LinearLayout emptyState, LinearLayout largeHeaderContainer, ProgressBar loadingRooms, RelativeLayout mainRoot, RecyclerView rvQuests, TextView stickyTitle, RelativeLayout topheader) {
        this.rootView = rootView;
        this.btnBack = btnBack;
        this.contentScroll = contentScroll;
        this.emptyState = emptyState;
        this.largeHeaderContainer = largeHeaderContainer;
        this.loadingRooms = loadingRooms;
        this.mainRoot = mainRoot;
        this.rvQuests = rvQuests;
        this.stickyTitle = stickyTitle;
        this.topheader = topheader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityQuestsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityQuestsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_quests, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityQuestsBinding bind(View rootView) {
        int i = R.id.btn_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_back);
        if (imageView != null) {
            i = R.id.content_scroll;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
            if (nestedScrollView != null) {
                i = R.id.empty_state;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_state);
                if (linearLayout != null) {
                    i = R.id.large_header_container;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.large_header_container);
                    if (linearLayout2 != null) {
                        i = R.id.loading_rooms;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.loading_rooms);
                        if (progressBar != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) rootView;
                            i = R.id.rv_quests;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_quests);
                            if (recyclerView != null) {
                                i = R.id.sticky_title;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.sticky_title);
                                if (textView != null) {
                                    i = R.id.topheader;
                                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topheader);
                                    if (relativeLayout2 != null) {
                                        return new ActivityQuestsBinding(relativeLayout, imageView, nestedScrollView, linearLayout, linearLayout2, progressBar, relativeLayout, recyclerView, textView, relativeLayout2);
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
