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
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemNotificationRowBinding implements ViewBinding {
    public final RelativeLayout avatarContainer;
    public final ShapeableImageView imgActorAvatar;
    public final ImageView imgTypeIcon;
    public final ShapeableImageView imgVideoCover;
    private final ConstraintLayout rootView;
    public final TextView txtMessage;
    public final TextView txtTime;
    public final View viewUnreadDot;

    private ItemNotificationRowBinding(ConstraintLayout rootView, RelativeLayout avatarContainer, ShapeableImageView imgActorAvatar, ImageView imgTypeIcon, ShapeableImageView imgVideoCover, TextView txtMessage, TextView txtTime, View viewUnreadDot) {
        this.rootView = rootView;
        this.avatarContainer = avatarContainer;
        this.imgActorAvatar = imgActorAvatar;
        this.imgTypeIcon = imgTypeIcon;
        this.imgVideoCover = imgVideoCover;
        this.txtMessage = txtMessage;
        this.txtTime = txtTime;
        this.viewUnreadDot = viewUnreadDot;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemNotificationRowBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemNotificationRowBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_notification_row, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemNotificationRowBinding bind(View rootView) {
        int i = R.id.avatar_container;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.avatar_container);
        if (relativeLayout != null) {
            i = R.id.img_actor_avatar;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.img_actor_avatar);
            if (shapeableImageView != null) {
                i = R.id.img_type_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_type_icon);
                if (imageView != null) {
                    i = R.id.img_video_cover;
                    ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.img_video_cover);
                    if (shapeableImageView2 != null) {
                        i = R.id.txt_message;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_message);
                        if (textView != null) {
                            i = R.id.txt_time;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_time);
                            if (textView2 != null) {
                                i = R.id.view_unread_dot;
                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.view_unread_dot);
                                if (viewFindChildViewById != null) {
                                    return new ItemNotificationRowBinding((ConstraintLayout) rootView, relativeLayout, shapeableImageView, imageView, shapeableImageView2, textView, textView2, viewFindChildViewById);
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
