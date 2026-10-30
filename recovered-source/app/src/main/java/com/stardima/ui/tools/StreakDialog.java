package com.stardima.ui.tools;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class StreakDialog {
    public static void show(Context context, int count) {
        final Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.requestWindowFeature(1);
        dialog.setContentView(com.stardima.R.layout.dialog_streak_success);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().getAttributes().windowAnimations = com.stardima.R.style.DialogAnimationFade;
        }
        ((TextView) dialog.findViewById(com.stardima.R.id.tv_streak_count)).setText(String.valueOf(count));
        dialog.findViewById(com.stardima.R.id.btn_streak_continue).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.StreakDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}
