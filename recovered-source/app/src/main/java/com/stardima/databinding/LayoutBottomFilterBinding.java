package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutBottomFilterBinding implements ViewBinding {
    public final MaterialButton applyFiltersButton;
    public final MaterialButton cancelButton;
    public final Chip chipLangAll;
    public final Chip chipLangDub;
    public final Chip chipLangSub;
    public final Chip chipMediaAll;
    public final Chip chipMediaMovies;
    public final Chip chipMediaSeries;
    public final Chip chipStatusAll;
    public final Chip chipStatusComingSoon;
    public final Chip chipStatusComplete;
    public final Chip chipStatusContinu;
    public final Chip chipStatusIncomplete;
    public final ChipGroup filterCategoriesChips;
    public final ChipGroup filterLanguageChips;
    public final ChipGroup filterMediaChips;
    public final ChipGroup filterStatusChips;
    public final ChipGroup filterYearChips;
    private final ScrollView rootView;

    private LayoutBottomFilterBinding(ScrollView rootView, MaterialButton applyFiltersButton, MaterialButton cancelButton, Chip chipLangAll, Chip chipLangDub, Chip chipLangSub, Chip chipMediaAll, Chip chipMediaMovies, Chip chipMediaSeries, Chip chipStatusAll, Chip chipStatusComingSoon, Chip chipStatusComplete, Chip chipStatusContinu, Chip chipStatusIncomplete, ChipGroup filterCategoriesChips, ChipGroup filterLanguageChips, ChipGroup filterMediaChips, ChipGroup filterStatusChips, ChipGroup filterYearChips) {
        this.rootView = rootView;
        this.applyFiltersButton = applyFiltersButton;
        this.cancelButton = cancelButton;
        this.chipLangAll = chipLangAll;
        this.chipLangDub = chipLangDub;
        this.chipLangSub = chipLangSub;
        this.chipMediaAll = chipMediaAll;
        this.chipMediaMovies = chipMediaMovies;
        this.chipMediaSeries = chipMediaSeries;
        this.chipStatusAll = chipStatusAll;
        this.chipStatusComingSoon = chipStatusComingSoon;
        this.chipStatusComplete = chipStatusComplete;
        this.chipStatusContinu = chipStatusContinu;
        this.chipStatusIncomplete = chipStatusIncomplete;
        this.filterCategoriesChips = filterCategoriesChips;
        this.filterLanguageChips = filterLanguageChips;
        this.filterMediaChips = filterMediaChips;
        this.filterStatusChips = filterStatusChips;
        this.filterYearChips = filterYearChips;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static LayoutBottomFilterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutBottomFilterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_bottom_filter, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutBottomFilterBinding bind(View rootView) {
        int i = R.id.apply_filters_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.apply_filters_button);
        if (materialButton != null) {
            i = R.id.cancel_button;
            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.cancel_button);
            if (materialButton2 != null) {
                i = R.id.chip_lang_all;
                Chip chip = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_lang_all);
                if (chip != null) {
                    i = R.id.chip_lang_dub;
                    Chip chip2 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_lang_dub);
                    if (chip2 != null) {
                        i = R.id.chip_lang_sub;
                        Chip chip3 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_lang_sub);
                        if (chip3 != null) {
                            i = R.id.chip_media_all;
                            Chip chip4 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_media_all);
                            if (chip4 != null) {
                                i = R.id.chip_media_movies;
                                Chip chip5 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_media_movies);
                                if (chip5 != null) {
                                    i = R.id.chip_media_series;
                                    Chip chip6 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_media_series);
                                    if (chip6 != null) {
                                        i = R.id.chip_status_all;
                                        Chip chip7 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_status_all);
                                        if (chip7 != null) {
                                            i = R.id.chip_status_coming_soon;
                                            Chip chip8 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_status_coming_soon);
                                            if (chip8 != null) {
                                                i = R.id.chip_status_complete;
                                                Chip chip9 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_status_complete);
                                                if (chip9 != null) {
                                                    i = R.id.chip_status_continu;
                                                    Chip chip10 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_status_continu);
                                                    if (chip10 != null) {
                                                        i = R.id.chip_status_incomplete;
                                                        Chip chip11 = (Chip) ViewBindings.findChildViewById(rootView, R.id.chip_status_incomplete);
                                                        if (chip11 != null) {
                                                            i = R.id.filter_categories_chips;
                                                            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.filter_categories_chips);
                                                            if (chipGroup != null) {
                                                                i = R.id.filter_language_chips;
                                                                ChipGroup chipGroup2 = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.filter_language_chips);
                                                                if (chipGroup2 != null) {
                                                                    i = R.id.filter_media_chips;
                                                                    ChipGroup chipGroup3 = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.filter_media_chips);
                                                                    if (chipGroup3 != null) {
                                                                        i = R.id.filter_status_chips;
                                                                        ChipGroup chipGroup4 = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.filter_status_chips);
                                                                        if (chipGroup4 != null) {
                                                                            i = R.id.filter_year_chips;
                                                                            ChipGroup chipGroup5 = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.filter_year_chips);
                                                                            if (chipGroup5 != null) {
                                                                                return new LayoutBottomFilterBinding((ScrollView) rootView, materialButton, materialButton2, chip, chip2, chip3, chip4, chip5, chip6, chip7, chip8, chip9, chip10, chip11, chipGroup, chipGroup2, chipGroup3, chipGroup4, chipGroup5);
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
