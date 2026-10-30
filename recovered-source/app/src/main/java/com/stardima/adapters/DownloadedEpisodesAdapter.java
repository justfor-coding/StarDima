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
import com.stardima.models.EpisodeWithDownload;
import com.stardima.repository.ProgressRepository;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadedEpisodesAdapter extends ListAdapter<EpisodeWithDownload, DownloadedEpisodesAdapter.EpisodeViewHolder> {
    private static final DiffUtil.ItemCallback<EpisodeWithDownload> DIFF_CALLBACK = new DiffUtil.ItemCallback<EpisodeWithDownload>() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(EpisodeWithDownload oldItem, EpisodeWithDownload newItem) {
            return oldItem.episode.getEpisodeId() == newItem.episode.getEpisodeId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(EpisodeWithDownload oldItem, EpisodeWithDownload newItem) {
            return Objects.equals(oldItem.download, newItem.download);
        }
    };
    private final OnEpisodeClickListener listener;
    private final ProgressRepository progressRepository;
    private final String seriesPosterUrl;

    public interface OnEpisodeClickListener {
        void onEpisodeClick(EpisodeWithDownload item);

        boolean onEpisodeLongClick(EpisodeWithDownload item);
    }

    public DownloadedEpisodesAdapter(Context context, OnEpisodeClickListener listener, String seriesPosterUrl) {
        super(DIFF_CALLBACK);
        this.listener = listener;
        this.seriesPosterUrl = seriesPosterUrl;
        this.progressRepository = new ProgressRepository(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public EpisodeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new EpisodeViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_downloaded_movie, parent, false));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(EpisodeViewHolder holder, int position) {
        final EpisodeWithDownload item = getItem(position);
        holder.title.setText("الحلقة " + item.episode.getEpisodeNumber());
        byte b = 0;
        Glide.with(holder.itemView.getContext()).load(this.seriesPosterUrl).transform(new CenterCrop(), new RoundedCorners(16)).into(holder.iv_poster);
        resetViews(holder);
        if (item.download == null) {
            showNoDownloadState(holder, item);
            return;
        }
        String lowerCase = item.download.getStatus() != null ? item.download.getStatus().toLowerCase() : "unknown";
        int progress = item.download.getProgress();
        File file = new File(item.download.getFile() != null ? item.download.getFile() : "");
        boolean z = !file.exists() || file.length() == 0;
        long length = z ? 0L : file.length();
        if (length > 0) {
            holder.fileSize.setText(formatFileSize(length));
        }
        switch (lowerCase.hashCode()) {
            case -1402931637:
                if (!lowerCase.equals("completed")) {
                    b = -1;
                }
                break;
            case -1281977283:
                if (!lowerCase.equals("failed")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1211129254:
                if (!lowerCase.equals("downloading")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case -995321554:
                if (!lowerCase.equals("paused")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -948696717:
                if (!lowerCase.equals("queued")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 92659968:
                if (!lowerCase.equals("added")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            default:
                b = -1;
                break;
        }
        if (b != 0) {
            if (b == 1) {
                showPausedState(holder, item, progress);
            } else if (b == 2) {
                showFailedState(holder, item);
            } else if (b == 3 || b == 4) {
                showQueuedState(holder, item);
            } else {
                showDownloadingState(holder, item, progress);
            }
        } else if (z) {
            showMissingFileState(holder, item);
        } else {
            showCompletedState(holder, item);
        }
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda7
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return m1001x3fe1144f(item, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ boolean m1001x3fe1144f(EpisodeWithDownload episodeWithDownload, View view) {
        return this.listener.onEpisodeLongClick(episodeWithDownload);
    }

    private void showNoDownloadState(EpisodeViewHolder holder, final EpisodeWithDownload item) {
        holder.actionIcon.setImageResource(R.drawable.ic_download_arrow);
        holder.actionIcon.setColorFilter(Color.parseColor("#AAAAAA"));
        holder.statusText.setVisibility(0);
        holder.statusText.setText("غير محمل");
        holder.statusText.setTextColor(Color.parseColor("#AAAAAA"));
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1006x3128dd14(item, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showNoDownloadState$1$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1006x3128dd14(EpisodeWithDownload episodeWithDownload, View view) {
        this.listener.onEpisodeClick(episodeWithDownload);
    }

    private void showCompletedState(final EpisodeViewHolder holder, final EpisodeWithDownload item) {
        holder.actionIcon.setImageResource(R.drawable.ic_check_circle);
        holder.actionIcon.setColorFilter(Color.parseColor("#4CAF50"));
        holder.statusText.setVisibility(8);
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1002x2f20f467(item, view);
            }
        });
        this.progressRepository.getVideoProgress(String.valueOf(item.episode.getEpisodeId()), new ProgressRepository.ProgressCallback() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda1
            @Override // com.stardima.repository.ProgressRepository.ProgressCallback
            public final void onProgressLoaded(long j, long j2) {
                DownloadedEpisodesAdapter.lambda$showCompletedState$3(holder, j, j2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showCompletedState$2$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1002x2f20f467(EpisodeWithDownload episodeWithDownload, View view) {
        this.listener.onEpisodeClick(episodeWithDownload);
    }

    static /* synthetic */ void lambda$showCompletedState$3(EpisodeViewHolder episodeViewHolder, long j, long j2) {
        if (j2 <= 0 || j <= 0) {
            return;
        }
        episodeViewHolder.watchProgressBar.setVisibility(0);
        episodeViewHolder.watchProgressBar.setProgress((int) ((j * 100) / j2));
    }

    private void showMissingFileState(EpisodeViewHolder holder, final EpisodeWithDownload item) {
        holder.actionIcon.setImageResource(R.drawable.ic_download_arrow);
        holder.actionIcon.setColorFilter(Color.parseColor("#FF3B30"));
        holder.statusText.setVisibility(0);
        holder.statusText.setText("الملف محذوف - اضغط لإعادة التحميل");
        holder.statusText.setTextColor(Color.parseColor("#FF3B30"));
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1005x4f626652(item, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showMissingFileState$4$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1005x4f626652(EpisodeWithDownload episodeWithDownload, View view) {
        this.listener.onEpisodeClick(episodeWithDownload);
    }

    private void showPausedState(final EpisodeViewHolder holder, final EpisodeWithDownload item, int progress) {
        holder.actionIcon.setImageResource(R.drawable.ic_play_circle_outline);
        holder.actionIcon.setColorFilter(Color.parseColor("#FFC107"));
        holder.progressBar.setVisibility(0);
        holder.progressBar.setProgress(progress);
        holder.statusText.setVisibility(0);
        holder.statusText.setText(progress + "% متوقف مؤقتاً");
        holder.statusText.setTextColor(Color.parseColor("#FFC107"));
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1007xa1721eb3(item, holder, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showPausedState$5$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1007xa1721eb3(EpisodeWithDownload episodeWithDownload, EpisodeViewHolder episodeViewHolder, View view) {
        episodeWithDownload.download.setStatus("DOWNLOADING");
        notifyItemChanged(episodeViewHolder.getBindingAdapterPosition());
        DownloadManage.getInstance(view.getContext()).getFetch().resume(episodeWithDownload.download.getDownloadId());
    }

    private void showFailedState(final EpisodeViewHolder holder, final EpisodeWithDownload item) {
        holder.actionIcon.setImageResource(R.drawable.ic_refresh);
        holder.actionIcon.setColorFilter(Color.parseColor("#FF3B30"));
        holder.progressBar.setVisibility(8);
        holder.statusText.setVisibility(0);
        holder.statusText.setText("فشل التحميل - اضغط لإعادة المحاولة");
        holder.statusText.setTextColor(Color.parseColor("#FF3B30"));
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1004xb56238c5(item, holder, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showFailedState$6$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1004xb56238c5(EpisodeWithDownload episodeWithDownload, EpisodeViewHolder episodeViewHolder, View view) {
        episodeWithDownload.download.setStatus("QUEUED");
        episodeWithDownload.download.setProgress(0);
        notifyItemChanged(episodeViewHolder.getBindingAdapterPosition());
        DownloadManage.getInstance(view.getContext()).retryDownload(episodeWithDownload.download.getDownloadId());
    }

    private void showQueuedState(final EpisodeViewHolder holder, final EpisodeWithDownload item) {
        holder.actionIcon.setImageResource(R.drawable.ic_hourglass);
        holder.actionIcon.setColorFilter(Color.parseColor("#9E9E9E"));
        holder.progressBar.setVisibility(0);
        holder.progressBar.setIndeterminate(true);
        holder.statusText.setVisibility(0);
        holder.statusText.setText("في انتظار الدور...");
        holder.statusText.setTextColor(Color.parseColor("#9E9E9E"));
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1008xe1c438d0(item, holder, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showQueuedState$7$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1008xe1c438d0(EpisodeWithDownload episodeWithDownload, EpisodeViewHolder episodeViewHolder, View view) {
        episodeWithDownload.download.setStatus("PAUSED");
        notifyItemChanged(episodeViewHolder.getBindingAdapterPosition());
        DownloadManage.getInstance(view.getContext()).getFetch().pause(episodeWithDownload.download.getDownloadId());
    }

    private void showDownloadingState(final EpisodeViewHolder holder, final EpisodeWithDownload item, int progress) {
        holder.actionIcon.setImageResource(R.drawable.ic_pause_circle);
        holder.actionIcon.setColorFilter(Color.parseColor("#2196F3"));
        holder.progressBar.setVisibility(0);
        holder.progressBar.setIndeterminate(false);
        holder.progressBar.setProgress(progress);
        holder.statusText.setVisibility(0);
        holder.statusText.setText(progress + "% جار التحميل");
        holder.statusText.setTextColor(Color.parseColor("#2196F3"));
        holder.actionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.DownloadedEpisodesAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1003x320d30fe(item, holder, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showDownloadingState$8$com-stardima-adapters-DownloadedEpisodesAdapter, reason: not valid java name */
    /* synthetic */ void m1003x320d30fe(EpisodeWithDownload episodeWithDownload, EpisodeViewHolder episodeViewHolder, View view) {
        episodeWithDownload.download.setStatus("PAUSED");
        notifyItemChanged(episodeViewHolder.getBindingAdapterPosition());
        DownloadManage.getInstance(view.getContext()).getFetch().pause(episodeWithDownload.download.getDownloadId());
    }

    private void resetViews(EpisodeViewHolder holder) {
        holder.progressBar.setVisibility(8);
        holder.progressBar.setIndeterminate(false);
        holder.watchProgressBar.setVisibility(8);
        holder.statusText.setVisibility(8);
        holder.actionIcon.setColorFilter((ColorFilter) null);
        holder.fileSize.setText("");
        holder.actionContainer.setOnClickListener(null);
    }

    static class EpisodeViewHolder extends RecyclerView.ViewHolder {
        View actionContainer;
        ImageView actionIcon;
        TextView fileSize;
        ImageView iv_poster;
        ProgressBar progressBar;
        TextView statusText;
        TextView title;
        ProgressBar watchProgressBar;

        public EpisodeViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.tv_title);
            this.fileSize = (TextView) itemView.findViewById(R.id.tv_file_size);
            this.statusText = (TextView) itemView.findViewById(R.id.tv_status_text);
            this.iv_poster = (ImageView) itemView.findViewById(R.id.iv_poster);
            this.actionIcon = (ImageView) itemView.findViewById(R.id.iv_action_icon);
            this.progressBar = (ProgressBar) itemView.findViewById(R.id.progress_bar);
            this.watchProgressBar = (ProgressBar) itemView.findViewById(R.id.watch_progress_bar);
            this.actionContainer = itemView.findViewById(R.id.card_thumbnail);
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public List<EpisodeWithDownload> getCurrentList() {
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
