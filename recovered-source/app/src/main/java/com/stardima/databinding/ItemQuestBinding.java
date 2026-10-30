package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemQuestBinding implements ViewBinding {
    public final FrameLayout actionContainer;
    public final MaterialButton btnClaim;
    public final FrameLayout iconContainer;
    public final ImageView imgCompleted;
    public final ImageView imgQuestIcon;
    public final LinearLayout layoutRewardInfo;
    public final LinearProgressIndicator questProgress;
    private final MaterialCardView rootView;
    public final TextView tvProgressText;
    public final TextView tvQuestDesc;
    public final TextView tvRewardAmount;

    private ItemQuestBinding(MaterialCardView rootView, FrameLayout actionContainer, MaterialButton btnClaim, FrameLayout iconContainer, ImageView imgCompleted, ImageView imgQuestIcon, LinearLayout layoutRewardInfo, LinearProgressIndicator questProgress, TextView tvProgressText, TextView tvQuestDesc, TextView tvRewardAmount) {
        this.rootView = rootView;
        this.actionContainer = actionContainer;
        this.btnClaim = btnClaim;
        this.iconContainer = iconContainer;
        this.imgCompleted = imgCompleted;
        this.imgQuestIcon = imgQuestIcon;
        this.layoutRewardInfo = layoutRewardInfo;
        this.questProgress = questProgress;
        this.tvProgressText = tvProgressText;
        this.tvQuestDesc = tvQuestDesc;
        this.tvRewardAmount = tvRewardAmount;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemQuestBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemQuestBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_quest, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemQuestBinding bind(View rootView) {
        int i = R.id.action_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.action_container);
        if (frameLayout != null) {
            i = R.id.btn_claim;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_claim);
            if (materialButton != null) {
                i = R.id.icon_container;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.icon_container);
                if (frameLayout2 != null) {
                    i = R.id.img_completed;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_completed);
                    if (imageView != null) {
                        i = R.id.img_quest_icon;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_quest_icon);
                        if (imageView2 != null) {
                            i = R.id.layout_reward_info;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.layout_reward_info);
                            if (linearLayout != null) {
                                i = R.id.quest_progress;
                                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.quest_progress);
                                if (linearProgressIndicator != null) {
                                    i = R.id.tv_progress_text;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_progress_text);
                                    if (textView != null) {
                                        i = R.id.tv_quest_desc;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_quest_desc);
                                        if (textView2 != null) {
                                            i = R.id.tv_reward_amount;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_reward_amount);
                                            if (textView3 != null) {
                                                return new ItemQuestBinding((MaterialCardView) rootView, frameLayout, materialButton, frameLayout2, imageView, imageView2, linearLayout, linearProgressIndicator, textView, textView2, textView3);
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
