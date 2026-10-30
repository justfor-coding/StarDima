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
public final class ItemTrackSelectionBinding implements ViewBinding {
    public final ImageView imgCheck;
    private final LinearLayout rootView;
    public final TextView tvTrackName;

    private ItemTrackSelectionBinding(LinearLayout rootView, ImageView imgCheck, TextView tvTrackName) {
        this.rootView = rootView;
        this.imgCheck = imgCheck;
        this.tvTrackName = tvTrackName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemTrackSelectionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemTrackSelectionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_track_selection, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemTrackSelectionBinding bind(View rootView) {
        int i = R.id.img_check;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_check);
        if (imageView != null) {
            i = R.id.tv_track_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_track_name);
            if (textView != null) {
                return new ItemTrackSelectionBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
