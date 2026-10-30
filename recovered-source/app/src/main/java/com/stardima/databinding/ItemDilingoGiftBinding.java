package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemDilingoGiftBinding implements ViewBinding {
    public final ImageView giftIcon;
    public final TextView giftPrice;
    public final LinearLayout giftSurface;
    private final FrameLayout rootView;

    private ItemDilingoGiftBinding(FrameLayout rootView, ImageView giftIcon, TextView giftPrice, LinearLayout giftSurface) {
        this.rootView = rootView;
        this.giftIcon = giftIcon;
        this.giftPrice = giftPrice;
        this.giftSurface = giftSurface;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemDilingoGiftBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemDilingoGiftBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_dilingo_gift, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemDilingoGiftBinding bind(View rootView) {
        int i = R.id.gift_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.gift_icon);
        if (imageView != null) {
            i = R.id.gift_price;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.gift_price);
            if (textView != null) {
                i = R.id.gift_surface;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.gift_surface);
                if (linearLayout != null) {
                    return new ItemDilingoGiftBinding((FrameLayout) rootView, imageView, textView, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
