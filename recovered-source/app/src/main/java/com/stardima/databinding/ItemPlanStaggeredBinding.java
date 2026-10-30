package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemPlanStaggeredBinding implements ViewBinding {
    public final TextView badgePopular;
    public final LinearLayout expandableSection;
    public final LinearLayout headerInfo;
    public final ImageView imgCheck;
    public final TextView lblPeriod;
    public final TextView planDesc;
    public final TextView planName;
    public final TextView planPrice;
    public final ConstraintLayout rootCard;
    private final FrameLayout rootView;

    private ItemPlanStaggeredBinding(FrameLayout rootView, TextView badgePopular, LinearLayout expandableSection, LinearLayout headerInfo, ImageView imgCheck, TextView lblPeriod, TextView planDesc, TextView planName, TextView planPrice, ConstraintLayout rootCard) {
        this.rootView = rootView;
        this.badgePopular = badgePopular;
        this.expandableSection = expandableSection;
        this.headerInfo = headerInfo;
        this.imgCheck = imgCheck;
        this.lblPeriod = lblPeriod;
        this.planDesc = planDesc;
        this.planName = planName;
        this.planPrice = planPrice;
        this.rootCard = rootCard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemPlanStaggeredBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemPlanStaggeredBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_plan_staggered, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemPlanStaggeredBinding bind(View rootView) {
        int i = R.id.badge_popular;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.badge_popular);
        if (textView != null) {
            i = R.id.expandable_section;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.expandable_section);
            if (linearLayout != null) {
                i = R.id.header_info;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.header_info);
                if (linearLayout2 != null) {
                    i = R.id.img_check;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_check);
                    if (imageView != null) {
                        i = R.id.lbl_period;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_period);
                        if (textView2 != null) {
                            i = R.id.plan_desc;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.plan_desc);
                            if (textView3 != null) {
                                i = R.id.plan_name;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.plan_name);
                                if (textView4 != null) {
                                    i = R.id.plan_price;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.plan_price);
                                    if (textView5 != null) {
                                        i = R.id.root_card;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.root_card);
                                        if (constraintLayout != null) {
                                            return new ItemPlanStaggeredBinding((FrameLayout) rootView, textView, linearLayout, linearLayout2, imageView, textView2, textView3, textView4, textView5, constraintLayout);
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
