package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityHolderBinding implements ViewBinding {
    public final TextView btnDetails;
    public final TextView btnEpe;
    public final TextView btnReview;
    public final RelativeLayout mainRoot;
    private final RelativeLayout rootView;
    public final ConstraintLayout toggleContainer;
    public final View toggleSelector;
    public final ViewPager2 viewPager;

    private ActivityHolderBinding(RelativeLayout rootView, TextView btnDetails, TextView btnEpe, TextView btnReview, RelativeLayout mainRoot, ConstraintLayout toggleContainer, View toggleSelector, ViewPager2 viewPager) {
        this.rootView = rootView;
        this.btnDetails = btnDetails;
        this.btnEpe = btnEpe;
        this.btnReview = btnReview;
        this.mainRoot = mainRoot;
        this.toggleContainer = toggleContainer;
        this.toggleSelector = toggleSelector;
        this.viewPager = viewPager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityHolderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityHolderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_holder, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityHolderBinding bind(View rootView) {
        int i = R.id.btn_details;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_details);
        if (textView != null) {
            i = R.id.btn_epe;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_epe);
            if (textView2 != null) {
                i = R.id.btn_review;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_review);
                if (textView3 != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) rootView;
                    i = R.id.toggle_container;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.toggle_container);
                    if (constraintLayout != null) {
                        i = R.id.toggle_selector;
                        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.toggle_selector);
                        if (viewFindChildViewById != null) {
                            i = R.id.view_pager;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.view_pager);
                            if (viewPager2 != null) {
                                return new ActivityHolderBinding(relativeLayout, textView, textView2, textView3, relativeLayout, constraintLayout, viewFindChildViewById, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
