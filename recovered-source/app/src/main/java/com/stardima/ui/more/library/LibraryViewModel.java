package com.stardima.ui.more.library;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.stardima.repository.LibraryRepository;
import com.stardima.response.LibraryResponse;
import com.stardima.response.ToggleResponse;
import com.stardima.response.UserLibraryCheckResponse;
import com.stardima.response.recommendationsResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class LibraryViewModel extends AndroidViewModel {
    private final MutableLiveData<String> error;
    private final MutableLiveData<LibraryResponse> libraryData;
    private final MutableLiveData<Boolean> loading;
    private final LibraryRepository repository;

    public LibraryViewModel(Application application) {
        super(application);
        this.libraryData = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.error = new MutableLiveData<>();
        this.repository = new LibraryRepository(application.getApplicationContext());
    }

    public LiveData<LibraryResponse> getLibraryData() {
        return this.libraryData;
    }

    public LiveData<Boolean> isLoading() {
        return this.loading;
    }

    public LiveData<String> getError() {
        return this.error;
    }

    public void fetchLibrary(String token, int page) {
        this.loading.setValue(true);
        this.repository.getLibrary(token, page).enqueue(new Callback<LibraryResponse>() { // from class: com.stardima.ui.more.library.LibraryViewModel.1
            @Override // retrofit2.Callback
            public void onResponse(Call<LibraryResponse> call, Response<LibraryResponse> response) {
                LibraryViewModel.this.loading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    LibraryViewModel.this.libraryData.setValue(response.body());
                } else {
                    LibraryViewModel.this.error.setValue("Error " + response.code() + ": " + response.message());
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<LibraryResponse> call, Throwable t) {
                LibraryViewModel.this.loading.setValue(false);
                LibraryViewModel.this.error.setValue("Network error: " + t.getMessage());
            }
        });
    }

    public void fetchLibraryByType(String token, final String type, int page) {
        this.loading.setValue(true);
        this.repository.getLibraryByType(token, type, page).enqueue(new Callback<LibraryResponse>() { // from class: com.stardima.ui.more.library.LibraryViewModel.2
            @Override // retrofit2.Callback
            public void onResponse(Call<LibraryResponse> call, Response<LibraryResponse> response) {
                LibraryViewModel.this.loading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    LibraryResponse libraryResponseBody = response.body();
                    libraryResponseBody.setType(type);
                    LibraryViewModel.this.libraryData.setValue(libraryResponseBody);
                    return;
                }
                LibraryViewModel.this.error.setValue("Error " + response.code() + ": " + response.toString());
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<LibraryResponse> call, Throwable t) {
                LibraryViewModel.this.loading.setValue(false);
                LibraryViewModel.this.error.setValue("Network error: " + t.getMessage());
            }
        });
    }

    public void toggleLibrary(String token, String type, String videoid, Callback<ToggleResponse> callback) {
        this.repository.toggleLibrary(token, type, videoid).enqueue(callback);
    }

    public void checkLibrary(String token, String videoid, Callback<UserLibraryCheckResponse> callback) {
        this.repository.checkLibrary(token, videoid).enqueue(callback);
    }

    public void deleteLibraryItem(String token, int itemId, Callback<Void> callback) {
        this.repository.deleteLibraryItem(token, itemId).enqueue(callback);
    }

    public void toggletawsia(String token, String videoid, Callback<ToggleResponse> callback) {
        this.repository.toggletawsia(token, videoid).enqueue(callback);
    }

    public void checkRecommendation(String token, String videoid, Callback<recommendationsResponse> callback) {
        this.repository.checkRecommendation(token, videoid).enqueue(callback);
    }
}
