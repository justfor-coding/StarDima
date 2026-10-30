package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetAddReviewBinding implements ViewBinding {
    public final MaterialButton btnSubmit;
    public final EditText etReviewBody;
    public final EditText etReviewTitle;
    private final NestedScrollView rootView;
    public final SeekBar seekRating;
    public final SwitchCompat switchSpoiler;
    public final TextView tvErrorMessage;
    public final TextView tvRatingVal;

    private BottomSheetAddReviewBinding(NestedScrollView rootView, MaterialButton btnSubmit, EditText etReviewBody, EditText etReviewTitle, SeekBar seekRating, SwitchCompat switchSpoiler, TextView tvErrorMessage, TextView tvRatingVal) {
        this.rootView = rootView;
        this.btnSubmit = btnSubmit;
        this.etReviewBody = etReviewBody;
        this.etReviewTitle = etReviewTitle;
        this.seekRating = seekRating;
        this.switchSpoiler = switchSpoiler;
        this.tvErrorMessage = tvErrorMessage;
        this.tvRatingVal = tvRatingVal;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static BottomSheetAddReviewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetAddReviewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_add_review, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetAddReviewBinding bind(View rootView) {
        int i = R.id.btn_submit;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_submit);
        if (materialButton != null) {
            i = R.id.et_review_body;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.et_review_body);
            if (editText != null) {
                i = R.id.et_review_title;
                EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, R.id.et_review_title);
                if (editText2 != null) {
                    i = R.id.seek_rating;
                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(rootView, R.id.seek_rating);
                    if (seekBar != null) {
                        i = R.id.switch_spoiler;
                        SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(rootView, R.id.switch_spoiler);
                        if (switchCompat != null) {
                            i = R.id.tv_error_message;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_error_message);
                            if (textView != null) {
                                i = R.id.tv_rating_val;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_rating_val);
                                if (textView2 != null) {
                                    return new BottomSheetAddReviewBinding((NestedScrollView) rootView, materialButton, editText, editText2, seekBar, switchCompat, textView, textView2);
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
