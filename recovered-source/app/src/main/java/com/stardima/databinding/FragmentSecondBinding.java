package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentSecondBinding implements ViewBinding {
    public final Button buttonSecond;
    private final NestedScrollView rootView;
    public final TextView textviewSecond;

    private FragmentSecondBinding(NestedScrollView rootView, Button buttonSecond, TextView textviewSecond) {
        this.rootView = rootView;
        this.buttonSecond = buttonSecond;
        this.textviewSecond = textviewSecond;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentSecondBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSecondBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_second, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSecondBinding bind(View rootView) {
        int i = R.id.button_second;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.button_second);
        if (button != null) {
            i = R.id.textview_second;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textview_second);
            if (textView != null) {
                return new FragmentSecondBinding((NestedScrollView) rootView, button, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
