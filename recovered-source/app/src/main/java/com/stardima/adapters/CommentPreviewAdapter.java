package com.stardima.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.Comment;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CommentPreviewAdapter extends RecyclerView.Adapter<CommentPreviewAdapter.ViewHolder> {
    private List<Comment> comments;
    private final Context context;
    private final OnCommentClickListener listener;

    public interface OnCommentClickListener {
        void onClick();
    }

    public CommentPreviewAdapter(Context context, List<Comment> comments, OnCommentClickListener listener) {
        this.context = context;
        this.comments = comments;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_comment_preview, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Comment comment = this.comments.get(position % this.comments.size());
        holder.userName.setText(comment.getUser().getName());
        holder.body.setText(comment.getBody());
        holder.likes.setText(String.valueOf(comment.getLikes_count()));
        Glide.with(this.context).load(comment.getUser().getAvatar()).placeholder(R.drawable.profileimg).into(holder.avatar);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CommentPreviewAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m992x633a6245(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-CommentPreviewAdapter, reason: not valid java name */
    /* synthetic */ void m992x633a6245(View view) {
        this.listener.onClick();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Comment> list = this.comments;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.comments.size() > 1 ? Integer.MAX_VALUE : 1;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CircleImageView avatar;
        TextView body;
        TextView likes;
        TextView userName;

        public ViewHolder(View itemView) {
            super(itemView);
            this.avatar = (CircleImageView) itemView.findViewById(R.id.img_user_avatar);
            this.userName = (TextView) itemView.findViewById(R.id.text_user_name);
            this.body = (TextView) itemView.findViewById(R.id.text_comment_body);
            this.likes = (TextView) itemView.findViewById(R.id.text_likes);
        }
    }
}
