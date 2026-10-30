package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogVipPromoBinding implements ViewBinding {
    public final ImageView btnClosePromo;
    public final CardView btnPointsPromo;
    public final CardView btnSubscribePromo;
    private final ConstraintLayout rootView;
    public final TextView tvPromoSubtitle;
    public final TextView tvPromoTitle;

    private DialogVipPromoBinding(ConstraintLayout rootView, ImageView btnClosePromo, CardView btnPointsPromo, CardView btnSubscribePromo, TextView tvPromoSubtitle, TextView tvPromoTitle) {
        this.rootView = rootView;
        this.btnClosePromo = btnClosePromo;
        this.btnPointsPromo = btnPointsPromo;
        this.btnSubscribePromo = btnSubscribePromo;
        this.tvPromoSubtitle = tvPromoSubtitle;
        this.tvPromoTitle = tvPromoTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogVipPromoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogVipPromoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_vip_promo, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogVipPromoBinding bind(View rootView) {
        int i = R.id.btn_close_promo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close_promo);
        if (imageView != null) {
            i = R.id.btn_points_promo;
            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.btn_points_promo);
            if (cardView != null) {
                i = R.id.btn_subscribe_promo;
                CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, R.id.btn_subscribe_promo);
                if (cardView2 != null) {
                    i = R.id.tv_promo_subtitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_promo_subtitle);
                    if (textView != null) {
                        i = R.id.tv_promo_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_promo_title);
                        if (textView2 != null) {
                            return new DialogVipPromoBinding((ConstraintLayout) rootView, imageView, cardView, cardView2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
