package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemNotificationRowShimmerBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final View shimmerAvatar;
    public final View shimmerCover;

    private ItemNotificationRowShimmerBinding(RelativeLayout rootView, View shimmerAvatar, View shimmerCover) {
        this.rootView = rootView;
        this.shimmerAvatar = shimmerAvatar;
        this.shimmerCover = shimmerCover;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ItemNotificationRowShimmerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemNotificationRowShimmerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_notification_row_shimmer, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemNotificationRowShimmerBinding bind(View rootView) {
        int i = R.id.shimmer_avatar;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.shimmer_avatar);
        if (viewFindChildViewById != null) {
            i = R.id.shimmer_cover;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.shimmer_cover);
            if (viewFindChildViewById2 != null) {
                return new ItemNotificationRowShimmerBinding((RelativeLayout) rootView, viewFindChildViewById, viewFindChildViewById2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
