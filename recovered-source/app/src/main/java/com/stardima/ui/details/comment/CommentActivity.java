package com.stardima.ui.details.comment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.MyApp;
import com.stardima.R;
import com.stardima.adapters.CommentAdapter;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Comment;
import com.stardima.request.CommentRequest;
import com.stardima.response.CommentListResponse;
import com.stardima.response.CommentResponse;
import com.stardima.response.ToggleResponse;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.tools.IOSDialog;
import com.vanniktech.emoji.EmojiEditText;
import com.vanniktech.emoji.EmojiPopup;
import com.vanniktech.emoji.EmojiTheming;
import com.vanniktech.emoji.listeners.OnEmojiPopupDismissListener;
import com.vanniktech.emoji.listeners.OnEmojiPopupShownListener;
import com.vanniktech.emoji.recent.RecentEmojiManager;
import com.vanniktech.emoji.search.SearchEmojiManager;
import com.vanniktech.emoji.variant.VariantEmojiManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class CommentActivity extends BaseActivity {
    private static final String EXTRA_CONTENT_ID = "content_id";
    private BottomSheetDialog activeBottomSheetDialog;
    private CommentAdapter adapter;
    private EmojiEditText commentEditText;
    private RecyclerView commentRecycler;
    private String contentId;
    private EmojiPopup emojiPopup;
    private ProgressBar loadingProgress;
    private LinearLayout replyingToContainer;
    private TextView replyingToText;
    private ViewGroup rootView;
    private ImageView sendButton;
    private CommentViewModel viewModel;
    private final List<Comment> commentList = new ArrayList();
    private final HashSet<Integer> loadedCommentIds = new HashSet<>();
    private int currentPage = 1;
    private final int perPage = 10;
    private boolean isLoadingMore = false;
    private String currentSort = "top";
    private Integer replyingToCommentId = null;
    private Integer editingCommentId = null;

    public static Intent newIntent(Context context, String contentId) {
        Intent intent = new Intent(context, (Class<?>) CommentActivity.class);
        intent.putExtra("content_id", contentId);
        return intent;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.comment_fragment);
        this.viewModel = (CommentViewModel) new ViewModelProvider(this).get(CommentViewModel.class);
        String stringExtra = getIntent().getStringExtra("content_id");
        this.contentId = stringExtra;
        if (stringExtra == null) {
            finish();
            return;
        }
        initializeViews();
        setupRecyclerView();
        setupObservers();
        setupSendButton();
        setupBackButton();
        loadComments(this.currentPage);
    }

    private void initializeViews() {
        this.rootView = (ViewGroup) findViewById(android.R.id.content);
        this.commentRecycler = (RecyclerView) findViewById(R.id.commentRecycler);
        this.loadingProgress = (ProgressBar) findViewById(R.id.loadingProgress);
        this.commentEditText = (EmojiEditText) findViewById(R.id.comment_edit_text);
        this.sendButton = (ImageView) findViewById(R.id.send_button);
        this.replyingToContainer = (LinearLayout) findViewById(R.id.replyingToContainer);
        this.replyingToText = (TextView) findViewById(R.id.replyingToText);
        final int color = ContextCompat.getColor(this, R.color.brand_red);
        final int color2 = Color.parseColor("#AAAAAA");
        this.emojiPopup = new EmojiPopup(this.rootView, this.commentEditText, EmojiTheming.Companion.from(this), new RecentEmojiManager(this), new SearchEmojiManager(), new VariantEmojiManager(this), null, 0, 0, new OnEmojiPopupShownListener() { // from class: com.stardima.ui.details.comment.CommentActivity.1
            @Override // com.vanniktech.emoji.listeners.OnEmojiPopupShownListener
            public void onEmojiPopupShown() {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing()) {
                    return;
                }
                ImageView imageView = (ImageView) CommentActivity.this.findViewById(R.id.btn_emoji);
                imageView.setColorFilter(color);
                imageView.setImageResource(R.drawable.keyboard);
            }
        }, null, null, null, null, new OnEmojiPopupDismissListener() { // from class: com.stardima.ui.details.comment.CommentActivity.2
            @Override // com.vanniktech.emoji.listeners.OnEmojiPopupDismissListener
            public void onEmojiPopupDismiss() {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing()) {
                    return;
                }
                ImageView imageView = (ImageView) CommentActivity.this.findViewById(R.id.btn_emoji);
                imageView.setColorFilter(color2);
                imageView.setImageResource(R.drawable.emoji);
            }
        });
        findViewById(R.id.btn_emoji).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1383xf685555b(view);
            }
        });
        findViewById(R.id.btn_sort).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1384xf60eef5c(view);
            }
        });
        findViewById(R.id.cancelReply).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1385xf598895d(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initializeViews$0$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1383xf685555b(View view) {
        this.emojiPopup.toggle();
    }

    /* JADX INFO: renamed from: lambda$initializeViews$1$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1384xf60eef5c(View view) {
        showSortDialog();
    }

    /* JADX INFO: renamed from: lambda$initializeViews$2$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1385xf598895d(View view) {
        cancelReply();
    }

    private void showSortDialog() {
        new IOSDialog.Builder(this).setTitle("ترتيب التعليقات").setMessage("اختر طريقة العرض").setPositiveButton("الأكثر شعبية", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1395x45a8199d(dialogInterface, i);
            }
        }).setNegativeButton("الأحدث", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1396x4531b39e(dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showSortDialog$3$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1395x45a8199d(DialogInterface dialogInterface, int i) {
        updateSortType("top");
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$showSortDialog$4$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1396x4531b39e(DialogInterface dialogInterface, int i) {
        updateSortType("newest");
        dialogInterface.dismiss();
    }

    private void updateSortType(String newSortType) {
        this.currentSort = newSortType;
        this.currentPage = 1;
        this.commentList.clear();
        this.loadedCommentIds.clear();
        CommentAdapter commentAdapter = this.adapter;
        if (commentAdapter != null) {
            commentAdapter.notifyDataSetChanged();
        }
        loadComments(this.currentPage);
    }

    private void setupRecyclerView() {
        CommentAdapter commentAdapter = new CommentAdapter(this, this.commentList, this.viewModel, new CommentAdapter.OnCommentAction() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda4
            @Override // com.stardima.adapters.CommentAdapter.OnCommentAction
            public final void onLike(Comment comment, int i) {
                m1389x4d2365c3(comment, i);
            }
        }, false);
        this.adapter = commentAdapter;
        commentAdapter.setOnEditDeleteListener(new CommentAdapter.OnCommentEditDeleteListener() { // from class: com.stardima.ui.details.comment.CommentActivity.4
            @Override // com.stardima.adapters.CommentAdapter.OnCommentEditDeleteListener
            public void onDelete(Comment comment, int position) {
            }

            @Override // com.stardima.adapters.CommentAdapter.OnCommentEditDeleteListener
            public void onEdit(Comment comment, int position) {
                CommentActivity.this.showCommentOptionsBottomSheet(comment, position);
            }
        });
        this.adapter.setOnReplyClickListener(new CommentAdapter.OnReplyClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda5
            @Override // com.stardima.adapters.CommentAdapter.OnReplyClickListener
            public final void onReplyClicked(Comment comment) {
                m1390x4cacffc4(comment);
            }
        });
        this.commentRecycler.setLayoutManager(new LinearLayoutManager(this));
        this.commentRecycler.setHasFixedSize(true);
        this.commentRecycler.setItemViewCacheSize(20);
        this.commentRecycler.setAdapter(this.adapter);
        this.commentRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.details.comment.CommentActivity.5
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView rv, int dx, int dy) {
                CommentListResponse value;
                if (rv.canScrollVertically(1) || CommentActivity.this.isLoadingMore || (value = CommentActivity.this.viewModel.getCommentsData().getValue()) == null || CommentActivity.this.currentPage >= value.getPagination().getLast_page()) {
                    return;
                }
                CommentActivity.this.isLoadingMore = true;
                CommentActivity.this.currentPage++;
                CommentActivity commentActivity = CommentActivity.this;
                commentActivity.loadComments(commentActivity.currentPage);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$5$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1389x4d2365c3(Comment comment, final int i) {
        this.viewModel.toggleLikeComment(getUserToken(), comment.getId(), new Callback<ToggleResponse>() { // from class: com.stardima.ui.details.comment.CommentActivity.3
            @Override // retrofit2.Callback
            public void onFailure(Call<ToggleResponse> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ToggleResponse> call, Response<ToggleResponse> response) {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing() || !response.isSuccessful() || response.body() == null) {
                    return;
                }
                Comment comment2 = (Comment) CommentActivity.this.commentList.get(i);
                comment2.setIs_liked_by_auth(!comment2.isIs_liked_by_auth());
                comment2.setLikes_count(comment2.isIs_liked_by_auth() ? comment2.getLikes_count() + 1 : Math.max(0, comment2.getLikes_count() - 1));
                CommentActivity.this.adapter.notifyItemChanged(i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupRecyclerView$6$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1390x4cacffc4(Comment comment) {
        this.replyingToCommentId = Integer.valueOf(comment.getParent_id() != null ? comment.getParent_id().intValue() : comment.getId());
        this.replyingToContainer.setVisibility(0);
        this.replyingToText.setText("الرد على: " + comment.getUser().getName());
        this.commentEditText.requestFocus();
        showKeyboard();
    }

    private void setupObservers() {
        this.viewModel.getCommentsData().observe(this, new Observer() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1387x1469435e((CommentListResponse) obj);
            }
        });
        this.viewModel.isLoading().observe(this, new Observer() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1388x13f2dd5f((Boolean) obj);
            }
        });
        this.viewModel.getError().observe(this, new Observer() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommentActivity.lambda$setupObservers$9((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupObservers$7$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1387x1469435e(CommentListResponse commentListResponse) {
        this.isLoadingMore = false;
        if (commentListResponse == null || !commentListResponse.isSuccess()) {
            return;
        }
        if (this.currentPage == 1) {
            this.commentList.clear();
            this.loadedCommentIds.clear();
        }
        for (Comment comment : commentListResponse.getComments()) {
            if (this.loadedCommentIds.add(Integer.valueOf(comment.getId()))) {
                this.commentList.add(comment);
            }
        }
        CommentAdapter commentAdapter = this.adapter;
        if (commentAdapter != null) {
            commentAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: lambda$setupObservers$8$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1388x13f2dd5f(Boolean bool) {
        if (this.currentPage == 1) {
            this.loadingProgress.setVisibility(bool.booleanValue() ? 0 : 8);
        }
    }

    static /* synthetic */ void lambda$setupObservers$9(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MyApp.getInstance().showCustomToast(str, R.drawable.ic_close);
    }

    private void setupSendButton() {
        this.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1391x72dd8dd7(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSendButton$10$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1391x72dd8dd7(View view) {
        String strTrim = this.commentEditText.getText() != null ? this.commentEditText.getText().toString().trim() : "";
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        if (this.editingCommentId != null) {
            handleUpdateComment(strTrim);
        } else {
            handleAddNewComment(strTrim);
        }
    }

    private void handleUpdateComment(final String newText) {
        this.viewModel.editComment(getUserToken(), this.editingCommentId.intValue(), new CommentRequest(newText, this.editingCommentId, null), new Callback<CommentResponse>() { // from class: com.stardima.ui.details.comment.CommentActivity.6
            @Override // retrofit2.Callback
            public void onResponse(Call<CommentResponse> call, Response<CommentResponse> response) {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing() || !response.isSuccessful()) {
                    return;
                }
                for (int i = 0; i < CommentActivity.this.commentList.size(); i++) {
                    if (((Comment) CommentActivity.this.commentList.get(i)).getId() == CommentActivity.this.editingCommentId.intValue()) {
                        ((Comment) CommentActivity.this.commentList.get(i)).setBody(newText);
                        if (CommentActivity.this.adapter == null) {
                            break;
                        }
                        CommentActivity.this.adapter.notifyItemChanged(i);
                        break;
                    }
                }
                MyApp.getInstance().showCustomToast("تم تعديل التعليق", R.drawable.ic_success);
                CommentActivity.this.resetInputState();
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<CommentResponse> call, Throwable t) {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing()) {
                    return;
                }
                MyApp.getInstance().showCustomToast("فشل التعديل", R.drawable.ic_close);
            }
        });
    }

    private void handleAddNewComment(String text) {
        this.viewModel.addComment(getUserToken(), new CommentRequest(text, Integer.valueOf(Integer.parseInt(this.contentId)), this.replyingToCommentId), new Callback<CommentResponse>() { // from class: com.stardima.ui.details.comment.CommentActivity.7
            @Override // retrofit2.Callback
            public void onFailure(Call<CommentResponse> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<CommentResponse> call, Response<CommentResponse> response) {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing() || !response.isSuccessful()) {
                    return;
                }
                MyApp.getInstance().showCustomToast("تم النشر", R.drawable.ic_success);
                CommentActivity.this.resetInputState();
                CommentActivity.this.currentPage = 1;
                CommentActivity commentActivity = CommentActivity.this;
                commentActivity.loadComments(commentActivity.currentPage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetInputState() {
        EmojiEditText emojiEditText = this.commentEditText;
        if (emojiEditText != null) {
            emojiEditText.setText("");
        }
        this.replyingToCommentId = null;
        this.editingCommentId = null;
        LinearLayout linearLayout = this.replyingToContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        hideKeyboard();
    }

    private void cancelReply() {
        resetInputState();
    }

    private void setupBackButton() {
        findViewById(R.id.backArrowImageView).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1386x1b342759(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupBackButton$11$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1386x1b342759(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCommentOptionsBottomSheet(final Comment comment, final int position) {
        this.activeBottomSheetDialog = new BottomSheetDialog(this, R.style.CustomBottomSheetDialogTheme);
        View viewInflate = getLayoutInflater().inflate(R.layout.bottom_sheet_comment_options, (ViewGroup) null);
        this.activeBottomSheetDialog.setContentView(viewInflate);
        viewInflate.findViewById(R.id.btn_bs_edit).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1392x5f19e3f8(comment, position, view);
            }
        });
        viewInflate.findViewById(R.id.btn_bs_delete).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1393x5ea37df9(comment, position, view);
            }
        });
        viewInflate.findViewById(R.id.btn_bs_copy).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.details.comment.CommentActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1394x5e2d17fa(comment, view);
            }
        });
        this.activeBottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showCommentOptionsBottomSheet$12$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1392x5f19e3f8(Comment comment, int i, View view) {
        this.activeBottomSheetDialog.dismiss();
        activateEditMode(comment, i);
    }

    /* JADX INFO: renamed from: lambda$showCommentOptionsBottomSheet$13$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1393x5ea37df9(Comment comment, int i, View view) {
        this.activeBottomSheetDialog.dismiss();
        performDeleteComment(comment, i);
    }

    /* JADX INFO: renamed from: lambda$showCommentOptionsBottomSheet$14$com-stardima-ui-details-comment-CommentActivity, reason: not valid java name */
    /* synthetic */ void m1394x5e2d17fa(Comment comment, View view) {
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText("Comment", comment.getBody());
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        MyApp.getInstance().showCustomToast("تم نسخ النص", R.drawable.ic_success);
        this.activeBottomSheetDialog.dismiss();
    }

    private void activateEditMode(Comment comment, int position) {
        this.editingCommentId = Integer.valueOf(comment.getId());
        this.replyingToCommentId = null;
        this.replyingToContainer.setVisibility(0);
        this.replyingToText.setText("جارٍ تعديل تعليقك...");
        this.commentEditText.setText(comment.getBody());
        if (this.commentEditText.getText() != null) {
            EmojiEditText emojiEditText = this.commentEditText;
            emojiEditText.setSelection(emojiEditText.getText().length());
        }
        this.commentEditText.requestFocus();
        showKeyboard();
    }

    private void performDeleteComment(Comment comment, final int position) {
        this.viewModel.deleteComment(getUserToken(), comment.getId(), new Callback<Void>() { // from class: com.stardima.ui.details.comment.CommentActivity.8
            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing()) {
                    return;
                }
                int i = position;
                if (i >= 0 && i < CommentActivity.this.commentList.size()) {
                    CommentActivity.this.commentList.remove(position);
                    if (CommentActivity.this.adapter != null) {
                        CommentActivity.this.adapter.notifyItemRemoved(position);
                    }
                }
                MyApp.getInstance().showCustomToast("تم حذف التعليق", R.drawable.ic_success);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable t) {
                if (CommentActivity.this.isDestroyed() || CommentActivity.this.isFinishing()) {
                    return;
                }
                MyApp.getInstance().showCustomToast("فشل الحذف", R.drawable.ic_close);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadComments(int page) {
        this.viewModel.fetchComments(getUserToken(), Integer.parseInt(this.contentId), page, 10, this.currentSort);
    }

    private String getUserToken() {
        return SecureSettingsManager.getInstance(this).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager;
        View currentFocus = getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    private void showKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(2, 0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        EmojiPopup emojiPopup = this.emojiPopup;
        if (emojiPopup != null && emojiPopup.isShowing()) {
            this.emojiPopup.dismiss();
        }
        BottomSheetDialog bottomSheetDialog = this.activeBottomSheetDialog;
        if (bottomSheetDialog != null && bottomSheetDialog.isShowing()) {
            this.activeBottomSheetDialog.dismiss();
        }
        List<Comment> list = this.commentList;
        if (list != null) {
            list.clear();
        }
        HashSet<Integer> hashSet = this.loadedCommentIds;
        if (hashSet != null) {
            hashSet.clear();
        }
        RecyclerView recyclerView = this.commentRecycler;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        this.adapter = null;
        this.commentEditText = null;
        this.emojiPopup = null;
        this.rootView = null;
        this.sendButton = null;
        super.onDestroy();
    }
}
