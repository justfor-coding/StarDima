package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivitySubscriptionBinding implements ViewBinding {
    public final View bgLayerLifetime;
    public final View bgLayerMonthly;
    public final View bgLayerQuarterly;
    public final View bgLayerYearly;
    public final ImageView btnClose;
    public final MaterialButton btnContinue;
    public final TextView btnLifetime;
    public final TextView btnMonthly;
    public final TextView btnQuarterly;
    public final TextView btnYearly;
    public final ProgressBar loadingBar;
    public final ImageView patternLayer;
    public final RecyclerView recyclerPlans;
    public final ConstraintLayout rootLayout;
    private final ConstraintLayout rootView;
    public final TextView title;
    public final ConstraintLayout toggleContainer;
    public final View toggleSelector;
    public final TextView txtDisclaimer;

    private ActivitySubscriptionBinding(ConstraintLayout rootView, View bgLayerLifetime, View bgLayerMonthly, View bgLayerQuarterly, View bgLayerYearly, ImageView btnClose, MaterialButton btnContinue, TextView btnLifetime, TextView btnMonthly, TextView btnQuarterly, TextView btnYearly, ProgressBar loadingBar, ImageView patternLayer, RecyclerView recyclerPlans, ConstraintLayout rootLayout, TextView title, ConstraintLayout toggleContainer, View toggleSelector, TextView txtDisclaimer) {
        this.rootView = rootView;
        this.bgLayerLifetime = bgLayerLifetime;
        this.bgLayerMonthly = bgLayerMonthly;
        this.bgLayerQuarterly = bgLayerQuarterly;
        this.bgLayerYearly = bgLayerYearly;
        this.btnClose = btnClose;
        this.btnContinue = btnContinue;
        this.btnLifetime = btnLifetime;
        this.btnMonthly = btnMonthly;
        this.btnQuarterly = btnQuarterly;
        this.btnYearly = btnYearly;
        this.loadingBar = loadingBar;
        this.patternLayer = patternLayer;
        this.recyclerPlans = recyclerPlans;
        this.rootLayout = rootLayout;
        this.title = title;
        this.toggleContainer = toggleContainer;
        this.toggleSelector = toggleSelector;
        this.txtDisclaimer = txtDisclaimer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySubscriptionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivitySubscriptionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_subscription, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySubscriptionBinding bind(View rootView) {
        int i = R.id.bg_layer_lifetime;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.bg_layer_lifetime);
        if (viewFindChildViewById != null) {
            i = R.id.bg_layer_monthly;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.bg_layer_monthly);
            if (viewFindChildViewById2 != null) {
                i = R.id.bg_layer_quarterly;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.bg_layer_quarterly);
                if (viewFindChildViewById3 != null) {
                    i = R.id.bg_layer_yearly;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.bg_layer_yearly);
                    if (viewFindChildViewById4 != null) {
                        i = R.id.btn_close;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
                        if (imageView != null) {
                            i = R.id.btn_continue;
                            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_continue);
                            if (materialButton != null) {
                                i = R.id.btn_lifetime;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_lifetime);
                                if (textView != null) {
                                    i = R.id.btn_monthly;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_monthly);
                                    if (textView2 != null) {
                                        i = R.id.btn_quarterly;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_quarterly);
                                        if (textView3 != null) {
                                            i = R.id.btn_yearly;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_yearly);
                                            if (textView4 != null) {
                                                i = R.id.loading_bar;
                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.loading_bar);
                                                if (progressBar != null) {
                                                    i = R.id.pattern_layer;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.pattern_layer);
                                                    if (imageView2 != null) {
                                                        i = R.id.recycler_plans;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.recycler_plans);
                                                        if (recyclerView != null) {
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                                            i = R.id.title;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                                                            if (textView5 != null) {
                                                                i = R.id.toggle_container;
                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.toggle_container);
                                                                if (constraintLayout2 != null) {
                                                                    i = R.id.toggle_selector;
                                                                    View viewFindChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.toggle_selector);
                                                                    if (viewFindChildViewById5 != null) {
                                                                        i = R.id.txt_disclaimer;
                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_disclaimer);
                                                                        if (textView6 != null) {
                                                                            return new ActivitySubscriptionBinding(constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, imageView, materialButton, textView, textView2, textView3, textView4, progressBar, imageView2, recyclerView, constraintLayout, textView5, constraintLayout2, viewFindChildViewById5, textView6);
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
