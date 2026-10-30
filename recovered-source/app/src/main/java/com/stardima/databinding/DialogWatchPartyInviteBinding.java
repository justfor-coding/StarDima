package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogWatchPartyInviteBinding implements ViewBinding {
    public final TextView btnDismiss;
    public final MaterialCardView btnJoinParty;
    public final TextView dialogMessage;
    private final CardView rootView;

    private DialogWatchPartyInviteBinding(CardView rootView, TextView btnDismiss, MaterialCardView btnJoinParty, TextView dialogMessage) {
        this.rootView = rootView;
        this.btnDismiss = btnDismiss;
        this.btnJoinParty = btnJoinParty;
        this.dialogMessage = dialogMessage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DialogWatchPartyInviteBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogWatchPartyInviteBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_watch_party_invite, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogWatchPartyInviteBinding bind(View rootView) {
        int i = R.id.btn_dismiss;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_dismiss);
        if (textView != null) {
            i = R.id.btn_join_party;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_join_party);
            if (materialCardView != null) {
                i = R.id.dialog_message;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.dialog_message);
                if (textView2 != null) {
                    return new DialogWatchPartyInviteBinding((CardView) rootView, textView, materialCardView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
