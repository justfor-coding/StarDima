package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityDownloadedSeriesBinding implements ViewBinding {
    public final ImageView backArrow;
    public final RecyclerView epeandmorerv;
    public final View gradientHeader;
    public final ImageView infoIcon;
    public final LinearLayout mainContainer;
    private final ConstraintLayout rootView;
    public final ChipGroup seasonChipGroup;
    public final TextView seriesTitle;

    private ActivityDownloadedSeriesBinding(ConstraintLayout rootView, ImageView backArrow, RecyclerView epeandmorerv, View gradientHeader, ImageView infoIcon, LinearLayout mainContainer, ChipGroup seasonChipGroup, TextView seriesTitle) {
        this.rootView = rootView;
        this.backArrow = backArrow;
        this.epeandmorerv = epeandmorerv;
        this.gradientHeader = gradientHeader;
        this.infoIcon = infoIcon;
        this.mainContainer = mainContainer;
        this.seasonChipGroup = seasonChipGroup;
        this.seriesTitle = seriesTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDownloadedSeriesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityDownloadedSeriesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_downloaded_series, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDownloadedSeriesBinding bind(View rootView) {
        int i = R.id.backArrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backArrow);
        if (imageView != null) {
            i = R.id.epeandmorerv;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.epeandmorerv);
            if (recyclerView != null) {
                i = R.id.gradientHeader;
                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.gradientHeader);
                if (viewFindChildViewById != null) {
                    i = R.id.infoIcon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.infoIcon);
                    if (imageView2 != null) {
                        i = R.id.mainContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.mainContainer);
                        if (linearLayout != null) {
                            i = R.id.seasonChipGroup;
                            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.seasonChipGroup);
                            if (chipGroup != null) {
                                i = R.id.seriesTitle;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.seriesTitle);
                                if (textView != null) {
                                    return new ActivityDownloadedSeriesBinding((ConstraintLayout) rootView, imageView, recyclerView, viewFindChildViewById, imageView2, linearLayout, chipGroup, textView);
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
