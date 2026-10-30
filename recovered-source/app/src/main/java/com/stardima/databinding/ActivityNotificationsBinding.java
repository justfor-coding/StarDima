package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityNotificationsBinding implements ViewBinding {
    public final ImageView btnBack;
    public final RecyclerView recyclerNotifications;
    private final LinearLayout rootView;
    public final ShimmerFrameLayout shimmerViewContainer;
    public final TextView txtEmpty;

    private ActivityNotificationsBinding(LinearLayout rootView, ImageView btnBack, RecyclerView recyclerNotifications, ShimmerFrameLayout shimmerViewContainer, TextView txtEmpty) {
        this.rootView = rootView;
        this.btnBack = btnBack;
        this.recyclerNotifications = recyclerNotifications;
        this.shimmerViewContainer = shimmerViewContainer;
        this.txtEmpty = txtEmpty;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityNotificationsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityNotificationsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_notifications, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityNotificationsBinding bind(View rootView) {
        int i = R.id.btn_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_back);
        if (imageView != null) {
            i = R.id.recycler_notifications;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.recycler_notifications);
            if (recyclerView != null) {
                i = R.id.shimmer_view_container;
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ViewBindings.findChildViewById(rootView, R.id.shimmer_view_container);
                if (shimmerFrameLayout != null) {
                    i = R.id.txt_empty;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_empty);
                    if (textView != null) {
                        return new ActivityNotificationsBinding((LinearLayout) rootView, imageView, recyclerView, shimmerFrameLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
