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
public final class LayoutErrorContentBinding implements ViewBinding {
    public final TextView errorMessage;
    public final LinearLayout reloadButton;
    private final LinearLayout rootView;

    private LayoutErrorContentBinding(LinearLayout rootView, TextView errorMessage, LinearLayout reloadButton) {
        this.rootView = rootView;
        this.errorMessage = errorMessage;
        this.reloadButton = reloadButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutErrorContentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutErrorContentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_error_content, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutErrorContentBinding bind(View rootView) {
        int i = R.id.error_message;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_message);
        if (textView != null) {
            i = R.id.reload_button;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.reload_button);
            if (linearLayout != null) {
                return new LayoutErrorContentBinding((LinearLayout) rootView, textView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
