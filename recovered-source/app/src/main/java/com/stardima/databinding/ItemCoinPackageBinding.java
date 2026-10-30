package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCoinPackageBinding implements ViewBinding {
    public final MaterialButton btnBuyPrice;
    private final MaterialCardView rootView;
    public final TextView txtBaseCoins;
    public final TextView txtBonusBadge;
    public final TextView txtValueExplanation;

    private ItemCoinPackageBinding(MaterialCardView rootView, MaterialButton btnBuyPrice, TextView txtBaseCoins, TextView txtBonusBadge, TextView txtValueExplanation) {
        this.rootView = rootView;
        this.btnBuyPrice = btnBuyPrice;
        this.txtBaseCoins = txtBaseCoins;
        this.txtBonusBadge = txtBonusBadge;
        this.txtValueExplanation = txtValueExplanation;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemCoinPackageBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCoinPackageBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_coin_package, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemCoinPackageBinding bind(View rootView) {
        int i = R.id.btn_buy_price;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_buy_price);
        if (materialButton != null) {
            i = R.id.txt_base_coins;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_base_coins);
            if (textView != null) {
                i = R.id.txt_bonus_badge;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_bonus_badge);
                if (textView2 != null) {
                    i = R.id.txt_value_explanation;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_value_explanation);
                    if (textView3 != null) {
                        return new ItemCoinPackageBinding((MaterialCardView) rootView, materialButton, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
