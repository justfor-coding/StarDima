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

/* JADX INFO: loaded from: classes3.dex */
public final class ItemChatMeBinding implements ViewBinding {
    public final LinearLayout bubbleContainer;
    public final TextView chatText;
    public final TextView chatTime;
    private final ConstraintLayout rootView;

    private ItemChatMeBinding(ConstraintLayout rootView, LinearLayout bubbleContainer, TextView chatText, TextView chatTime) {
        this.rootView = rootView;
        this.bubbleContainer = bubbleContainer;
        this.chatText = chatText;
        this.chatTime = chatTime;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemChatMeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemChatMeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_chat_me, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemChatMeBinding bind(View rootView) {
        int i = R.id.bubble_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bubble_container);
        if (linearLayout != null) {
            i = R.id.chat_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.chat_text);
            if (textView != null) {
                i = R.id.chat_time;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.chat_time);
                if (textView2 != null) {
                    return new ItemChatMeBinding((ConstraintLayout) rootView, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
