package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.Review;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ViewHolder> {
    private int currentUserId;
    private boolean isAdmin;
    private List<Review> items;
    private final OnReviewActionListener listener;

    public interface OnReviewActionListener {
        void onDeleteClick(Review review, int position);

        void onLikeClick(Review review, int position);
    }

    public ReviewAdapter(OnReviewActionListener listener, int currentUserId, boolean isAdmin) {
        this.items = new ArrayList();
        this.listener = listener;
        this.currentUserId = currentUserId;
        this.isAdmin = isAdmin;
    }

    public ReviewAdapter(OnReviewActionListener listener) {
        this.items = new ArrayList();
        this.currentUserId = -1;
        this.isAdmin = false;
        this.listener = listener;
    }

    public void submitList(List<Review> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_review, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        int color;
        final Review review = this.items.get(position);
        holder.userName.setText(review.user.name);
        holder.date.setText(review.date);
        holder.title.setText(review.title);
        holder.rating.setText(String.valueOf(review.rating));
        holder.likesCount.setText(String.valueOf(review.likesCount));
        if (review.isSpoiler) {
            holder.body.setText("⚠️ يحتوي هذا التعليق على حرق للأحداث. اضغط للإظهار.");
            holder.body.setTextColor(holder.itemView.getContext().getColor(R.color.brand_red));
            holder.body.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ReviewAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewAdapter.lambda$onBindViewHolder$0(holder, review, view);
                }
            });
        } else {
            holder.body.setText(review.body);
            holder.body.setTextColor(holder.itemView.getContext().getColor(R.color.white));
        }
        Glide.with(holder.itemView).load(review.user.avatar).placeholder(R.drawable.profileimg).into(holder.avatar);
        ImageView imageView = holder.likeBtn;
        if (review.isLikedByAuth) {
            color = holder.itemView.getContext().getColor(R.color.brand_red);
        } else {
            color = holder.itemView.getContext().getColor(R.color.netflix_light_gray_text);
        }
        imageView.setColorFilter(color);
        boolean z = review.canDelete || this.isAdmin || !(this.currentUserId == -1 || review.user == null || review.user.id != this.currentUserId);
        View viewFindViewById = holder.itemView.findViewById(R.id.btn_options);
        if (viewFindViewById != null) {
            if (z) {
                viewFindViewById.setVisibility(0);
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ReviewAdapter$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m1032lambda$onBindViewHolder$1$comstardimaadaptersReviewAdapter(review, position, view);
                    }
                });
            } else {
                viewFindViewById.setVisibility(8);
            }
        }
        if (z) {
            holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.ReviewAdapter$$ExternalSyntheticLambda2
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m1033lambda$onBindViewHolder$2$comstardimaadaptersReviewAdapter(review, position, view);
                }
            });
        } else {
            holder.itemView.setOnLongClickListener(null);
        }
        holder.likeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ReviewAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1034lambda$onBindViewHolder$3$comstardimaadaptersReviewAdapter(review, position, view);
            }
        });
    }

    static /* synthetic */ void lambda$onBindViewHolder$0(ViewHolder viewHolder, Review review, View view) {
        viewHolder.body.setText(review.body);
        viewHolder.body.setTextColor(viewHolder.itemView.getContext().getColor(R.color.white));
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-ReviewAdapter, reason: not valid java name */
    /* synthetic */ void m1032lambda$onBindViewHolder$1$comstardimaadaptersReviewAdapter(Review review, int i, View view) {
        this.listener.onDeleteClick(review, i);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$2$com-stardima-adapters-ReviewAdapter, reason: not valid java name */
    /* synthetic */ boolean m1033lambda$onBindViewHolder$2$comstardimaadaptersReviewAdapter(Review review, int i, View view) {
        this.listener.onDeleteClick(review, i);
        return true;
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$3$com-stardima-adapters-ReviewAdapter, reason: not valid java name */
    /* synthetic */ void m1034lambda$onBindViewHolder$3$comstardimaadaptersReviewAdapter(Review review, int i, View view) {
        this.listener.onLikeClick(review, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Review> list = this.items;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView avatar;
        TextView body;
        TextView date;
        ImageView likeBtn;
        TextView likesCount;
        TextView rating;
        TextView title;
        TextView userName;

        public ViewHolder(View itemView) {
            super(itemView);
            this.userName = (TextView) itemView.findViewById(R.id.text_user_name);
            this.date = (TextView) itemView.findViewById(R.id.text_date);
            this.title = (TextView) itemView.findViewById(R.id.text_review_title);
            this.body = (TextView) itemView.findViewById(R.id.text_body);
            this.rating = (TextView) itemView.findViewById(R.id.text_rating);
            this.likesCount = (TextView) itemView.findViewById(R.id.text_likes_count);
            this.avatar = (ImageView) itemView.findViewById(R.id.img_avatar);
            this.likeBtn = (ImageView) itemView.findViewById(R.id.btn_like);
        }
    }
}
