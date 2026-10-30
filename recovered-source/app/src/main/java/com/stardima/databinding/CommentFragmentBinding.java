package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import com.vanniktech.emoji.EmojiEditText;

/* JADX INFO: loaded from: classes3.dex */
public final class CommentFragmentBinding implements ViewBinding {
    public final ImageView backArrowImageView;
    public final ImageView btnEmoji;
    public final ImageView btnSort;
    public final ImageView cancelReply;
    public final TextView commentCountTitle;
    public final EmojiEditText commentEditText;
    public final LinearLayout commentInputLayout;
    public final RecyclerView commentRecycler;
    public final View divv;
    public final RelativeLayout headerContainer;
    public final ProgressBar loadingProgress;
    public final LinearLayout replyingToContainer;
    public final TextView replyingToText;
    private final RelativeLayout rootView;
    public final ImageView sendButton;

    private CommentFragmentBinding(RelativeLayout rootView, ImageView backArrowImageView, ImageView btnEmoji, ImageView btnSort, ImageView cancelReply, TextView commentCountTitle, EmojiEditText commentEditText, LinearLayout commentInputLayout, RecyclerView commentRecycler, View divv, RelativeLayout headerContainer, ProgressBar loadingProgress, LinearLayout replyingToContainer, TextView replyingToText, ImageView sendButton) {
        this.rootView = rootView;
        this.backArrowImageView = backArrowImageView;
        this.btnEmoji = btnEmoji;
        this.btnSort = btnSort;
        this.cancelReply = cancelReply;
        this.commentCountTitle = commentCountTitle;
        this.commentEditText = commentEditText;
        this.commentInputLayout = commentInputLayout;
        this.commentRecycler = commentRecycler;
        this.divv = divv;
        this.headerContainer = headerContainer;
        this.loadingProgress = loadingProgress;
        this.replyingToContainer = replyingToContainer;
        this.replyingToText = replyingToText;
        this.sendButton = sendButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static CommentFragmentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CommentFragmentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.comment_fragment, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CommentFragmentBinding bind(View rootView) {
        int i = R.id.backArrowImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backArrowImageView);
        if (imageView != null) {
            i = R.id.btn_emoji;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_emoji);
            if (imageView2 != null) {
                i = R.id.btn_sort;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_sort);
                if (imageView3 != null) {
                    i = R.id.cancelReply;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.cancelReply);
                    if (imageView4 != null) {
                        i = R.id.commentCountTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.commentCountTitle);
                        if (textView != null) {
                            i = R.id.comment_edit_text;
                            EmojiEditText emojiEditText = (EmojiEditText) ViewBindings.findChildViewById(rootView, R.id.comment_edit_text);
                            if (emojiEditText != null) {
                                i = R.id.commentInputLayout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.commentInputLayout);
                                if (linearLayout != null) {
                                    i = R.id.commentRecycler;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.commentRecycler);
                                    if (recyclerView != null) {
                                        i = R.id.divv;
                                        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.divv);
                                        if (viewFindChildViewById != null) {
                                            i = R.id.headerContainer;
                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.headerContainer);
                                            if (relativeLayout != null) {
                                                i = R.id.loadingProgress;
                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.loadingProgress);
                                                if (progressBar != null) {
                                                    i = R.id.replyingToContainer;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.replyingToContainer);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.replyingToText;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.replyingToText);
                                                        if (textView2 != null) {
                                                            i = R.id.send_button;
                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.send_button);
                                                            if (imageView5 != null) {
                                                                return new CommentFragmentBinding((RelativeLayout) rootView, imageView, imageView2, imageView3, imageView4, textView, emojiEditText, linearLayout, recyclerView, viewFindChildViewById, relativeLayout, progressBar, linearLayout2, textView2, imageView5);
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
