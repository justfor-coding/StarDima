package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.slider.Slider;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetRatingBinding implements ViewBinding {
    public final MaterialButton btnSubmitRating;
    public final TextView lblArt;
    public final TextView lblChars;
    public final TextView lblSound;
    public final TextView lblStory;
    private final LinearLayout rootView;
    public final Slider seekArt;
    public final Slider seekChars;
    public final Slider seekSound;
    public final Slider seekStory;
    public final TextView valArt;
    public final TextView valChars;
    public final TextView valSound;
    public final TextView valStory;

    private BottomSheetRatingBinding(LinearLayout rootView, MaterialButton btnSubmitRating, TextView lblArt, TextView lblChars, TextView lblSound, TextView lblStory, Slider seekArt, Slider seekChars, Slider seekSound, Slider seekStory, TextView valArt, TextView valChars, TextView valSound, TextView valStory) {
        this.rootView = rootView;
        this.btnSubmitRating = btnSubmitRating;
        this.lblArt = lblArt;
        this.lblChars = lblChars;
        this.lblSound = lblSound;
        this.lblStory = lblStory;
        this.seekArt = seekArt;
        this.seekChars = seekChars;
        this.seekSound = seekSound;
        this.seekStory = seekStory;
        this.valArt = valArt;
        this.valChars = valChars;
        this.valSound = valSound;
        this.valStory = valStory;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetRatingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetRatingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_rating, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetRatingBinding bind(View rootView) {
        int i = R.id.btn_submit_rating;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_submit_rating);
        if (materialButton != null) {
            i = R.id.lbl_art;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_art);
            if (textView != null) {
                i = R.id.lbl_chars;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_chars);
                if (textView2 != null) {
                    i = R.id.lbl_sound;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_sound);
                    if (textView3 != null) {
                        i = R.id.lbl_story;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_story);
                        if (textView4 != null) {
                            i = R.id.seek_art;
                            Slider slider = (Slider) ViewBindings.findChildViewById(rootView, R.id.seek_art);
                            if (slider != null) {
                                i = R.id.seek_chars;
                                Slider slider2 = (Slider) ViewBindings.findChildViewById(rootView, R.id.seek_chars);
                                if (slider2 != null) {
                                    i = R.id.seek_sound;
                                    Slider slider3 = (Slider) ViewBindings.findChildViewById(rootView, R.id.seek_sound);
                                    if (slider3 != null) {
                                        i = R.id.seek_story;
                                        Slider slider4 = (Slider) ViewBindings.findChildViewById(rootView, R.id.seek_story);
                                        if (slider4 != null) {
                                            i = R.id.val_art;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.val_art);
                                            if (textView5 != null) {
                                                i = R.id.val_chars;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.val_chars);
                                                if (textView6 != null) {
                                                    i = R.id.val_sound;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.val_sound);
                                                    if (textView7 != null) {
                                                        i = R.id.val_story;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.val_story);
                                                        if (textView8 != null) {
                                                            return new BottomSheetRatingBinding((LinearLayout) rootView, materialButton, textView, textView2, textView3, textView4, slider, slider2, slider3, slider4, textView5, textView6, textView7, textView8);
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
