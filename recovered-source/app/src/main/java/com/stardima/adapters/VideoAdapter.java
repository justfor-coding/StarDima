package com.stardima.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.video;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {
    private final Context context;
    private final OnVideoClickListener listener;
    private final List<video> videoList;

    public interface OnVideoClickListener {
        void onVideoClick(video videoItem);
    }

    public VideoAdapter(Context context, List<video> videoList, OnVideoClickListener listener) {
        this.context = context;
        this.videoList = videoList;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VideoViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new VideoViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_video, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VideoViewHolder holder, int position) {
        String videoName;
        final video videoVar = this.videoList.get(position);
        TextView textView = holder.textTitle;
        if (videoVar.getSeries_title() != null && !videoVar.getSeries_title().isEmpty()) {
            videoName = videoVar.getSeries_title();
        } else {
            videoName = videoVar.getVideoName();
        }
        textView.setText(videoName);
        Glide.with(this.context).load(videoVar.getVideoCover()).placeholder(R.color.shimmer_background).error(R.color.brand_red).into(holder.imagePoster);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.VideoAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1039lambda$onBindViewHolder$0$comstardimaadaptersVideoAdapter(videoVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-VideoAdapter, reason: not valid java name */
    /* synthetic */ void m1039lambda$onBindViewHolder$0$comstardimaadaptersVideoAdapter(video videoVar, View view) {
        this.listener.onVideoClick(videoVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<video> list = this.videoList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static class VideoViewHolder extends RecyclerView.ViewHolder {
        ImageView imagePoster;
        TextView textTitle;

        public VideoViewHolder(View itemView) {
            super(itemView);
            this.imagePoster = (ImageView) itemView.findViewById(R.id.imagePoster);
            this.textTitle = (TextView) itemView.findViewById(R.id.textTitle);
        }
    }
}
