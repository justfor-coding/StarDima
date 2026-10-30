package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentRegisterBinding implements ViewBinding {
    public final LinearLayout avatarContainer;
    public final Button btnChooseAvatar;
    public final Button btnRegister;
    public final TextView errorAvatar;
    public final TextView errorEmail;
    public final TextView errorName;
    public final TextView errorPassword;
    public final TextView errorPasswordConfirm;
    public final TextView errorSex;
    public final ImageView imgAvatarPreview;
    public final EditText inputEmail;
    public final EditText inputName;
    public final EditText inputPassword;
    public final EditText inputPasswordConfirm;
    public final TextView labelAvatar;
    public final TextView labelEmail;
    public final TextView labelName;
    public final TextView labelPassword;
    public final TextView labelPasswordConfirm;
    public final TextView labelSex;
    public final ProgressBar progressBarRegister;
    public final RadioButton radioFemale;
    public final RadioButton radioMale;
    public final RadioGroup radioSex;
    private final NestedScrollView rootView;
    public final TextView subtitleAuth;
    public final TextView titleAuth;
    public final TextView tvToLogin;

    private FragmentRegisterBinding(NestedScrollView rootView, LinearLayout avatarContainer, Button btnChooseAvatar, Button btnRegister, TextView errorAvatar, TextView errorEmail, TextView errorName, TextView errorPassword, TextView errorPasswordConfirm, TextView errorSex, ImageView imgAvatarPreview, EditText inputEmail, EditText inputName, EditText inputPassword, EditText inputPasswordConfirm, TextView labelAvatar, TextView labelEmail, TextView labelName, TextView labelPassword, TextView labelPasswordConfirm, TextView labelSex, ProgressBar progressBarRegister, RadioButton radioFemale, RadioButton radioMale, RadioGroup radioSex, TextView subtitleAuth, TextView titleAuth, TextView tvToLogin) {
        this.rootView = rootView;
        this.avatarContainer = avatarContainer;
        this.btnChooseAvatar = btnChooseAvatar;
        this.btnRegister = btnRegister;
        this.errorAvatar = errorAvatar;
        this.errorEmail = errorEmail;
        this.errorName = errorName;
        this.errorPassword = errorPassword;
        this.errorPasswordConfirm = errorPasswordConfirm;
        this.errorSex = errorSex;
        this.imgAvatarPreview = imgAvatarPreview;
        this.inputEmail = inputEmail;
        this.inputName = inputName;
        this.inputPassword = inputPassword;
        this.inputPasswordConfirm = inputPasswordConfirm;
        this.labelAvatar = labelAvatar;
        this.labelEmail = labelEmail;
        this.labelName = labelName;
        this.labelPassword = labelPassword;
        this.labelPasswordConfirm = labelPasswordConfirm;
        this.labelSex = labelSex;
        this.progressBarRegister = progressBarRegister;
        this.radioFemale = radioFemale;
        this.radioMale = radioMale;
        this.radioSex = radioSex;
        this.subtitleAuth = subtitleAuth;
        this.titleAuth = titleAuth;
        this.tvToLogin = tvToLogin;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentRegisterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentRegisterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_register, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentRegisterBinding bind(View rootView) {
        int i = R.id.avatar_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.avatar_container);
        if (linearLayout != null) {
            i = R.id.btn_choose_avatar;
            Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.btn_choose_avatar);
            if (button != null) {
                i = R.id.btn_register;
                Button button2 = (Button) ViewBindings.findChildViewById(rootView, R.id.btn_register);
                if (button2 != null) {
                    i = R.id.error_avatar;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_avatar);
                    if (textView != null) {
                        i = R.id.error_email;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_email);
                        if (textView2 != null) {
                            i = R.id.error_name;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_name);
                            if (textView3 != null) {
                                i = R.id.error_password;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_password);
                                if (textView4 != null) {
                                    i = R.id.error_password_confirm;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_password_confirm);
                                    if (textView5 != null) {
                                        i = R.id.error_sex;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_sex);
                                        if (textView6 != null) {
                                            i = R.id.img_avatar_preview;
                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.img_avatar_preview);
                                            if (imageView != null) {
                                                i = R.id.input_email;
                                                EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_email);
                                                if (editText != null) {
                                                    i = R.id.input_name;
                                                    EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_name);
                                                    if (editText2 != null) {
                                                        i = R.id.input_password;
                                                        EditText editText3 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_password);
                                                        if (editText3 != null) {
                                                            i = R.id.input_password_confirm;
                                                            EditText editText4 = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_password_confirm);
                                                            if (editText4 != null) {
                                                                i = R.id.label_avatar;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_avatar);
                                                                if (textView7 != null) {
                                                                    i = R.id.label_email;
                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_email);
                                                                    if (textView8 != null) {
                                                                        i = R.id.label_name;
                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_name);
                                                                        if (textView9 != null) {
                                                                            i = R.id.label_password;
                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_password);
                                                                            if (textView10 != null) {
                                                                                i = R.id.label_password_confirm;
                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_password_confirm);
                                                                                if (textView11 != null) {
                                                                                    i = R.id.label_sex;
                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.label_sex);
                                                                                    if (textView12 != null) {
                                                                                        i = R.id.progress_bar_register;
                                                                                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar_register);
                                                                                        if (progressBar != null) {
                                                                                            i = R.id.radio_female;
                                                                                            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.radio_female);
                                                                                            if (radioButton != null) {
                                                                                                i = R.id.radio_male;
                                                                                                RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.radio_male);
                                                                                                if (radioButton2 != null) {
                                                                                                    i = R.id.radio_sex;
                                                                                                    RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(rootView, R.id.radio_sex);
                                                                                                    if (radioGroup != null) {
                                                                                                        i = R.id.subtitle_auth;
                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle_auth);
                                                                                                        if (textView13 != null) {
                                                                                                            i = R.id.title_auth;
                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title_auth);
                                                                                                            if (textView14 != null) {
                                                                                                                i = R.id.tv_to_login;
                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_to_login);
                                                                                                                if (textView15 != null) {
                                                                                                                    return new FragmentRegisterBinding((NestedScrollView) rootView, linearLayout, button, button2, textView, textView2, textView3, textView4, textView5, textView6, imageView, editText, editText2, editText3, editText4, textView7, textView8, textView9, textView10, textView11, textView12, progressBar, radioButton, radioButton2, radioGroup, textView13, textView14, textView15);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
