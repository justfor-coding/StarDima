package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogAuthBinding implements ViewBinding {
    public final ImageView btnClose;
    public final LinearLayout btnLogin;
    public final LinearLayout btnRegister;
    private final LinearLayout rootView;
    public final TextView subtitleAuth;
    public final TextView titleAuth;

    private DialogAuthBinding(LinearLayout rootView, ImageView btnClose, LinearLayout btnLogin, LinearLayout btnRegister, TextView subtitleAuth, TextView titleAuth) {
        this.rootView = rootView;
        this.btnClose = btnClose;
        this.btnLogin = btnLogin;
        this.btnRegister = btnRegister;
        this.subtitleAuth = subtitleAuth;
        this.titleAuth = titleAuth;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogAuthBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogAuthBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_auth, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogAuthBinding bind(View rootView) {
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
        if (imageView != null) {
            i = R.id.btn_login;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_login);
            if (linearLayout != null) {
                i = R.id.btn_register;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.btn_register);
                if (linearLayout2 != null) {
                    i = R.id.subtitle_auth;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle_auth);
                    if (textView != null) {
                        i = R.id.title_auth;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title_auth);
                        if (textView2 != null) {
                            return new DialogAuthBinding((LinearLayout) rootView, imageView, linearLayout, linearLayout2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
