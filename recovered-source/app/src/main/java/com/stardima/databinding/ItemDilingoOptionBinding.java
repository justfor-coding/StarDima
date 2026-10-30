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
public final class ItemDilingoOptionBinding implements ViewBinding {
    public final ImageView icon;
    public final LinearLayout optionSurface;
    private final FrameLayout rootView;
    public final TextView text;

    private ItemDilingoOptionBinding(FrameLayout rootView, ImageView icon, LinearLayout optionSurface, TextView text) {
        this.rootView = rootView;
        this.icon = icon;
        this.optionSurface = optionSurface;
        this.text = text;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemDilingoOptionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemDilingoOptionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_dilingo_option, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemDilingoOptionBinding bind(View rootView) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon);
        if (imageView != null) {
            i = R.id.option_surface;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.option_surface);
            if (linearLayout != null) {
                i = R.id.text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.text);
                if (textView != null) {
                    return new ItemDilingoOptionBinding((FrameLayout) rootView, imageView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
