package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class IosDialogBinding implements ViewBinding {
    public final LinearLayout btnsPanel;
    public final TextView cancelBtn;
    public final TextView confirmBtn;
    public final LinearLayout dialogLayout;
    public final View horizontalLine;
    public final TextView message;
    public final LinearLayout messageLayout;
    public final TextView neutralBtn;
    private final LinearLayout rootView;
    public final TextView title;
    public final View verticalLine1;
    public final View verticalLine2;

    private IosDialogBinding(LinearLayout rootView, LinearLayout btnsPanel, TextView cancelBtn, TextView confirmBtn, LinearLayout dialogLayout, View horizontalLine, TextView message, LinearLayout messageLayout, TextView neutralBtn, TextView title, View verticalLine1, View verticalLine2) {
        this.rootView = rootView;
        this.btnsPanel = btnsPanel;
        this.cancelBtn = cancelBtn;
        this.confirmBtn = confirmBtn;
        this.dialogLayout = dialogLayout;
        this.horizontalLine = horizontalLine;
        this.message = message;
        this.messageLayout = messageLayout;
        this.neutralBtn = neutralBtn;
        this.title = title;
        this.verticalLine1 = verticalLine1;
        this.verticalLine2 = verticalLine2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static IosDialogBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static IosDialogBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.ios_dialog, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static IosDialogBinding bind(View rootView) {
        int i = R.id.btns_panel;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btns_panel);
        if (linearLayout != null) {
            i = R.id.cancel_btn;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.cancel_btn);
            if (textView != null) {
                i = R.id.confirm_btn;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.confirm_btn);
                if (textView2 != null) {
                    LinearLayout linearLayout2 = (LinearLayout) rootView;
                    i = R.id.horizontal_line;
                    View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.horizontal_line);
                    if (viewFindChildViewById != null) {
                        i = R.id.message;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.message);
                        if (textView3 != null) {
                            i = R.id.message_layout;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.message_layout);
                            if (linearLayout3 != null) {
                                i = R.id.neutral_btn;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.neutral_btn);
                                if (textView4 != null) {
                                    i = R.id.title;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                                    if (textView5 != null) {
                                        i = R.id.vertical_line_1;
                                        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.vertical_line_1);
                                        if (viewFindChildViewById2 != null) {
                                            i = R.id.vertical_line_2;
                                            View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.vertical_line_2);
                                            if (viewFindChildViewById3 != null) {
                                                return new IosDialogBinding(linearLayout2, linearLayout, textView, textView2, linearLayout2, viewFindChildViewById, textView3, linearLayout3, textView4, textView5, viewFindChildViewById2, viewFindChildViewById3);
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
