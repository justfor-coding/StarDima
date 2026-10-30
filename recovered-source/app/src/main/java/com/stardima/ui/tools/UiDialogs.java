package com.stardima.ui.tools;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.stardima.response.UserStatsResponse;

/* JADX INFO: loaded from: classes3.dex */
public class UiDialogs {
    public static void showBadgeUnlocked(Context context, UserStatsResponse.BadgeItem badge) {
        final Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.requestWindowFeature(1);
        dialog.setContentView(com.stardima.R.layout.dialog_new_badge);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().getAttributes().windowAnimations = com.stardima.R.style.DialogAnimationFade;
        }
        TextView textView = (TextView) dialog.findViewById(com.stardima.R.id.tv_badge_name);
        ImageView imageView = (ImageView) dialog.findViewById(com.stardima.R.id.img_badge_icon);
        textView.setText(badge.name);
        Glide.with(context).load(badge.icon).into(imageView);
        dialog.findViewById(com.stardima.R.id.btn_claim_badge).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.UiDialogs$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public static void showCoinsReward(Context context, int amount) {
        final Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.requestWindowFeature(1);
        dialog.setContentView(com.stardima.R.layout.dialog_coins_reward);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().getAttributes().windowAnimations = com.stardima.R.style.DialogAnimationFade;
        }
        ((TextView) dialog.findViewById(com.stardima.R.id.tv_coin_amount)).setText("+ " + amount);
        dialog.findViewById(com.stardima.R.id.btn_claim_coins).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.UiDialogs$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}
