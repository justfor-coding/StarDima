package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class TabLogoBinding implements ViewBinding {
    private final ImageView rootView;

    private TabLogoBinding(ImageView rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ImageView getRoot() {
        return this.rootView;
    }

    public static TabLogoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static TabLogoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.tab_logo, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static TabLogoBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new TabLogoBinding((ImageView) rootView);
    }
}
