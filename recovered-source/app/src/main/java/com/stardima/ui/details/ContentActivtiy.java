package com.stardima.ui.details;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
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
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.MainActivity;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.adapters.CategoryTagAdapter;
import com.stardima.adapters.ContentRatingAdapter;
import com.stardima.adapters.TagAdapter;
import com.stardima.adapters.VideoAdapter;
import com.stardima.databinding.ActivityContentActivtiyBinding;
import com.stardima.managers.DownloadManage;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.ContentRatingItem;
import com.stardima.models.Episode;
import com.stardima.models.Season;
import com.stardima.models.Server;
import com.stardima.models.category;
import com.stardima.models.video;
import com.stardima.network.TmdbRatingManager;
import com.stardima.repository.ContentRatingRepository;
import com.stardima.response.ContinueVIDEOResponse;
import com.stardima.response.EpisodeResponse;
import com.stardima.response.ToggleResponse;
import com.stardima.response.UserLibraryCheckResponse;
import com.stardima.response.VideoDetailResponse;
import com.stardima.response.VoteResponse;
import com.stardima.response.recommendationsResponse;
import com.stardima.ui.auth.LoginActivity;
import com.stardima.ui.details.Episodes.EpisodesActivity;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.details.comment.CommentActivity;
import com.stardima.ui.home.HomeViewModel;
import com.stardima.ui.more.library.AddToMyListManager;
import com.stardima.ui.more.library.LibraryViewModel;
import com.stardima.ui.tools.ServerSelectionBottomSheet;
import com.stardima.utils.ErrorMapper;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ContentActivtiy extends AppCompatActivity {
    public static final String ARG_CONTENT_ID = "content_id";
    public static final int DOWNLOAD_PERMISSION_REQUEST_CODE = 101;
    public static final String KEY_DOWNLOAD_COUNT = "download_count";
    public static final String KEY_LAST_DATE = "last_date";
    public static final String PREF_DOWNLOADS = "downloads_pref";
    private static final String TAG = "ContentActivity";
    private ActivityContentActivtiyBinding binding;
    private CategoryTagAdapter categoryAdapter;
    private int contentId;
    private HomeViewModel homeViewModel;
    private LibraryViewModel libraryViewModel;
    private VideoDetailResponse pendingContentDownload;
    private Episode pendingEpisodeDownload;
    private ContentRatingAdapter ratingAdapter;
    private ContentRatingRepository ratingRepository;
    private TagAdapter tagAdapter;
    private TmdbRatingManager tmdbManager;
    private ContentViewModel viewModel;
    private Handler searchHandler = new Handler(Looper.getMainLooper());
    private int currentSeasonId = -1;
    private boolean isDescriptionExpanded = false;
    private List<Episode> allEpisodesList = new ArrayList();
    private final OkHttpClient client = new OkHttpClient();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityContentActivtiyBinding activityContentActivtiyBindingInflate = ActivityContentActivtiyBinding.inflate(getLayoutInflater());
        this.binding = activityContentActivtiyBindingInflate;
        setContentView(activityContentActivtiyBindingInflate.getRoot());
        setupWindow();
        if (getIntent().hasExtra("content_id")) {
            this.contentId = getIntent().getIntExtra("content_id", -1);
            initViewModels();
            observeData();
            fetchInitialData();
            return;
        }
        Toast.makeText(this, "Content ID is missing.", 0).show();
        finish();
    }

    private void initViewModels() {
        this.viewModel = (ContentViewModel) new ViewModelProvider(this).get(ContentViewModel.class);
        this.libraryViewModel = (LibraryViewModel) new ViewModelProvider(this).get(LibraryViewModel.class);
        this.homeViewModel = (HomeViewModel) new ViewModelProvider(this).get(HomeViewModel.class);
        this.categoryAdapter = new CategoryTagAdapter();
        this.binding.categoriesRecyclerView.setAdapter(this.categoryAdapter);
        this.binding.categoriesRecyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
    }

    private void fetchInitialData() {
        this.binding.progressBar.setVisibility(0);
        this.binding.contentScroll.setVisibility(8);
        this.viewModel.fetchVideoDetails(this.contentId, FirebaseAuthManager.getUserToken(this));
        if (FirebaseAuthManager.getUserToken(this) != null) {
            this.homeViewModel.fetchCountinuwatchingByVideoID(this.contentId, FirebaseAuthManager.getUserToken(this));
            checkLibraryStatusAndUpdateIcon();
        }
    }

    private void setupContentRatings(VideoDetailResponse content) {
        if (content.getContentRatings() == null || content.getContentRatings().isEmpty()) {
            this.binding.rvContentRatings.setVisibility(8);
            findViewById(R.id.rating_title).setVisibility(8);
        } else {
            this.ratingRepository = new ContentRatingRepository(this);
            this.ratingAdapter = new ContentRatingAdapter(this, new ContentRatingAdapter.OnItemClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda23
                @Override // com.stardima.adapters.ContentRatingAdapter.OnItemClickListener
                public final void onVoteClick(ContentRatingItem contentRatingItem) {
                    m1238xca399d36(contentRatingItem);
                }
            });
            this.binding.rvContentRatings.setAdapter(this.ratingAdapter);
            this.ratingAdapter.submitList(content.getContentRatings());
        }
    }

    /* JADX INFO: renamed from: lambda$setupContentRatings$1$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1238xca399d36(final ContentRatingItem contentRatingItem) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                m1237x3d997235(contentRatingItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showVotingBottomSheet, reason: merged with bridge method [inline-methods] */
    public void m1237x3d997235(final ContentRatingItem item) {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this, R.style.iOSAlertDialog);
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
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1241xc45a652d(bottomSheetDialog, item, view);
            }
        };
        bottomSheetDialog.findViewById(R.id.btn_vote_none).setOnClickListener(onClickListener);
        bottomSheetDialog.findViewById(R.id.btn_vote_mild).setOnClickListener(onClickListener);
        bottomSheetDialog.findViewById(R.id.btn_vote_moderate).setOnClickListener(onClickListener);
        bottomSheetDialog.findViewById(R.id.btn_vote_severe).setOnClickListener(onClickListener);
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showVotingBottomSheet$2$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1241xc45a652d(final BottomSheetDialog bottomSheetDialog, ContentRatingItem contentRatingItem, View view) {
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
        handler.postDelayed(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                bottomSheetDialog.dismiss();
            }
        }, 300L);
    }

    private void sendVote(String categoryKey, int level) {
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null) {
            return;
        }
        this.ratingRepository.castVote(userToken, this.contentId, categoryKey, level).enqueue(new Callback<VoteResponse>() { // from class: com.stardima.ui.details.ContentActivtiy.1
            @Override // retrofit2.Callback
            public void onResponse(Call<VoteResponse> call, Response<VoteResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(ContentActivtiy.this, response.body().message, 0).show();
                    ContentActivtiy.this.ratingAdapter.submitList(response.body().updatedRatings);
                } else {
                    Toast.makeText(ContentActivtiy.this, ErrorMapper.getFriendlyError("فشل التصويت"), 0).show();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<VoteResponse> call, Throwable t) {
                Toast.makeText(ContentActivtiy.this, ErrorMapper.getFriendlyError(t), 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkLibraryStatusAndUpdateIcon() {
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null) {
            this.binding.addicon.setImageResource(R.drawable.revde);
        } else {
            this.binding.addicon.setImageResource(R.drawable.revde);
            this.libraryViewModel.checkLibrary(userToken, String.valueOf(this.contentId), new Callback<UserLibraryCheckResponse>() { // from class: com.stardima.ui.details.ContentActivtiy.2
                @Override // retrofit2.Callback
                public void onResponse(Call<UserLibraryCheckResponse> call, Response<UserLibraryCheckResponse> response) {
                    if (ContentActivtiy.this.isFinishing() || ContentActivtiy.this.isDestroyed() || ContentActivtiy.this.binding == null || !response.isSuccessful() || response.body() == null) {
                        return;
                    }
                    UserLibraryCheckResponse userLibraryCheckResponseBody = response.body();
                    if (userLibraryCheckResponseBody.isInLibrary() && userLibraryCheckResponseBody.getTypes() != null && !userLibraryCheckResponseBody.getTypes().isEmpty()) {
                        ContentActivtiy.this.binding.addicon.setImageResource(R.drawable.check);
                    } else {
                        ContentActivtiy.this.binding.addicon.setImageResource(R.drawable.revde);
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<UserLibraryCheckResponse> call, Throwable t) {
                    Log.e("LibraryCheck", "Error: " + t.getMessage());
                    ContentActivtiy.this.binding.addicon.setImageResource(R.drawable.revde);
                }
            });
        }
    }

    private void fetchAndShowTmdbRating(String type, String tmdbId) {
        if (this.tmdbManager == null) {
            this.tmdbManager = new TmdbRatingManager();
        }
        this.tmdbManager.getRating(type, tmdbId, new TmdbRatingManager.TmdbCallback() { // from class: com.stardima.ui.details.ContentActivtiy.3
            @Override // com.stardima.network.TmdbRatingManager.TmdbCallback
            public void onSuccess(double rating, int voteCount) {
                if (ContentActivtiy.this.binding == null) {
                    return;
                }
                if (voteCount > 0) {
                    ContentActivtiy.this.binding.ratingContainer.setVisibility(0);
                    ContentActivtiy.this.binding.textTmdbRate.setText(String.format(Locale.ENGLISH, "%.1f", Double.valueOf(rating)));
                    ContentActivtiy.this.binding.textVoteCount.setText(TmdbRatingManager.formatVotes(voteCount));
                    return;
                }
                ContentActivtiy.this.binding.ratingContainer.setVisibility(8);
            }

            @Override // com.stardima.network.TmdbRatingManager.TmdbCallback
            public void onError(String message) {
                if (ContentActivtiy.this.binding != null) {
                    ContentActivtiy.this.binding.ratingContainer.setVisibility(8);
                }
                Log.e("TMDB_API", "Error: " + message);
            }
        });
    }

    private void observeData() {
        this.viewModel.getVideoData().observe(this, new Observer() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1222lambda$observeData$3$comstardimauidetailsContentActivtiy((VideoDetailResponse) obj);
            }
        });
        this.viewModel.getEpisodeData().observe(this, new Observer() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1223lambda$observeData$4$comstardimauidetailsContentActivtiy((EpisodeResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeData$3$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1222lambda$observeData$3$comstardimauidetailsContentActivtiy(VideoDetailResponse videoDetailResponse) {
        if (videoDetailResponse == null) {
            this.binding.progressBar.setVisibility(8);
            Toast.makeText(this, ErrorMapper.getFriendlyError("Failed to load content details."), 0).show();
        } else {
            this.binding.progressBar.setVisibility(8);
            this.binding.contentScroll.setVisibility(0);
            setupUI(videoDetailResponse);
        }
    }

    /* JADX INFO: renamed from: lambda$observeData$4$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1223lambda$observeData$4$comstardimauidetailsContentActivtiy(EpisodeResponse episodeResponse) {
        List<Episode> listEmptyList;
        this.binding.progressBar.setVisibility(8);
        if (episodeResponse != null && episodeResponse.getData() != null) {
            listEmptyList = episodeResponse.getData();
        } else {
            listEmptyList = Collections.emptyList();
        }
        this.allEpisodesList.clear();
        this.allEpisodesList.addAll(listEmptyList);
    }

    private void setupUI(VideoDetailResponse content) {
        if (this.binding == null) {
            return;
        }
        bindStaticContent(content);
        setupActionButtons(content);
        setupContentRatings(content);
        fetchAndShowTmdbRating(content.getType(), String.valueOf(content.getTmdbid()));
        if (content.getRecommendations() == null || content.getRecommendations().isEmpty()) {
            return;
        }
        this.binding.similarContentRv.setAdapter(new VideoAdapter(this, content.getRecommendations(), new VideoAdapter.OnVideoClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda1
            @Override // com.stardima.adapters.VideoAdapter.OnVideoClickListener
            public final void onVideoClick(video videoVar) {
                m1239lambda$setupUI$5$comstardimauidetailsContentActivtiy(videoVar);
            }
        }));
        this.binding.similarContentRv.setItemViewCacheSize(20);
        this.binding.similarContentRv.setDrawingCacheEnabled(true);
    }

    /* JADX INFO: renamed from: lambda$setupUI$5$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1239lambda$setupUI$5$comstardimauidetailsContentActivtiy(video videoVar) {
        MainActivity.openContentPage(videoVar.getVideoId(), this);
    }

    private void bindStaticContent(VideoDetailResponse content) {
        String str;
        this.binding.buttonClose.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1219x9423414f(view);
            }
        });
        Glide.with((FragmentActivity) this).load(content.getBackgroundUrl()).placeholder(R.color.shimmer_background).into(this.binding.imageContentThumbnail);
        Glide.with((FragmentActivity) this).load(content.getPosterUrl()).placeholder(R.color.shimmer_background).into(this.binding.imageContentPoster);
        this.binding.textTitle.setText(content.getTitle());
        this.binding.textYear.setText(content.getYear());
        int recommendations_count = content.getRecommendations_count();
        if (recommendations_count == 0) {
            str = "لا توصيات";
        } else {
            str = recommendations_count + " توصية";
        }
        this.binding.tawsiatext.setText(str);
        checktawsia(String.valueOf(content.getId()));
        String statusText = content.getStatusText();
        String videoParent = content.getVideoParent();
        if ("series".equals(content.getType())) {
            this.binding.textStatus.setVisibility(0);
            this.binding.textStatus.setText(statusText);
        } else {
            this.binding.textStatus.setText(content.getVideoQuality());
        }
        if (videoParent != null && !videoParent.isEmpty()) {
            this.binding.textParent.setVisibility(0);
            this.binding.textParent.setText(videoParent);
        } else {
            this.binding.textParent.setVisibility(8);
        }
        if ("series".equals(content.getType())) {
            this.binding.textType.setText("مسلسل");
            this.binding.buttonDownload.setVisibility(8);
        } else {
            this.binding.textType.setText("فيلم");
            this.binding.buttonDownload.setVisibility(8);
        }
        this.tagAdapter = new TagAdapter();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tags_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        recyclerView.setAdapter(this.tagAdapter);
        String tags = content.getTags();
        if (tags != null && !tags.trim().isEmpty()) {
            String[] strArrSplit = tags.split(",");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                String strTrim = str2.trim();
                if (!strTrim.isEmpty()) {
                    arrayList.add(strTrim);
                }
            }
            this.tagAdapter.submitList(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("لا توجد وسوم");
            this.tagAdapter.submitList(arrayList2);
        }
        String video_note = content.getVideo_note();
        if (video_note != null && !video_note.isEmpty()) {
            this.binding.textContentTitle.setText(video_note);
            this.binding.textContentTitle.setVisibility(0);
        }
        final TextView textView = (TextView) findViewById(R.id.text_description);
        final TextView textView2 = (TextView) findViewById(R.id.read_more);
        textView.setText(content.getDescription());
        makeTextViewResizable(textView, 4, false);
        List<category> categories = content.getCategories();
        if (categories != null && !categories.isEmpty()) {
            this.binding.categoriesRecyclerView.setVisibility(0);
            this.categoryAdapter.setCategories(categories);
        } else {
            this.binding.categoriesRecyclerView.setVisibility(8);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1220x20c36c50(textView, textView2, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$bindStaticContent$6$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1219x9423414f(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$bindStaticContent$7$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1220x20c36c50(TextView textView, TextView textView2, View view) {
        if (this.isDescriptionExpanded) {
            textView.setMaxLines(4);
            textView2.setText("قراءة المزيد");
            this.isDescriptionExpanded = false;
        } else {
            textView.setMaxLines(Integer.MAX_VALUE);
            textView2.setText("قراءة أقل");
            this.isDescriptionExpanded = true;
        }
    }

    private void setupActionButtons(final VideoDetailResponse content) {
        this.binding.buttonDownload.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1235xf2a666b(content, view);
            }
        });
        this.binding.buttonAlert.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1236x9bca916c(view);
            }
        });
        this.binding.buttonLibrary.setVisibility(FirebaseAuthManager.getUserToken(this) != null ? 0 : 8);
        this.binding.buttonLibrary.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1229x50fabe25(view);
            }
        });
        this.binding.buttontawsia.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1231x6a3b1427(content, view);
            }
        });
        this.binding.commentbtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1233x837b6a29(content, view);
            }
        });
        this.binding.sharwbtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1234x101b952a(content, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$8$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1235xf2a666b(VideoDetailResponse videoDetailResponse, View view) {
        onDownloadClicked(videoDetailResponse);
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$9$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1236x9bca916c(View view) {
        showReportBottomSheet(this.contentId);
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$11$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1229x50fabe25(View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                m1228xc45a9324();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$10$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1228xc45a9324() {
        new AddToMyListManager(this, new AddToMyListManager.OnListToggleListener() { // from class: com.stardima.ui.details.ContentActivtiy.4
            @Override // com.stardima.ui.more.library.AddToMyListManager.OnListToggleListener
            public void onListStatusChanged(boolean isInAnyList) {
                ContentActivtiy.this.checkLibraryStatusAndUpdateIcon();
            }
        }).show(String.valueOf(this.contentId));
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$12$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1230xdd9ae926(VideoDetailResponse videoDetailResponse) {
        toggletawsia(String.valueOf(videoDetailResponse.getId()));
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$13$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1231x6a3b1427(final VideoDetailResponse videoDetailResponse, View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                m1230xdd9ae926(videoDetailResponse);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$14$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1232xf6db3f28(VideoDetailResponse videoDetailResponse) {
        startActivity(CommentActivity.newIntent(this, String.valueOf(videoDetailResponse.getId())));
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$15$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1233x837b6a29(final VideoDetailResponse videoDetailResponse, View view) {
        requireAuth(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                m1232xf6db3f28(videoDetailResponse);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupActionButtons$16$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1234x101b952a(VideoDetailResponse videoDetailResponse, View view) {
        Share(String.valueOf(videoDetailResponse.getId()), videoDetailResponse.getType());
    }

    private void onPlayClicked(VideoDetailResponse content) {
        String seasonCount;
        if ("series".equalsIgnoreCase(content.getType())) {
            Intent intent = new Intent(this, (Class<?>) EpisodesActivity.class);
            intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, content.getId());
            intent.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, content.getTitle());
            intent.putExtra("series_image", content.getBackgroundUrl());
            intent.putExtra("series_year", content.getYear());
            intent.putExtra("video_detail_response", content);
            if (content.getSeasons() != null && !content.getSeasons().isEmpty()) {
                seasonCount = formatSeasonCount(content.getSeasons().size());
            } else {
                seasonCount = "موسم واحد";
            }
            intent.putExtra("series_seasons", seasonCount);
            intent.putExtra("series_status", content.getVideoParent());
            startActivity(intent);
            return;
        }
        if ("movie".equalsIgnoreCase(content.getType())) {
            if (content.getServers() == null || content.getServers().isEmpty()) {
                Toast.makeText(this, ErrorMapper.getFriendlyError("لا توجد سيرفرات متاحة لهذا الفيلم"), 0).show();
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
            Intent intent2 = new Intent(this, (Class<?>) SingleEpisodeActivity.class);
            intent2.putExtra("episodes_list", arrayList);
            intent2.putExtra(SingleEpisodeActivity.EXTRA_INITIAL_POSITION, 0);
            intent2.putExtra(SingleEpisodeActivity.EXTRA_SERIES_TITLE, content.getTitle());
            intent2.putExtra(SingleEpisodeActivity.EXTRA_SERIES_ID, content.getId());
            intent2.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, content.getType());
            intent2.putExtra("video_detail_response", content);
            startActivity(intent2);
            return;
        }
        Toast.makeText(this, ErrorMapper.getFriendlyError("نوع المحتوى غير مدعوم"), 0).show();
    }

    private String formatSeasonCount(int seasonCount) {
        if (seasonCount == 1) {
            return "موسم واحد";
        }
        if (seasonCount == 2) {
            return "موسمان";
        }
        if (seasonCount >= 3 && seasonCount <= 10) {
            return seasonCount + " مواسم";
        }
        return seasonCount + " موسماً";
    }

    private void onDownloadClicked(VideoDetailResponse content) {
        Episode episodeFindEpisodeById;
        if (!canDownloadToday()) {
            showDailyLimitDialog();
            return;
        }
        ContinueVIDEOResponse value = this.homeViewModel.getcontinueVideoData().getValue();
        if (FirebaseAuthManager.getUserToken(this) != null && value != null && "episode".equalsIgnoreCase(value.getType()) && (episodeFindEpisodeById = findEpisodeById(value.getInfo().getEpisodeId())) != null) {
            Toast.makeText(this, "سيتم تحميل آخر حلقة شاهدتها", 0).show();
            initiateDownloadProcess(episodeFindEpisodeById, content);
            return;
        }
        if ("series".equalsIgnoreCase(content.getType())) {
            Episode episodeFindFirstAvailableEpisode = findFirstAvailableEpisode();
            if (episodeFindFirstAvailableEpisode != null) {
                initiateDownloadProcess(episodeFindFirstAvailableEpisode, content);
                return;
            } else {
                Toast.makeText(this, ErrorMapper.getFriendlyError("لا توجد حلقات متاحة للتحميل."), 0).show();
                return;
            }
        }
        if (content.getServers() != null && !content.getServers().isEmpty()) {
            Episode episode = new Episode();
            episode.setServers(content.getServers());
            initiateDownloadProcess(episode, content);
            return;
        }
        Toast.makeText(this, ErrorMapper.getFriendlyError("لا توجد روابط تحميل متاحة."), 0).show();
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

    private void onEpisodeClicked(final Episode episode, final VideoDetailResponse content) {
        if (episode.getServers() == null || episode.getServers().isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError(" لا توجد اي سيرفرات متاحة للمشاهدة"), 0).show();
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (Server server : episode.getServers()) {
            if ("mp4".equalsIgnoreCase(server.getType()) || "backup".equalsIgnoreCase(server.getType())) {
                arrayList.add(server);
            }
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("الحلقة لا تتوفر على رابط مشاهدة"), 0).show();
        } else {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1226x870ee50(content, episode, arrayList);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onEpisodeClicked$19$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1226x870ee50(final VideoDetailResponse videoDetailResponse, final Episode episode, final List list) {
        Exception exc;
        try {
            String string = "";
            if ("series".equals(videoDetailResponse.getType())) {
                try {
                    string = buildEpisodesJson(this.allEpisodesList).toString();
                } catch (Exception e) {
                    exc = e;
                    Log.e(TAG, "Error preparing data for player: " + exc.getMessage(), exc);
                    runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            m1225x7bd0c34f();
                        }
                    });
                }
            }
            final String str = string;
            try {
                runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1224xef30984e(videoDetailResponse, episode, list, str);
                    }
                });
            } catch (Exception e2) {
                exc = e2;
                Log.e(TAG, "Error preparing data for player: " + exc.getMessage(), exc);
                runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1225x7bd0c34f();
                    }
                });
            }
        } catch (Exception e3) {
            exc = e3;
        }
    }

    /* JADX INFO: renamed from: lambda$onEpisodeClicked$17$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1224xef30984e(VideoDetailResponse videoDetailResponse, Episode episode, List list, String str) {
        String title;
        if ("series".equals(videoDetailResponse.getType())) {
            title = videoDetailResponse.getTitle() + " - الموسم " + episode.getSeason_number() + " - الحلقة " + episode.getEpisodeNumber();
        } else {
            title = videoDetailResponse.getTitle();
        }
        new ServersManager(this).show(list, title, videoDetailResponse.getType(), String.valueOf(episode.getId()), String.valueOf(this.contentId), episode.getSeasonId(), str, this.allEpisodesList.indexOf(episode), false);
    }

    /* JADX INFO: renamed from: lambda$onEpisodeClicked$18$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1225x7bd0c34f() {
        Toast.makeText(this, ErrorMapper.getFriendlyError("Error preparing data."), 0).show();
    }

    private JSONArray buildEpisodesJson(List<Episode> episodes) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Episode episode : episodes) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", episode.getId());
            jSONObject.put("season", episode.getSeason_number());
            jSONObject.put("episode", episode.getEpisodeNumber());
            jSONObject.put("title", episode.getTitle());
            JSONArray jSONArray2 = new JSONArray();
            if (episode.getServers() != null) {
                for (Server server : episode.getServers()) {
                    if ("mp4".equalsIgnoreCase(server.getType())) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", server.getLabel());
                        jSONObject2.put("url", server.getUrl());
                        jSONArray2.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("servers", jSONArray2);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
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
            Toast.makeText(this, ErrorMapper.getFriendlyError("Storage permission is required to download files."), 1).show();
        }
    }

    private void startMovieDownload(Episode movieAsEpisode, final VideoDetailResponse content) {
        if (movieAsEpisode.getServers() == null || movieAsEpisode.getServers().isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("لا يوجد رابط تحميل."), 0).show();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Server server : movieAsEpisode.getServers()) {
            if ("backup".equalsIgnoreCase(server.getType())) {
                arrayList.add(server);
            }
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("لا يوجد روابط تحميل متاحة."), 0).show();
        } else {
            new ServerSelectionBottomSheet(this, arrayList).show(new ServerSelectionBottomSheet.OnServerSelectedListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda19
                @Override // com.stardima.ui.tools.ServerSelectionBottomSheet.OnServerSelectedListener
                public final void onServerSelected(String str) {
                    m1242x58c1b19b(content, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$startMovieDownload$20$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1242x58c1b19b(VideoDetailResponse videoDetailResponse, String str) {
        incrementDownloadCount(1);
        DownloadManage.getInstance(this).startMovieDownload(str, new HashMap(), videoDetailResponse);
    }

    private boolean checkAndRequestDownloadPermissions() {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (ContextCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_VIDEO") != 0) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        ActivityCompat.requestPermissions(this, (String[]) arrayList.toArray(new String[0]), 101);
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        boolean z;
        Episode episode;
        VideoDetailResponse videoDetailResponse;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
            int length = grantResults.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                } else {
                    if (grantResults[i] != 0) {
                        z = false;
                        break;
                    }
                    i++;
                }
            }
            if (z && (episode = this.pendingEpisodeDownload) != null && (videoDetailResponse = this.pendingContentDownload) != null) {
                initiateDownloadProcess(episode, videoDetailResponse);
            } else if (!z) {
                Toast.makeText(this, ErrorMapper.getFriendlyError("Permission denied. Cannot download file."), 0).show();
            }
            this.pendingEpisodeDownload = null;
            this.pendingContentDownload = null;
        }
    }

    private void showReportBottomSheet(final long contentId) {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_report);
        final EditText editText = (EditText) bottomSheetDialog.findViewById(R.id.editTextReport);
        Button button = (Button) bottomSheetDialog.findViewById(R.id.buttonSendReport);
        if (button != null && editText != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda21
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1240x824b57c9(editText, contentId, bottomSheetDialog, view);
                }
            });
        }
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showReportBottomSheet$21$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1240x824b57c9(EditText editText, long j, BottomSheetDialog bottomSheetDialog, View view) {
        String strTrim = editText.getText().toString().trim();
        if (strTrim.isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("الرجاء كتابة تقرير أو وصف للمشكلة"), 0).show();
        } else if (strTrim.length() < 10) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("الرسالة قصيرة جدا، يجب أن تكون 10 أحرف على الأقل"), 0).show();
        } else {
            sendReport(j, strTrim);
            bottomSheetDialog.dismiss();
        }
    }

    private void sendReport(long contentId, String text) {
        SharedPreferences sharedPreferences = getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0);
        String string = sharedPreferences.getString("server_url", null);
        String string2 = sharedPreferences.getString("api_key", null);
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (string == null || string2 == null || userToken == null) {
            runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    m1227lambda$sendReport$22$comstardimauidetailsContentActivtiy();
                }
            });
            return;
        }
        this.client.newCall(new Request.Builder().url(string + "/api/reports").addHeader("X-API-KEY", string2).addHeader("Authorization", "Bearer " + userToken).post(RequestBody.create("{\"video_id\":" + contentId + ",\"report_text\":\"" + text + "\"}", MediaType.get("application/json; charset=utf-8"))).build()).enqueue(new AnonymousClass5());
    }

    /* JADX INFO: renamed from: lambda$sendReport$22$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1227lambda$sendReport$22$comstardimauidetailsContentActivtiy() {
        Toast.makeText(this, ErrorMapper.getFriendlyError("سجل الدخول اولا."), 0).show();
    }

    /* JADX INFO: renamed from: com.stardima.ui.details.ContentActivtiy$5, reason: invalid class name */
    class AnonymousClass5 implements okhttp3.Callback {
        AnonymousClass5() {
        }

        @Override // okhttp3.Callback
        public void onFailure(okhttp3.Call call, IOException e) {
            Log.e(ContentActivtiy.TAG, "Failed to send report", e);
            ContentActivtiy.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1243lambda$onFailure$0$comstardimauidetailsContentActivtiy$5();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onFailure$0$com-stardima-ui-details-ContentActivtiy$5, reason: not valid java name */
        /* synthetic */ void m1243lambda$onFailure$0$comstardimauidetailsContentActivtiy$5() {
            Toast.makeText(ContentActivtiy.this, ErrorMapper.getFriendlyError("Failed to send report."), 0).show();
        }

        @Override // okhttp3.Callback
        public void onResponse(okhttp3.Call call, okhttp3.Response response) throws IOException {
            if (!response.isSuccessful()) {
                Log.e(ContentActivtiy.TAG, "Server error on report: " + response.code() + " " + response.body().string());
                ContentActivtiy.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$5$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1244lambda$onResponse$1$comstardimauidetailsContentActivtiy$5();
                    }
                });
            }
            response.close();
        }

        /* JADX INFO: renamed from: lambda$onResponse$1$com-stardima-ui-details-ContentActivtiy$5, reason: not valid java name */
        /* synthetic */ void m1244lambda$onResponse$1$comstardimauidetailsContentActivtiy$5() {
            Toast.makeText(ContentActivtiy.this, ErrorMapper.getFriendlyError("Error sending report."), 0).show();
        }
    }

    private void toggletawsia(final String id) {
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null) {
            return;
        }
        this.libraryViewModel.toggletawsia(userToken, id, new Callback<ToggleResponse>() { // from class: com.stardima.ui.details.ContentActivtiy.6
            @Override // retrofit2.Callback
            public void onResponse(Call<ToggleResponse> call, Response<ToggleResponse> response) {
                if (ContentActivtiy.this.isFinishing() || ContentActivtiy.this.isDestroyed() || ContentActivtiy.this.binding == null || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                if ("removed".equals(response.body().getStatus())) {
                    MyApp.getInstance().showCustomToast("تم إزالة التوصية", R.drawable.star);
                } else {
                    MyApp.getInstance().showCustomToast("تم التوصية", R.drawable.starfill);
                }
                ContentActivtiy.this.checktawsia(id);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ToggleResponse> call, Throwable t) {
                Log.e(ContentActivtiy.TAG, "Error toggling recommendation: " + t.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checktawsia(String id) {
        String userToken = FirebaseAuthManager.getUserToken(this);
        if (userToken == null) {
            return;
        }
        this.libraryViewModel.checkRecommendation(userToken, id, new Callback<recommendationsResponse>() { // from class: com.stardima.ui.details.ContentActivtiy.7
            @Override // retrofit2.Callback
            public void onResponse(Call<recommendationsResponse> call, Response<recommendationsResponse> response) {
                String str;
                if (ContentActivtiy.this.isFinishing() || ContentActivtiy.this.isDestroyed() || ContentActivtiy.this.binding == null || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                recommendationsResponse recommendationsresponseBody = response.body();
                int total_recommendations = recommendationsresponseBody.getTotal_recommendations();
                if (total_recommendations == 0) {
                    str = "لا توصيات";
                } else {
                    str = total_recommendations + " توصية";
                }
                ContentActivtiy.this.binding.tawsiatext.setText(str);
                ContentActivtiy.this.binding.votedicon.setImageResource(recommendationsresponseBody.isIs_recommended() ? R.drawable.tawsiafill : R.drawable.tawsia);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<recommendationsResponse> call, Throwable t) {
                Log.e(ContentActivtiy.TAG, "Error checking recommendation status: " + t.getMessage());
            }
        });
    }

    private void Share(String id, String type) {
        String pref = getPref("main_site_url", "https://stardima.app");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.TEXT", pref);
        startActivity(Intent.createChooser(intent, "مشاركة عبر"));
    }

    private void setupWindow() {
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().getInsetsController().setSystemBarsBehavior(2);
        } else {
            getWindow().setFlags(512, 512);
        }
        getWindow().setStatusBarColor(0);
    }

    private void loadFirstSeason(List<Season> seasons) {
        if (seasons == null || seasons.isEmpty()) {
            return;
        }
        this.binding.progressBar.setVisibility(0);
        int id = seasons.get(0).getId();
        this.currentSeasonId = id;
        this.viewModel.fetchEpisodesFromSeason(id, 1, null);
    }

    private Episode findFirstAvailableEpisode() {
        List<Episode> list = this.allEpisodesList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.allEpisodesList.get(0);
    }

    private void requireAuth(Runnable action) {
        if (FirebaseAuthManager.getUserToken(this) != null) {
            action.run();
        } else {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        }
    }

    private String getPref(String key, String defaultValue) {
        return getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0).getString(key, defaultValue);
    }

    public void makeTextViewResizable(final TextView tv, final int maxLines, final boolean isExpanded) {
        if (tv == null) {
            return;
        }
        if (tv.getTag() == null) {
            tv.setTag(tv.getText());
        }
        tv.post(new Runnable() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                m1221xc7b69a63(tv, maxLines, isExpanded);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$makeTextViewResizable$23$com-stardima-ui-details-ContentActivtiy, reason: not valid java name */
    /* synthetic */ void m1221xc7b69a63(final TextView textView, final int i, final boolean z) {
        String str;
        if (textView.getLineCount() > i || z) {
            String string = textView.getTag().toString();
            String str2 = z ? "أقل" : "المزيد";
            if (z) {
                str = string + " ..." + str2;
            } else {
                str = string.substring(0, textView.getLayout().getLineEnd(i - 1) - (str2.length() + 4)) + "... " + str2;
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ClickableSpan() { // from class: com.stardima.ui.details.ContentActivtiy.8
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    ContentActivtiy.this.makeTextViewResizable(textView, i, !z);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setColor(ContentActivtiy.this.getResources().getColor(R.color.brand_red));
                    ds.setUnderlineText(false);
                }
            }, str.length() - str2.length(), str.length(), 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private boolean canDownloadToday() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREF_DOWNLOADS, 0);
        String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        if (!str.equals(sharedPreferences.getString("last_date", ""))) {
            sharedPreferences.edit().putString("last_date", str).putInt("download_count", 0).apply();
        }
        return sharedPreferences.getInt("download_count", 0) < getDailyDownloadLimit();
    }

    private void incrementDownloadCount(int amount) {
        SharedPreferences sharedPreferences = getSharedPreferences(PREF_DOWNLOADS, 0);
        int i = sharedPreferences.getInt("download_count", 0) + amount;
        sharedPreferences.edit().putInt("download_count", i).apply();
        Log.d(TAG, "Download count incremented by " + amount + ". New count: " + i);
    }

    private void showDailyLimitDialog() {
        new AlertDialog.Builder(this).setTitle("حد التحميل اليومي").setMessage("لقد وصلت إلى الحد الأقصى للتحميلات اليوم (" + getDailyDownloadLimit() + "). جرب غداً.").setPositiveButton("موافق", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.ContentActivtiy$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false).show();
    }

    private int getDailyDownloadLimit() {
        return getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0).getInt("daily_download_limit", 30);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.viewModel.cancelAllCalls();
        this.binding = null;
    }
}
