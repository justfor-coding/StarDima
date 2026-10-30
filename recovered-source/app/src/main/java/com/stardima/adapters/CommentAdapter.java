package com.stardima.adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.models.Comment;
import com.stardima.response.ToggleResponse;
import com.stardima.ui.details.comment.CommentViewModel;
import com.stardima.ui.tools.IOSDialog;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentHolder> {
    private final List<Comment> comments;
    private final Context context;
    private OnCommentEditDeleteListener editDeleteListener;
    private boolean isCurrentUserAdmin;
    private boolean isReplyAdapter;
    private OnCommentAction likeListener;
    private OnReplyClickListener replyListener;
    private CommentViewModel viewModel;

    public interface OnCommentAction {
        void onLike(Comment comment, int position);
    }

    public interface OnCommentEditDeleteListener {
        void onDelete(Comment comment, int position);

        void onEdit(Comment comment, int position);
    }

    public interface OnReplyClickListener {
        void onReplyClicked(Comment parentComment);
    }

    public CommentAdapter(Context ctx, List<Comment> comments, CommentViewModel viewModel, OnCommentAction likeListener) {
        this.isCurrentUserAdmin = false;
        this.context = ctx;
        this.viewModel = viewModel;
        this.comments = comments;
        this.likeListener = likeListener;
        this.isReplyAdapter = false;
        this.isCurrentUserAdmin = "admin".equalsIgnoreCase(SecureSettingsManager.getInstance(ctx).getString("user_type_acc", "user"));
    }

    public CommentAdapter(Context ctx, List<Comment> comments, CommentViewModel viewModel, OnCommentAction likeListener, boolean isReply) {
        this.isCurrentUserAdmin = false;
        this.context = ctx;
        this.viewModel = viewModel;
        this.comments = comments;
        this.likeListener = likeListener;
        this.isReplyAdapter = isReply;
    }

    public void setOnReplyClickListener(OnReplyClickListener listener) {
        this.replyListener = listener;
    }

    public void setOnEditDeleteListener(OnCommentEditDeleteListener listener) {
        this.editDeleteListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CommentHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new CommentHolder(LayoutInflater.from(this.context).inflate(this.isReplyAdapter ? R.layout.item_reply_tiktok : R.layout.comment_item_tiktok, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final CommentHolder holder, int pos) {
        final int adapterPosition = holder.getAdapterPosition();
        final Comment comment = this.comments.get(adapterPosition);
        boolean zEqualsIgnoreCase = "admin".equalsIgnoreCase(comment.getUser().getTypeAcc());
        String name = comment.getUser().getName();
        if (zEqualsIgnoreCase) {
            holder.username.setTextColor(Color.parseColor("#FF3B30"));
            name = name + " (مسؤول) ";
        } else {
            holder.username.setTextColor(Color.parseColor("#CCCCCC"));
        }
        holder.username.setText(name);
        holder.commentText.setText(comment.getBody());
        holder.likeCount.setText(formatNumber(comment.getLikes_count()));
        holder.commentTime.setText(comment.getCreated_at());
        Glide.with(this.context).load(comment.getUser().getAvatar()).placeholder(R.color.shimmer_background).error(R.color.brand_red).into(holder.userImage);
        if (comment.isIs_liked_by_auth()) {
            holder.like.setImageResource(R.drawable.heart_filled);
            holder.like.setColorFilter(SupportMenu.CATEGORY_MASK);
        } else {
            holder.like.setImageResource(R.drawable.heart_outline);
            holder.like.setColorFilter(Color.parseColor("#888888"));
        }
        holder.like.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m984lambda$onBindViewHolder$0$comstardimaadaptersCommentAdapter(comment, adapterPosition, view);
            }
        });
        if (!this.isReplyAdapter) {
            if (comment.getReplies() != null && !comment.getReplies().isEmpty()) {
                holder.toggleReplies.setVisibility(0);
                boolean z = holder.repliesRecycler.getVisibility() == 0;
                final TextView textView = (TextView) holder.toggleReplies.findViewById(R.id.toggleRepliesText);
                if (textView != null) {
                    textView.setText(z ? "إخفاء الردود" : "عرض الردود (" + comment.getReplies().size() + ")");
                }
                holder.toggleReplies.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m986lambda$onBindViewHolder$2$comstardimaadaptersCommentAdapter(holder, textView, comment, view);
                    }
                });
            } else {
                holder.toggleReplies.setVisibility(8);
                holder.repliesRecycler.setVisibility(8);
            }
        }
        holder.commentReply.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m987lambda$onBindViewHolder$3$comstardimaadaptersCommentAdapter(comment, view);
            }
        });
        if (comment.getUser().getId() == getUserID(this.context) || this.isCurrentUserAdmin) {
            holder.commentOptions.setVisibility(0);
            holder.commentOptions.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m988lambda$onBindViewHolder$4$comstardimaadaptersCommentAdapter(comment, adapterPosition, view);
                }
            });
        } else {
            holder.commentOptions.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m984lambda$onBindViewHolder$0$comstardimaadaptersCommentAdapter(Comment comment, int i, View view) {
        this.likeListener.onLike(comment, i);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$2$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m986lambda$onBindViewHolder$2$comstardimaadaptersCommentAdapter(final CommentHolder commentHolder, TextView textView, Comment comment, View view) {
        if (commentHolder.repliesRecycler.getVisibility() == 8) {
            commentHolder.repliesRecycler.setVisibility(0);
            if (textView != null) {
                textView.setText("إخفاء الردود");
            }
            CommentAdapter commentAdapter = new CommentAdapter(this.context, comment.getReplies(), this.viewModel, new OnCommentAction() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda4
                @Override // com.stardima.adapters.CommentAdapter.OnCommentAction
                public final void onLike(Comment comment2, int i) {
                    m985lambda$onBindViewHolder$1$comstardimaadaptersCommentAdapter(commentHolder, comment2, i);
                }
            }, true);
            commentAdapter.setOnReplyClickListener(this.replyListener);
            commentAdapter.setOnEditDeleteListener(this.editDeleteListener);
            commentHolder.repliesRecycler.setLayoutManager(new LinearLayoutManager(this.context));
            commentHolder.repliesRecycler.setAdapter(commentAdapter);
            return;
        }
        commentHolder.repliesRecycler.setVisibility(8);
        if (textView != null) {
            textView.setText("عرض الردود (" + comment.getReplies().size() + ")");
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m985lambda$onBindViewHolder$1$comstardimaadaptersCommentAdapter(final CommentHolder commentHolder, final Comment comment, final int i) {
        this.viewModel.toggleLikeComment(getUserToken(), comment.getId(), new Callback<ToggleResponse>() { // from class: com.stardima.adapters.CommentAdapter.1
            @Override // retrofit2.Callback
            public void onFailure(Call<ToggleResponse> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ToggleResponse> call, Response<ToggleResponse> response) {
                if (response.isSuccessful()) {
                    Comment comment2 = comment;
                    comment2.setIs_liked_by_auth(!comment2.isIs_liked_by_auth());
                    Comment comment3 = comment;
                    comment3.setLikes_count(comment3.isIs_liked_by_auth() ? comment.getLikes_count() + 1 : Math.max(0, comment.getLikes_count() - 1));
                    RecyclerView.Adapter adapter = commentHolder.repliesRecycler.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemChanged(i);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$3$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m987lambda$onBindViewHolder$3$comstardimaadaptersCommentAdapter(Comment comment, View view) {
        OnReplyClickListener onReplyClickListener = this.replyListener;
        if (onReplyClickListener != null) {
            onReplyClickListener.onReplyClicked(comment);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$4$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m988lambda$onBindViewHolder$4$comstardimaadaptersCommentAdapter(Comment comment, int i, View view) {
        OnCommentEditDeleteListener onCommentEditDeleteListener = this.editDeleteListener;
        if (onCommentEditDeleteListener != null) {
            onCommentEditDeleteListener.onEdit(comment, i);
        }
    }

    private void showOptionsDialog(final Comment comment, final int position) {
        new IOSDialog.Builder(this.context).setTitle("خيارات التعليق").setMessage("اختر ما تريد فعله").setPositiveButton("تعديل", new DialogInterface.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m989lambda$showOptionsDialog$5$comstardimaadaptersCommentAdapter(comment, position, dialogInterface, i);
            }
        }).setNegativeButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m991lambda$showOptionsDialog$8$comstardimaadaptersCommentAdapter(comment, position, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showOptionsDialog$5$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m989lambda$showOptionsDialog$5$comstardimaadaptersCommentAdapter(Comment comment, int i, DialogInterface dialogInterface, int i2) {
        OnCommentEditDeleteListener onCommentEditDeleteListener = this.editDeleteListener;
        if (onCommentEditDeleteListener != null) {
            onCommentEditDeleteListener.onEdit(comment, i);
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$showOptionsDialog$8$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m991lambda$showOptionsDialog$8$comstardimaadaptersCommentAdapter(final Comment comment, final int i, DialogInterface dialogInterface, int i2) {
        new IOSDialog.Builder(this.context).setTitle("حذف التعليق").setMessage("هل أنت متأكد أنك تريد حذف هذا التعليق؟").setPositiveButton("نعم", new DialogInterface.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i3) {
                m990lambda$showOptionsDialog$6$comstardimaadaptersCommentAdapter(comment, i, dialogInterface2, i3);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.adapters.CommentAdapter$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i3) {
                dialogInterface2.dismiss();
            }
        }).show();
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$showOptionsDialog$6$com-stardima-adapters-CommentAdapter, reason: not valid java name */
    /* synthetic */ void m990lambda$showOptionsDialog$6$comstardimaadaptersCommentAdapter(Comment comment, int i, DialogInterface dialogInterface, int i2) {
        OnCommentEditDeleteListener onCommentEditDeleteListener = this.editDeleteListener;
        if (onCommentEditDeleteListener != null) {
            onCommentEditDeleteListener.onDelete(comment, i);
        }
        dialogInterface.dismiss();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.comments.size();
    }

    public int getUserID(Context context) {
        return SecureSettingsManager.getInstance(this.context).getInt(FirebaseAuthManager.USER_ID, 0);
    }

    public String getUserToken() {
        return SecureSettingsManager.getInstance(this.context).getString(FirebaseAuthManager.KEY_TOKEN, null);
    }

    public static class CommentHolder extends RecyclerView.ViewHolder {
        ImageView commentOptions;
        TextView commentReply;
        TextView commentText;
        TextView commentTime;
        ImageView like;
        TextView likeCount;
        RecyclerView repliesRecycler;
        View toggleReplies;
        ImageView userImage;
        TextView username;

        public CommentHolder(View itemView) {
            super(itemView);
            this.userImage = (ImageView) itemView.findViewById(R.id.commentUserImage);
            this.like = (ImageView) itemView.findViewById(R.id.commentLike);
            this.commentOptions = (ImageView) itemView.findViewById(R.id.commentOptions);
            this.username = (TextView) itemView.findViewById(R.id.commentUsername);
            this.commentText = (TextView) itemView.findViewById(R.id.commentText);
            this.likeCount = (TextView) itemView.findViewById(R.id.commentLikeCount);
            this.commentTime = (TextView) itemView.findViewById(R.id.commentTime);
            this.commentReply = (TextView) itemView.findViewById(R.id.commentReply);
            this.toggleReplies = itemView.findViewById(R.id.toggleReplies);
            this.repliesRecycler = (RecyclerView) itemView.findViewById(R.id.repliesRecycler);
        }
    }

    public static String formatNumber(int number) {
        if (number >= 1000000) {
            return String.format("%.1fM", Float.valueOf(number / 1000000.0f));
        }
        if (number >= 1000) {
            return String.format("%.1fk", Float.valueOf(number / 1000.0f));
        }
        return String.valueOf(number);
    }
}
