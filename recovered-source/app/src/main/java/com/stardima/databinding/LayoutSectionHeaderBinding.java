package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutSectionHeaderBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final ProgressBar sectionProgressBar;
    public final TextView sectionSubtitle;
    public final TextView sectionTitle;

    private LayoutSectionHeaderBinding(RelativeLayout rootView, ProgressBar sectionProgressBar, TextView sectionSubtitle, TextView sectionTitle) {
        this.rootView = rootView;
        this.sectionProgressBar = sectionProgressBar;
        this.sectionSubtitle = sectionSubtitle;
        this.sectionTitle = sectionTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static LayoutSectionHeaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutSectionHeaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_section_header, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutSectionHeaderBinding bind(View rootView) {
        int i = R.id.sectionProgressBar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.sectionProgressBar);
        if (progressBar != null) {
            i = R.id.sectionSubtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.sectionSubtitle);
            if (textView != null) {
                i = R.id.sectionTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.sectionTitle);
                if (textView2 != null) {
                    return new LayoutSectionHeaderBinding((RelativeLayout) rootView, progressBar, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
