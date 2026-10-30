package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetDownloadOptionsV2Binding implements ViewBinding {
    public final MaterialCardView btnDownloadEpisode;
    public final MaterialCardView btnDownloadSeason;
    public final Button btnDownloadSelected;
    public final CheckBox checkboxSelectAll;
    public final LinearLayout initialOptionsLayout;
    public final ChipGroup qualityChipGroup;
    public final LinearLayout qualitySelectionLayout;
    public final TextView qualityTitle;
    private final LinearLayout rootView;
    public final RecyclerView seasonEpisodesRecyclerView;
    public final LinearLayout seasonSelectionLayout;
    public final TextView serverName;

    private BottomSheetDownloadOptionsV2Binding(LinearLayout rootView, MaterialCardView btnDownloadEpisode, MaterialCardView btnDownloadSeason, Button btnDownloadSelected, CheckBox checkboxSelectAll, LinearLayout initialOptionsLayout, ChipGroup qualityChipGroup, LinearLayout qualitySelectionLayout, TextView qualityTitle, RecyclerView seasonEpisodesRecyclerView, LinearLayout seasonSelectionLayout, TextView serverName) {
        this.rootView = rootView;
        this.btnDownloadEpisode = btnDownloadEpisode;
        this.btnDownloadSeason = btnDownloadSeason;
        this.btnDownloadSelected = btnDownloadSelected;
        this.checkboxSelectAll = checkboxSelectAll;
        this.initialOptionsLayout = initialOptionsLayout;
        this.qualityChipGroup = qualityChipGroup;
        this.qualitySelectionLayout = qualitySelectionLayout;
        this.qualityTitle = qualityTitle;
        this.seasonEpisodesRecyclerView = seasonEpisodesRecyclerView;
        this.seasonSelectionLayout = seasonSelectionLayout;
        this.serverName = serverName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetDownloadOptionsV2Binding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetDownloadOptionsV2Binding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_download_options_v2, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetDownloadOptionsV2Binding bind(View rootView) {
        int i = R.id.btn_download_episode;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_download_episode);
        if (materialCardView != null) {
            i = R.id.btn_download_season;
            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_download_season);
            if (materialCardView2 != null) {
                i = R.id.btn_download_selected;
                Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.btn_download_selected);
                if (button != null) {
                    i = R.id.checkbox_select_all;
                    CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(rootView, R.id.checkbox_select_all);
                    if (checkBox != null) {
                        i = R.id.initial_options_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.initial_options_layout);
                        if (linearLayout != null) {
                            i = R.id.quality_chip_group;
                            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.quality_chip_group);
                            if (chipGroup != null) {
                                i = R.id.quality_selection_layout;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.quality_selection_layout);
                                if (linearLayout2 != null) {
                                    i = R.id.quality_title;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.quality_title);
                                    if (textView != null) {
                                        i = R.id.season_episodes_recycler_view;
                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.season_episodes_recycler_view);
                                        if (recyclerView != null) {
                                            i = R.id.season_selection_layout;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.season_selection_layout);
                                            if (linearLayout3 != null) {
                                                i = R.id.server_name;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.server_name);
                                                if (textView2 != null) {
                                                    return new BottomSheetDownloadOptionsV2Binding((LinearLayout) rootView, materialCardView, materialCardView2, button, checkBox, linearLayout, chipGroup, linearLayout2, textView, recyclerView, linearLayout3, textView2);
                                                }
                                            }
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
