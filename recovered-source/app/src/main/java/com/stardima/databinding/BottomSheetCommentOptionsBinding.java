package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetCommentOptionsBinding implements ViewBinding {
    public final LinearLayout btnBsCopy;
    public final LinearLayout btnBsDelete;
    public final LinearLayout btnBsEdit;
    private final LinearLayout rootView;

    private BottomSheetCommentOptionsBinding(LinearLayout rootView, LinearLayout btnBsCopy, LinearLayout btnBsDelete, LinearLayout btnBsEdit) {
        this.rootView = rootView;
        this.btnBsCopy = btnBsCopy;
        this.btnBsDelete = btnBsDelete;
        this.btnBsEdit = btnBsEdit;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetCommentOptionsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetCommentOptionsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_comment_options, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetCommentOptionsBinding bind(View rootView) {
        int i = R.id.btn_bs_copy;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_bs_copy);
        if (linearLayout != null) {
            i = R.id.btn_bs_delete;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_bs_delete);
            if (linearLayout2 != null) {
                i = R.id.btn_bs_edit;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_bs_edit);
                if (linearLayout3 != null) {
                    return new BottomSheetCommentOptionsBinding((LinearLayout) rootView, linearLayout, linearLayout2, linearLayout3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
