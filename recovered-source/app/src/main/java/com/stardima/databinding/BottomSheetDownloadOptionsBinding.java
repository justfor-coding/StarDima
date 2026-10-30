package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetDownloadOptionsBinding implements ViewBinding {
    public final MaterialCardView btnDownloadEpisode;
    public final MaterialCardView ddddsds;
    public final TextView downloadOptionsTitle;
    public final ChipGroup qualityChipGroup;
    public final LinearLayout qualitySelectionLayout;
    private final LinearLayout rootView;
    public final ImageView serverIcon;
    public final TextView serverName;
    public final ImageView serverPlayIcon;
    public final LinearLayout showoption;

    private BottomSheetDownloadOptionsBinding(LinearLayout rootView, MaterialCardView btnDownloadEpisode, MaterialCardView ddddsds, TextView downloadOptionsTitle, ChipGroup qualityChipGroup, LinearLayout qualitySelectionLayout, ImageView serverIcon, TextView serverName, ImageView serverPlayIcon, LinearLayout showoption) {
        this.rootView = rootView;
        this.btnDownloadEpisode = btnDownloadEpisode;
        this.ddddsds = ddddsds;
        this.downloadOptionsTitle = downloadOptionsTitle;
        this.qualityChipGroup = qualityChipGroup;
        this.qualitySelectionLayout = qualitySelectionLayout;
        this.serverIcon = serverIcon;
        this.serverName = serverName;
        this.serverPlayIcon = serverPlayIcon;
        this.showoption = showoption;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetDownloadOptionsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetDownloadOptionsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_download_options, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetDownloadOptionsBinding bind(View rootView) {
        int i = R.id.btn_download_episode;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_download_episode);
        if (materialCardView != null) {
            i = R.id.ddddsds;
            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.ddddsds);
            if (materialCardView2 != null) {
                i = R.id.download_options_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.download_options_title);
                if (textView != null) {
                    i = R.id.quality_chip_group;
                    ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.quality_chip_group);
                    if (chipGroup != null) {
                        i = R.id.quality_selection_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.quality_selection_layout);
                        if (linearLayout != null) {
                            i = R.id.server_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.server_icon);
                            if (imageView != null) {
                                i = R.id.server_name;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.server_name);
                                if (textView2 != null) {
                                    i = R.id.server_play_icon;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.server_play_icon);
                                    if (imageView2 != null) {
                                        i = R.id.showoption;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.showoption);
                                        if (linearLayout2 != null) {
                                            return new BottomSheetDownloadOptionsBinding((LinearLayout) rootView, materialCardView, materialCardView2, textView, chipGroup, linearLayout, imageView, textView2, imageView2, linearLayout2);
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
