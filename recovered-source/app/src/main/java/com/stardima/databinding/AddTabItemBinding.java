package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class AddTabItemBinding implements ViewBinding {
    private final MaterialCardView rootView;
    public final View selectionIndicator;
    public final LinearLayout tabContentLayout;
    public final ShapeableImageView tabImage;
    public final TextView tabTitle;

    private AddTabItemBinding(MaterialCardView rootView, View selectionIndicator, LinearLayout tabContentLayout, ShapeableImageView tabImage, TextView tabTitle) {
        this.rootView = rootView;
        this.selectionIndicator = selectionIndicator;
        this.tabContentLayout = tabContentLayout;
        this.tabImage = tabImage;
        this.tabTitle = tabTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static AddTabItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static AddTabItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.add_tab_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static AddTabItemBinding bind(View rootView) {
        int i = R.id.selectionIndicator;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.selectionIndicator);
        if (viewFindChildViewById != null) {
            i = R.id.tabContentLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.tabContentLayout);
            if (linearLayout != null) {
                i = R.id.tabImage;
                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.tabImage);
                if (shapeableImageView != null) {
                    i = R.id.tabTitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tabTitle);
                    if (textView != null) {
                        return new AddTabItemBinding((MaterialCardView) rootView, viewFindChildViewById, linearLayout, shapeableImageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
