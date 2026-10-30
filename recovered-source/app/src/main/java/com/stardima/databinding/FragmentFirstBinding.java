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
public final class FragmentFirstBinding implements ViewBinding {
    public final Button buttonFirst;
    private final NestedScrollView rootView;
    public final TextView textviewFirst;

    private FragmentFirstBinding(NestedScrollView rootView, Button buttonFirst, TextView textviewFirst) {
        this.rootView = rootView;
        this.buttonFirst = buttonFirst;
        this.textviewFirst = textviewFirst;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentFirstBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentFirstBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_first, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentFirstBinding bind(View rootView) {
        int i = R.id.button_first;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.button_first);
        if (button != null) {
            i = R.id.textview_first;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textview_first);
            if (textView != null) {
                return new FragmentFirstBinding((NestedScrollView) rootView, button, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
