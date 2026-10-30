package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemHomeSectionBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView secendTitle;
    public final RecyclerView sectionRecyclerView;
    public final TextView sectionTitle;

    private ItemHomeSectionBinding(LinearLayout rootView, TextView secendTitle, RecyclerView sectionRecyclerView, TextView sectionTitle) {
        this.rootView = rootView;
        this.secendTitle = secendTitle;
        this.sectionRecyclerView = sectionRecyclerView;
        this.sectionTitle = sectionTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomeSectionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemHomeSectionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_home_section, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemHomeSectionBinding bind(View rootView) {
        int i = R.id.secendTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.secendTitle);
        if (textView != null) {
            i = R.id.sectionRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.sectionRecyclerView);
            if (recyclerView != null) {
                i = R.id.sectionTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.sectionTitle);
                if (textView2 != null) {
                    return new ItemHomeSectionBinding((LinearLayout) rootView, textView, recyclerView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
