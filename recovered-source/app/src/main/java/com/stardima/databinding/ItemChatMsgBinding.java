package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemChatMsgBinding implements ViewBinding {
    public final LinearLayout bubbleContainer;
    public final CircleImageView chatAvatar;
    public final TextView chatText;
    public final TextView chatTime;
    public final TextView chatUserName;
    private final ConstraintLayout rootView;

    private ItemChatMsgBinding(ConstraintLayout rootView, LinearLayout bubbleContainer, CircleImageView chatAvatar, TextView chatText, TextView chatTime, TextView chatUserName) {
        this.rootView = rootView;
        this.bubbleContainer = bubbleContainer;
        this.chatAvatar = chatAvatar;
        this.chatText = chatText;
        this.chatTime = chatTime;
        this.chatUserName = chatUserName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemChatMsgBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemChatMsgBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_chat_msg, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemChatMsgBinding bind(View rootView) {
        int i = R.id.bubble_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bubble_container);
        if (linearLayout != null) {
            i = R.id.chat_avatar;
            CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.chat_avatar);
            if (circleImageView != null) {
                i = R.id.chat_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.chat_text);
                if (textView != null) {
                    i = R.id.chat_time;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.chat_time);
                    if (textView2 != null) {
                        i = R.id.chat_user_name;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.chat_user_name);
                        if (textView3 != null) {
                            return new ItemChatMsgBinding((ConstraintLayout) rootView, linearLayout, circleImageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
