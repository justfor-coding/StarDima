package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentBaseBottomSheetBinding implements ViewBinding {
    public final FrameLayout bottomSheetRootLayout;
    public final LinearLayout contentLayout;
    private final LinearLayout rootView;
    public final FrameLayout subContentContainer;

    private FragmentBaseBottomSheetBinding(LinearLayout rootView, FrameLayout bottomSheetRootLayout, LinearLayout contentLayout, FrameLayout subContentContainer) {
        this.rootView = rootView;
        this.bottomSheetRootLayout = bottomSheetRootLayout;
        this.contentLayout = contentLayout;
        this.subContentContainer = subContentContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentBaseBottomSheetBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentBaseBottomSheetBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_base_bottom_sheet, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentBaseBottomSheetBinding bind(View rootView) {
        int i = R.id.bottom_sheet_root_layout;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.bottom_sheet_root_layout);
        if (frameLayout != null) {
            i = R.id.content_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.content_layout);
            if (linearLayout != null) {
                i = R.id.sub_content_container;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.sub_content_container);
                if (frameLayout2 != null) {
                    return new FragmentBaseBottomSheetBinding((LinearLayout) rootView, frameLayout, linearLayout, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
