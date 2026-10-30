package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogDilingoOptionsBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final RecyclerView rvRedeemOptions;
    public final TextView tvUserBalance;

    private DialogDilingoOptionsBinding(LinearLayout rootView, RecyclerView rvRedeemOptions, TextView tvUserBalance) {
        this.rootView = rootView;
        this.rvRedeemOptions = rvRedeemOptions;
        this.tvUserBalance = tvUserBalance;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogDilingoOptionsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogDilingoOptionsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_dilingo_options, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogDilingoOptionsBinding bind(View rootView) {
        int i = R.id.rv_redeem_options;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_redeem_options);
        if (recyclerView != null) {
            i = R.id.tv_user_balance;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_user_balance);
            if (textView != null) {
                return new DialogDilingoOptionsBinding((LinearLayout) rootView, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
