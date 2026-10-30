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
public final class ErrorLayoutTemplateBinding implements ViewBinding {
    public final ImageView errorImage;
    public final TextView errorMessage;
    private final LinearLayout rootView;

    private ErrorLayoutTemplateBinding(LinearLayout rootView, ImageView errorImage, TextView errorMessage) {
        this.rootView = rootView;
        this.errorImage = errorImage;
        this.errorMessage = errorMessage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ErrorLayoutTemplateBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ErrorLayoutTemplateBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.error_layout_template, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ErrorLayoutTemplateBinding bind(View rootView) {
        int i = R.id.error_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.error_image);
        if (imageView != null) {
            i = R.id.error_message;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_message);
            if (textView != null) {
                return new ErrorLayoutTemplateBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
