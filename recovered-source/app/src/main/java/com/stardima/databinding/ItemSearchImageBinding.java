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
public final class ItemSearchImageBinding implements ViewBinding {
    public final TextView epetitle;
    public final ImageView imageGradientOverlay;
    public final ImageView imagePlayIcon;
    public final ImageView imgCard;
    private final LinearLayout rootView;
    public final TextView textTitle;

    private ItemSearchImageBinding(LinearLayout rootView, TextView epetitle, ImageView imageGradientOverlay, ImageView imagePlayIcon, ImageView imgCard, TextView textTitle) {
        this.rootView = rootView;
        this.epetitle = epetitle;
        this.imageGradientOverlay = imageGradientOverlay;
        this.imagePlayIcon = imagePlayIcon;
        this.imgCard = imgCard;
        this.textTitle = textTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemSearchImageBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSearchImageBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_search_image, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSearchImageBinding bind(View rootView) {
        int i = R.id.epetitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.epetitle);
        if (textView != null) {
            i = R.id.image_gradient_overlay;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_gradient_overlay);
            if (imageView != null) {
                i = R.id.imagePlayIcon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imagePlayIcon);
                if (imageView2 != null) {
                    i = R.id.img_card;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_card);
                    if (imageView3 != null) {
                        i = R.id.textTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textTitle);
                        if (textView2 != null) {
                            return new ItemSearchImageBinding((LinearLayout) rootView, textView, imageView, imageView2, imageView3, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
