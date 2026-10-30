package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewRatingStatRowBinding implements ViewBinding {
    public final TextView label;
    public final ProgressBar progress;
    private final LinearLayout rootView;
    public final TextView value;

    private ViewRatingStatRowBinding(LinearLayout rootView, TextView label, ProgressBar progress, TextView value) {
        this.rootView = rootView;
        this.label = label;
        this.progress = progress;
        this.value = value;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewRatingStatRowBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewRatingStatRowBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_rating_stat_row, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewRatingStatRowBinding bind(View rootView) {
        int i = R.id.label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.label);
        if (textView != null) {
            i = R.id.progress;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress);
            if (progressBar != null) {
                i = R.id.value;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.value);
                if (textView2 != null) {
                    return new ViewRatingStatRowBinding((LinearLayout) rootView, textView, progressBar, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
