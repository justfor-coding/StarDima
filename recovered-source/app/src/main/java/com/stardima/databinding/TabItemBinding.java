package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class TabItemBinding implements ViewBinding {
    public final LinearLayout bubbleLabel;
    public final View indicatorView;
    private final LinearLayout rootView;
    public final LinearLayout tabContentLayout;
    public final ShapeableImageView tabImage;
    public final TextView tabTitle;

    private TabItemBinding(LinearLayout rootView, LinearLayout bubbleLabel, View indicatorView, LinearLayout tabContentLayout, ShapeableImageView tabImage, TextView tabTitle) {
        this.rootView = rootView;
        this.bubbleLabel = bubbleLabel;
        this.indicatorView = indicatorView;
        this.tabContentLayout = tabContentLayout;
        this.tabImage = tabImage;
        this.tabTitle = tabTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static TabItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static TabItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.tab_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static TabItemBinding bind(View rootView) {
        int i = R.id.bubbleLabel;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bubbleLabel);
        if (linearLayout != null) {
            i = R.id.indicatorView;
            View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.indicatorView);
            if (viewFindChildViewById != null) {
                i = R.id.tabContentLayout;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.tabContentLayout);
                if (linearLayout2 != null) {
                    i = R.id.tabImage;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.tabImage);
                    if (shapeableImageView != null) {
                        i = R.id.tabTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tabTitle);
                        if (textView != null) {
                            return new TabItemBinding((LinearLayout) rootView, linearLayout, viewFindChildViewById, linearLayout2, shapeableImageView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
