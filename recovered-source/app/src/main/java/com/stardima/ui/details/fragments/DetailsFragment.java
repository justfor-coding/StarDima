package com.stardima.ui.details.fragments;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.slider.Slider;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.adapters.CategoryTagAdapter;
import com.stardima.adapters.CommentPreviewAdapter;
import com.stardima.adapters.ContentRatingAdapter;
import com.stardima.adapters.TagAdapter;
import com.stardima.adapters.VideoAdapter;
import com.stardima.databinding.FragmentDetailsBinding;
import com.stardima.managers.DownloadManage;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Comment;
import com.stardima.models.ContentRatingItem;
import com.stardima.models.Episode;
import com.stardima.models.ReviewStats;
import com.stardima.models.Server;
import com.stardima.models.category;
import com.stardima.models.video;
import com.stardima.network.TmdbRatingManager;
import com.stardima.repository.ContentRatingRepository;
import com.stardima.repository.RatingRepository;
import com.stardima.response.CommentListResponse;
import com.stardima.response.ContinueVIDEOResponse;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.ToggleResponse;
import com.stardima.response.UserLibraryCheckResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.response.VoteResponse;
import com.stardima.response.recommendationsResponse;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.details.ContentViewModel;
import com.stardima.ui.details.Episodes.EpisodesActivity;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.details.HolderActivity;
import com.stardima.ui.details.comment.CommentActivity;
import com.stardima.ui.details.comment.CommentViewModel;
import com.stardima.ui.home.HomeViewModel;
import com.stardima.ui.more.library.AddToMyListManager;
import com.stardima.ui.more.library.LibraryViewModel;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.ui.tools.ServerSelectionBottomSheet;
import com.stardima.utils.ErrorMapper;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class DetailsFragment extends Fragment {
    public static final String ARG_CONTENT_ID = "content_id";
    public static final int DOWNLOAD_PERMISSION_REQUEST_CODE = 101;
    public static final String KEY_DOWNLOAD_COUNT = "download_count";
    public static final String KEY_LAST_DATE = "last_date";
    private static final String TAG = "ContentActivity";
    private Runnable autoScrollRunnable;
    private FragmentDetailsBinding binding;
    private CategoryTagAdapter categoryAdapter;
    private CommentPreviewAdapter commentPreviewAdapter;
    private CommentViewModel commentViewModel;
    private int contentId;
    private HomeViewModel homeViewModel;
    private LibraryViewModel libraryViewModel;
    private VideoDetailResponse pendingContentDownload;
    private Episode pendingEpisodeDownload;
    private ContentRatingAdapter ratingAdapter;
    private RatingRepository ratingRepo;
    private ContentRatingRepository ratingRepository;
    private SecureSettingsManager sm;
    private TagAdapter tagAdapter;
    private TmdbRatingManager tmdbManager;
    private ContentViewModel viewModel;
    private boolean isDescriptionExpanded = false;
    private final Handler autoScrollHandler = new Handler(Looper.getMainLooper());
    private List<Episode> allEpisodesList = new ArrayList();
    private final OkHttpClient client = new OkHttpClient();

    public static DetailsFragment newInstance(int contentId) {
        DetailsFragment detailsFragment = new DetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("content_id", contentId);
        detailsFragment.setArguments(bundle);
        return detailsFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.sm = SecureSettingsManager.getInstance(requireContext());
        if (getArguments() != null) {
            this.contentId = getArguments().getInt("content_id", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FragmentDetailsBinding fragmentDetailsBindingInflate = FragmentDetailsBinding.inflate(inflater, container, false);
        this.binding = fragmentDetailsBindingInflate;
        return fragmentDetailsBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewModels();
        handleSafeAreas();
        observeData();
        fetchInitialData();
    }

    private void initScrollBehavior() {
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 250.0f, getResources().getDisplayMetrics());
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda30
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1410x3717d08e(iApplyDimension, nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$0$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1410x3717d08e(int i, NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        if (this.binding == null) {
            return;
        }
        float fMin = Math.min(1.0f, i3 / i);
        this.binding.topheader.setAlpha(fMin);
        this.binding.topContainer.setAlpha(1.0f - (1.5f * fMin));
        this.binding.topContainer.setTranslationY((-i3) * 0.5f);
        float f = 1.0f - (0.2f * fMin);
        if (f > 0.8f) {
            this.binding.imageContentPoster.setScaleX(f);
            this.binding.imageContentPoster.setScaleY(f);
        }
        this.binding.imageContentPoster.setAlpha(1.0f - (1.2f * fMin));
        if (fMin > 0.6f) {
            float f2 = (fMin - 0.6f) / 0.4f;
            this.binding.imageContentPoster2.setAlpha(f2);
            float f3 = 1.0f - f2;
            this.binding.imageContentPoster2.setTranslationY(20.0f * f3);
            this.binding.textContentTitle2.setAlpha(f2);
            this.binding.textContentTitle2.setTranslationY(f3 * 10.0f);
            return;
        }
        this.binding.imageContentPoster2.setAlpha(0.0f);
        this.binding.textContentTitle2.setAlpha(0.0f);
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda34
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1409x1ccb5eb7(view, windowInsetsCompat);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topContainer, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda35
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return DetailsFragment.lambda$handleSafeAreas$2(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$1$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1409x1ccb5eb7(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        view.getLayoutParams().height = insets.top + iApplyDimension;
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    static /* synthetic */ WindowInsetsCompat lambda$handleSafeAreas$2(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top, view.getPaddingRight(), view.getPaddingBottom());
        if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) view.getLayoutParams()).topMargin = 0;
        }
        return windowInsetsCompat;
    }

    private void initViewModels() {
        this.viewModel = (ContentViewModel) new ViewModelProvider(requireActivity()).get(ContentViewModel.class);
        this.libraryViewModel = (LibraryViewModel) new ViewModelProvider(requireActivity()).get(LibraryViewModel.class);
        this.homeViewModel = (HomeViewModel) new ViewModelProvider(requireActivity()).get(HomeViewModel.class);
        this.ratingRepo = new RatingRepository(requireContext());
        this.commentViewModel = (CommentViewModel) new ViewModelProvider(this).get(CommentViewModel.class);
        this.categoryAdapter = new CategoryTagAdapter();
        this.binding.categoriesRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        this.binding.categoriesRecyclerView.setAdapter(this.categoryAdapter);
        this.binding.categoriesRecyclerView.setHasFixedSize(true);
    }

    private void fetchInitialData() {
        this.binding.progressBar.setVisibility(0);
        this.binding.contentScroll.setVisibility(8);
        String userToken = getUserToken();
        this.viewModel.fetchVideoDetails(this.contentId, userToken);
        this.commentViewModel.fetchComments(userToken, this.contentId, 1, 10, "top");
        if (userToken != null) {
            this.homeViewModel.fetchCountinuwatchingByVideoID(this.contentId, userToken);
            checkLibraryStatusAndUpdateIcon();
        }
    }

    private void setupContentRatings(VideoDetailResponse content) {
        if (content.getContentRatings() == null || content.getContentRatings().isEmpty()) {
            this.binding.rvContentRatings.setVisibility(8);
            this.binding.ratingTitle.setVisibility(8);
            return;
        }
        this.ratingRepository = new ContentRatingRepository(requireContext());
        this.ratingAdapter = new ContentRatingAdapter(requireContext(), new ContentRatingAdapter.OnItemClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda24
            @Override // com.stardima.adapters.ContentRatingAdapter.OnItemClickListener
            public final void onVoteClick(ContentRatingItem contentRatingItem) {
                m1429xce085ee3(contentRatingItem);
            }
        });
        this.binding.rvContentRatings.setHasFixedSize(true);
        this.binding.rvContentRatings.setAdapter(this.ratingAdapter);
        this.ratingAdapter.submitList(content.getContentRatings());
    }

    /* JADX INFO: renamed from: lambda$setupContentRatings$4$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1429xce085ee3(final ContentRatingItem contentRatingItem) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                m1428x8a7d4122(contentRatingItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showVotingBottomSheet, reason: merged with bridge method [inline-methods] */
    public void m1428x8a7d4122(final ContentRatingItem item) {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.iOSAlertDialog);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_vote);
        TextView textView = (TextView) bottomSheetDialog.findViewById(R.id.vote_title);
        TextView textView2 = (TextView) bottomSheetDialog.findViewById(R.id.current_status_text);
        TextView textView3 = (TextView) bottomSheetDialog.findViewById(R.id.voters_count_text);
        TextView textView4 = (TextView) bottomSheetDialog.findViewById(R.id.question_text);
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.status_indicator_bar);
        textView.setText(item.label);
        textView2.setText(item.levelLabel);
        textView3.setText("عدد المصوتين " + item.votersCount);
        textView4.setText("هل يحتوي على " + item.label + "؟");
        int i = item.level;
        if (i == 0) {
            bottomSheetDialog.findViewById(R.id.btn_vote_none).setSelected(true);
        } else if (i == 1) {
            bottomSheetDialog.findViewById(R.id.btn_vote_mild).setSelected(true);
        } else if (i == 2) {
            bottomSheetDialog.findViewById(R.id.btn_vote_moderate).setSelected(true);
        } else if (i == 3) {
            bottomSheetDialog.findViewById(R.id.btn_vote_severe).setSelected(true);
        }
        viewFindViewById.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(item.color)));
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1434xfc4de1a(bottomSheetDialog, item, view);
            }
        };
        bottomSheetDialog.findViewById(R.id.btn_vote_none).setOnClickListener(onClickListener);
        bottomSheetDialog.findViewById(R.id.btn_vote_mild).setOnClickListener(onClickListener);
        bottomSheetDialog.findViewById(R.id.btn_vote_moderate).setOnClickListener(onClickListener);
        bottomSheetDialog.findViewById(R.id.btn_vote_severe).setOnClickListener(onClickListener);
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showVotingBottomSheet$5$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1434xfc4de1a(final BottomSheetDialog bottomSheetDialog, ContentRatingItem contentRatingItem, View view) {
        int i = 0;
        bottomSheetDialog.findViewById(R.id.btn_vote_none).setSelected(false);
        bottomSheetDialog.findViewById(R.id.btn_vote_mild).setSelected(false);
        bottomSheetDialog.findViewById(R.id.btn_vote_moderate).setSelected(false);
        bottomSheetDialog.findViewById(R.id.btn_vote_severe).setSelected(false);
        view.setSelected(true);
        if (view.getId() != R.id.btn_vote_none) {
            if (view.getId() == R.id.btn_vote_mild) {
                i = 1;
            } else if (view.getId() == R.id.btn_vote_moderate) {
                i = 2;
            } else if (view.getId() == R.id.btn_vote_severe) {
                i = 3;
            }
        }
        sendVote(contentRatingItem.key, i);
        Handler handler = new Handler(Looper.getMainLooper());
        Objects.requireNonNull(bottomSheetDialog);
        handler.postDelayed(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                bottomSheetDialog.dismiss();
            }
        }, 300L);
    }

    private void sendVote(String categoryKey, int level) {
        String userToken = getUserToken();
        if (userToken == null) {
            return;
        }
        this.ratingRepository.castVote(userToken, this.contentId, categoryKey, level).enqueue(new Callback<VoteResponse>() { // from class: com.stardima.ui.details.fragments.DetailsFragment.1
            @Override // retrofit2.Callback
            public void onResponse(Call<VoteResponse> call, Response<VoteResponse> response) {
                if (DetailsFragment.this.isAdded()) {
                    if (response.isSuccessful() && response.body() != null) {
                        Toast.makeText(DetailsFragment.this.requireContext(), response.body().message, 0).show();
                        DetailsFragment.this.ratingAdapter.submitList(response.body().updatedRatings);
                    } else {
                        Toast.makeText(DetailsFragment.this.requireContext(), ErrorMapper.getFriendlyError("فشل التصويت"), 0).show();
                    }
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<VoteResponse> call, Throwable t) {
                if (DetailsFragment.this.isAdded()) {
                    Toast.makeText(DetailsFragment.this.requireContext(), ErrorMapper.getFriendlyError(t), 0).show();
                }
            }
        });
    }

    private void checkLibraryStatusAndUpdateIcon() {
        FragmentDetailsBinding fragmentDetailsBinding;
        String userToken = getUserToken();
        if (userToken == null || (fragmentDetailsBinding = this.binding) == null) {
            return;
        }
        fragmentDetailsBinding.addicon.setImageResource(R.drawable.revde);
        this.libraryViewModel.checkLibrary(userToken, String.valueOf(this.contentId), new Callback<UserLibraryCheckResponse>() { // from class: com.stardima.ui.details.fragments.DetailsFragment.2
            @Override // retrofit2.Callback
            public void onResponse(Call<UserLibraryCheckResponse> call, Response<UserLibraryCheckResponse> response) {
                if (DetailsFragment.this.binding == null || !DetailsFragment.this.isAdded() || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                UserLibraryCheckResponse userLibraryCheckResponseBody = response.body();
                DetailsFragment.this.binding.addicon.setImageResource(userLibraryCheckResponseBody.isInLibrary() && userLibraryCheckResponseBody.getTypes() != null && !userLibraryCheckResponseBody.getTypes().isEmpty() ? R.drawable.check : R.drawable.revde);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<UserLibraryCheckResponse> call, Throwable t) {
                if (DetailsFragment.this.binding != null) {
                    DetailsFragment.this.binding.addicon.setImageResource(R.drawable.revde);
                }
            }
        });
    }

    private void fetchAndShowTmdbRating(String type, String tmdbId) {
        if (this.tmdbManager == null) {
            this.tmdbManager = new TmdbRatingManager();
        }
        this.tmdbManager.getRating(type, tmdbId, new TmdbRatingManager.TmdbCallback() { // from class: com.stardima.ui.details.fragments.DetailsFragment.3
            @Override // com.stardima.network.TmdbRatingManager.TmdbCallback
            public void onSuccess(double rating, int voteCount) {
                if (DetailsFragment.this.binding == null) {
                    return;
                }
                if (voteCount > 0) {
                    DetailsFragment.this.binding.ratingContainer.setVisibility(0);
                    DetailsFragment.this.binding.textTmdbRate.setText(String.format(Locale.ENGLISH, "%.1f", Double.valueOf(rating)));
                    DetailsFragment.this.binding.textVoteCount.setText(TmdbRatingManager.formatVotes(voteCount));
                    return;
                }
                DetailsFragment.this.binding.ratingContainer.setVisibility(8);
            }

            @Override // com.stardima.network.TmdbRatingManager.TmdbCallback
            public void onError(String message) {
                if (DetailsFragment.this.binding != null) {
                    DetailsFragment.this.binding.ratingContainer.setVisibility(8);
                }
            }
        });
    }

    private void displayReviewStats(ReviewStats stats) {
        FragmentDetailsBinding fragmentDetailsBinding;
        if (stats == null || (fragmentDetailsBinding = this.binding) == null) {
            return;
        }
        fragmentDetailsBinding.textFinalAvg.setText(String.format(Locale.ENGLISH, "%.1f", Float.valueOf(stats.average)));
        this.binding.textTotalVoters.setText(stats.totalVoters + " تصويت");
        updateRatingRow(this.binding.rowStory.getRoot(), "القصة", stats.story);
        updateRatingRow(this.binding.rowChars.getRoot(), "الشخصيات", stats.characters);
        updateRatingRow(this.binding.rowArt.getRoot(), "الرسم والتحريك", stats.animation);
        updateRatingRow(this.binding.rowSound.getRoot(), "الموسيقى والإنتاج", stats.sound);
    }

    private void updateRatingRow(View rowView, String labelTitle, float valueScore) {
        TextView textView = (TextView) rowView.findViewById(R.id.label);
        TextView textView2 = (TextView) rowView.findViewById(R.id.value);
        ProgressBar progressBar = (ProgressBar) rowView.findViewById(R.id.progress);
        if (textView != null) {
            textView.setText(labelTitle);
        }
        if (textView2 != null) {
            textView2.setText(String.format(Locale.ENGLISH, "%.1f", Float.valueOf(valueScore)));
        }
        if (progressBar != null) {
            progressBar.setProgress((int) (valueScore * 10.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRatingSheet() {
        if (this.ratingRepo == null) {
            this.ratingRepo = new RatingRepository(requireContext());
        }
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.iOSAlertDialog);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_rating);
        final Slider slider = (Slider) bottomSheetDialog.findViewById(R.id.seek_story);
        final Slider slider2 = (Slider) bottomSheetDialog.findViewById(R.id.seek_chars);
        final Slider slider3 = (Slider) bottomSheetDialog.findViewById(R.id.seek_art);
        final Slider slider4 = (Slider) bottomSheetDialog.findViewById(R.id.seek_sound);
        final TextView textView = (TextView) bottomSheetDialog.findViewById(R.id.val_story);
        final TextView textView2 = (TextView) bottomSheetDialog.findViewById(R.id.val_chars);
        final TextView textView3 = (TextView) bottomSheetDialog.findViewById(R.id.val_art);
        final TextView textView4 = (TextView) bottomSheetDialog.findViewById(R.id.val_sound);
        slider.addOnChangeListener(new Slider.OnChangeListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda7
            @Override // com.google.android.material.slider.Slider.OnChangeListener
            public final void onValueChange(Slider slider5, float f, boolean z) {
                textView.setText(((int) f) + "/10");
            }
        });
        slider2.addOnChangeListener(new Slider.OnChangeListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda8
            @Override // com.google.android.material.slider.Slider.OnChangeListener
            public final void onValueChange(Slider slider5, float f, boolean z) {
                textView2.setText(((int) f) + "/10");
            }
        });
        slider3.addOnChangeListener(new Slider.OnChangeListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda9
            @Override // com.google.android.material.slider.Slider.OnChangeListener
            public final void onValueChange(Slider slider5, float f, boolean z) {
                textView3.setText(((int) f) + "/10");
            }
        });
        slider4.addOnChangeListener(new Slider.OnChangeListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda10
            @Override // com.google.android.material.slider.Slider.OnChangeListener
            public final void onValueChange(Slider slider5, float f, boolean z) {
                textView4.setText(((int) f) + "/10");
            }
        });
        bottomSheetDialog.findViewById(R.id.btn_submit_rating).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1432xd580c371(slider, slider2, slider3, slider4, bottomSheetDialog, view);
            }
        });
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showRatingSheet$10$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1432xd580c371(Slider slider, Slider slider2, Slider slider3, Slider slider4, final BottomSheetDialog bottomSheetDialog, View view) {
        final String userToken = getUserToken();
        if (userToken == null) {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        } else {
            this.ratingRepo.submitReview(userToken, this.contentId, (int) slider.getValue(), (int) slider2.getValue(), (int) slider3.getValue(), (int) slider4.getValue(), null).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.ui.details.fragments.DetailsFragment.4
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (DetailsFragment.this.isAdded() && response.isSuccessful()) {
                        MyApp.getInstance().showCustomToast("تم التقييم بنجاح", R.drawable.check);
                        DetailsFragment.this.viewModel.fetchVideoDetails(DetailsFragment.this.contentId, userToken);
                    }
                    bottomSheetDialog.dismiss();
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    if (DetailsFragment.this.isAdded()) {
                        Toast.makeText(DetailsFragment.this.requireContext(), "خطأ في الاتصال", 0).show();
                    }
                }
            });
        }
    }

    private void observeData() {
        this.viewModel.getVideoData().observe(requireActivity(), new Observer() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1412xa9cd2df1((VideoDetailResponse) obj);
            }
        });
        this.viewModel.getEpisodeData().observe(requireActivity(), new Observer() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1413xed584bb2((EpisodeResponse) obj);
            }
        });
        this.commentViewModel.getCommentsData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1414x30e36973((CommentListResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeData$11$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1412xa9cd2df1(VideoDetailResponse videoDetailResponse) {
        FragmentDetailsBinding fragmentDetailsBinding = this.binding;
        if (fragmentDetailsBinding == null) {
            return;
        }
        if (videoDetailResponse != null) {
            fragmentDetailsBinding.progressBar.setVisibility(8);
            this.binding.contentScroll.setVisibility(0);
            setupUI(videoDetailResponse);
        } else {
            fragmentDetailsBinding.progressBar.setVisibility(8);
            Toast.makeText(requireContext(), ErrorMapper.getFriendlyError("Failed to load content details."), 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$observeData$12$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1413xed584bb2(EpisodeResponse episodeResponse) {
        FragmentDetailsBinding fragmentDetailsBinding = this.binding;
        if (fragmentDetailsBinding == null) {
            return;
        }
        fragmentDetailsBinding.progressBar.setVisibility(8);
        this.allEpisodesList.clear();
        if (episodeResponse == null || episodeResponse.getData() == null) {
            return;
        }
        this.allEpisodesList.addAll(episodeResponse.getData());
    }

    /* JADX INFO: renamed from: lambda$observeData$13$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1414x30e36973(CommentListResponse commentListResponse) {
        if (this.binding == null) {
            return;
        }
        if (commentListResponse != null && commentListResponse.isSuccess() && commentListResponse.getComments() != null && !commentListResponse.getComments().isEmpty()) {
            setupCommentPreview(commentListResponse.getComments());
        } else {
            this.binding.containerCommentsPreview.setVisibility(8);
        }
    }

    private void setupCommentPreview(List<Comment> comments) {
        this.binding.containerCommentsPreview.setVisibility(0);
        this.commentPreviewAdapter = new CommentPreviewAdapter(requireContext(), comments, new CommentPreviewAdapter.OnCommentClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda27
            @Override // com.stardima.adapters.CommentPreviewAdapter.OnCommentClickListener
            public final void onClick() {
                m1426x1c9c00d4();
            }
        });
        this.binding.rvCommentsPreview.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        this.binding.rvCommentsPreview.setAdapter(this.commentPreviewAdapter);
        this.binding.btnViewAllComments.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1427x60271e95(view);
            }
        });
        if (comments.size() > 1) {
            startAutoScroll();
        }
    }

    /* JADX INFO: renamed from: lambda$setupCommentPreview$14$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1426x1c9c00d4() {
        startActivity(CommentActivity.newIntent(requireContext(), String.valueOf(this.contentId)));
    }

    /* JADX INFO: renamed from: lambda$setupCommentPreview$15$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1427x60271e95(View view) {
        startActivity(CommentActivity.newIntent(requireContext(), String.valueOf(this.contentId)));
    }

    private void startAutoScroll() {
        Runnable runnable = new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment.5
            @Override // java.lang.Runnable
            public void run() {
                if (!DetailsFragment.this.isAdded() || DetailsFragment.this.binding == null) {
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) DetailsFragment.this.binding.rvCommentsPreview.getLayoutManager();
                if (linearLayoutManager != null) {
                    DetailsFragment.this.binding.rvCommentsPreview.smoothScrollToPosition(linearLayoutManager.findFirstVisibleItemPosition() + 1);
                }
                DetailsFragment.this.autoScrollHandler.postDelayed(this, 1000L);
            }
        };
        this.autoScrollRunnable = runnable;
        this.autoScrollHandler.postDelayed(runnable, 1000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.autoScrollHandler.removeCallbacks(this.autoScrollRunnable);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CommentPreviewAdapter commentPreviewAdapter = this.commentPreviewAdapter;
        if (commentPreviewAdapter == null || commentPreviewAdapter.getItemCount() <= 1) {
            return;
        }
        startAutoScroll();
    }

    private void setupUI(VideoDetailResponse content) {
        if (this.binding == null) {
            return;
        }
        bindStaticContent(content);
        setupActionButtons(content);
        setupContentRatings(content);
        displayReviewStats(content.getReviewStats());
        fetchAndShowTmdbRating(content.getType(), String.valueOf(content.getTmdbid()));
        if (content.getRecommendations() != null && !content.getRecommendations().isEmpty()) {
            this.binding.similarContentRv.setAdapter(new VideoAdapter(requireContext(), content.getRecommendations(), new VideoAdapter.OnVideoClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda5
                @Override // com.stardima.adapters.VideoAdapter.OnVideoClickListener
                public final void onVideoClick(video videoVar) {
                    m1430xb361132b(videoVar);
                }
            }));
            this.binding.similarContentRv.setItemViewCacheSize(20);
        }
        Glide.with(this).load(content.getPosterUrl()).into(this.binding.imageContentPoster2);
        this.binding.textContentTitle2.setText(content.getTitle());
        this.binding.buttonClose2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1431xf6ec30ec(view);
            }
        });
        initScrollBehavior();
    }

    /* JADX INFO: renamed from: lambda$setupUI$16$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1430xb361132b(video videoVar) {
        Intent intent = new Intent(requireContext(), (Class<?>) HolderActivity.class);
        intent.putExtra("content_id", videoVar.getVideoId());
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$setupUI$17$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1431xf6ec30ec(View view) {
        requireActivity().finish();
    }

    private void bindStaticContent(VideoDetailResponse content) {
        this.binding.buttonClose.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1406xea543b70(view);
            }
        });
        Glide.with(requireContext()).load(content.getBackgroundUrl()).placeholder(R.color.shimmer_background).into(this.binding.imageContentThumbnail);
        Glide.with(requireContext()).load(content.getPosterUrl()).placeholder(R.color.shimmer_background).into(this.binding.imageContentPoster);
        this.binding.textTitle.setText(content.getTitle());
        this.binding.textYear.setText(content.getYear());
        this.binding.btnRateNow.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1407x2ddf5931(view);
            }
        });
        int recommendations_count = content.getRecommendations_count();
        this.binding.tawsiatext.setText(recommendations_count == 0 ? "لا توصيات" : recommendations_count + " توصية");
        checktawsia(String.valueOf(content.getId()));
        HolderActivity holderActivity = (HolderActivity) requireActivity();
        if ("series".equals(content.getType())) {
            this.binding.textStatus.setVisibility(0);
            this.binding.textStatus.setText(content.getStatusText());
            this.binding.textType.setText("مسلسل");
            holderActivity.changeTxt("حلقات");
            this.binding.dotprentvv.setVisibility(0);
            this.binding.textParent.setVisibility(0);
            this.binding.textParent.setText(content.getVideoParent());
        } else {
            this.binding.textStatus.setText(content.getVideoQuality());
            this.binding.textType.setText("فيلم");
            holderActivity.changeTxt("فيلم");
            this.binding.textParent.setVisibility(8);
            this.binding.dotprentvv.setVisibility(8);
        }
        this.binding.buttonDownload.setVisibility(8);
        this.tagAdapter = new TagAdapter();
        this.binding.tagsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        this.binding.tagsRecyclerView.setAdapter(this.tagAdapter);
        String tags = content.getTags();
        ArrayList arrayList = new ArrayList();
        if (tags != null && !tags.trim().isEmpty()) {
            for (String str : tags.split(",")) {
                if (!str.trim().isEmpty()) {
                    arrayList.add(str.trim());
                }
            }
        } else {
            arrayList.add("لا توجد وسوم");
        }
        this.tagAdapter.submitList(arrayList);
        this.binding.textDescription.setText(content.getDescription());
        makeTextViewResizable(this.binding.textDescription, 4, false);
        List<category> categories = content.getCategories();
        if (categories != null && !categories.isEmpty()) {
            this.binding.categoriesRecyclerView.setVisibility(0);
            this.categoryAdapter.setCategories(categories);
        } else {
            this.binding.categoriesRecyclerView.setVisibility(8);
        }
        this.binding.readMore.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1408xfbd3e7c7(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$bindStaticContent$18$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1406xea543b70(View view) {
        requireActivity().finish();
    }

    /* JADX INFO: renamed from: lambda$bindStaticContent$19$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1407x2ddf5931(View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                showRatingSheet();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$bindStaticContent$20$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1408xfbd3e7c7(View view) {
        this.isDescriptionExpanded = !this.isDescriptionExpanded;
        this.binding.textDescription.setMaxLines(this.isDescriptionExpanded ? Integer.MAX_VALUE : 4);
        this.binding.readMore.setText(this.isDescriptionExpanded ? "قراءة أقل" : "قراءة المزيد");
    }

    private void setupActionButtons(final VideoDetailResponse content) {
        this.binding.buttonDownload.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1416x929ba22e(content, view);
            }
        });
        this.binding.buttonAlert.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1417xd626bfef(view);
            }
        });
        this.binding.buttonLibrary.setVisibility(getUserToken() != null ? 0 : 8);
        this.binding.buttonLibrary.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1420xa0c81932(view);
            }
        });
        this.binding.buttontawsia.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1422x27de54b4(content, view);
            }
        });
        this.binding.commentbtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1424xaef49036(content, view);
            }
        });
        this.binding.sharwbtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1425x7ce91ecc(content, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$21$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1416x929ba22e(VideoDetailResponse videoDetailResponse, View view) {
        onDownloadClicked(videoDetailResponse);
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$22$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1417xd626bfef(View view) {
        showReportBottomSheet(this.contentId);
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$25$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1420xa0c81932(View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                m1419x5d3cfb71();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$23$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1418x19b1ddb0(boolean z) {
        checkLibraryStatusAndUpdateIcon();
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$24$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1419x5d3cfb71() {
        new AddToMyListManager(requireActivity(), new AddToMyListManager.OnListToggleListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda18
            @Override // com.stardima.ui.more.library.AddToMyListManager.OnListToggleListener
            public final void onListStatusChanged(boolean z) {
                m1418x19b1ddb0(z);
            }
        }).show(String.valueOf(this.contentId));
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$26$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1421xe45336f3(VideoDetailResponse videoDetailResponse) {
        toggletawsia(String.valueOf(videoDetailResponse.getId()));
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$27$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1422x27de54b4(final VideoDetailResponse videoDetailResponse, View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                m1421xe45336f3(videoDetailResponse);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$28$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1423x6b697275(VideoDetailResponse videoDetailResponse) {
        startActivity(CommentActivity.newIntent(requireContext(), String.valueOf(videoDetailResponse.getId())));
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$29$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1424xaef49036(final VideoDetailResponse videoDetailResponse, View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                m1423x6b697275(videoDetailResponse);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$30$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1425x7ce91ecc(VideoDetailResponse videoDetailResponse, View view) {
        Share(String.valueOf(videoDetailResponse.getId()), videoDetailResponse.getType());
    }

    private void onPlayClicked(VideoDetailResponse content) {
        StringBuilder sbAppend;
        String str;
        String string;
        if ("series".equalsIgnoreCase(content.getType())) {
            Intent intent = new Intent(requireContext(), (Class<?>) EpisodesActivity.class);
            intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, content.getId());
            intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, content.getTitle());
            intent.putExtra("series_image", content.getBackgroundUrl());
            intent.putExtra("series_year", content.getYear());
            intent.putExtra("video_detail_response", content);
            int size = content.getSeasons() != null ? content.getSeasons().size() : 1;
            if (size == 1) {
                string = "موسم واحد";
            } else if (size == 2) {
                string = "موسمان";
            } else {
                if (size <= 10) {
                    sbAppend = new StringBuilder().append(size);
                    str = " مواسم";
                } else {
                    sbAppend = new StringBuilder().append(size);
                    str = " موسماً";
                }
                string = sbAppend.append(str).toString();
            }
            intent.putExtra("series_seasons", string);
            intent.putExtra("series_status", content.getVideoParent());
            startActivity(intent);
            return;
        }
        if ("movie".equalsIgnoreCase(content.getType())) {
            if (content.getServers() == null || content.getServers().isEmpty()) {
                Toast.makeText(requireContext(), "لا توجد سيرفرات متاحة لهذا الفيلم", 0).show();
                return;
            }
            Episode episode = new Episode();
            episode.setId(content.getId());
            episode.setTitle(content.getTitle());
            episode.setServers(content.getServers());
            episode.setSeason_number("1");
            episode.setEpisodeNumber(1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(episode);
            Intent intent2 = new Intent(requireContext(), (Class<?>) SingleEpisodeActivity.class);
            intent2.putExtra("episodes_list", arrayList);
            intent2.putExtra(SingleEpisodeActivity.EXTRA_INITIAL_POSITION, 0);
            intent2.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, content.getTitle());
            intent2.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, content.getId());
            intent2.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, content.getType());
            intent2.putExtra("video_detail_response", content);
            startActivity(intent2);
            return;
        }
        Toast.makeText(requireContext(), "نوع المحتوى غير مدعوم", 0).show();
    }

    private void onDownloadClicked(VideoDetailResponse content) {
        Episode episodeFindEpisodeById;
        if (!canDownloadToday()) {
            showDailyLimitDialog();
            return;
        }
        ContinueVIDEOResponse value = this.homeViewModel.getcontinueVideoData().getValue();
        if (getUserToken() != null && value != null && "episode".equalsIgnoreCase(value.getType()) && (episodeFindEpisodeById = findEpisodeById(value.getInfo().getEpisodeId())) != null) {
            Toast.makeText(requireContext(), "سيتم تحميل آخر حلقة شاهدتها", 0).show();
            initiateDownloadProcess(episodeFindEpisodeById, content);
            return;
        }
        if ("series".equalsIgnoreCase(content.getType())) {
            List<Episode> list = this.allEpisodesList;
            Episode episode = (list == null || list.isEmpty()) ? null : this.allEpisodesList.get(0);
            if (episode != null) {
                initiateDownloadProcess(episode, content);
                return;
            } else {
                Toast.makeText(requireContext(), ErrorMapper.getFriendlyError("لا توجد حلقات متاحة للتحميل."), 0).show();
                return;
            }
        }
        if (content.getServers() != null && !content.getServers().isEmpty()) {
            Episode episode2 = new Episode();
            episode2.setServers(content.getServers());
            initiateDownloadProcess(episode2, content);
            return;
        }
        Toast.makeText(requireContext(), ErrorMapper.getFriendlyError("لا توجد روابط تحميل متاحة."), 0).show();
    }

    private Episode findEpisodeById(int episodeId) {
        List<Episode> list = this.allEpisodesList;
        if (list == null) {
            return null;
        }
        for (Episode episode : list) {
            if (episode.getId() == episodeId) {
                return episode;
            }
        }
        return null;
    }

    private void initiateDownloadProcess(Episode episode, VideoDetailResponse content) {
        if (!canDownloadToday()) {
            showDailyLimitDialog();
        } else {
            if (checkAndRequestDownloadPermissions()) {
                startMovieDownload(episode, content);
                return;
            }
            this.pendingEpisodeDownload = episode;
            this.pendingContentDownload = content;
            Toast.makeText(requireContext(), ErrorMapper.getFriendlyError("Storage permission is required to download files."), 1).show();
        }
    }

    private void startMovieDownload(Episode movieAsEpisode, final VideoDetailResponse content) {
        if (movieAsEpisode.getServers() == null || movieAsEpisode.getServers().isEmpty()) {
            Toast.makeText(requireContext(), ErrorMapper.getFriendlyError("لا يوجد رابط تحميل."), 0).show();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Server server : movieAsEpisode.getServers()) {
            if ("backup".equalsIgnoreCase(server.getType())) {
                arrayList.add(server);
            }
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(requireContext(), ErrorMapper.getFriendlyError("لا يوجد روابط تحميل متاحة."), 0).show();
        } else {
            new ServerSelectionBottomSheet(requireContext(), arrayList).show(new ServerSelectionBottomSheet.OnServerSelectedListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda29
                @Override // com.stardima.ui.tools.ServerSelectionBottomSheet.OnServerSelectedListener
                public final void onServerSelected(String str) {
                    m1435x158457e5(content, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$startMovieDownload$31$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1435x158457e5(VideoDetailResponse videoDetailResponse, String str) {
        incrementDownloadCount();
        DownloadManage.getInstance(requireContext()).startMovieDownload(str, new HashMap(), videoDetailResponse);
    }

    private boolean checkAndRequestDownloadPermissions() {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.POST_NOTIFICATIONS") != 0) {
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.READ_MEDIA_VIDEO") != 0) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
        } else if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        ActivityCompat.requestPermissions(requireActivity(), (String[]) arrayList.toArray(new String[0]), 101);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Episode episode;
        VideoDetailResponse videoDetailResponse;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
            boolean z = true;
            for (int i : grantResults) {
                if (i != 0) {
                    z = false;
                }
            }
            if (z && (episode = this.pendingEpisodeDownload) != null && (videoDetailResponse = this.pendingContentDownload) != null) {
                initiateDownloadProcess(episode, videoDetailResponse);
            } else if (!z) {
                Toast.makeText(requireContext(), "Permission denied. Cannot download file.", 0).show();
            }
            this.pendingEpisodeDownload = null;
            this.pendingContentDownload = null;
        }
    }

    private void showReportBottomSheet(final long contentId) {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_report);
        final EditText editText = (EditText) bottomSheetDialog.findViewById(R.id.editTextReport);
        Button button = (Button) bottomSheetDialog.findViewById(R.id.buttonSendReport);
        if (button != null && editText != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda23
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1433xb4ce9c93(editText, contentId, bottomSheetDialog, view);
                }
            });
        }
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showReportBottomSheet$32$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1433xb4ce9c93(EditText editText, long j, BottomSheetDialog bottomSheetDialog, View view) {
        String strTrim = editText.getText().toString().trim();
        if (strTrim.isEmpty()) {
            Toast.makeText(requireContext(), "الرجاء كتابة تقرير", 0).show();
        } else if (strTrim.length() < 10) {
            Toast.makeText(requireContext(), "الرسالة قصيرة جدا", 0).show();
        } else {
            sendReport(j, strTrim);
            bottomSheetDialog.dismiss();
        }
    }

    private void sendReport(long contentId, String text) {
        String string = this.sm.getString(CryptoManager.decrypt("NSnlvMKnlLnPiluJsxZEKg=="), null);
        String string2 = this.sm.getString(CryptoManager.decrypt("q644PtQHiJKrg/2aeXNn3Q=="), null);
        String userToken = getUserToken();
        if (string == null || string2 == null || userToken == null) {
            requireActivity().runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    m1415xad3591e1();
                }
            });
            return;
        }
        this.client.newCall(new Request.Builder().url(string + "/api/reports").addHeader("X-API-KEY", string2).addHeader("Authorization", "Bearer " + userToken).post(RequestBody.create("{\"video_id\":" + contentId + ",\"report_text\":\"" + text + "\"}", MediaType.get("application/json; charset=utf-8"))).build()).enqueue(new AnonymousClass6());
    }

    /* JADX INFO: renamed from: lambda$sendReport$33$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1415xad3591e1() {
        Toast.makeText(requireContext(), "سجل الدخول اولا.", 0).show();
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.fragments.DetailsFragment$6, reason: invalid class name */
    class AnonymousClass6 implements okhttp3.Callback {
        AnonymousClass6() {
        }

        /* JADX INFO: renamed from: lambda$onFailure$0$com-stardima-ui-details-fragments-DetailsFragment$6, reason: not valid java name */
        /* synthetic */ void m1436xe45658c2() {
            Toast.makeText(DetailsFragment.this.requireContext(), "Failed to send report.", 0).show();
        }

        @Override // okhttp3.Callback
        public void onFailure(okhttp3.Call call, IOException e) {
            if (DetailsFragment.this.isAdded()) {
                DetailsFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$6$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1436xe45658c2();
                    }
                });
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(okhttp3.Call call, okhttp3.Response response) {
            if (!response.isSuccessful() && DetailsFragment.this.isAdded()) {
                DetailsFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$6$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1437x523f4332();
                    }
                });
            }
            response.close();
        }

        /* JADX INFO: renamed from: lambda$onResponse$1$com-stardima-ui-details-fragments-DetailsFragment$6, reason: not valid java name */
        /* synthetic */ void m1437x523f4332() {
            Toast.makeText(DetailsFragment.this.requireContext(), "Error sending report.", 0).show();
        }
    }

    private void toggletawsia(final String id) {
        String userToken = getUserToken();
        if (userToken == null) {
            return;
        }
        this.libraryViewModel.toggletawsia(userToken, id, new Callback<ToggleResponse>() { // from class: com.stardima.ui.details.fragments.DetailsFragment.7
            @Override // retrofit2.Callback
            public void onFailure(Call<ToggleResponse> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ToggleResponse> call, Response<ToggleResponse> response) {
                if (!DetailsFragment.this.isAdded() || DetailsFragment.this.binding == null || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                if ("removed".equals(response.body().getStatus())) {
                    MyApp.getInstance().showCustomToast("تم إزالة التوصية", R.drawable.star);
                } else {
                    MyApp.getInstance().showCustomToast("تم التوصية", R.drawable.starfill);
                }
                DetailsFragment.this.checktawsia(id);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checktawsia(String id) {
        String userToken = getUserToken();
        if (userToken == null) {
            return;
        }
        this.libraryViewModel.checkRecommendation(userToken, id, new Callback<recommendationsResponse>() { // from class: com.stardima.ui.details.fragments.DetailsFragment.8
            @Override // retrofit2.Callback
            public void onFailure(Call<recommendationsResponse> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<recommendationsResponse> call, Response<recommendationsResponse> response) {
                if (!DetailsFragment.this.isAdded() || DetailsFragment.this.binding == null || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                recommendationsResponse recommendationsresponseBody = response.body();
                int total_recommendations = recommendationsresponseBody.getTotal_recommendations();
                DetailsFragment.this.binding.tawsiatext.setText(total_recommendations == 0 ? "لا توصيات" : total_recommendations + " توصية");
                DetailsFragment.this.binding.votedicon.setImageResource(recommendationsresponseBody.isIs_recommended() ? R.drawable.tawsiafill : R.drawable.tawsia);
            }
        });
    }

    private void Share(String id, String type) {
        String string = this.sm.getString(CryptoManager.decrypt("h1KA0az1PBvldUhTbAtL6Q=="), "https://jcartoon.top");
        String str = string + (string.endsWith("/") ? "" : "/") + type + "/" + id;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.TEXT", "شاهد هذا العمل الرائع على ستارديما :\n" + str);
        startActivity(Intent.createChooser(intent, "مشاركة عبر"));
    }

    private String getUserToken() {
        return this.sm.getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    private void requireAuth(Runnable action) {
        if (getUserToken() != null) {
            action.run();
        } else {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        }
    }

    public void makeTextViewResizable(final TextView tv, final int maxLines, final boolean isExpanded) {
        if (tv == null) {
            return;
        }
        if (tv.getTag() == null) {
            tv.setTag(tv.getText());
        }
        tv.post(new Runnable() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda37
            @Override // java.lang.Runnable
            public final void run() {
                m1411xf822e6ad(tv, maxLines, isExpanded);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$makeTextViewResizable$34$com-stardima-ui-details-fragments-DetailsFragment, reason: not valid java name */
    /* synthetic */ void m1411xf822e6ad(final TextView textView, final int i, final boolean z) {
        String str;
        if (this.binding == null) {
            return;
        }
        if (textView.getLineCount() > i || z) {
            String string = textView.getTag().toString();
            String str2 = z ? "أقل" : "المزيد";
            if (z) {
                str = string + " ..." + str2;
            } else {
                str = string.substring(0, textView.getLayout().getLineEnd(i - 1) - (str2.length() + 4)) + "... " + str2;
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ClickableSpan() { // from class: com.stardima.ui.details.fragments.DetailsFragment.9
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    DetailsFragment.this.makeTextViewResizable(textView, i, !z);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setColor(DetailsFragment.this.getResources().getColor(R.color.brand_red));
                    ds.setUnderlineText(false);
                }
            }, str.length() - str2.length(), str.length(), 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private boolean canDownloadToday() {
        String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        if (!str.equals(this.sm.getString("last_date", ""))) {
            this.sm.putString("last_date", str);
            this.sm.putInt("download_count", 0);
        }
        return this.sm.getInt("download_count", 0) < this.sm.getInt(CryptoManager.decrypt("bmGrpPg2H0xxAlCL4VrStMt7FxJ+GQy2dK2mpRpcHxI="), 30);
    }

    private void incrementDownloadCount() {
        this.sm.putInt("download_count", this.sm.getInt("download_count", 0) + 1);
    }

    private void showDailyLimitDialog() {
        new AlertDialog.Builder(requireContext()).setTitle("حد التحميل اليومي").setMessage("لقد وصلت إلى الحد الأقصى للتحميلات اليوم (" + this.sm.getInt(CryptoManager.decrypt("bmGrpPg2H0xxAlCL4VrStMt7FxJ+GQy2dK2mpRpcHxI="), 30) + "). جرب غداً.").setPositiveButton("موافق", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.fragments.DetailsFragment$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.autoScrollHandler.removeCallbacks(this.autoScrollRunnable);
        List<Episode> list = this.allEpisodesList;
        if (list != null) {
            list.clear();
        }
        this.pendingEpisodeDownload = null;
        this.pendingContentDownload = null;
        FragmentDetailsBinding fragmentDetailsBinding = this.binding;
        if (fragmentDetailsBinding != null) {
            if (fragmentDetailsBinding.categoriesRecyclerView != null) {
                this.binding.categoriesRecyclerView.setAdapter(null);
            }
            if (this.binding.rvContentRatings != null) {
                this.binding.rvContentRatings.setAdapter(null);
            }
            if (this.binding.similarContentRv != null) {
                this.binding.similarContentRv.setAdapter(null);
            }
            if (this.binding.tagsRecyclerView != null) {
                this.binding.tagsRecyclerView.setAdapter(null);
            }
            if (this.binding.rvCommentsPreview != null) {
                this.binding.rvCommentsPreview.setAdapter(null);
            }
        }
        this.categoryAdapter = null;
        this.ratingAdapter = null;
        this.tagAdapter = null;
        this.commentPreviewAdapter = null;
        this.binding = null;
    }
}
