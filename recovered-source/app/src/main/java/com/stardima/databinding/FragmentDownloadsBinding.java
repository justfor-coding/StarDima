package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDownloadsBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView tabMovies;
    public final TextView tabSeries;
    public final ConstraintLayout toggleContainer;
    public final View toggleSelector;
    public final ViewPager2 viewPager;

    private FragmentDownloadsBinding(LinearLayout rootView, TextView tabMovies, TextView tabSeries, ConstraintLayout toggleContainer, View toggleSelector, ViewPager2 viewPager) {
        this.rootView = rootView;
        this.tabMovies = tabMovies;
        this.tabSeries = tabSeries;
        this.toggleContainer = toggleContainer;
        this.toggleSelector = toggleSelector;
        this.viewPager = viewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDownloadsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDownloadsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_downloads, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDownloadsBinding bind(View rootView) {
        int i = R.id.tab_movies;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tab_movies);
        if (textView != null) {
            i = R.id.tab_series;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tab_series);
            if (textView2 != null) {
                i = R.id.toggle_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.toggle_container);
                if (constraintLayout != null) {
                    i = R.id.toggle_selector;
                    View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.toggle_selector);
                    if (viewFindChildViewById != null) {
                        i = R.id.view_pager;
                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.view_pager);
                        if (viewPager2 != null) {
                            return new FragmentDownloadsBinding((LinearLayout) rootView, textView, textView2, constraintLayout, viewFindChildViewById, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
