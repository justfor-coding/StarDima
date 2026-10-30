package com.stardima.ui.auth;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.ui.more.AuthViewModel;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class RegisterActivity extends AppCompatActivity {
    private AuthViewModel authViewModel;
    private Button btnChooseAvatar;
    private Button btnRegister;
    private TextView errorAvatar;
    private TextView errorEmail;
    private TextView errorName;
    private TextView errorPassword;
    private TextView errorPasswordConfirm;
    private TextView errorSex;
    private ImageView imgAvatarPreview;
    private EditText inputEmail;
    private EditText inputName;
    private EditText inputPassword;
    private EditText inputPasswordConfirm;
    private ProgressBar progressBar;
    private RadioButton radioMale;
    private RadioGroup radioSex;
    private Bitmap selectedAvatarBitmap = null;
    private final ActivityResultLauncher<Intent> avatarPickerLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.stardima.ui.auth.RegisterActivity$$ExternalSyntheticLambda1
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            m1158lambda$new$0$comstardimauiauthRegisterActivity((ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: lambda$new$0$com-stardima-ui-auth-RegisterActivity, reason: not valid java name */
    /* synthetic */ void m1158lambda$new$0$comstardimauiauthRegisterActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), activityResult.getData().getData());
            this.selectedAvatarBitmap = bitmap;
            this.imgAvatarPreview.setImageBitmap(bitmap);
            clearErrorAvatar();
        } catch (IOException e) {
            Log.e("AvatarPicker", "Error loading image", e);
            Toast.makeText(this, "فشل تحميل الصورة", 0).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_register);
        initViews();
        setupListeners();
        observeAuthResult();
    }

    private void initViews() {
        this.inputName = (EditText) findViewById(R.id.input_name);
        this.inputEmail = (EditText) findViewById(R.id.input_email);
        this.inputPassword = (EditText) findViewById(R.id.input_password);
        this.inputPasswordConfirm = (EditText) findViewById(R.id.input_password_confirm);
        this.imgAvatarPreview = (ImageView) findViewById(R.id.img_avatar_preview);
        this.btnChooseAvatar = (Button) findViewById(R.id.btn_choose_avatar);
        this.radioSex = (RadioGroup) findViewById(R.id.radio_sex);
        this.radioMale = (RadioButton) findViewById(R.id.radio_male);
        this.errorName = (TextView) findViewById(R.id.error_name);
        this.errorEmail = (TextView) findViewById(R.id.error_email);
        this.errorPassword = (TextView) findViewById(R.id.error_password);
        this.errorPasswordConfirm = (TextView) findViewById(R.id.error_password_confirm);
        this.errorAvatar = (TextView) findViewById(R.id.error_avatar);
        this.errorSex = (TextView) findViewById(R.id.error_sex);
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar_register);
        this.btnRegister = (Button) findViewById(R.id.btn_register);
        ((TextView) findViewById(R.id.tv_to_login)).setText(Html.fromHtml("هل لديك حساب؟ <font color='#1D4ED8'><b>تسجيل الدخول</b></font>", 63));
        setupInputValidation();
    }

    private void setupListeners() {
        this.btnRegister.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.RegisterActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1160lambda$setupListeners$1$comstardimauiauthRegisterActivity(view);
            }
        });
        this.btnChooseAvatar.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.RegisterActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1161lambda$setupListeners$2$comstardimauiauthRegisterActivity(view);
            }
        });
        findViewById(R.id.tv_to_login).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.RegisterActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1162lambda$setupListeners$3$comstardimauiauthRegisterActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupListeners$1$com-stardima-ui-auth-RegisterActivity, reason: not valid java name */
    /* synthetic */ void m1160lambda$setupListeners$1$comstardimauiauthRegisterActivity(View view) {
        validateAndRegister();
    }

    /* JADX INFO: renamed from: lambda$setupListeners$2$com-stardima-ui-auth-RegisterActivity, reason: not valid java name */
    /* synthetic */ void m1161lambda$setupListeners$2$comstardimauiauthRegisterActivity(View view) {
        openImagePicker();
    }

    /* JADX INFO: renamed from: lambda$setupListeners$3$com-stardima-ui-auth-RegisterActivity, reason: not valid java name */
    /* synthetic */ void m1162lambda$setupListeners$3$comstardimauiauthRegisterActivity(View view) {
        startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        finish();
    }

    private void openImagePicker() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        this.avatarPickerLauncher.launch(intent);
    }

    private void observeAuthResult() {
        this.authViewModel.getAuthResult().observe(this, new Observer() { // from class: com.stardima.ui.auth.RegisterActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1159lambda$observeAuthResult$4$comstardimauiauthRegisterActivity((AuthResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeAuthResult$4$com-stardima-ui-auth-RegisterActivity, reason: not valid java name */
    /* synthetic */ void m1159lambda$observeAuthResult$4$comstardimauiauthRegisterActivity(AuthResult authResult) {
        setLoading(false);
        if (authResult.isSuccess()) {
            MyApp.getInstance().showCustomToast("تم إنشاء الحساب بنجاح", R.drawable.ic_success);
            setResult(-1);
            finish();
        } else {
            Log.e("RegisterActivity", "Registration Failed: " + authResult.getErrorMessage());
            showErrorToast("فشل إنشاء الحساب");
            this.authViewModel.clearSession();
        }
    }

    private void validateAndRegister() {
        if ((validateName() & validateEmail() & validatePassword() & validateConfirmPassword()) && validateSex()) {
            setLoading(true);
            String strTrim = this.inputName.getText().toString().trim();
            this.authViewModel.registerUser(this.inputEmail.getText().toString().trim(), this.inputPassword.getText().toString().trim(), strTrim, this.radioMale.isChecked() ? "male" : "famel", this.selectedAvatarBitmap);
        }
    }

    private void setLoading(boolean isLoading) {
        this.progressBar.setVisibility(isLoading ? 0 : 8);
        this.btnRegister.setEnabled(!isLoading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateName() {
        if (this.inputName.getText().toString().trim().isEmpty()) {
            showErrorWithAnimation(this.inputName, this.errorName, "الاسم مطلوب");
            return false;
        }
        clearError(this.inputName, this.errorName);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateEmail() {
        String strTrim = this.inputEmail.getText().toString().trim();
        if (strTrim.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(strTrim).matches()) {
            showErrorWithAnimation(this.inputEmail, this.errorEmail, strTrim.isEmpty() ? "البريد الإلكتروني مطلوب" : "بريد إلكتروني غير صالح");
            return false;
        }
        clearError(this.inputEmail, this.errorEmail);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validatePassword() {
        if (this.inputPassword.getText().toString().trim().length() < 8) {
            showErrorWithAnimation(this.inputPassword, this.errorPassword, "يجب أن تكون كلمة المرور 8 أحرف على الأقل");
            return false;
        }
        clearError(this.inputPassword, this.errorPassword);
        if (this.inputPasswordConfirm.getText().length() <= 0) {
            return true;
        }
        validateConfirmPassword();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateConfirmPassword() {
        if (!this.inputPassword.getText().toString().trim().equals(this.inputPasswordConfirm.getText().toString().trim())) {
            showErrorWithAnimation(this.inputPasswordConfirm, this.errorPasswordConfirm, "كلمة المرور غير متطابقة");
            return false;
        }
        clearError(this.inputPasswordConfirm, this.errorPasswordConfirm);
        return true;
    }

    private boolean validateAvatar() {
        if (this.selectedAvatarBitmap == null) {
            this.errorAvatar.setVisibility(0);
            return false;
        }
        clearErrorAvatar();
        return true;
    }

    private boolean validateSex() {
        if (this.radioSex.getCheckedRadioButtonId() == -1) {
            this.errorSex.setVisibility(0);
            return false;
        }
        this.errorSex.setVisibility(8);
        return true;
    }

    private void clearErrorAvatar() {
        this.errorAvatar.setVisibility(8);
    }

    private void showErrorWithAnimation(EditText input, TextView errorView, String message) {
        errorView.setText(message);
        errorView.setVisibility(0);
        input.startAnimation(AnimationUtils.loadAnimation(this, R.anim.shake));
        setInputStrokeColor(input, R.color.brand_red);
    }

    private void clearError(EditText input, TextView errorView) {
        errorView.setVisibility(8);
        setInputStrokeColor(input, R.color.teal_700);
    }

    private void setInputStrokeColor(EditText editText, int colorResId) {
        ((GradientDrawable) editText.getBackground()).setStroke(dpToPx(1), ContextCompat.getColor(this, colorResId));
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    private void showErrorToast(String message) {
        MyApp.getInstance().showCustomToast(message, R.drawable.ic_error);
    }

    private void setupInputValidation() {
        this.inputName.addTextChangedListener(new ValidationTextWatcher(this.inputName));
        this.inputEmail.addTextChangedListener(new ValidationTextWatcher(this.inputEmail));
        this.inputPassword.addTextChangedListener(new ValidationTextWatcher(this.inputPassword));
        this.inputPasswordConfirm.addTextChangedListener(new ValidationTextWatcher(this.inputPasswordConfirm));
    }

    private class ValidationTextWatcher implements TextWatcher {
        private final View view;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        private ValidationTextWatcher(View view) {
            this.view = view;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int id = this.view.getId();
            if (id == R.id.input_name) {
                RegisterActivity.this.validateName();
                return;
            }
            if (id == R.id.input_email) {
                RegisterActivity.this.validateEmail();
            } else if (id == R.id.input_password) {
                RegisterActivity.this.validatePassword();
            } else if (id == R.id.input_password_confirm) {
                RegisterActivity.this.validateConfirmPassword();
            }
        }
    }
}
