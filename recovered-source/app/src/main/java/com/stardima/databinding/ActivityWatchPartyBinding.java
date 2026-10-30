package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityWatchPartyBinding implements ViewBinding {
    public final ImageView btnCloseParty;
    public final ImageView btnDeleteRoom;
    public final ImageView btnInviteMore;
    public final ImageView btnSend;
    public final ImageView btnWezeeShare;
    public final RelativeLayout contentContainer;
    public final View dynamicBgGradient;
    public final EditText etMessage;
    public final MaterialCardView headerBar;
    public final RelativeLayout inputArea;
    public final LinearLayout inputPillContainer;
    public final ProgressBar loadingVideo;
    public final RelativeLayout mainRoot;
    public final View navigationBar;
    public final PlayerView playerView;
    private final RelativeLayout rootView;
    public final RecyclerView rvChat;
    public final RecyclerView rvOnlineUsers;
    public final ShimmerFrameLayout shimmerLoadingLayout;
    public final View statusBar;
    public final TextView tvChatVideoSubtitle;
    public final TextView tvChatVideoTitle;
    public final MaterialCardView videoCard;
    public final LinearLayout videoInfoArea;

    private ActivityWatchPartyBinding(RelativeLayout rootView, ImageView btnCloseParty, ImageView btnDeleteRoom, ImageView btnInviteMore, ImageView btnSend, ImageView btnWezeeShare, RelativeLayout contentContainer, View dynamicBgGradient, EditText etMessage, MaterialCardView headerBar, RelativeLayout inputArea, LinearLayout inputPillContainer, ProgressBar loadingVideo, RelativeLayout mainRoot, View navigationBar, PlayerView playerView, RecyclerView rvChat, RecyclerView rvOnlineUsers, ShimmerFrameLayout shimmerLoadingLayout, View statusBar, TextView tvChatVideoSubtitle, TextView tvChatVideoTitle, MaterialCardView videoCard, LinearLayout videoInfoArea) {
        this.rootView = rootView;
        this.btnCloseParty = btnCloseParty;
        this.btnDeleteRoom = btnDeleteRoom;
        this.btnInviteMore = btnInviteMore;
        this.btnSend = btnSend;
        this.btnWezeeShare = btnWezeeShare;
        this.contentContainer = contentContainer;
        this.dynamicBgGradient = dynamicBgGradient;
        this.etMessage = etMessage;
        this.headerBar = headerBar;
        this.inputArea = inputArea;
        this.inputPillContainer = inputPillContainer;
        this.loadingVideo = loadingVideo;
        this.mainRoot = mainRoot;
        this.navigationBar = navigationBar;
        this.playerView = playerView;
        this.rvChat = rvChat;
        this.rvOnlineUsers = rvOnlineUsers;
        this.shimmerLoadingLayout = shimmerLoadingLayout;
        this.statusBar = statusBar;
        this.tvChatVideoSubtitle = tvChatVideoSubtitle;
        this.tvChatVideoTitle = tvChatVideoTitle;
        this.videoCard = videoCard;
        this.videoInfoArea = videoInfoArea;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityWatchPartyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityWatchPartyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_watch_party, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityWatchPartyBinding bind(View rootView) {
        int i = R.id.btn_close_party;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close_party);
        if (imageView != null) {
            i = R.id.btn_delete_room;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_delete_room);
            if (imageView2 != null) {
                i = R.id.btn_invite_more;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_invite_more);
                if (imageView3 != null) {
                    i = R.id.btn_send;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_send);
                    if (imageView4 != null) {
                        i = R.id.btn_wezee_share;
                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_wezee_share);
                        if (imageView5 != null) {
                            i = R.id.content_container;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.content_container);
                            if (relativeLayout != null) {
                                i = R.id.dynamic_bg_gradient;
                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.dynamic_bg_gradient);
                                if (viewFindChildViewById != null) {
                                    i = R.id.et_message;
                                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.et_message);
                                    if (editText != null) {
                                        i = R.id.header_bar;
                                        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.header_bar);
                                        if (materialCardView != null) {
                                            i = R.id.input_area;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.input_area);
                                            if (relativeLayout2 != null) {
                                                i = R.id.input_pill_container;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.input_pill_container);
                                                if (linearLayout != null) {
                                                    i = R.id.loading_video;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.loading_video);
                                                    if (progressBar != null) {
                                                        RelativeLayout relativeLayout3 = (RelativeLayout) rootView;
                                                        i = R.id.navigation_bar;
                                                        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.navigation_bar);
                                                        if (viewFindChildViewById2 != null) {
                                                            i = R.id.player_view;
                                                            PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, R.id.player_view);
                                                            if (playerView != null) {
                                                                i = R.id.rv_chat;
                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_chat);
                                                                if (recyclerView != null) {
                                                                    i = R.id.rv_online_users;
                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_online_users);
                                                                    if (recyclerView2 != null) {
                                                                        i = R.id.shimmer_loading_layout;
                                                                        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ViewBindings.findChildViewById(rootView, R.id.shimmer_loading_layout);
                                                                        if (shimmerFrameLayout != null) {
                                                                            i = R.id.status_bar;
                                                                            View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.status_bar);
                                                                            if (viewFindChildViewById3 != null) {
                                                                                i = R.id.tv_chat_video_subtitle;
                                                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_chat_video_subtitle);
                                                                                if (textView != null) {
                                                                                    i = R.id.tv_chat_video_title;
                                                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_chat_video_title);
                                                                                    if (textView2 != null) {
                                                                                        i = R.id.video_card;
                                                                                        MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.video_card);
                                                                                        if (materialCardView2 != null) {
                                                                                            i = R.id.video_info_area;
                                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.video_info_area);
                                                                                            if (linearLayout2 != null) {
                                                                                                return new ActivityWatchPartyBinding(relativeLayout3, imageView, imageView2, imageView3, imageView4, imageView5, relativeLayout, viewFindChildViewById, editText, materialCardView, relativeLayout2, linearLayout, progressBar, relativeLayout3, viewFindChildViewById2, playerView, recyclerView, recyclerView2, shimmerFrameLayout, viewFindChildViewById3, textView, textView2, materialCardView2, linearLayout2);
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
