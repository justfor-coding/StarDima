package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemEpisodeShimmerBinding implements ViewBinding {
    public final View iconPlaceholder;
    private final ConstraintLayout rootView;
    public final View thumbnailPlaceholder;

    private ItemEpisodeShimmerBinding(ConstraintLayout rootView, View iconPlaceholder, View thumbnailPlaceholder) {
        this.rootView = rootView;
        this.iconPlaceholder = iconPlaceholder;
        this.thumbnailPlaceholder = thumbnailPlaceholder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemEpisodeShimmerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemEpisodeShimmerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_episode_shimmer, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemEpisodeShimmerBinding bind(View rootView) {
        int i = R.id.icon_placeholder;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.icon_placeholder);
        if (viewFindChildViewById != null) {
            i = R.id.thumbnail_placeholder;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.thumbnail_placeholder);
            if (viewFindChildViewById2 != null) {
                return new ItemEpisodeShimmerBinding((ConstraintLayout) rootView, viewFindChildViewById, viewFindChildViewById2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
