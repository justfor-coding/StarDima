package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogInviteUsersBinding implements ViewBinding {
    public final FrameLayout bottomActionContainer;
    public final MaterialCardView btnSendInvite;
    public final TextView btnText;
    public final LinearLayout emptyStateContainer;
    public final EditText etSearch;
    public final View handle;
    public final ImageView iconSend;
    public final TextView labelSuggested;
    private final RelativeLayout rootView;
    public final RecyclerView rvUsers;
    public final MaterialCardView searchContainer;
    public final LinearLayout topSection;
    public final TextView tvTitle;

    private DialogInviteUsersBinding(RelativeLayout rootView, FrameLayout bottomActionContainer, MaterialCardView btnSendInvite, TextView btnText, LinearLayout emptyStateContainer, EditText etSearch, View handle, ImageView iconSend, TextView labelSuggested, RecyclerView rvUsers, MaterialCardView searchContainer, LinearLayout topSection, TextView tvTitle) {
        this.rootView = rootView;
        this.bottomActionContainer = bottomActionContainer;
        this.btnSendInvite = btnSendInvite;
        this.btnText = btnText;
        this.emptyStateContainer = emptyStateContainer;
        this.etSearch = etSearch;
        this.handle = handle;
        this.iconSend = iconSend;
        this.labelSuggested = labelSuggested;
        this.rvUsers = rvUsers;
        this.searchContainer = searchContainer;
        this.topSection = topSection;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DialogInviteUsersBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogInviteUsersBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_invite_users, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogInviteUsersBinding bind(View rootView) {
        int i = R.id.bottom_action_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.bottom_action_container);
        if (frameLayout != null) {
            i = R.id.btn_send_invite;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.btn_send_invite);
            if (materialCardView != null) {
                i = R.id.btn_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_text);
                if (textView != null) {
                    i = R.id.empty_state_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_state_container);
                    if (linearLayout != null) {
                        i = R.id.et_search;
                        EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.et_search);
                        if (editText != null) {
                            i = R.id.handle;
                            View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.handle);
                            if (viewFindChildViewById != null) {
                                i = R.id.icon_send;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_send);
                                if (imageView != null) {
                                    i = R.id.label_suggested;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_suggested);
                                    if (textView2 != null) {
                                        i = R.id.rv_users;
                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_users);
                                        if (recyclerView != null) {
                                            i = R.id.search_container;
                                            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.search_container);
                                            if (materialCardView2 != null) {
                                                i = R.id.top_section;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.top_section);
                                                if (linearLayout2 != null) {
                                                    i = R.id.tv_title;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_title);
                                                    if (textView3 != null) {
                                                        return new DialogInviteUsersBinding((RelativeLayout) rootView, frameLayout, materialCardView, textView, linearLayout, editText, viewFindChildViewById, imageView, textView2, recyclerView, materialCardView2, linearLayout2, textView3);
                                                    }
                                                }
                                            }
                                        }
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
