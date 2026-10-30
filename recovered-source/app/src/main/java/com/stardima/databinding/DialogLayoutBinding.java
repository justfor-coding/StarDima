package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogLayoutBinding implements ViewBinding {
    public final ImageView adImage;
    public final LinearLayout btnAction;
    public final ImageView btnClose;
    public final FrameLayout dialogContainer;
    private final FrameLayout rootView;

    private DialogLayoutBinding(FrameLayout rootView, ImageView adImage, LinearLayout btnAction, ImageView btnClose, FrameLayout dialogContainer) {
        this.rootView = rootView;
        this.adImage = adImage;
        this.btnAction = btnAction;
        this.btnClose = btnClose;
        this.dialogContainer = dialogContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static DialogLayoutBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_layout, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogLayoutBinding bind(View rootView) {
        int i = R.id.adImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.adImage);
        if (imageView != null) {
            i = R.id.btn_action;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_action);
            if (linearLayout != null) {
                i = R.id.btn_close;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
                if (imageView2 != null) {
                    FrameLayout frameLayout = (FrameLayout) rootView;
                    return new DialogLayoutBinding(frameLayout, imageView, linearLayout, imageView2, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
