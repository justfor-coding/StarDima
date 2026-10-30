package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemRedeemOptionBinding implements ViewBinding {
    public final MaterialButton btnExchange;
    public final FrameLayout iconContainer;
    public final ImageView imgGiftIcon;
    private final MaterialCardView rootView;
    public final TextView tvOptionDesc;
    public final TextView tvOptionLabel;

    private ItemRedeemOptionBinding(MaterialCardView rootView, MaterialButton btnExchange, FrameLayout iconContainer, ImageView imgGiftIcon, TextView tvOptionDesc, TextView tvOptionLabel) {
        this.rootView = rootView;
        this.btnExchange = btnExchange;
        this.iconContainer = iconContainer;
        this.imgGiftIcon = imgGiftIcon;
        this.tvOptionDesc = tvOptionDesc;
        this.tvOptionLabel = tvOptionLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemRedeemOptionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRedeemOptionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_redeem_option, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemRedeemOptionBinding bind(View rootView) {
        int i = R.id.btn_exchange;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_exchange);
        if (materialButton != null) {
            i = R.id.icon_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.icon_container);
            if (frameLayout != null) {
                i = R.id.img_gift_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_gift_icon);
                if (imageView != null) {
                    i = R.id.tv_option_desc;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_option_desc);
                    if (textView != null) {
                        i = R.id.tv_option_label;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_option_label);
                        if (textView2 != null) {
                            return new ItemRedeemOptionBinding((MaterialCardView) rootView, materialButton, frameLayout, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
