package com.stardima.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.stardima.R;
import com.stardima.managers.DownloadManage;
import com.stardima.repository.ProgressRepository;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadedMoviesAdapter extends ListAdapter<VideoWithDownload, DownloadedMoviesAdapter.MovieViewHolder> {
    private static final DiffUtil.ItemCallback<VideoWithDownload> DIFF_CALLBACK = new DiffUtil.ItemCallback<VideoWithDownload>() { // from class: com.stardima.adapters.DownloadedMoviesAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(VideoWithDownload oldItem, VideoWithDownload newItem) {
            return oldItem.video.getVideoId() == newItem.video.getVideoId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(VideoWithDownload oldItem, VideoWithDownload newItem) {
            return Objects.equals(oldItem.download, newItem.download);
        }
    };
    private final OnMovieClickListener listener;
    private final ProgressRepository progressRepository;

    public interface OnMovieClickListener {
        void onMovieClick(VideoWithDownload movie);

        void onMovieLongClick(VideoWithDownload movie);
    }

    public DownloadedMoviesAdapter(Context context, OnMovieClickListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
        this.progressRepository = new ProgressRepository(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MovieViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MovieViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_downloaded_movie, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MovieViewHolder holder, int position) {
        final VideoWithDownload item = getItem(position);
        holder.title.setText(item.video.getVideoName());
        boolean z = true;
        Glide.with(holder.itemView.getContext()).load(item.video.getVideoPoster()).transform(new CenterCrop(), new RoundedCorners(16)).into(holder.iv_poster);
        holder.progressBar.setVisibility(8);
        holder.watchProgressBar.setVisibility(8);
        holder.statusText.setVisibility(8);
        holder.actionIcon.setColorFilter((ColorFilter) null);
        if (item.download != null) {
            String lowerCase = item.download.getStatus().toString().toLowerCase();
            int progress = item.download.getProgress();
            File file = new File(item.download.getFile() != null ? item.download.getFile() : "");
            if (file.exists() && file.length() != 0) {
                z = false;
            }
            long length = z ? 0L : file.length();
            holder.fileSize.setText(length > 0 ? formatFileSize(length) : "غير معروف");
            if ("completed".equals(lowerCase)) {
                if (z) {
                    holder.actionIcon.setImageResource(R.drawable.ic_download_arrow);
                    holder.actionIcon.setColorFilter(Color.parseColor("#FF3B30"));
                    holder.statusText.setVisibility(0);
                    holder.statusText.setText("الملف غير موجود (محذوف)");
                    holder.statusText.setTextColor(Color.parseColor("#FF3B30"));
                    holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m1009x82dcae84(item, view);
                        }
                    });
                } else {
                    holder.actionIcon.setImageResource(R.drawable.ic_check_circle);
                    holder.actionIcon.setColorFilter(Color.parseColor("#4CAF50"));
                    holder.statusText.setTextColor(Color.parseColor("#94A3B8"));
                    holder.statusText.setVisibility(8);
                    this.progressRepository.getVideoProgress(String.valueOf(item.video.getVideoId()), new ProgressRepository.ProgressCallback() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda1
                        @Override // com.stardima.repository.ProgressRepository.ProgressCallback
                        public final void onProgressLoaded(long j, long j2) {
                            DownloadedMoviesAdapter.lambda$onBindViewHolder$1(holder, j, j2);
                        }
                    });
                    holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            m1010x6dd0fb06(item, view);
                        }
                    });
                }
            } else if ("paused".equals(lowerCase)) {
                holder.actionIcon.setImageResource(R.drawable.ic_play_circle_outline);
                holder.progressBar.setVisibility(0);
                holder.progressBar.setProgress(progress);
                holder.statusText.setVisibility(0);
                holder.statusText.setText(progress + "% متوقف");
                holder.statusText.setTextColor(Color.parseColor("#94A3B8"));
                holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DownloadManage.getInstance(view.getContext()).getFetch().resume(item.download.getDownloadId());
                    }
                });
            } else if ("downloading".equals(lowerCase) || "queued".equals(lowerCase)) {
                holder.actionIcon.setImageResource(R.drawable.ic_pause_circle);
                holder.progressBar.setVisibility(0);
                holder.progressBar.setProgress(progress);
                holder.statusText.setVisibility(0);
                holder.statusText.setText(progress + "% جار التحميل");
                holder.statusText.setTextColor(Color.parseColor("#94A3B8"));
                holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DownloadManage.getInstance(view.getContext()).getFetch().pause(item.download.getDownloadId());
                    }
                });
            } else {
                holder.actionIcon.setImageResource(R.drawable.ic_download_arrow);
            }
        } else {
            holder.actionIcon.setImageResource(R.drawable.ic_download_arrow);
            holder.statusText.setText("خطأ");
            holder.statusText.setVisibility(0);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1011xce3f6dc9(item, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.DownloadedMoviesAdapter$$ExternalSyntheticLambda6
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return m1012x43b9940a(item, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-DownloadedMoviesAdapter, reason: not valid java name */
    /* synthetic */ void m1009x82dcae84(VideoWithDownload videoWithDownload, View view) {
        this.listener.onMovieClick(videoWithDownload);
    }

    static /* synthetic */ void lambda$onBindViewHolder$1(MovieViewHolder movieViewHolder, long j, long j2) {
        if (j2 <= 0 || j <= 0) {
            return;
        }
        movieViewHolder.watchProgressBar.setVisibility(0);
        movieViewHolder.watchProgressBar.setProgress((int) ((j * 100) / j2));
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$2$com-stardima-adapters-DownloadedMoviesAdapter, reason: not valid java name */
    /* synthetic */ void m1010x6dd0fb06(VideoWithDownload videoWithDownload, View view) {
        this.listener.onMovieClick(videoWithDownload);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$5$com-stardima-adapters-DownloadedMoviesAdapter, reason: not valid java name */
    /* synthetic */ void m1011xce3f6dc9(VideoWithDownload videoWithDownload, View view) {
        this.listener.onMovieClick(videoWithDownload);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$6$com-stardima-adapters-DownloadedMoviesAdapter, reason: not valid java name */
    /* synthetic */ boolean m1012x43b9940a(VideoWithDownload videoWithDownload, View view) {
        this.listener.onMovieLongClick(videoWithDownload);
        return true;
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        View actionContainer;
        ImageView actionIcon;
        TextView fileSize;
        ImageView iv_poster;
        ProgressBar progressBar;
        TextView statusText;
        TextView title;
        ProgressBar watchProgressBar;

        public MovieViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.tv_title);
            this.fileSize = (TextView) itemView.findViewById(R.id.tv_file_size);
            this.statusText = (TextView) itemView.findViewById(R.id.tv_status_text);
            this.iv_poster = (ImageView) itemView.findViewById(R.id.iv_poster);
            this.actionIcon = (ImageView) itemView.findViewById(R.id.iv_action_icon);
            this.progressBar = (ProgressBar) itemView.findViewById(R.id.progress_bar);
            this.watchProgressBar = (ProgressBar) itemView.findViewById(R.id.watch_progress_bar);
            this.actionContainer = itemView.findViewById(R.id.action_container);
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public List<VideoWithDownload> getCurrentList() {
        return new ArrayList(super.getCurrentList());
    }

    private String formatFileSize(long sizeInBytes) {
        String str;
        if (sizeInBytes <= 0) {
            return "0 B";
        }
        double d = sizeInBytes;
        if (d >= 1024.0d) {
            d /= 1024.0d;
            str = "KB";
        } else {
            str = "B";
        }
        if (d >= 1024.0d) {
            d /= 1024.0d;
            str = "MB";
        }
        if (d >= 1024.0d) {
            d /= 1024.0d;
            str = "GB";
        }
        return String.format("%.1f %s", Double.valueOf(d), str);
    }
}
