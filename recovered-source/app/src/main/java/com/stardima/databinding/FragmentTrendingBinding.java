package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.stardima.R;
import com.zhpan.indicator.IndicatorView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentTrendingBinding implements ViewBinding {
    public final RecyclerView continueWatchingRecyclerView;
    public final LinearLayout continueWatchingSection;
    public final RelativeLayout homeContentContainer;
    public final RecyclerView homeSectionsRecyclerView;
    public final IndicatorView indicatorView;
    public final NestedScrollView nestedScrollView;
    private final SwipeRefreshLayout rootView;
    public final ShimmerFrameLayout shimmerLayout;
    public final ShimmerFrameLayout shimmerLayoutrv;
    public final ViewPager2 sliderViewPager;
    public final RelativeLayout slidersection;
    public final SwipeRefreshLayout swipeRefreshLayout;

    private FragmentTrendingBinding(SwipeRefreshLayout rootView, RecyclerView continueWatchingRecyclerView, LinearLayout continueWatchingSection, RelativeLayout homeContentContainer, RecyclerView homeSectionsRecyclerView, IndicatorView indicatorView, NestedScrollView nestedScrollView, ShimmerFrameLayout shimmerLayout, ShimmerFrameLayout shimmerLayoutrv, ViewPager2 sliderViewPager, RelativeLayout slidersection, SwipeRefreshLayout swipeRefreshLayout) {
        this.rootView = rootView;
        this.continueWatchingRecyclerView = continueWatchingRecyclerView;
        this.continueWatchingSection = continueWatchingSection;
        this.homeContentContainer = homeContentContainer;
        this.homeSectionsRecyclerView = homeSectionsRecyclerView;
        this.indicatorView = indicatorView;
        this.nestedScrollView = nestedScrollView;
        this.shimmerLayout = shimmerLayout;
        this.shimmerLayoutrv = shimmerLayoutrv;
        this.sliderViewPager = sliderViewPager;
        this.slidersection = slidersection;
        this.swipeRefreshLayout = swipeRefreshLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public SwipeRefreshLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTrendingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTrendingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_trending, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTrendingBinding bind(View rootView) {
        int i = R.id.continueWatchingRecyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.continueWatchingRecyclerView);
        if (recyclerView != null) {
            i = R.id.continueWatchingSection;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.continueWatchingSection);
            if (linearLayout != null) {
                i = R.id.homeContentContainer;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.homeContentContainer);
                if (relativeLayout != null) {
                    i = R.id.homeSectionsRecyclerView;
                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.homeSectionsRecyclerView);
                    if (recyclerView2 != null) {
                        i = R.id.indicator_view;
                        IndicatorView indicatorView = (IndicatorView) ViewBindings.findChildViewById(rootView, R.id.indicator_view);
                        if (indicatorView != null) {
                            i = R.id.nestedScrollView;
                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.nestedScrollView);
                            if (nestedScrollView != null) {
                                i = R.id.shimmerLayout;
                                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ViewBindings.findChildViewById(rootView, R.id.shimmerLayout);
                                if (shimmerFrameLayout != null) {
                                    i = R.id.shimmerLayoutrv;
                                    ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) ViewBindings.findChildViewById(rootView, R.id.shimmerLayoutrv);
                                    if (shimmerFrameLayout2 != null) {
                                        i = R.id.sliderViewPager;
                                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.sliderViewPager);
                                        if (viewPager2 != null) {
                                            i = R.id.slidersection;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.slidersection);
                                            if (relativeLayout2 != null) {
                                                SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) rootView;
                                                return new FragmentTrendingBinding(swipeRefreshLayout, recyclerView, linearLayout, relativeLayout, recyclerView2, indicatorView, nestedScrollView, shimmerFrameLayout, shimmerFrameLayout2, viewPager2, relativeLayout2, swipeRefreshLayout);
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
