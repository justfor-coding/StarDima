package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutShimmerGridLoadingBinding implements ViewBinding {
    private final ShimmerFrameLayout rootView;
    public final ShimmerFrameLayout shimmerViewContainer;

    private LayoutShimmerGridLoadingBinding(ShimmerFrameLayout rootView, ShimmerFrameLayout shimmerViewContainer) {
        this.rootView = rootView;
        this.shimmerViewContainer = shimmerViewContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ShimmerFrameLayout getRoot() {
        return this.rootView;
    }

    public static LayoutShimmerGridLoadingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutShimmerGridLoadingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_shimmer_grid_loading, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutShimmerGridLoadingBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) rootView;
        return new LayoutShimmerGridLoadingBinding(shimmerFrameLayout, shimmerFrameLayout);
    }
}
