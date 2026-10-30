package com.stardima.ui.tools;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class ErrorDialog {
    private final Context context;
    private AlertDialog dialog;
    private OnReloadClickListener reloadListener;

    public interface OnReloadClickListener {
        void onReloadClick();
    }

    public ErrorDialog(Context context) {
        this.context = context;
    }

    public void setOnReloadClickListener(OnReloadClickListener listener) {
        this.reloadListener = listener;
    }

    public void show(String message, int imagesrc) {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.error_layout_template, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.error_message);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.error_image);
            if (imagesrc != 0) {
                imageView.setImageResource(imagesrc);
            }
            if (message != null && !message.trim().isEmpty()) {
                textView.setText(message);
                if (message.contains("إنتضر")) {
                    imageView.setVisibility(8);
                }
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
            builder.setView(viewInflate);
            builder.setCancelable(true);
            AlertDialog alertDialogCreate = builder.create();
            this.dialog = alertDialogCreate;
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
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
}
