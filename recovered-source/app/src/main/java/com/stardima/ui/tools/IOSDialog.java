package com.stardima.ui.tools;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class IOSDialog extends Dialog {
    public IOSDialog(Context context) {
        super(context, R.style.ios_dialog_style);
    }

    public static class Builder {
        private boolean mCancelable = true;
        private View mContentView;
        private Context mContext;
        private IOSDialog mIosDialog;
        private CharSequence mMessage;
        private DialogInterface.OnClickListener mNegativeButtonClickListener;
        private CharSequence mNegativeButtonText;
        private DialogInterface.OnClickListener mNeutralButtonClickListener;
        private CharSequence mNeutralButtonText;
        private DialogInterface.OnClickListener mPositiveButtonClickListener;
        private CharSequence mPositiveButtonText;
        private CharSequence mTitle;

        public Builder(Context context) {
            this.mContext = context;
        }

        public Builder setTitle(int titleId) {
            this.mTitle = this.mContext.getText(titleId);
            return this;
        }

        public Builder setTitle(CharSequence title) {
            this.mTitle = title;
            return this;
        }

        public Builder setMessage(int messageId) {
            this.mMessage = this.mContext.getText(messageId);
            return this;
        }

        public Builder setMessage(CharSequence message) {
            this.mMessage = message;
            return this;
        }

        public Builder setPositiveButton(int textId, DialogInterface.OnClickListener listener) {
            this.mPositiveButtonText = this.mContext.getText(textId);
            this.mPositiveButtonClickListener = listener;
            return this;
        }

        public Builder setPositiveButton(CharSequence text, DialogInterface.OnClickListener listener) {
            this.mPositiveButtonText = text;
            this.mPositiveButtonClickListener = listener;
            return this;
        }

        public Builder setNegativeButton(int textId, DialogInterface.OnClickListener listener) {
            this.mNegativeButtonText = this.mContext.getText(textId);
            this.mNegativeButtonClickListener = listener;
            return this;
        }

        public Builder setNegativeButton(CharSequence text, DialogInterface.OnClickListener listener) {
            this.mNegativeButtonText = text;
            this.mNegativeButtonClickListener = listener;
            return this;
        }

        public Builder setNeutralButton(int textId, DialogInterface.OnClickListener listener) {
            this.mNeutralButtonText = this.mContext.getText(textId);
            this.mNeutralButtonClickListener = listener;
            return this;
        }

        public Builder setNeutralButton(CharSequence text, DialogInterface.OnClickListener listener) {
            this.mNeutralButtonText = text;
            this.mNeutralButtonClickListener = listener;
            return this;
        }

        public Builder setCancelable(boolean cancelable) {
            this.mCancelable = cancelable;
            return this;
        }

        public Builder setContentView(View contentView) {
            this.mContentView = contentView;
            return this;
        }

        public IOSDialog create() {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.ios_dialog, (ViewGroup) null);
            IOSDialog iOSDialog = new IOSDialog(this.mContext);
            this.mIosDialog = iOSDialog;
            iOSDialog.setCancelable(this.mCancelable);
            TextView textView = (TextView) viewInflate.findViewById(R.id.title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.message);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.neutral_btn);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.cancel_btn);
            TextView textView5 = (TextView) viewInflate.findViewById(R.id.confirm_btn);
            View viewFindViewById = viewInflate.findViewById(R.id.vertical_line_1);
            View viewFindViewById2 = viewInflate.findViewById(R.id.vertical_line_2);
            if (TextUtils.isEmpty(this.mTitle)) {
                textView.setVisibility(8);
            } else {
                textView.setText(this.mTitle);
                textView.setVisibility(0);
            }
            if (this.mContentView != null) {
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.message_layout);
                linearLayout.removeAllViews();
                linearLayout.addView(this.mContentView, new LinearLayout.LayoutParams(-1, -2));
            } else {
                textView2.setText(this.mMessage);
            }
            CharSequence charSequence = this.mNeutralButtonText;
            if (charSequence != null) {
                textView3.setText(charSequence);
                textView3.setVisibility(0);
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.IOSDialog$Builder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m1704lambda$create$0$comstardimauitoolsIOSDialog$Builder(view);
                    }
                });
            } else {
                textView3.setVisibility(8);
            }
            CharSequence charSequence2 = this.mNegativeButtonText;
            if (charSequence2 != null) {
                textView4.setText(charSequence2);
                textView4.setVisibility(0);
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.IOSDialog$Builder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m1705lambda$create$1$comstardimauitoolsIOSDialog$Builder(view);
                    }
                });
            } else {
                textView4.setVisibility(8);
            }
            CharSequence charSequence3 = this.mPositiveButtonText;
            if (charSequence3 != null) {
                textView5.setText(charSequence3);
                textView5.setVisibility(0);
                textView5.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.IOSDialog$Builder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m1706lambda$create$2$comstardimauitoolsIOSDialog$Builder(view);
                    }
                });
            } else {
                textView5.setVisibility(8);
            }
            if (textView3.getVisibility() == 0 && (textView4.getVisibility() == 0 || textView5.getVisibility() == 0)) {
                viewFindViewById.setVisibility(0);
            } else {
                viewFindViewById.setVisibility(8);
            }
            if (textView4.getVisibility() == 0 && textView5.getVisibility() == 0) {
                viewFindViewById2.setVisibility(0);
            } else {
                viewFindViewById2.setVisibility(8);
            }
            viewInflate.measure(-1, -2);
            int measuredHeight = viewInflate.getMeasuredHeight();
            WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            int i = (int) (((double) displayMetrics.heightPixels) * 0.8d);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            if (measuredHeight >= i) {
                layoutParams.height = i;
            }
            this.mIosDialog.setContentView(viewInflate, layoutParams);
            return this.mIosDialog;
        }

        /* JADX INFO: renamed from: lambda$create$0$com-stardima-ui-tools-IOSDialog$Builder, reason: not valid java name */
        /* synthetic */ void m1704lambda$create$0$comstardimauitoolsIOSDialog$Builder(View view) {
            DialogInterface.OnClickListener onClickListener = this.mNeutralButtonClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this.mIosDialog, -3);
            }
            this.mIosDialog.dismiss();
        }

        /* JADX INFO: renamed from: lambda$create$1$com-stardima-ui-tools-IOSDialog$Builder, reason: not valid java name */
        /* synthetic */ void m1705lambda$create$1$comstardimauitoolsIOSDialog$Builder(View view) {
            DialogInterface.OnClickListener onClickListener = this.mNegativeButtonClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this.mIosDialog, -2);
            }
            this.mIosDialog.dismiss();
        }

        /* JADX INFO: renamed from: lambda$create$2$com-stardima-ui-tools-IOSDialog$Builder, reason: not valid java name */
        /* synthetic */ void m1706lambda$create$2$comstardimauitoolsIOSDialog$Builder(View view) {
            DialogInterface.OnClickListener onClickListener = this.mPositiveButtonClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(this.mIosDialog, -1);
            }
            this.mIosDialog.dismiss();
        }

        public IOSDialog show() {
            IOSDialog iOSDialogCreate = create();
            this.mIosDialog = iOSDialogCreate;
            iOSDialogCreate.show();
            return this.mIosDialog;
        }
    }
}
