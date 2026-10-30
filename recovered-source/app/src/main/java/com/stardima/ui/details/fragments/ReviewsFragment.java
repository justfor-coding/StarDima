package com.stardima.ui.details.fragments;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.adapters.ReviewAdapter;
import com.stardima.databinding.FragmentReviewsBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Review;
import com.stardima.response.ToggleResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.details.ContentViewModel;
import com.stardima.ui.details.HolderActivity;
import com.stardima.ui.tools.IOSDialog;
import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewsFragment extends Fragment {
    public static final String ARG_CONTENT_ID = "content_id";
    private ReviewAdapter adapter;
    private FragmentReviewsBinding binding;
    private int contentId;
    private ContentViewModel contentViewModel;
    private ReviewsViewModel reviewsViewModel;
    private SecureSettingsManager sm;

    public static ReviewsFragment newInstance(int contentId) {
        ReviewsFragment reviewsFragment = new ReviewsFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("content_id", contentId);
        reviewsFragment.setArguments(bundle);
        return reviewsFragment;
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
        FragmentReviewsBinding fragmentReviewsBindingInflate = FragmentReviewsBinding.inflate(inflater, container, false);
        this.binding = fragmentReviewsBindingInflate;
        return fragmentReviewsBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewModels();
        setupRecyclerView();
        handleSafeAreas();
        initScrollBehavior();
        this.contentViewModel.getVideoData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1473xaff6d382((VideoDetailResponse) obj);
            }
        });
        this.reviewsViewModel.getReviewsList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                updateList((List) obj);
            }
        });
        this.reviewsViewModel.getLoading().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1474xf381f143((Boolean) obj);
            }
        });
        this.contentViewModel.fetchVideoDetails(this.contentId, getUserToken());
        this.reviewsViewModel.fetchReviews(getUserToken(), this.contentId, 1);
        this.binding.btnAddReviewContainer.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return m1475x370d0f04(view2, motionEvent);
            }
        });
        this.binding.buttonAddSticky.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1476x7a982cc5(view2);
            }
        });
        this.binding.btnAddReviewContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1477xbe234a86(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1473xaff6d382(VideoDetailResponse videoDetailResponse) {
        FragmentReviewsBinding fragmentReviewsBinding;
        if (videoDetailResponse == null || (fragmentReviewsBinding = this.binding) == null) {
            return;
        }
        fragmentReviewsBinding.textTitle.setText(videoDetailResponse.getTitle());
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1474xf381f143(Boolean bool) {
        FragmentReviewsBinding fragmentReviewsBinding = this.binding;
        if (fragmentReviewsBinding != null) {
            fragmentReviewsBinding.progressBar.setVisibility(bool.booleanValue() ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ boolean m1475x370d0f04(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.binding.btnSurfaceAdd.setTranslationY(8.0f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        this.binding.btnSurfaceAdd.setTranslationY(0.0f);
        return false;
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$3$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1476x7a982cc5(View view) {
        checkAuthAndShowDialog();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$4$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1477xbe234a86(View view) {
        checkAuthAndShowDialog();
    }

    private void checkAuthAndShowDialog() {
        if (getUserToken() == null) {
            startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        } else {
            showAddReviewDialog();
        }
    }

    private void initViewModels() {
        this.contentViewModel = (ContentViewModel) new ViewModelProvider(requireActivity()).get(ContentViewModel.class);
        this.reviewsViewModel = (ReviewsViewModel) new ViewModelProvider(this).get(ReviewsViewModel.class);
    }

    private void setupRecyclerView() {
        this.adapter = new ReviewAdapter(new AnonymousClass1(), this.sm.getInt(FirebaseAuthManager.USER_ID, -1), "admin".equals(this.sm.getString("user_type", "")));
        this.binding.reviewsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.binding.reviewsRecyclerView.setHasFixedSize(true);
        this.binding.reviewsRecyclerView.setItemViewCacheSize(20);
        this.binding.reviewsRecyclerView.setAdapter(this.adapter);
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.fragments.ReviewsFragment$1, reason: invalid class name */
    class AnonymousClass1 implements ReviewAdapter.OnReviewActionListener {
        AnonymousClass1() {
        }

        @Override // com.stardima.adapters.ReviewAdapter.OnReviewActionListener
        public void onLikeClick(final Review review, final int position) {
            if (ReviewsFragment.this.getUserToken() == null) {
                return;
            }
            ReviewsFragment.this.reviewsViewModel.getRepo().likeReview(ReviewsFragment.this.getUserToken(), review.id).enqueue(new Callback<ToggleResponse>() { // from class: com.stardima.ui.details.fragments.ReviewsFragment.1.1
                @Override // retrofit2.Callback
                public void onFailure(Call<ToggleResponse> call, Throwable t) {
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<ToggleResponse> call, Response<ToggleResponse> response) {
                    if (ReviewsFragment.this.isAdded() && response.isSuccessful() && response.body() != null) {
                        review.isLikedByAuth = "added".equals(response.body().getStatus());
                        review.likesCount = response.body().getLikesCount();
                        ReviewsFragment.this.adapter.notifyItemChanged(position);
                    }
                }
            });
        }

        @Override // com.stardima.adapters.ReviewAdapter.OnReviewActionListener
        public void onDeleteClick(final Review review, final int position) {
            final String userToken = ReviewsFragment.this.getUserToken();
            if (userToken == null) {
                return;
            }
            new IOSDialog.Builder(ReviewsFragment.this.requireContext()).setTitle("حذف المراجعة").setMessage("هل أنت متأكد من رغبتك في حذف هذه المراجعة نهائياً؟").setCancelable(true).setPositiveButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1479x1300c229(review, position, userToken, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$1$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }

        /* JADX INFO: renamed from: lambda$onDeleteClick$0$com-stardima-ui-details-fragments-ReviewsFragment$1, reason: not valid java name */
        /* synthetic */ void m1479x1300c229(Review review, int i, String str, DialogInterface dialogInterface, int i2) {
            ReviewsFragment.this.performDelete(review, i, str);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performDelete(Review review, final int position, String token) {
        this.binding.progressBar.setVisibility(0);
        this.reviewsViewModel.getRepo().deleteReview(token, review.id).enqueue(new Callback<Void>() { // from class: com.stardima.ui.details.fragments.ReviewsFragment.2
            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!ReviewsFragment.this.isAdded() || ReviewsFragment.this.binding == null) {
                    return;
                }
                ReviewsFragment.this.binding.progressBar.setVisibility(8);
                if (response.isSuccessful()) {
                    Toast.makeText(ReviewsFragment.this.requireContext(), "تم الحذف بنجاح", 0).show();
                    List<Review> value = ReviewsFragment.this.reviewsViewModel.getReviewsList().getValue();
                    if (value != null) {
                        value.remove(position);
                        ReviewsFragment.this.adapter.notifyItemRemoved(position);
                        ReviewsFragment.this.adapter.notifyItemRangeChanged(position, value.size());
                        return;
                    }
                    return;
                }
                if (response.code() == 403) {
                    Toast.makeText(ReviewsFragment.this.requireContext(), "لا تملك صلاحية حذف هذه المراجعة", 0).show();
                } else {
                    Toast.makeText(ReviewsFragment.this.requireContext(), "فشل الحذف، حاول مجدداً", 0).show();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable t) {
                if (!ReviewsFragment.this.isAdded() || ReviewsFragment.this.binding == null) {
                    return;
                }
                ReviewsFragment.this.binding.progressBar.setVisibility(8);
                Toast.makeText(ReviewsFragment.this.requireContext(), "خطأ في الاتصال", 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<Review> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return;
        }
        this.adapter.submitList(reviews);
    }

    private void showAddReviewDialog() {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.iOSAlertDialog);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_add_review);
        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().setSoftInputMode(16);
        }
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ReviewsFragment.lambda$showAddReviewDialog$5(dialogInterface);
            }
        });
        final EditText editText = (EditText) bottomSheetDialog.findViewById(R.id.et_review_title);
        final EditText editText2 = (EditText) bottomSheetDialog.findViewById(R.id.et_review_body);
        final SeekBar seekBar = (SeekBar) bottomSheetDialog.findViewById(R.id.seek_rating);
        final TextView textView = (TextView) bottomSheetDialog.findViewById(R.id.tv_rating_val);
        final TextView textView2 = (TextView) bottomSheetDialog.findViewById(R.id.tv_error_message);
        final SwitchCompat switchCompat = (SwitchCompat) bottomSheetDialog.findViewById(R.id.switch_spoiler);
        final View viewFindViewById = bottomSheetDialog.findViewById(R.id.btn_submit);
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment.3
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar s) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar s) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar s, int p, boolean f) {
                    TextView textView3 = textView;
                    if (p == 0) {
                        p = 1;
                    }
                    textView3.setText(String.valueOf(p));
                }
            });
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1478x1ff6d3e8(textView2, seekBar, editText, editText2, switchCompat, viewFindViewById, bottomSheetDialog, view);
            }
        });
        bottomSheetDialog.show();
    }

    static /* synthetic */ void lambda$showAddReviewDialog$5(DialogInterface dialogInterface) {
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    /* JADX INFO: renamed from: lambda$showAddReviewDialog$6$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1478x1ff6d3e8(final TextView textView, SeekBar seekBar, EditText editText, EditText editText2, SwitchCompat switchCompat, final View view, final BottomSheetDialog bottomSheetDialog, View view2) {
        textView.setVisibility(8);
        int progress = seekBar.getProgress() < 1 ? 1 : seekBar.getProgress();
        String strTrim = editText.getText().toString().trim();
        String strTrim2 = editText2.getText().toString().trim();
        boolean z = switchCompat != null && switchCompat.isChecked();
        if (strTrim2.isEmpty()) {
            showInputError(textView, "يرجى كتابة نص المراجعة");
            return;
        }
        if (strTrim2.length() < 10) {
            showInputError(textView, "نص المراجعة قصير جداً");
        } else if (strTrim2.length() > 2000) {
            showInputError(textView, "نص المراجعة طويل جداً");
        } else {
            view.setEnabled(false);
            this.reviewsViewModel.getRepo().addReview(getUserToken(), this.contentId, progress, strTrim, strTrim2, z).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.ui.details.fragments.ReviewsFragment.4
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (ReviewsFragment.this.isAdded() && response.isSuccessful()) {
                        MyApp.getInstance().showCustomToast("تم النشر بنجاح", R.drawable.check);
                        ReviewsFragment.this.reviewsViewModel.fetchReviews(ReviewsFragment.this.getUserToken(), ReviewsFragment.this.contentId, 1);
                        bottomSheetDialog.dismiss();
                    } else {
                        view.setEnabled(true);
                        ReviewsFragment.this.showInputError(textView, "فشل النشر، يرجى التحقق من البيانات");
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    view.setEnabled(true);
                    ReviewsFragment.this.showInputError(textView, "خطأ في الاتصال بالخادم");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInputError(TextView tvError, String message) {
        if (tvError == null) {
            return;
        }
        tvError.setText(message);
        tvError.setVisibility(0);
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1469xe2362a16(view, windowInsetsCompat);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topInfoArea, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1470x25c147d7(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$7$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1469xe2362a16(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        view.getLayoutParams().height = insets.top + iApplyDimension;
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$8$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1470x25c147d7(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top + ((int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics())), view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    private void initScrollBehavior() {
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics());
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda8
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1472xc723f530(iApplyDimension, nestedScrollView, i, i2, i3, i4);
            }
        });
        this.binding.buttonAddSticky.setScaleX(0.0f);
        this.binding.buttonAddSticky.setScaleY(0.0f);
        this.binding.buttonClose2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.fragments.ReviewsFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1471xaade9506(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$9$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1472xc723f530(int i, NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        if (this.binding == null) {
            return;
        }
        float fMin = Math.min(1.0f, i3 / i);
        this.binding.topheader.setAlpha(fMin);
        if (fMin > 0.8f) {
            this.binding.buttonAddSticky.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
        } else {
            this.binding.buttonAddSticky.animate().scaleX(0.0f).scaleY(0.0f).setDuration(200L).start();
        }
        if (getActivity() instanceof HolderActivity) {
            HolderActivity holderActivity = (HolderActivity) getActivity();
            if (i3 > i5 && i3 > 100) {
                holderActivity.setBottomToggleVisible(false);
            } else if (i3 < i5) {
                holderActivity.setBottomToggleVisible(true);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$initScrollBehavior$10$com-stardima-ui-details-fragments-ReviewsFragment, reason: not valid java name */
    /* synthetic */ void m1471xaade9506(View view) {
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUserToken() {
        return this.sm.getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        FragmentReviewsBinding fragmentReviewsBinding = this.binding;
        if (fragmentReviewsBinding != null && fragmentReviewsBinding.reviewsRecyclerView != null) {
            this.binding.reviewsRecyclerView.setAdapter(null);
        }
        this.adapter = null;
        this.binding = null;
    }
}
