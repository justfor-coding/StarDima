package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityMain2Binding implements ViewBinding {
    public final ConstraintLayout main;
    private final ConstraintLayout rootView;

    private ActivityMain2Binding(ConstraintLayout rootView, ConstraintLayout main) {
        this.rootView = rootView;
        this.main = main;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMain2Binding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityMain2Binding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_main2, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityMain2Binding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        return new ActivityMain2Binding(constraintLayout, constraintLayout);
    }
}
