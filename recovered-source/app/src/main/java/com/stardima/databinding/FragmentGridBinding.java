package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentGridBinding implements ViewBinding {
    public final ProgressBar gridLoadingProgressBar;
    public final RecyclerView gridRecyclerView;
    public final SwipeRefreshLayout gridSwipeRefreshLayout;
    public final ProgressBar loadMoreProgressBar;
    private final FrameLayout rootView;

    private FragmentGridBinding(FrameLayout rootView, ProgressBar gridLoadingProgressBar, RecyclerView gridRecyclerView, SwipeRefreshLayout gridSwipeRefreshLayout, ProgressBar loadMoreProgressBar) {
        this.rootView = rootView;
        this.gridLoadingProgressBar = gridLoadingProgressBar;
        this.gridRecyclerView = gridRecyclerView;
        this.gridSwipeRefreshLayout = gridSwipeRefreshLayout;
        this.loadMoreProgressBar = loadMoreProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentGridBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentGridBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_grid, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentGridBinding bind(View rootView) {
        int i = R.id.gridLoadingProgressBar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.gridLoadingProgressBar);
        if (progressBar != null) {
            i = R.id.gridRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.gridRecyclerView);
            if (recyclerView != null) {
                i = R.id.gridSwipeRefreshLayout;
                SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.gridSwipeRefreshLayout);
                if (swipeRefreshLayout != null) {
                    i = R.id.loadMoreProgressBar;
                    ProgressBar progressBar2 = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.loadMoreProgressBar);
                    if (progressBar2 != null) {
                        return new FragmentGridBinding((FrameLayout) rootView, progressBar, recyclerView, swipeRefreshLayout, progressBar2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
