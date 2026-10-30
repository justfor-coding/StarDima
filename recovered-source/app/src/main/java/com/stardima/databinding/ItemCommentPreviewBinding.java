package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCommentPreviewBinding implements ViewBinding {
    public final CircleImageView imgUserAvatar;
    private final CardView rootView;
    public final TextView textCommentBody;
    public final TextView textLikes;
    public final TextView textUserName;

    private ItemCommentPreviewBinding(CardView rootView, CircleImageView imgUserAvatar, TextView textCommentBody, TextView textLikes, TextView textUserName) {
        this.rootView = rootView;
        this.imgUserAvatar = imgUserAvatar;
        this.textCommentBody = textCommentBody;
        this.textLikes = textLikes;
        this.textUserName = textUserName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemCommentPreviewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCommentPreviewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_comment_preview, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemCommentPreviewBinding bind(View rootView) {
        int i = R.id.img_user_avatar;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.img_user_avatar);
        if (circleImageView != null) {
            i = R.id.text_comment_body;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_comment_body);
            if (textView != null) {
                i = R.id.text_likes;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_likes);
                if (textView2 != null) {
                    i = R.id.text_user_name;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_user_name);
                    if (textView3 != null) {
                        return new ItemCommentPreviewBinding((CardView) rootView, circleImageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
