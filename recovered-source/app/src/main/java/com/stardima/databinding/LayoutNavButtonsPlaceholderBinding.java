package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutNavButtonsPlaceholderBinding implements ViewBinding {
    public final LinearLayout backButton;
    public final LinearLayout nextButton;
    private final LinearLayout rootView;

    private LayoutNavButtonsPlaceholderBinding(LinearLayout rootView, LinearLayout backButton, LinearLayout nextButton) {
        this.rootView = rootView;
        this.backButton = backButton;
        this.nextButton = nextButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutNavButtonsPlaceholderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutNavButtonsPlaceholderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_nav_buttons_placeholder, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutNavButtonsPlaceholderBinding bind(View rootView) {
        int i = R.id.back_button;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.back_button);
        if (linearLayout != null) {
            i = R.id.next_button;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.next_button);
            if (linearLayout2 != null) {
                return new LayoutNavButtonsPlaceholderBinding((LinearLayout) rootView, linearLayout, linearLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
