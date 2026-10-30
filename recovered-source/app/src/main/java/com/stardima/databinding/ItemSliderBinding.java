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
public final class ItemSliderBinding implements ViewBinding {
    public final ImageView imageGradientOverlay;
    public final ImageView imageThumbnail;
    private final MaterialCardView rootView;
    public final TextView textTag;
    public final TextView title;

    private ItemSliderBinding(MaterialCardView rootView, ImageView imageGradientOverlay, ImageView imageThumbnail, TextView textTag, TextView title) {
        this.rootView = rootView;
        this.imageGradientOverlay = imageGradientOverlay;
        this.imageThumbnail = imageThumbnail;
        this.textTag = textTag;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemSliderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSliderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_slider, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSliderBinding bind(View rootView) {
        int i = R.id.image_gradient_overlay;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_gradient_overlay);
        if (imageView != null) {
            i = R.id.image_thumbnail;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_thumbnail);
            if (imageView2 != null) {
                i = R.id.text_tag;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_tag);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                    if (textView2 != null) {
                        return new ItemSliderBinding((MaterialCardView) rootView, imageView, imageView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
