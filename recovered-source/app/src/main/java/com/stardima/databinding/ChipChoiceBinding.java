package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.chip.Chip;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ChipChoiceBinding implements ViewBinding {
    private final Chip rootView;

    private ChipChoiceBinding(Chip rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public Chip getRoot() {
        return this.rootView;
    }

    public static ChipChoiceBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ChipChoiceBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.chip_choice, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ChipChoiceBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new ChipChoiceBinding((Chip) rootView);
    }
}
