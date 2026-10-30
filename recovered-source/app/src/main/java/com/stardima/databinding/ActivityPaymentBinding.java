package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityPaymentBinding implements ViewBinding {
    public final ImageView btnBackPayment;
    public final FrameLayout btnOpenKofi;
    public final LinearLayout btnSurfaceDetails;
    public final LinearLayout contentAnimGroup;
    public final ConstraintLayout header;
    public final TextView lblSummary;
    public final ConstraintLayout loadingOverlay;
    public final ConstraintLayout paymentRoot;
    private final ConstraintLayout rootView;
    public final TextView txtLoadingMsg;
    public final TextView txtPriceTag;
    public final TextView txtSelectedPlanInfo;

    private ActivityPaymentBinding(ConstraintLayout rootView, ImageView btnBackPayment, FrameLayout btnOpenKofi, LinearLayout btnSurfaceDetails, LinearLayout contentAnimGroup, ConstraintLayout header, TextView lblSummary, ConstraintLayout loadingOverlay, ConstraintLayout paymentRoot, TextView txtLoadingMsg, TextView txtPriceTag, TextView txtSelectedPlanInfo) {
        this.rootView = rootView;
        this.btnBackPayment = btnBackPayment;
        this.btnOpenKofi = btnOpenKofi;
        this.btnSurfaceDetails = btnSurfaceDetails;
        this.contentAnimGroup = contentAnimGroup;
        this.header = header;
        this.lblSummary = lblSummary;
        this.loadingOverlay = loadingOverlay;
        this.paymentRoot = paymentRoot;
        this.txtLoadingMsg = txtLoadingMsg;
        this.txtPriceTag = txtPriceTag;
        this.txtSelectedPlanInfo = txtSelectedPlanInfo;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPaymentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityPaymentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_payment, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityPaymentBinding bind(View rootView) {
        int i = R.id.btn_back_payment;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_back_payment);
        if (imageView != null) {
            i = R.id.btn_open_kofi;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.btn_open_kofi);
            if (frameLayout != null) {
                i = R.id.btn_surface_details;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_surface_details);
                if (linearLayout != null) {
                    i = R.id.content_anim_group;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.content_anim_group);
                    if (linearLayout2 != null) {
                        i = R.id.header;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.header);
                        if (constraintLayout != null) {
                            i = R.id.lbl_summary;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.lbl_summary);
                            if (textView != null) {
                                i = R.id.loading_overlay;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.loading_overlay);
                                if (constraintLayout2 != null) {
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) rootView;
                                    i = R.id.txt_loading_msg;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_loading_msg);
                                    if (textView2 != null) {
                                        i = R.id.txt_price_tag;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_price_tag);
                                        if (textView3 != null) {
                                            i = R.id.txt_selected_plan_info;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_selected_plan_info);
                                            if (textView4 != null) {
                                                return new ActivityPaymentBinding(constraintLayout3, imageView, frameLayout, linearLayout, linearLayout2, constraintLayout, textView, constraintLayout2, constraintLayout3, textView2, textView3, textView4);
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
