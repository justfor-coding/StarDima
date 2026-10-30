package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemUserCircleSmallBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CircleImageView userAvatar;

    private ItemUserCircleSmallBinding(FrameLayout rootView, CircleImageView userAvatar) {
        this.rootView = rootView;
        this.userAvatar = userAvatar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemUserCircleSmallBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemUserCircleSmallBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_user_circle_small, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemUserCircleSmallBinding bind(View rootView) {
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.user_avatar);
        if (circleImageView != null) {
            return new ItemUserCircleSmallBinding((FrameLayout) rootView, circleImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.user_avatar)));
    }
}
