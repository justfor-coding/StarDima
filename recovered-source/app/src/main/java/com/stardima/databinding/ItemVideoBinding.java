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
public final class ItemVideoBinding implements ViewBinding {
    public final ImageView imageGradientOverlay;
    public final ImageView imagePoster;
    private final LinearLayout rootView;
    public final TextView textTitle;

    private ItemVideoBinding(LinearLayout rootView, ImageView imageGradientOverlay, ImageView imagePoster, TextView textTitle) {
        this.rootView = rootView;
        this.imageGradientOverlay = imageGradientOverlay;
        this.imagePoster = imagePoster;
        this.textTitle = textTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemVideoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemVideoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_video, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemVideoBinding bind(View rootView) {
        int i = R.id.image_gradient_overlay;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_gradient_overlay);
        if (imageView != null) {
            i = R.id.imagePoster;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imagePoster);
            if (imageView2 != null) {
                i = R.id.textTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textTitle);
                if (textView != null) {
                    return new ItemVideoBinding((LinearLayout) rootView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
