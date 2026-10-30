package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutShimmerLoadMoreBinding implements ViewBinding {
    private final ShimmerFrameLayout rootView;
    public final ShimmerFrameLayout shimmerLoadMoreContainer;

    private LayoutShimmerLoadMoreBinding(ShimmerFrameLayout rootView, ShimmerFrameLayout shimmerLoadMoreContainer) {
        this.rootView = rootView;
        this.shimmerLoadMoreContainer = shimmerLoadMoreContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ShimmerFrameLayout getRoot() {
        return this.rootView;
    }

    public static LayoutShimmerLoadMoreBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutShimmerLoadMoreBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_shimmer_load_more, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutShimmerLoadMoreBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) rootView;
        return new LayoutShimmerLoadMoreBinding(shimmerFrameLayout, shimmerFrameLayout);
    }
}
