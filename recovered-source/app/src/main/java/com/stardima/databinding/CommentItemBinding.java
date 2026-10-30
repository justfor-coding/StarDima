package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class CommentItemBinding implements ViewBinding {
    public final View barir;
    public final ImageView commentLike;
    public final TextView commentLikeCount;
    public final ImageView commentOptions;
    public final TextView commentReply;
    public final TextView commentText;
    public final TextView commentTime;
    public final CircleImageView commentUserImage;
    public final TextView commentUsername;
    public final LinearLayout commsects;
    public final RecyclerView repliesRecycler;
    private final RelativeLayout rootView;
    public final TextView toggleReplies;

    private CommentItemBinding(RelativeLayout rootView, View barir, ImageView commentLike, TextView commentLikeCount, ImageView commentOptions, TextView commentReply, TextView commentText, TextView commentTime, CircleImageView commentUserImage, TextView commentUsername, LinearLayout commsects, RecyclerView repliesRecycler, TextView toggleReplies) {
        this.rootView = rootView;
        this.barir = barir;
        this.commentLike = commentLike;
        this.commentLikeCount = commentLikeCount;
        this.commentOptions = commentOptions;
        this.commentReply = commentReply;
        this.commentText = commentText;
        this.commentTime = commentTime;
        this.commentUserImage = commentUserImage;
        this.commentUsername = commentUsername;
        this.commsects = commsects;
        this.repliesRecycler = repliesRecycler;
        this.toggleReplies = toggleReplies;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static CommentItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CommentItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.comment_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CommentItemBinding bind(View rootView) {
        int i = R.id.barir;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.barir);
        if (viewFindChildViewById != null) {
            i = R.id.commentLike;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.commentLike);
            if (imageView != null) {
                i = R.id.commentLikeCount;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.commentLikeCount);
                if (textView != null) {
                    i = R.id.commentOptions;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.commentOptions);
                    if (imageView2 != null) {
                        i = R.id.commentReply;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.commentReply);
                        if (textView2 != null) {
                            i = R.id.commentText;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.commentText);
                            if (textView3 != null) {
                                i = R.id.commentTime;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.commentTime);
                                if (textView4 != null) {
                                    i = R.id.commentUserImage;
                                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.commentUserImage);
                                    if (circleImageView != null) {
                                        i = R.id.commentUsername;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.commentUsername);
                                        if (textView5 != null) {
                                            i = R.id.commsects;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.commsects);
                                            if (linearLayout != null) {
                                                i = R.id.repliesRecycler;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.repliesRecycler);
                                                if (recyclerView != null) {
                                                    i = R.id.toggleReplies;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.toggleReplies);
                                                    if (textView6 != null) {
                                                        return new CommentItemBinding((RelativeLayout) rootView, viewFindChildViewById, imageView, textView, imageView2, textView2, textView3, textView4, circleImageView, textView5, linearLayout, recyclerView, textView6);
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
