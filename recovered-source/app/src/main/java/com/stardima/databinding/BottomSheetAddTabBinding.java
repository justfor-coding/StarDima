package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetAddTabBinding implements ViewBinding {
    public final LinearLayout btnAddtabs;
    public final ImageView btnClose;
    public final LinearLayout optionPosBottom;
    public final LinearLayout optionPosTop;
    public final ProgressBar progressBar;
    private final LinearLayout rootView;
    public final TextView subtitle;
    public final SwitchMaterial switchShowTabs;
    public final RecyclerView tabsRecyclerView;
    public final TextView title;

    private BottomSheetAddTabBinding(LinearLayout rootView, LinearLayout btnAddtabs, ImageView btnClose, LinearLayout optionPosBottom, LinearLayout optionPosTop, ProgressBar progressBar, TextView subtitle, SwitchMaterial switchShowTabs, RecyclerView tabsRecyclerView, TextView title) {
        this.rootView = rootView;
        this.btnAddtabs = btnAddtabs;
        this.btnClose = btnClose;
        this.optionPosBottom = optionPosBottom;
        this.optionPosTop = optionPosTop;
        this.progressBar = progressBar;
        this.subtitle = subtitle;
        this.switchShowTabs = switchShowTabs;
        this.tabsRecyclerView = tabsRecyclerView;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetAddTabBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetAddTabBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_add_tab, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetAddTabBinding bind(View rootView) {
        int i = R.id.btn_addtabs;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_addtabs);
        if (linearLayout != null) {
            i = R.id.btn_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
            if (imageView != null) {
                i = R.id.option_pos_bottom;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.option_pos_bottom);
                if (linearLayout2 != null) {
                    i = R.id.option_pos_top;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.option_pos_top);
                    if (linearLayout3 != null) {
                        i = R.id.progressBar;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                        if (progressBar != null) {
                            i = R.id.subtitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle);
                            if (textView != null) {
                                i = R.id.switch_show_tabs;
                                SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.switch_show_tabs);
                                if (switchMaterial != null) {
                                    i = R.id.tabsRecyclerView;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.tabsRecyclerView);
                                    if (recyclerView != null) {
                                        i = R.id.title;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                                        if (textView2 != null) {
                                            return new BottomSheetAddTabBinding((LinearLayout) rootView, linearLayout, imageView, linearLayout2, linearLayout3, progressBar, textView, switchMaterial, recyclerView, textView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
