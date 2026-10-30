package com.stardima.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.stardima.R;
import com.stardima.models.Episode;
import com.stardima.repository.EpisodeSeenRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class EpisodeAdapter extends ListAdapter<Episode, EpisodeAdapter.EpisodeViewHolder> {
    private static final DiffUtil.ItemCallback<Episode> DIFF_CALLBACK = new DiffUtil.ItemCallback<Episode>() { // from class: com.stardima.adapters.EpisodeAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(Episode oldItem, Episode newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(Episode oldItem, Episode newItem) {
            return oldItem.getTitle().equals(newItem.getTitle()) && oldItem.getEpisodeNumber() == newItem.getEpisodeNumber();
        }
    };
    private static final String TAG = "EpisodeAdapter";
    private String cover;
    private OnEpisodeClickListener listener;
    private EpisodeSeenRepository seenRepository;

    public interface OnEpisodeClickListener {
        void onEpisodeClick(Episode episode);
    }

    public EpisodeAdapter(Context context) {
        super(DIFF_CALLBACK);
        this.seenRepository = new EpisodeSeenRepository(context);
    }

    public void setOnEpisodeClickListener(OnEpisodeClickListener listener) {
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public EpisodeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new EpisodeViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_epe, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(EpisodeViewHolder holder, int position) {
        holder.bind(getItem(position), this.cover, this.listener, this.seenRepository);
    }

    public void setData(List<Episode> list) {
        if (list == null) {
            Log.w(TAG, "setData called with null list");
            submitList(Collections.emptyList());
        } else {
            Log.i(TAG, "setData called with " + list.size() + " items");
            submitList(new ArrayList(list));
        }
    }

    public void setPoster(String cover) {
        this.cover = cover;
        Log.i(TAG, "Cover set: ".concat(cover != null ? "not null" : AbstractJsonLexerKt.NULL));
    }

    static class EpisodeViewHolder extends RecyclerView.ViewHolder {
        ImageView eyeIcon;
        private boolean isSeen;
        FrameLayout playButton;
        ImageView thumbnail;
        TextView title;

        EpisodeViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.episode_title);
            this.thumbnail = (ImageView) itemView.findViewById(R.id.thumbnail_image);
            this.eyeIcon = (ImageView) itemView.findViewById(R.id.eyeno_icon);
            this.playButton = (FrameLayout) itemView.findViewById(R.id.play_button);
            if (this.title == null) {
                Log.e(EpisodeAdapter.TAG, "episode_title not found in layout");
            }
            if (this.thumbnail == null) {
                Log.e(EpisodeAdapter.TAG, "thumbnail_image not found in layout");
            }
        }

        void bind(final Episode episode, String cover, final OnEpisodeClickListener listener, final EpisodeSeenRepository seenRepository) {
            if (episode == null) {
                return;
            }
            if ("الفيلم".equals(episode.getTitle())) {
                this.title.setText("الفيلم");
            } else {
                this.title.setText("الحلقة " + episode.getEpisodeNumber());
            }
            Glide.with(this.thumbnail.getContext()).load(cover).placeholder(R.drawable.placeholder_thumbnail).error(R.drawable.placeholder_thumbnail).diskCacheStrategy(DiskCacheStrategy.ALL).into(this.thumbnail);
            seenRepository.isEpisodeSeen(episode.getId(), new Consumer() { // from class: com.stardima.adapters.EpisodeAdapter$EpisodeViewHolder$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    m1013xa3382ed((Boolean) obj);
                }
            });
            this.thumbnail.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.EpisodeAdapter$EpisodeViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EpisodeAdapter.EpisodeViewHolder.lambda$bind$1(listener, episode, view);
                }
            });
            this.playButton.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.EpisodeAdapter$EpisodeViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EpisodeAdapter.EpisodeViewHolder.lambda$bind$2(listener, episode, view);
                }
            });
            this.eyeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.EpisodeAdapter$EpisodeViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1014xdd67b8a(listener, seenRepository, episode, view);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$bind$0$com-stardima-adapters-EpisodeAdapter$EpisodeViewHolder, reason: not valid java name */
        /* synthetic */ void m1013xa3382ed(Boolean bool) {
            this.isSeen = bool.booleanValue();
            if (bool.booleanValue()) {
                this.eyeIcon.setImageResource(R.drawable.eye);
                this.eyeIcon.setColorFilter(ContextCompat.getColor(this.itemView.getContext(), R.color.brand_red));
            } else {
                this.eyeIcon.setImageResource(R.drawable.eyeno);
            }
        }

        static /* synthetic */ void lambda$bind$1(OnEpisodeClickListener onEpisodeClickListener, Episode episode, View view) {
            if (onEpisodeClickListener != null) {
                onEpisodeClickListener.onEpisodeClick(episode);
            }
        }

        static /* synthetic */ void lambda$bind$2(OnEpisodeClickListener onEpisodeClickListener, Episode episode, View view) {
            if (onEpisodeClickListener != null) {
                onEpisodeClickListener.onEpisodeClick(episode);
            }
        }

        /* JADX INFO: renamed from: lambda$bind$3$com-stardima-adapters-EpisodeAdapter$EpisodeViewHolder, reason: not valid java name */
        /* synthetic */ void m1014xdd67b8a(OnEpisodeClickListener onEpisodeClickListener, EpisodeSeenRepository episodeSeenRepository, Episode episode, View view) {
            if (onEpisodeClickListener != null) {
                if (this.isSeen) {
                    episodeSeenRepository.markEpisodeAsUnseen(episode.getId());
                    this.eyeIcon.setImageResource(R.drawable.eyeno);
                    this.isSeen = false;
                } else {
                    episodeSeenRepository.markEpisodeAsSeen(episode.getId());
                    this.eyeIcon.setImageResource(R.drawable.eye);
                    this.eyeIcon.setColorFilter(ContextCompat.getColor(this.itemView.getContext(), R.color.brand_red));
                    this.isSeen = true;
                }
            }
        }
    }
}
