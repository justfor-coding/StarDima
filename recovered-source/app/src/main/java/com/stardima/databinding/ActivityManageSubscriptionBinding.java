package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityManageSubscriptionBinding implements ViewBinding {
    public final ImageView btnBack;
    public final TextView btnCancelRequest;
    public final MaterialButton btnRenew;
    public final ConstraintLayout cardMainStatus;
    public final View dividerEndDate;
    public final ConstraintLayout manageHeader;
    public final ConstraintLayout rootManageSub;
    private final ConstraintLayout rootView;
    public final RelativeLayout rowEndDate;
    public final LinearProgressIndicator subProgress;
    public final TextView txtDaysLeft;
    public final TextView txtEndDate;
    public final TextView txtPlanTitle;
    public final TextView txtStartDate;

    private ActivityManageSubscriptionBinding(ConstraintLayout rootView, ImageView btnBack, TextView btnCancelRequest, MaterialButton btnRenew, ConstraintLayout cardMainStatus, View dividerEndDate, ConstraintLayout manageHeader, ConstraintLayout rootManageSub, RelativeLayout rowEndDate, LinearProgressIndicator subProgress, TextView txtDaysLeft, TextView txtEndDate, TextView txtPlanTitle, TextView txtStartDate) {
        this.rootView = rootView;
        this.btnBack = btnBack;
        this.btnCancelRequest = btnCancelRequest;
        this.btnRenew = btnRenew;
        this.cardMainStatus = cardMainStatus;
        this.dividerEndDate = dividerEndDate;
        this.manageHeader = manageHeader;
        this.rootManageSub = rootManageSub;
        this.rowEndDate = rowEndDate;
        this.subProgress = subProgress;
        this.txtDaysLeft = txtDaysLeft;
        this.txtEndDate = txtEndDate;
        this.txtPlanTitle = txtPlanTitle;
        this.txtStartDate = txtStartDate;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityManageSubscriptionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityManageSubscriptionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_manage_subscription, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityManageSubscriptionBinding bind(View rootView) {
        int i = R.id.btn_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_back);
        if (imageView != null) {
            i = R.id.btn_cancel_request;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_cancel_request);
            if (textView != null) {
                i = R.id.btn_renew;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_renew);
                if (materialButton != null) {
                    i = R.id.card_main_status;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.card_main_status);
                    if (constraintLayout != null) {
                        i = R.id.divider_end_date;
                        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.divider_end_date);
                        if (viewFindChildViewById != null) {
                            i = R.id.manage_header;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.manage_header);
                            if (constraintLayout2 != null) {
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) rootView;
                                i = R.id.row_end_date;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.row_end_date);
                                if (relativeLayout != null) {
                                    i = R.id.sub_progress;
                                    LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.sub_progress);
                                    if (linearProgressIndicator != null) {
                                        i = R.id.txt_days_left;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_days_left);
                                        if (textView2 != null) {
                                            i = R.id.txt_end_date;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_end_date);
                                            if (textView3 != null) {
                                                i = R.id.txt_plan_title;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_plan_title);
                                                if (textView4 != null) {
                                                    i = R.id.txt_start_date;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_start_date);
                                                    if (textView5 != null) {
                                                        return new ActivityManageSubscriptionBinding(constraintLayout3, imageView, textView, materialButton, constraintLayout, viewFindChildViewById, constraintLayout2, constraintLayout3, relativeLayout, linearProgressIndicator, textView2, textView3, textView4, textView5);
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
