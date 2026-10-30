package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogCoinsRewardBinding implements ViewBinding {
    public final MaterialButton btnClaimCoins;
    private final ConstraintLayout rootView;
    public final TextView tvCoinAmount;

    private DialogCoinsRewardBinding(ConstraintLayout rootView, MaterialButton btnClaimCoins, TextView tvCoinAmount) {
        this.rootView = rootView;
        this.btnClaimCoins = btnClaimCoins;
        this.tvCoinAmount = tvCoinAmount;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogCoinsRewardBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogCoinsRewardBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_coins_reward, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogCoinsRewardBinding bind(View rootView) {
        int i = R.id.btn_claim_coins;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_claim_coins);
        if (materialButton != null) {
            i = R.id.tv_coin_amount;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_coin_amount);
            if (textView != null) {
                return new DialogCoinsRewardBinding((ConstraintLayout) rootView, materialButton, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
