package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityPaymentDonationBinding implements ViewBinding {
    public final ImageView btnBackPayment;
    public final MaterialButton btnConfirmPayment;
    public final MaterialCardView btnOpenKofi;
    public final TextInputEditText etTransactionId;
    private final ScrollView rootView;
    public final TextView txtSelectedPlanInfo;

    private ActivityPaymentDonationBinding(ScrollView rootView, ImageView btnBackPayment, MaterialButton btnConfirmPayment, MaterialCardView btnOpenKofi, TextInputEditText etTransactionId, TextView txtSelectedPlanInfo) {
        this.rootView = rootView;
        this.btnBackPayment = btnBackPayment;
        this.btnConfirmPayment = btnConfirmPayment;
        this.btnOpenKofi = btnOpenKofi;
        this.etTransactionId = etTransactionId;
        this.txtSelectedPlanInfo = txtSelectedPlanInfo;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ActivityPaymentDonationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityPaymentDonationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_payment_donation, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityPaymentDonationBinding bind(View rootView) {
        int i = R.id.btn_back_payment;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_back_payment);
        if (imageView != null) {
            i = R.id.btn_confirm_payment;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_confirm_payment);
            if (materialButton != null) {
                i = R.id.btn_open_kofi;
                MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_open_kofi);
                if (materialCardView != null) {
                    i = R.id.et_transaction_id;
                    TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.et_transaction_id);
                    if (textInputEditText != null) {
                        i = R.id.txt_selected_plan_info;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_selected_plan_info);
                        if (textView != null) {
                            return new ActivityPaymentDonationBinding((ScrollView) rootView, imageView, materialButton, materialCardView, textInputEditText, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
