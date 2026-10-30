package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentEditProfileBinding implements ViewBinding {
    public final ImageView btnClose;
    public final ImageView btnEditCover;
    public final ImageView btnSaveText;
    public final FrameLayout editimageopenbtn;
    public final TextView errorName;
    public final TextView errorPassword;
    public final TextView errorPasswordConfirm;
    public final TextView errorUsername;
    public final CircleImageView headerSmallProfimg;
    public final TextView headerTitle;
    public final EditText inputBio;
    public final EditText inputConfirmNewPassword;
    public final EditText inputEmail;
    public final EditText inputName;
    public final EditText inputNewPassword;
    public final EditText inputUsername;
    public final ImageView ivCoverPhoto;
    public final CircleImageView profimg;
    public final ProgressBar progressBarEdit;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final NestedScrollView scrollView;
    public final ConstraintLayout stickyHeader;

    private FragmentEditProfileBinding(RelativeLayout rootView, ImageView btnClose, ImageView btnEditCover, ImageView btnSaveText, FrameLayout editimageopenbtn, TextView errorName, TextView errorPassword, TextView errorPasswordConfirm, TextView errorUsername, CircleImageView headerSmallProfimg, TextView headerTitle, EditText inputBio, EditText inputConfirmNewPassword, EditText inputEmail, EditText inputName, EditText inputNewPassword, EditText inputUsername, ImageView ivCoverPhoto, CircleImageView profimg, ProgressBar progressBarEdit, RelativeLayout rootLayout, NestedScrollView scrollView, ConstraintLayout stickyHeader) {
        this.rootView = rootView;
        this.btnClose = btnClose;
        this.btnEditCover = btnEditCover;
        this.btnSaveText = btnSaveText;
        this.editimageopenbtn = editimageopenbtn;
        this.errorName = errorName;
        this.errorPassword = errorPassword;
        this.errorPasswordConfirm = errorPasswordConfirm;
        this.errorUsername = errorUsername;
        this.headerSmallProfimg = headerSmallProfimg;
        this.headerTitle = headerTitle;
        this.inputBio = inputBio;
        this.inputConfirmNewPassword = inputConfirmNewPassword;
        this.inputEmail = inputEmail;
        this.inputName = inputName;
        this.inputNewPassword = inputNewPassword;
        this.inputUsername = inputUsername;
        this.ivCoverPhoto = ivCoverPhoto;
        this.profimg = profimg;
        this.progressBarEdit = progressBarEdit;
        this.rootLayout = rootLayout;
        this.scrollView = scrollView;
        this.stickyHeader = stickyHeader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentEditProfileBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentEditProfileBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_edit_profile, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentEditProfileBinding bind(View rootView) {
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_close);
        if (imageView != null) {
            i = R.id.btn_edit_cover;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_edit_cover);
            if (imageView2 != null) {
                i = R.id.btn_save_text;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.btn_save_text);
                if (imageView3 != null) {
                    i = R.id.editimageopenbtn;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.editimageopenbtn);
                    if (frameLayout != null) {
                        i = R.id.error_name;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_name);
                        if (textView != null) {
                            i = R.id.error_password;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_password);
                            if (textView2 != null) {
                                i = R.id.error_password_confirm;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_password_confirm);
                                if (textView3 != null) {
                                    i = R.id.error_username;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_username);
                                    if (textView4 != null) {
                                        i = R.id.header_small_profimg;
                                        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.header_small_profimg);
                                        if (circleImageView != null) {
                                            i = R.id.header_title;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.header_title);
                                            if (textView5 != null) {
                                                i = R.id.input_bio;
                                                EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_bio);
                                                if (editText != null) {
                                                    i = R.id.input_confirm_new_password;
                                                    EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_confirm_new_password);
                                                    if (editText2 != null) {
                                                        i = R.id.input_email;
                                                        EditText editText3 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_email);
                                                        if (editText3 != null) {
                                                            i = R.id.input_name;
                                                            EditText editText4 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_name);
                                                            if (editText4 != null) {
                                                                i = R.id.input_new_password;
                                                                EditText editText5 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_new_password);
                                                                if (editText5 != null) {
                                                                    i = R.id.input_username;
                                                                    EditText editText6 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_username);
                                                                    if (editText6 != null) {
                                                                        i = R.id.iv_cover_photo;
                                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_cover_photo);
                                                                        if (imageView4 != null) {
                                                                            i = R.id.profimg;
                                                                            CircleImageView circleImageView2 = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.profimg);
                                                                            if (circleImageView2 != null) {
                                                                                i = R.id.progress_bar_edit;
                                                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar_edit);
                                                                                if (progressBar != null) {
                                                                                    RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                                                                    i = R.id.scroll_view;
                                                                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.scroll_view);
                                                                                    if (nestedScrollView != null) {
                                                                                        i = R.id.sticky_header;
                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.sticky_header);
                                                                                        if (constraintLayout != null) {
                                                                                            return new FragmentEditProfileBinding(relativeLayout, imageView, imageView2, imageView3, frameLayout, textView, textView2, textView3, textView4, circleImageView, textView5, editText, editText2, editText3, editText4, editText5, editText6, imageView4, circleImageView2, progressBar, relativeLayout, nestedScrollView, constraintLayout);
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
