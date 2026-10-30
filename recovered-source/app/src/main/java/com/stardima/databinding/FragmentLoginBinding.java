package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentLoginBinding implements ViewBinding {
    public final ImageView backgroundImage;
    public final LinearLayout btnOne2auth;
    public final CardView btnOne2authCard;
    public final LinearLayout contentContainer;
    public final CircleImageView logo;
    public final ProgressBar progressBarLogin;
    private final ConstraintLayout rootView;
    public final TextView subtitleAuth;

    private FragmentLoginBinding(ConstraintLayout rootView, ImageView backgroundImage, LinearLayout btnOne2auth, CardView btnOne2authCard, LinearLayout contentContainer, CircleImageView logo, ProgressBar progressBarLogin, TextView subtitleAuth) {
        this.rootView = rootView;
        this.backgroundImage = backgroundImage;
        this.btnOne2auth = btnOne2auth;
        this.btnOne2authCard = btnOne2authCard;
        this.contentContainer = contentContainer;
        this.logo = logo;
        this.progressBarLogin = progressBarLogin;
        this.subtitleAuth = subtitleAuth;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLoginBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentLoginBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_login, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentLoginBinding bind(View rootView) {
        int i = R.id.background_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.background_image);
        if (imageView != null) {
            i = R.id.btn_one2auth;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_one2auth);
            if (linearLayout != null) {
                i = R.id.btn_one2auth_card;
                CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.btn_one2auth_card);
                if (cardView != null) {
                    i = R.id.content_container;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.content_container);
                    if (linearLayout2 != null) {
                        i = R.id.logo;
                        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.logo);
                        if (circleImageView != null) {
                            i = R.id.progress_bar_login;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar_login);
                            if (progressBar != null) {
                                i = R.id.subtitle_auth;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle_auth);
                                if (textView != null) {
                                    return new FragmentLoginBinding((ConstraintLayout) rootView, imageView, linearLayout, cardView, linearLayout2, circleImageView, progressBar, textView);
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
