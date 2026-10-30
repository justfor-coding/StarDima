package com.stardima.adapters;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.models.Section;
import com.stardima.models.video;
import com.stardima.ui.details.ContentActivtiy;

/* JADX INFO: loaded from: classes3.dex */
public class HomeSectionAdapter extends ListAdapter<Section, HomeSectionAdapter.SectionViewHolder> {
    private static final DiffUtil.ItemCallback<Section> DIFF_CALLBACK = new DiffUtil.ItemCallback<Section>() { // from class: com.stardima.adapters.HomeSectionAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(Section oldItem, Section newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(Section oldItem, Section newItem) {
            return oldItem.equals(oldItem);
        }
    };

    public HomeSectionAdapter() {
        super(DIFF_CALLBACK);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new SectionViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_section, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final SectionViewHolder holder, int position) {
        Section item = getItem(position);
        holder.title.setText(item.getTitle());
        String subtitle = item.getSubtitle();
        if (TextUtils.isEmpty(subtitle)) {
            holder.secendTitle.setVisibility(8);
        } else {
            holder.secendTitle.setVisibility(0);
            holder.secendTitle.setText(subtitle);
        }
        holder.recyclerView.setAdapter(new VideoAdapter(holder.itemView.getContext(), item.getVideos(), new VideoAdapter.OnVideoClickListener() { // from class: com.stardima.adapters.HomeSectionAdapter$$ExternalSyntheticLambda0
            @Override // com.stardima.adapters.VideoAdapter.OnVideoClickListener
            public final void onVideoClick(video videoVar) {
                HomeSectionAdapter.lambda$onBindViewHolder$0(holder, videoVar);
            }
        }));
        holder.recyclerView.setItemViewCacheSize(20);
        holder.recyclerView.setDrawingCacheEnabled(true);
    }

    static /* synthetic */ void lambda$onBindViewHolder$0(SectionViewHolder sectionViewHolder, video videoVar) {
        Context context = sectionViewHolder.itemView.getContext();
        Intent intent = new Intent(context, (Class<?>) ContentActivtiy.class);
        intent.putExtra("content_id", videoVar.getVideoId());
        context.startActivity(intent);
    }

    static class SectionViewHolder extends RecyclerView.ViewHolder {
        RecyclerView recyclerView;
        TextView secendTitle;
        TextView title;

        SectionViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.sectionTitle);
            this.secendTitle = (TextView) itemView.findViewById(R.id.secendTitle);
            RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.sectionRecyclerView);
            this.recyclerView = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        }
    }
}
