package com.stardima.ui.tools;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class LoadingDialog {
    private final Context context;
    private AlertDialog dialog;
    private final int layoutRes;

    public LoadingDialog(Context context, int layoutRes) {
        this.context = context;
        this.layoutRes = layoutRes;
    }

    public void show() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this.context).inflate(this.layoutRes, (ViewGroup) null);
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
            builder.setView(viewInflate);
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            this.dialog = alertDialogCreate;
            if (alertDialogCreate.getWindow() != null) {
                this.dialog.getWindow().setBackgroundDrawableResource(R.color.transparent);
            }
            this.dialog.show();
        }
    }

    public void hide() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.dialog.dismiss();
    }

    public boolean isShowing() {
        AlertDialog alertDialog = this.dialog;
        return alertDialog != null && alertDialog.isShowing();
    }
}
