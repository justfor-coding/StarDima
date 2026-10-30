package com.stardima.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.models.ContentRatingItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ContentRatingAdapter extends RecyclerView.Adapter<ContentRatingAdapter.RatingViewHolder> {
    private final Context context;
    private List<ContentRatingItem> items = new ArrayList();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onVoteClick(ContentRatingItem item);
    }

    public ContentRatingAdapter(Context context, OnItemClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void submitList(List<ContentRatingItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RatingViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new RatingViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_content_rating, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RatingViewHolder holder, int position) {
        final ContentRatingItem contentRatingItem = this.items.get(position);
        holder.ratingText.setText(contentRatingItem.label + " " + contentRatingItem.levelLabel + " (" + contentRatingItem.votersCount + ")");
        try {
            ((GradientDrawable) holder.indicatorBar.getBackground()).setColor(Color.parseColor(contentRatingItem.color));
        } catch (Exception unused) {
            ((GradientDrawable) holder.indicatorBar.getBackground()).setColor(-7829368);
        }
        holder.iconExpand.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ContentRatingAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m993x513937a(contentRatingItem, view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ContentRatingAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m994xc7fffcd9(contentRatingItem, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-ContentRatingAdapter, reason: not valid java name */
    /* synthetic */ void m993x513937a(ContentRatingItem contentRatingItem, View view) {
        this.listener.onVoteClick(contentRatingItem);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-ContentRatingAdapter, reason: not valid java name */
    /* synthetic */ void m994xc7fffcd9(ContentRatingItem contentRatingItem, View view) {
        this.listener.onVoteClick(contentRatingItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ContentRatingItem> list = this.items;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static class RatingViewHolder extends RecyclerView.ViewHolder {
        ImageView iconExpand;
        View indicatorBar;
        TextView ratingText;

        public RatingViewHolder(View itemView) {
            super(itemView);
            this.indicatorBar = itemView.findViewById(R.id.indicator_bar);
            this.ratingText = (TextView) itemView.findViewById(R.id.rating_text);
            this.iconExpand = (ImageView) itemView.findViewById(R.id.icon_expand);
        }
    }
}
