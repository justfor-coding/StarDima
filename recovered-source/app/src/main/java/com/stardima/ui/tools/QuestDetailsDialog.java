package com.stardima.ui.tools;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.QuestItem;
import com.stardima.response.UserStatsResponse;

/* JADX INFO: loaded from: classes3.dex */
public class QuestDetailsDialog {
    public static void showBadge(Context context, UserStatsResponse.BadgeItem badge) {
        openDialog(context, badge.name, "لقد حصلت على هذا الوسام في: " + badge.date, badge.icon, badge.xp, badge.goalValue);
    }

    public static void showQuest(Context context, QuestItem quest) {
        openDialog(context, "مهمة: " + quest.description, "أكمل هذه المهمة لترفع مستواك وتحصل على الجوائز!", null, quest.rewardXp, quest.rewardCoins);
    }

    private static void openDialog(Context context, String title, String desc, String iconUrl, int xp, int coins) {
        final Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.dialog_quest_details);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        TextView textView = (TextView) dialog.findViewById(R.id.tv_details_title);
        TextView textView2 = (TextView) dialog.findViewById(R.id.tv_details_desc);
        ImageView imageView = (ImageView) dialog.findViewById(R.id.img_details_icon);
        TextView textView3 = (TextView) dialog.findViewById(R.id.tv_reward_xp);
        TextView textView4 = (TextView) dialog.findViewById(R.id.tv_reward_coins);
        textView.setText(title);
        textView2.setText(desc);
        if (iconUrl != null) {
            Glide.with(context).load(iconUrl).into(imageView);
        }
        textView3.setText(xp + " XP");
        textView4.setText(String.valueOf(coins));
        final View viewFindViewById = dialog.findViewById(R.id.btn_surface_details);
        dialog.findViewById(R.id.btn_close_details).setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.tools.QuestDetailsDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return QuestDetailsDialog.lambda$openDialog$0(viewFindViewById, dialog, view, motionEvent);
            }
        });
        dialog.show();
    }

    static /* synthetic */ boolean lambda$openDialog$0(View view, Dialog dialog, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            view.setTranslationY(8.0f);
        } else if (motionEvent.getAction() == 1) {
            view.setTranslationY(0.0f);
            dialog.dismiss();
        }
        return true;
    }
}
