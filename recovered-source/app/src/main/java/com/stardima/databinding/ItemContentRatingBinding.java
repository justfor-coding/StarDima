package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemContentRatingBinding implements ViewBinding {
    public final ImageView iconExpand;
    public final View indicatorBar;
    public final TextView ratingText;
    private final ConstraintLayout rootView;

    private ItemContentRatingBinding(ConstraintLayout rootView, ImageView iconExpand, View indicatorBar, TextView ratingText) {
        this.rootView = rootView;
        this.iconExpand = iconExpand;
        this.indicatorBar = indicatorBar;
        this.ratingText = ratingText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemContentRatingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemContentRatingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_content_rating, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemContentRatingBinding bind(View rootView) {
        int i = R.id.icon_expand;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_expand);
        if (imageView != null) {
            i = R.id.indicator_bar;
            View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.indicator_bar);
            if (viewFindChildViewById != null) {
                i = R.id.rating_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.rating_text);
                if (textView != null) {
                    return new ItemContentRatingBinding((ConstraintLayout) rootView, imageView, viewFindChildViewById, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
