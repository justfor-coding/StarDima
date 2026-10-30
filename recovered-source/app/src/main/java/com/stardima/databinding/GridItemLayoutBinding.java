package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class GridItemLayoutBinding implements ViewBinding {
    public final ImageView itemImageView;
    public final TextView itemTitleView;
    private final CardView rootView;

    private GridItemLayoutBinding(CardView rootView, ImageView itemImageView, TextView itemTitleView) {
        this.rootView = rootView;
        this.itemImageView = itemImageView;
        this.itemTitleView = itemTitleView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static GridItemLayoutBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static GridItemLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.grid_item_layout, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static GridItemLayoutBinding bind(View rootView) {
        int i = R.id.itemImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.itemImageView);
        if (imageView != null) {
            i = R.id.itemTitleView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.itemTitleView);
            if (textView != null) {
                return new GridItemLayoutBinding((CardView) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
