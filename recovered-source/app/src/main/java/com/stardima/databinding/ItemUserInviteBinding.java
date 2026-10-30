package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemUserInviteBinding implements ViewBinding {
    public final ImageView checkBadge;
    public final FrameLayout checkContainer;
    private final ConstraintLayout rootView;
    public final View unselectedRing;
    public final CircleImageView userAvatar;
    public final TextView userHandle;
    public final TextView userName;

    private ItemUserInviteBinding(ConstraintLayout rootView, ImageView checkBadge, FrameLayout checkContainer, View unselectedRing, CircleImageView userAvatar, TextView userHandle, TextView userName) {
        this.rootView = rootView;
        this.checkBadge = checkBadge;
        this.checkContainer = checkContainer;
        this.unselectedRing = unselectedRing;
        this.userAvatar = userAvatar;
        this.userHandle = userHandle;
        this.userName = userName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemUserInviteBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemUserInviteBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_user_invite, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemUserInviteBinding bind(View rootView) {
        int i = R.id.check_badge;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.check_badge);
        if (imageView != null) {
            i = R.id.check_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.check_container);
            if (frameLayout != null) {
                i = R.id.unselected_ring;
                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.unselected_ring);
                if (viewFindChildViewById != null) {
                    i = R.id.user_avatar;
                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.user_avatar);
                    if (circleImageView != null) {
                        i = R.id.user_handle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.user_handle);
                        if (textView != null) {
                            i = R.id.user_name;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.user_name);
                            if (textView2 != null) {
                                return new ItemUserInviteBinding((ConstraintLayout) rootView, imageView, frameLayout, viewFindChildViewById, circleImageView, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
