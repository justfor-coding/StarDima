package com.stardima.ui.auth;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.ui.more.AuthViewModel;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class EditProfileActivity extends AppCompatActivity {
    private AuthViewModel authViewModel;
    private ImageView btnClose;
    private ImageView btnEditCover;
    private ImageView btnSaveText;
    private FrameLayout editimageopenbtn;
    private TextView errorName;
    private TextView errorPassword;
    private TextView errorPasswordConfirm;
    private TextView errorUsername;
    private ImageView headerSmallProfImg;
    private EditText inputBio;
    private EditText inputConfirmNewPassword;
    private EditText inputEmail;
    private EditText inputName;
    private EditText inputNewPassword;
    private EditText inputUsername;
    private ImageView ivCoverPhoto;
    private ImageView profimg;
    private ProgressBar progressBar;
    private View stickyHeader;
    private Bitmap selectedAvatarBitmap = null;
    private Bitmap selectedCoverBitmap = null;
    private final ActivityResultLauncher<Intent> avatarPickerLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda1
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            m1143lambda$new$0$comstardimauiauthEditProfileActivity((ActivityResult) obj);
        }
    });
    private final ActivityResultLauncher<Intent> coverPickerLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda2
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            m1144lambda$new$1$comstardimauiauthEditProfileActivity((ActivityResult) obj);
        }
    });

    private boolean validateConfirmPassword() {
        return true;
    }

    private boolean validateName() {
        return true;
    }

    private boolean validatePassword() {
        return true;
    }

    private boolean validateUsername() {
        return true;
    }

    /* JADX INFO: renamed from: lambda$new$0$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1143lambda$new$0$comstardimauiauthEditProfileActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), activityResult.getData().getData());
            this.selectedAvatarBitmap = bitmap;
            this.profimg.setImageBitmap(bitmap);
            this.headerSmallProfImg.setImageBitmap(this.selectedAvatarBitmap);
        } catch (IOException unused) {
            Toast.makeText(this, "فشل تحميل الصورة", 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$new$1$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1144lambda$new$1$comstardimauiauthEditProfileActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), activityResult.getData().getData());
            this.selectedCoverBitmap = bitmap;
            this.ivCoverPhoto.setImageBitmap(bitmap);
        } catch (IOException unused) {
            Toast.makeText(this, "فشل تحميل صورة الغلاف", 0).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.fragment_edit_profile);
        this.authViewModel = (AuthViewModel) new ViewModelProvider(this).get(AuthViewModel.class);
        initializeViews();
        handleSafeAreas();
        setupListeners();
        setupScrollAnimation();
        observeViewModel();
        this.authViewModel.refreshUserData();
    }

    private void initializeViews() {
        this.stickyHeader = findViewById(R.id.sticky_header);
        this.headerSmallProfImg = (ImageView) findViewById(R.id.header_small_profimg);
        this.ivCoverPhoto = (ImageView) findViewById(R.id.iv_cover_photo);
        this.btnEditCover = (ImageView) findViewById(R.id.btn_edit_cover);
        this.profimg = (ImageView) findViewById(R.id.profimg);
        this.editimageopenbtn = (FrameLayout) findViewById(R.id.editimageopenbtn);
        this.inputName = (EditText) findViewById(R.id.input_name);
        this.inputUsername = (EditText) findViewById(R.id.input_username);
        this.inputBio = (EditText) findViewById(R.id.input_bio);
        this.inputEmail = (EditText) findViewById(R.id.input_email);
        this.inputNewPassword = (EditText) findViewById(R.id.input_new_password);
        this.inputConfirmNewPassword = (EditText) findViewById(R.id.input_confirm_new_password);
        this.errorName = (TextView) findViewById(R.id.error_name);
        this.errorUsername = (TextView) findViewById(R.id.error_username);
        this.errorPassword = (TextView) findViewById(R.id.error_password);
        this.errorPasswordConfirm = (TextView) findViewById(R.id.error_password_confirm);
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar_edit);
        this.btnSaveText = (ImageView) findViewById(R.id.btn_save_text);
        this.btnClose = (ImageView) findViewById(R.id.btn_close);
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.stickyHeader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return EditProfileActivity.lambda$handleSafeAreas$2(view, windowInsetsCompat);
            }
        });
    }

    static /* synthetic */ WindowInsetsCompat lambda$handleSafeAreas$2(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    private void setupScrollAnimation() {
        findViewById(R.id.scroll_view).setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                m1151xc4515a4a(view, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupScrollAnimation$3$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1151xc4515a4a(View view, int i, int i2, int i3, int i4) {
        this.headerSmallProfImg.setAlpha(Math.min(1.0f, i2 / 200.0f));
    }

    private void setupListeners() {
        this.btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1147lambda$setupListeners$4$comstardimauiauthEditProfileActivity(view);
            }
        });
        this.editimageopenbtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1148lambda$setupListeners$5$comstardimauiauthEditProfileActivity(view);
            }
        });
        this.btnEditCover.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1149lambda$setupListeners$6$comstardimauiauthEditProfileActivity(view);
            }
        });
        this.btnSaveText.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1150lambda$setupListeners$7$comstardimauiauthEditProfileActivity(view);
            }
        });
        this.inputName.addTextChangedListener(new ValidationTextWatcher(this.inputName));
        this.inputUsername.addTextChangedListener(new ValidationTextWatcher(this.inputUsername));
        this.inputNewPassword.addTextChangedListener(new ValidationTextWatcher(this.inputNewPassword));
        this.inputConfirmNewPassword.addTextChangedListener(new ValidationTextWatcher(this.inputConfirmNewPassword));
    }

    /* JADX INFO: renamed from: lambda$setupListeners$4$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1147lambda$setupListeners$4$comstardimauiauthEditProfileActivity(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$setupListeners$5$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1148lambda$setupListeners$5$comstardimauiauthEditProfileActivity(View view) {
        openImagePicker(this.avatarPickerLauncher);
    }

    /* JADX INFO: renamed from: lambda$setupListeners$6$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1149lambda$setupListeners$6$comstardimauiauthEditProfileActivity(View view) {
        openImagePicker(this.coverPickerLauncher);
    }

    /* JADX INFO: renamed from: lambda$setupListeners$7$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1150lambda$setupListeners$7$comstardimauiauthEditProfileActivity(View view) {
        validateAndSave();
    }

    private void openImagePicker(ActivityResultLauncher<Intent> launcher) {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        launcher.launch(intent);
    }

    private void observeViewModel() {
        this.authViewModel.getAuthState().observe(this, new Observer() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1145x628239d7((AuthViewModel.AuthviewState) obj);
            }
        });
        this.authViewModel.getUpdateResult().observe(this, new Observer() { // from class: com.stardima.ui.auth.EditProfileActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1146x69e76ef6((AuthResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$8$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1145x628239d7(AuthViewModel.AuthviewState authviewState) {
        if (authviewState == null || !authviewState.isAuthenticated) {
            return;
        }
        if (this.inputName.getText().toString().isEmpty()) {
            this.inputName.setText(authviewState.displayName);
        }
        if (this.inputEmail.getText().toString().isEmpty()) {
            this.inputEmail.setText(authviewState.email);
        }
        if (this.inputUsername.getText().toString().isEmpty()) {
            this.inputUsername.setText(authviewState.username);
        }
        if (this.inputBio.getText().toString().isEmpty() && authviewState.bio != null) {
            this.inputBio.setText(authviewState.bio);
        }
        if (authviewState.avatar != null && !authviewState.avatar.isEmpty() && this.selectedAvatarBitmap == null) {
            Glide.with((FragmentActivity) this).load(authviewState.avatar).circleCrop().into(this.profimg);
            Glide.with((FragmentActivity) this).load(authviewState.avatar).circleCrop().into(this.headerSmallProfImg);
        }
        if (authviewState.cover == null || this.selectedCoverBitmap != null) {
            return;
        }
        Glide.with((FragmentActivity) this).load(authviewState.cover).centerCrop().into(this.ivCoverPhoto);
    }

    /* JADX INFO: renamed from: lambda$observeViewModel$9$com-stardima-ui-auth-EditProfileActivity, reason: not valid java name */
    /* synthetic */ void m1146x69e76ef6(AuthResult authResult) {
        setLoading(false);
        if (authResult != null) {
            if (!authResult.isSuccess()) {
                Toast.makeText(this, authResult.getErrorMessage(), 1).show();
            } else {
                MyApp.getInstance().showCustomToast("تم التحديث بنجاح", R.drawable.check);
                finish();
            }
        }
    }

    private void validateAndSave() {
        String strTrim = this.inputName.getText().toString().trim();
        String strTrim2 = this.inputUsername.getText().toString().trim();
        String strTrim3 = this.inputBio.getText().toString().trim();
        String strTrim4 = this.inputNewPassword.getText().toString().trim();
        if ((!validateName()) || (!validateUsername())) {
            return;
        }
        if (strTrim4.isEmpty() || (!(!validatePassword()) && !(!validateConfirmPassword()))) {
            setLoading(true);
            AuthViewModel authViewModel = this.authViewModel;
            if (strTrim4.isEmpty()) {
                strTrim4 = null;
            }
            authViewModel.updateUser(strTrim, strTrim2, strTrim3, strTrim4, this.selectedAvatarBitmap, this.selectedCoverBitmap);
        }
    }

    private void setLoading(boolean isLoading) {
        this.progressBar.setVisibility(isLoading ? 0 : 8);
        this.btnSaveText.setEnabled(!isLoading);
        this.btnSaveText.setAlpha(isLoading ? 0.5f : 1.0f);
    }

    private class ValidationTextWatcher implements TextWatcher {
        private final View view;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        private ValidationTextWatcher(View view) {
            this.view = view;
        }
    }
}
