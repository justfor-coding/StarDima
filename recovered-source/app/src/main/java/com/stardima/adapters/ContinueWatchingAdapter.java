package com.stardima.adapters;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.repository.ProgressRepository;
import com.stardima.response.ContinueWatchingResponse;
import com.stardima.ui.home.HomeViewModel;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ContinueWatchingAdapter extends ListAdapter<ContinueWatchingResponse.Item, ContinueWatchingAdapter.ViewHolder> {
    private static final DiffUtil.ItemCallback<ContinueWatchingResponse.Item> DIFF_CALLBACK = new DiffUtil.ItemCallback<ContinueWatchingResponse.Item>() { // from class: com.stardima.adapters.ContinueWatchingAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(ContinueWatchingResponse.Item oldItem, ContinueWatchingResponse.Item newItem) {
            return oldItem.getVideo().getVideoId() == newItem.getVideo().getVideoId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(ContinueWatchingResponse.Item oldItem, ContinueWatchingResponse.Item newItem) {
            return oldItem.equals(newItem);
        }
    };
    private final Context context;
    private final ExecutorService executorService;
    private final HomeViewModel homeViewModel;
    private OnItemClickListener listener;
    private OnLibraryItemLongClickListener longClickListener;

    public interface OnItemClickListener {
        void onItemClick(ContinueWatchingResponse.Item video);
    }

    public interface OnLibraryItemLongClickListener {
        void onItemLongPressed(ContinueWatchingResponse.Item video, int position);
    }

    public ContinueWatchingAdapter(HomeViewModel homeViewModel, Context context) {
        super(DIFF_CALLBACK);
        this.executorService = Executors.newSingleThreadExecutor();
        this.homeViewModel = homeViewModel;
        this.context = context;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setOnLibraryItemLongClickListener(OnLibraryItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_continue_watching, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, final int position) {
        int lastDuration;
        boolean z;
        final ContinueWatchingResponse.Item item = getItem(position);
        holder.titleText.setText(item.getVideo().getVideoName());
        if (item.getVideo().isSeries()) {
            holder.subtitleText.setText("الموسم " + item.getSeasonTitle() + " • الحلقة " + item.getEpisodeTitle());
        } else {
            holder.subtitleText.setText("اكمل المشاهدة");
        }
        if (item.getTotalDuration() <= 0 || item.getLastDuration() < 0) {
            lastDuration = 0;
            z = false;
        } else {
            lastDuration = (int) ((item.getLastDuration() * 100) / item.getTotalDuration());
            z = lastDuration >= 95;
        }
        if (z) {
            holder.progressBar.setVisibility(8);
            holder.durationText.setText("تمت المشاهدة");
            holder.durationText.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.brand_red));
        } else {
            holder.progressBar.setVisibility(0);
            holder.progressBar.setProgress(lastDuration);
            holder.durationText.setText(formatDuration(item.getLastDuration()) + " / " + formatDuration(item.getTotalDuration()));
            holder.durationText.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.white));
        }
        Glide.with(holder.thumbnailImage.getContext()).load(item.getVideo().getVideoCover()).placeholder(R.drawable.placeholder_thumbnail).into(holder.thumbnailImage);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.stardima.adapters.ContinueWatchingAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m997xd3bcbf54(item, view);
            }
        };
        holder.playButton.setOnClickListener(onClickListener);
        holder.thumbnailContainer.setOnClickListener(onClickListener);
        holder.closedeletevideo.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ContinueWatchingAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m998x4936e595(item, position, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.ContinueWatchingAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return m999xbeb10bd6(item, position, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-ContinueWatchingAdapter, reason: not valid java name */
    /* synthetic */ void m997xd3bcbf54(ContinueWatchingResponse.Item item, View view) {
        OnItemClickListener onItemClickListener = this.listener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(item);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-ContinueWatchingAdapter, reason: not valid java name */
    /* synthetic */ void m998x4936e595(ContinueWatchingResponse.Item item, int i, View view) {
        OnLibraryItemLongClickListener onLibraryItemLongClickListener = this.longClickListener;
        if (onLibraryItemLongClickListener != null) {
            onLibraryItemLongClickListener.onItemLongPressed(item, i);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$2$com-stardima-adapters-ContinueWatchingAdapter, reason: not valid java name */
    /* synthetic */ boolean m999xbeb10bd6(ContinueWatchingResponse.Item item, int i, View view) {
        OnLibraryItemLongClickListener onLibraryItemLongClickListener = this.longClickListener;
        if (onLibraryItemLongClickListener == null) {
            return false;
        }
        onLibraryItemLongClickListener.onItemLongPressed(item, i);
        return true;
    }

    private void autoDeleteWatchedItem(ContinueWatchingResponse.Item video, int position) {
        String userToken = FirebaseAuthManager.getUserToken(this.context);
        if (userToken == null || userToken.isEmpty()) {
            return;
        }
        this.homeViewModel.deleteContinueWatchingItem(video.getId(), userToken, new AnonymousClass2(position, video, userToken));
    }

    /* JADX INFO: renamed from: com.stardima.adapters.ContinueWatchingAdapter$2, reason: invalid class name */
    class AnonymousClass2 implements Callback<Void> {
        final /* synthetic */ int val$position;
        final /* synthetic */ String val$token;
        final /* synthetic */ ContinueWatchingResponse.Item val$video;

        @Override // retrofit2.Callback
        public void onFailure(Call<Void> call, Throwable t) {
        }

        AnonymousClass2(final int val$position, final ContinueWatchingResponse.Item val$video, final String val$token) {
            this.val$position = val$position;
            this.val$video = val$video;
            this.val$token = val$token;
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<Void> call, Response<Void> response) {
            if (response.isSuccessful()) {
                Handler handler = new Handler(Looper.getMainLooper());
                final int i = this.val$position;
                handler.post(new Runnable() { // from class: com.stardima.adapters.ContinueWatchingAdapter$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1000x22c26095(i);
                    }
                });
                ProgressRepository progressRepository = new ProgressRepository(ContinueWatchingAdapter.this.context);
                if (!this.val$video.getVideo().isSeries()) {
                    progressRepository.deleteVideoProgress(String.valueOf(this.val$video.getVideo().getVideoId()), null);
                } else {
                    progressRepository.deleteEpisodeProgress(String.valueOf(this.val$video.getEpisodeId()), null);
                }
                ContinueWatchingAdapter.this.homeViewModel.fetchContinueWatching(1, 20, this.val$token);
            }
        }

        /* JADX INFO: renamed from: lambda$onResponse$0$com-stardima-adapters-ContinueWatchingAdapter$2, reason: not valid java name */
        /* synthetic */ void m1000x22c26095(int i) {
            ContinueWatchingAdapter.this.removeItem(i);
            Toast.makeText(ContinueWatchingAdapter.this.context, "تم حذف الفيديو المكتمل تلقائيًا", 0).show();
        }
    }

    public void removeItem(int position) {
        if (position < 0 || position >= getCurrentList().size()) {
            return;
        }
        ArrayList arrayList = new ArrayList(getCurrentList());
        arrayList.remove(position);
        submitList(arrayList);
        notifyItemRemoved(position);
    }

    private String formatDuration(long durationInMillis) {
        if (durationInMillis <= 0) {
            return "0:00";
        }
        long j = durationInMillis / 1000;
        long j2 = j / 3600;
        long j3 = (j % 3600) / 60;
        long j4 = j % 60;
        if (j2 > 0) {
            return String.format("%d:%02d:%02d", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4));
        }
        return String.format("%d:%02d", Long.valueOf(j3), Long.valueOf(j4));
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView closedeletevideo;
        TextView durationText;
        FrameLayout playButton;
        ProgressBar progressBar;
        TextView subtitleText;
        View thumbnailContainer;
        ImageView thumbnailImage;
        TextView titleText;

        ViewHolder(View itemView) {
            super(itemView);
            this.closedeletevideo = (ImageView) itemView.findViewById(R.id.closedeletevideo);
            this.thumbnailContainer = itemView.findViewById(R.id.thumbnail_container);
            this.thumbnailImage = (ImageView) itemView.findViewById(R.id.thumbnail_image);
            this.playButton = (FrameLayout) itemView.findViewById(R.id.play_button);
            this.progressBar = (ProgressBar) itemView.findViewById(R.id.progress_bar);
            this.durationText = (TextView) itemView.findViewById(R.id.duration_text);
            this.titleText = (TextView) itemView.findViewById(R.id.title_text);
            this.subtitleText = (TextView) itemView.findViewById(R.id.subtitle_text);
        }
    }
}
