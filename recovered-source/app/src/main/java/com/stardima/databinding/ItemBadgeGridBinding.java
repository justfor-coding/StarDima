package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemBadgeGridBinding implements ViewBinding {
    public final ImageView imgBadge;
    private final LinearLayout rootView;
    public final TextView tvBadgeName;

    private ItemBadgeGridBinding(LinearLayout rootView, ImageView imgBadge, TextView tvBadgeName) {
        this.rootView = rootView;
        this.imgBadge = imgBadge;
        this.tvBadgeName = tvBadgeName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemBadgeGridBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemBadgeGridBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_badge_grid, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemBadgeGridBinding bind(View rootView) {
        int i = R.id.img_badge;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_badge);
        if (imageView != null) {
            i = R.id.tv_badge_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_badge_name);
            if (textView != null) {
                return new ItemBadgeGridBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
