package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomToastBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final LinearLayout toastLayoutRoot;
    public final TextView toastText;

    private CustomToastBinding(LinearLayout rootView, LinearLayout toastLayoutRoot, TextView toastText) {
        this.rootView = rootView;
        this.toastLayoutRoot = toastLayoutRoot;
        this.toastText = toastText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static CustomToastBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CustomToastBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.custom_toast, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CustomToastBinding bind(View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.toast_text);
        if (textView != null) {
            return new CustomToastBinding(linearLayout, linearLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.toast_text)));
    }
}
