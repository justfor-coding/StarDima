package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemSearchListBinding implements ViewBinding {
    public final TextView itemDescription;
    public final TextView itemGener;
    public final ImageView itemPosterImage;
    public final TextView itemQuality;
    public final TextView itemTitle;
    public final TextView itemYear;
    private final MaterialCardView rootView;

    private ItemSearchListBinding(MaterialCardView rootView, TextView itemDescription, TextView itemGener, ImageView itemPosterImage, TextView itemQuality, TextView itemTitle, TextView itemYear) {
        this.rootView = rootView;
        this.itemDescription = itemDescription;
        this.itemGener = itemGener;
        this.itemPosterImage = itemPosterImage;
        this.itemQuality = itemQuality;
        this.itemTitle = itemTitle;
        this.itemYear = itemYear;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemSearchListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSearchListBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_search_list, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSearchListBinding bind(View rootView) {
        int i = R.id.item_description;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.item_description);
        if (textView != null) {
            i = R.id.item_gener;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.item_gener);
            if (textView2 != null) {
                i = R.id.item_poster_image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.item_poster_image);
                if (imageView != null) {
                    i = R.id.item_quality;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.item_quality);
                    if (textView3 != null) {
                        i = R.id.item_title;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.item_title);
                        if (textView4 != null) {
                            i = R.id.item_year;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.item_year);
                            if (textView5 != null) {
                                return new ItemSearchListBinding((MaterialCardView) rootView, textView, textView2, imageView, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
