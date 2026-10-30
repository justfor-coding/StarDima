package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;
import com.stardima.db.Entity.VideoEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class SeriesAdapter extends ListAdapter<VideoEntity, SeriesAdapter.SeriesViewHolder> {
    private static final DiffUtil.ItemCallback<VideoEntity> DIFF_CALLBACK = new DiffUtil.ItemCallback<VideoEntity>() { // from class: com.stardima.adapters.SeriesAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(VideoEntity oldItem, VideoEntity newItem) {
            return oldItem.getVideoId() == newItem.getVideoId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(VideoEntity oldItem, VideoEntity newItem) {
            return oldItem.getVideoName().equals(newItem.getVideoName()) && oldItem.getVideoPoster().equals(newItem.getVideoPoster());
        }
    };
    private Map<Integer, Integer> episodeCountMap;
    private final OnSeriesClickListener listener;

    public interface OnSeriesClickListener {
        void onSeriesClick(VideoEntity series);

        void onSeriesLongClick(VideoEntity series);
    }

    public SeriesAdapter(OnSeriesClickListener listener) {
        super(DIFF_CALLBACK);
        this.episodeCountMap = new HashMap();
        this.listener = listener;
    }

    public void submitSeriesList(List<VideoEntity> newList, Map<Integer, Integer> countMap) {
        if (countMap == null) {
            countMap = new HashMap<>();
        }
        this.episodeCountMap = countMap;
        submitList(newList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SeriesViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new SeriesViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_downloaded_series, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SeriesViewHolder holder, int position) {
        final VideoEntity item = getItem(position);
        holder.title.setText(item.getVideoName());
        holder.subTitle.setText("عدد الحلقات المحملة: " + this.episodeCountMap.getOrDefault(Integer.valueOf(item.getVideoId()), 0).intValue());
        Glide.with(holder.itemView.getContext()).load(item.getVideoPoster()).into(holder.imagePoster);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.SeriesAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1035lambda$onBindViewHolder$0$comstardimaadaptersSeriesAdapter(item, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.SeriesAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return m1036lambda$onBindViewHolder$1$comstardimaadaptersSeriesAdapter(item, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-SeriesAdapter, reason: not valid java name */
    /* synthetic */ void m1035lambda$onBindViewHolder$0$comstardimaadaptersSeriesAdapter(VideoEntity videoEntity, View view) {
        this.listener.onSeriesClick(videoEntity);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-SeriesAdapter, reason: not valid java name */
    /* synthetic */ boolean m1036lambda$onBindViewHolder$1$comstardimaadaptersSeriesAdapter(VideoEntity videoEntity, View view) {
        this.listener.onSeriesLongClick(videoEntity);
        return true;
    }

    static class SeriesViewHolder extends RecyclerView.ViewHolder {
        ShapeableImageView imagePoster;
        TextView subTitle;
        TextView title;

        public SeriesViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.tv_series_title);
            this.subTitle = (TextView) itemView.findViewById(R.id.series_subtitle);
            this.imagePoster = (ShapeableImageView) itemView.findViewById(R.id.iv_series_poster);
        }
    }

    public Map<Integer, Integer> getEpisodeCountMap() {
        return this.episodeCountMap;
    }
}
