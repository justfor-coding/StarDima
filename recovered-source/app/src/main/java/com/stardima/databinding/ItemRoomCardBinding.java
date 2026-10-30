package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemRoomCardBinding implements ViewBinding {
    public final LinearLayout badgeHost;
    public final ImageView btnAction;
    public final ImageView btnJoin;
    public final CircleImageView imgHostAvatar;
    public final ImageView imgRoomCover;
    private final MaterialCardView rootView;
    public final TextView tvBadgeText;
    public final TextView tvRoomSubtitle;
    public final TextView tvRoomTitle;

    private ItemRoomCardBinding(MaterialCardView rootView, LinearLayout badgeHost, ImageView btnAction, ImageView btnJoin, CircleImageView imgHostAvatar, ImageView imgRoomCover, TextView tvBadgeText, TextView tvRoomSubtitle, TextView tvRoomTitle) {
        this.rootView = rootView;
        this.badgeHost = badgeHost;
        this.btnAction = btnAction;
        this.btnJoin = btnJoin;
        this.imgHostAvatar = imgHostAvatar;
        this.imgRoomCover = imgRoomCover;
        this.tvBadgeText = tvBadgeText;
        this.tvRoomSubtitle = tvRoomSubtitle;
        this.tvRoomTitle = tvRoomTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemRoomCardBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRoomCardBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_room_card, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemRoomCardBinding bind(View rootView) {
        int i = R.id.badge_host;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.badge_host);
        if (linearLayout != null) {
            i = R.id.btn_action;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_action);
            if (imageView != null) {
                i = R.id.btn_join;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_join);
                if (imageView2 != null) {
                    i = R.id.img_host_avatar;
                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.img_host_avatar);
                    if (circleImageView != null) {
                        i = R.id.img_room_cover;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_room_cover);
                        if (imageView3 != null) {
                            i = R.id.tv_badge_text;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_badge_text);
                            if (textView != null) {
                                i = R.id.tv_room_subtitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_room_subtitle);
                                if (textView2 != null) {
                                    i = R.id.tv_room_title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_room_title);
                                    if (textView3 != null) {
                                        return new ItemRoomCardBinding((MaterialCardView) rootView, linearLayout, imageView, imageView2, circleImageView, imageView3, textView, textView2, textView3);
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
