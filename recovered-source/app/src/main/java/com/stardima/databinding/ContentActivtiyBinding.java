package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentActivtiyBinding implements ViewBinding {
    private final ConstraintLayout rootView;

    private ContentActivtiyBinding(ConstraintLayout rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ContentActivtiyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ContentActivtiyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.content_activtiy, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ContentActivtiyBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new ContentActivtiyBinding((ConstraintLayout) rootView);
    }
}
