package com.stardima.ui.more.library;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.response.ToggleResponse;
import com.stardima.response.UserLibraryCheckResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class AddToMyListManager {
    private final Context activity;
    private String contentId;
    private ImageView favoritesIcon;
    private LinearLayout favoritesLayout;
    private LibraryViewModel libraryViewModel;
    private final OnListToggleListener toggleListener;
    private ImageView watchLaterIcon;
    private LinearLayout watchLaterLayout;
    private ImageView watchingNowIcon;
    private LinearLayout watchingNowLayout;

    public interface OnListToggleListener {
        void onListStatusChanged(boolean isInAnyList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AddToMyListManager(Context activity, OnListToggleListener toggleListener) {
        this.activity = activity;
        this.toggleListener = toggleListener;
        this.libraryViewModel = (LibraryViewModel) new ViewModelProvider((ViewModelStoreOwner) activity).get(LibraryViewModel.class);
    }

    public void show(String contentId) {
        this.contentId = contentId;
        if (contentId == null) {
            Log.e("AddToMyListManager", "Content ID cannot be null.");
            return;
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.activity, R.style.CustomBottomSheetDialogTheme);
        View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.bottomsheet_add_to_mylist, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        initializeViews(viewInflate);
        setupListeners();
        loadUserLibraryState();
        bottomSheetDialog.show();
    }

    private void initializeViews(View view) {
        this.watchingNowLayout = (LinearLayout) view.findViewById(R.id.option_watching_now);
        this.watchLaterLayout = (LinearLayout) view.findViewById(R.id.option_watch_later);
        this.favoritesLayout = (LinearLayout) view.findViewById(R.id.option_favorites);
        this.watchingNowIcon = (ImageView) view.findViewById(R.id.toggle_watching_now);
        this.watchLaterIcon = (ImageView) view.findViewById(R.id.toggle_watch_later);
        this.favoritesIcon = (ImageView) view.findViewById(R.id.toggle_favorites);
    }

    private void setupListeners() {
        this.watchingNowLayout.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.library.AddToMyListManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1632x4d656475(view);
            }
        });
        this.watchLaterLayout.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.library.AddToMyListManager$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1633x4ceefe76(view);
            }
        });
        this.favoritesLayout.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.library.AddToMyListManager$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1634x4c789877(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupListeners$0$com-stardima-ui-more-library-AddToMyListManager, reason: not valid java name */
    /* synthetic */ void m1632x4d656475(View view) {
        toggleList("watching_now", this.watchingNowIcon);
    }

    /* JADX INFO: renamed from: lambda$setupListeners$1$com-stardima-ui-more-library-AddToMyListManager, reason: not valid java name */
    /* synthetic */ void m1633x4ceefe76(View view) {
        toggleList("watch_later", this.watchLaterIcon);
    }

    /* JADX INFO: renamed from: lambda$setupListeners$2$com-stardima-ui-more-library-AddToMyListManager, reason: not valid java name */
    /* synthetic */ void m1634x4c789877(View view) {
        toggleList("favorites", this.favoritesIcon);
    }

    private void loadUserLibraryState() {
        String userToken = getUserToken();
        if (userToken == null) {
            return;
        }
        this.libraryViewModel.checkLibrary(userToken, this.contentId, new Callback<UserLibraryCheckResponse>() { // from class: com.stardima.ui.more.library.AddToMyListManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<UserLibraryCheckResponse> call, Response<UserLibraryCheckResponse> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    return;
                }
                UserLibraryCheckResponse userLibraryCheckResponseBody = response.body();
                if (userLibraryCheckResponseBody.isInLibrary()) {
                    if (userLibraryCheckResponseBody.getTypes().contains("watching_now")) {
                        AddToMyListManager.this.watchingNowIcon.setImageResource(R.drawable.ic_success);
                    }
                    if (userLibraryCheckResponseBody.getTypes().contains("watch_later")) {
                        AddToMyListManager.this.watchLaterIcon.setImageResource(R.drawable.ic_success);
                    }
                    if (userLibraryCheckResponseBody.getTypes().contains("favorites")) {
                        AddToMyListManager.this.favoritesIcon.setImageResource(R.drawable.ic_success);
                    }
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<UserLibraryCheckResponse> call, Throwable t) {
                Log.e("LibraryCheck", "Error: " + t.getMessage());
            }
        });
    }

    private void toggleList(String type, final ImageView icon) {
        String userToken = getUserToken();
        if (userToken == null) {
            MyApp.getInstance().showCustomToast("الرجاء تسجيل الدخول أولاً", R.drawable.ic_error);
        } else {
            this.libraryViewModel.toggleLibrary(userToken, type, this.contentId, new Callback<ToggleResponse>() { // from class: com.stardima.ui.more.library.AddToMyListManager.2
                @Override // retrofit2.Callback
                public void onResponse(Call<ToggleResponse> call, Response<ToggleResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        ToggleResponse toggleResponseBody = response.body();
                        boolean zEquals = "added".equals(toggleResponseBody.getStatus());
                        int i = R.drawable.ic_success;
                        if (zEquals) {
                            icon.setImageResource(R.drawable.ic_success);
                            if (AddToMyListManager.this.toggleListener != null) {
                                AddToMyListManager.this.checkAndNotifyOverallStatus();
                            }
                        } else if ("removed".equals(toggleResponseBody.getStatus())) {
                            icon.setImageResource(R.drawable.ic_add);
                            if (AddToMyListManager.this.toggleListener != null) {
                                AddToMyListManager.this.checkAndNotifyOverallStatus();
                            }
                        }
                        MyApp myApp = MyApp.getInstance();
                        String message = toggleResponseBody.getMessage();
                        if (!"added".equals(toggleResponseBody.getStatus())) {
                            i = R.drawable.ic_close;
                        }
                        myApp.showCustomToast(message, i);
                        return;
                    }
                    MyApp.getInstance().showCustomToast("فشل التبديل في القائمة", R.drawable.ic_error);
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ToggleResponse> call, Throwable t) {
                    MyApp.getInstance().showCustomToast("خطأ في الاتصال: " + t.getMessage(), R.drawable.ic_error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndNotifyOverallStatus() {
        if (((Integer) this.watchingNowIcon.getTag()) != null) {
            ((Integer) this.watchingNowIcon.getTag()).intValue();
        }
        if (((Integer) this.watchLaterIcon.getTag()) != null) {
            ((Integer) this.watchLaterIcon.getTag()).intValue();
        }
        if (((Integer) this.favoritesIcon.getTag()) != null) {
            ((Integer) this.favoritesIcon.getTag()).intValue();
        }
        this.libraryViewModel.checkLibrary(getUserToken(), this.contentId, new Callback<UserLibraryCheckResponse>() { // from class: com.stardima.ui.more.library.AddToMyListManager.3
            @Override // retrofit2.Callback
            public void onResponse(Call<UserLibraryCheckResponse> call, Response<UserLibraryCheckResponse> response) {
                if (!response.isSuccessful() || response.body() == null || AddToMyListManager.this.toggleListener == null) {
                    return;
                }
                AddToMyListManager.this.toggleListener.onListStatusChanged((!response.body().isInLibrary() || response.body().getTypes() == null || response.body().getTypes().isEmpty()) ? false : true);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<UserLibraryCheckResponse> call, Throwable t) {
                Log.e("ToggleNotify", "Failed to re-check library status.");
            }
        });
    }

    public String getUserToken() {
        return SecureSettingsManager.getInstance(this.activity).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }
}
