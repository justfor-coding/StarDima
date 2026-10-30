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
public final class ItemSettingBinding implements ViewBinding {
    private final MaterialCardView rootView;
    public final TextView settingDescription;
    public final ImageView settingIcon;
    public final TextView settingTitle;

    private ItemSettingBinding(MaterialCardView rootView, TextView settingDescription, ImageView settingIcon, TextView settingTitle) {
        this.rootView = rootView;
        this.settingDescription = settingDescription;
        this.settingIcon = settingIcon;
        this.settingTitle = settingTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemSettingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSettingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_setting, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemSettingBinding bind(View rootView) {
        int i = R.id.setting_description;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.setting_description);
        if (textView != null) {
            i = R.id.setting_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.setting_icon);
            if (imageView != null) {
                i = R.id.setting_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.setting_title);
                if (textView2 != null) {
                    return new ItemSettingBinding((MaterialCardView) rootView, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
