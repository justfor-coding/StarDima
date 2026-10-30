package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemReviewBinding implements ViewBinding {
    public final ImageView btnLike;
    public final ImageView btnOptions;
    public final LinearLayout bubbleLayout;
    public final CircleImageView imgAvatar;
    public final LinearLayout likeClickArea;
    private final ConstraintLayout rootView;
    public final TextView textBody;
    public final TextView textDate;
    public final TextView textLikesCount;
    public final TextView textRating;
    public final TextView textReviewTitle;
    public final TextView textUserName;

    private ItemReviewBinding(ConstraintLayout rootView, ImageView btnLike, ImageView btnOptions, LinearLayout bubbleLayout, CircleImageView imgAvatar, LinearLayout likeClickArea, TextView textBody, TextView textDate, TextView textLikesCount, TextView textRating, TextView textReviewTitle, TextView textUserName) {
        this.rootView = rootView;
        this.btnLike = btnLike;
        this.btnOptions = btnOptions;
        this.bubbleLayout = bubbleLayout;
        this.imgAvatar = imgAvatar;
        this.likeClickArea = likeClickArea;
        this.textBody = textBody;
        this.textDate = textDate;
        this.textLikesCount = textLikesCount;
        this.textRating = textRating;
        this.textReviewTitle = textReviewTitle;
        this.textUserName = textUserName;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemReviewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemReviewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_review, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemReviewBinding bind(View rootView) {
        int i = R.id.btn_like;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_like);
        if (imageView != null) {
            i = R.id.btn_options;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_options);
            if (imageView2 != null) {
                i = R.id.bubble_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bubble_layout);
                if (linearLayout != null) {
                    i = R.id.img_avatar;
                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.img_avatar);
                    if (circleImageView != null) {
                        i = R.id.like_click_area;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.like_click_area);
                        if (linearLayout2 != null) {
                            i = R.id.text_body;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_body);
                            if (textView != null) {
                                i = R.id.text_date;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_date);
                                if (textView2 != null) {
                                    i = R.id.text_likes_count;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_likes_count);
                                    if (textView3 != null) {
                                        i = R.id.text_rating;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_rating);
                                        if (textView4 != null) {
                                            i = R.id.text_review_title;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_review_title);
                                            if (textView5 != null) {
                                                i = R.id.text_user_name;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_user_name);
                                                if (textView6 != null) {
                                                    return new ItemReviewBinding((ConstraintLayout) rootView, imageView, imageView2, linearLayout, circleImageView, linearLayout2, textView, textView2, textView3, textView4, textView5, textView6);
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
