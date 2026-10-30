package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemEpisodeSelectionBinding implements ViewBinding {
    public final CheckBox checkboxSelect;
    public final ImageView dragHandle;
    public final TextView epStatus;
    public final TextView epTitle;
    private final MaterialCardView rootView;

    private ItemEpisodeSelectionBinding(MaterialCardView rootView, CheckBox checkboxSelect, ImageView dragHandle, TextView epStatus, TextView epTitle) {
        this.rootView = rootView;
        this.checkboxSelect = checkboxSelect;
        this.dragHandle = dragHandle;
        this.epStatus = epStatus;
        this.epTitle = epTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemEpisodeSelectionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemEpisodeSelectionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_episode_selection, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemEpisodeSelectionBinding bind(View rootView) {
        int i = R.id.checkbox_select;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(rootView, R.id.checkbox_select);
        if (checkBox != null) {
            i = R.id.drag_handle;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.drag_handle);
            if (imageView != null) {
                i = R.id.ep_status;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.ep_status);
                if (textView != null) {
                    i = R.id.ep_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.ep_title);
                    if (textView2 != null) {
                        return new ItemEpisodeSelectionBinding((MaterialCardView) rootView, checkBox, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
