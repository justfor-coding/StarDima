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
public final class DialogQuestDetailsBinding implements ViewBinding {
    public final FrameLayout btnCloseDetails;
    public final LinearLayout btnSurfaceDetails;
    public final ImageView imgDetailsIcon;
    public final LinearLayout layoutRewards;
    private final ConstraintLayout rootView;
    public final TextView tvDetailsDesc;
    public final TextView tvDetailsTitle;
    public final TextView tvRewardCoins;
    public final TextView tvRewardXp;

    private DialogQuestDetailsBinding(ConstraintLayout rootView, FrameLayout btnCloseDetails, LinearLayout btnSurfaceDetails, ImageView imgDetailsIcon, LinearLayout layoutRewards, TextView tvDetailsDesc, TextView tvDetailsTitle, TextView tvRewardCoins, TextView tvRewardXp) {
        this.rootView = rootView;
        this.btnCloseDetails = btnCloseDetails;
        this.btnSurfaceDetails = btnSurfaceDetails;
        this.imgDetailsIcon = imgDetailsIcon;
        this.layoutRewards = layoutRewards;
        this.tvDetailsDesc = tvDetailsDesc;
        this.tvDetailsTitle = tvDetailsTitle;
        this.tvRewardCoins = tvRewardCoins;
        this.tvRewardXp = tvRewardXp;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogQuestDetailsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogQuestDetailsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_quest_details, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogQuestDetailsBinding bind(View rootView) {
        int i = R.id.btn_close_details;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.btn_close_details);
        if (frameLayout != null) {
            i = R.id.btn_surface_details;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_surface_details);
            if (linearLayout != null) {
                i = R.id.img_details_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_details_icon);
                if (imageView != null) {
                    i = R.id.layout_rewards;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.layout_rewards);
                    if (linearLayout2 != null) {
                        i = R.id.tv_details_desc;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_details_desc);
                        if (textView != null) {
                            i = R.id.tv_details_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_details_title);
                            if (textView2 != null) {
                                i = R.id.tv_reward_coins;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_reward_coins);
                                if (textView3 != null) {
                                    i = R.id.tv_reward_xp;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_reward_xp);
                                    if (textView4 != null) {
                                        return new DialogQuestDetailsBinding((ConstraintLayout) rootView, frameLayout, linearLayout, imageView, linearLayout2, textView, textView2, textView3, textView4);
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
