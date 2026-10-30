package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemNotificationBinding implements ViewBinding {
    public final CircleImageView imgActorAvatar;
    public final ShapeableImageView imgVideoCover;
    private final RelativeLayout rootView;
    public final TextView txtMessage;
    public final TextView txtTime;
    public final View viewUnreadDot;

    private ItemNotificationBinding(RelativeLayout rootView, CircleImageView imgActorAvatar, ShapeableImageView imgVideoCover, TextView txtMessage, TextView txtTime, View viewUnreadDot) {
        this.rootView = rootView;
        this.imgActorAvatar = imgActorAvatar;
        this.imgVideoCover = imgVideoCover;
        this.txtMessage = txtMessage;
        this.txtTime = txtTime;
        this.viewUnreadDot = viewUnreadDot;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ItemNotificationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemNotificationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_notification, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemNotificationBinding bind(View rootView) {
        int i = R.id.img_actor_avatar;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.img_actor_avatar);
        if (circleImageView != null) {
            i = R.id.img_video_cover;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.img_video_cover);
            if (shapeableImageView != null) {
                i = R.id.txt_message;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_message);
                if (textView != null) {
                    i = R.id.txt_time;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.txt_time);
                    if (textView2 != null) {
                        i = R.id.view_unread_dot;
                        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.view_unread_dot);
                        if (viewFindChildViewById != null) {
                            return new ItemNotificationBinding((RelativeLayout) rootView, circleImageView, shapeableImageView, textView, textView2, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
