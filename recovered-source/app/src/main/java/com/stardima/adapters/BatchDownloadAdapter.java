package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.models.Episode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BatchDownloadAdapter extends RecyclerView.Adapter<BatchDownloadAdapter.ViewHolder> {
    private final OnStartDragListener dragListener;
    private final List<Episode> episodes = new ArrayList();
    private final List<Episode> selectedEpisodes = new ArrayList();

    public interface OnStartDragListener {
        void onStartDrag(RecyclerView.ViewHolder viewHolder);
    }

    public BatchDownloadAdapter(OnStartDragListener dragListener) {
        this.dragListener = dragListener;
    }

    public void setData(List<Episode> newEpisodes) {
        this.episodes.clear();
        this.episodes.addAll(newEpisodes);
        this.selectedEpisodes.clear();
        this.selectedEpisodes.addAll(newEpisodes);
        notifyDataSetChanged();
    }

    public List<Episode> getSelectedEpisodes() {
        ArrayList arrayList = new ArrayList();
        for (Episode episode : this.episodes) {
            if (this.selectedEpisodes.contains(episode)) {
                arrayList.add(episode);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_episode_selection, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final ViewHolder holder, int position) {
        final Episode episode = this.episodes.get(position);
        holder.title.setText("الحلقة " + episode.getEpisodeNumber() + " - S" + episode.getSeason_number());
        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(this.selectedEpisodes.contains(episode));
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stardima.adapters.BatchDownloadAdapter$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                m980xcc106b8e(episode, compoundButton, z);
            }
        });
        holder.dragHandle.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.adapters.BatchDownloadAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return m981x8efcd4ed(holder, view, motionEvent);
            }
        });
        if (episode.getServers() == null || episode.getServers().isEmpty()) {
            holder.status.setText("لا يوجد سيرفرات");
            holder.status.setTextColor(SupportMenu.CATEGORY_MASK);
            holder.checkBox.setEnabled(false);
            holder.checkBox.setChecked(false);
            return;
        }
        holder.status.setText(episode.getServers().size() + " سيرفرات متاحة");
        holder.status.setTextColor(-11751600);
        holder.checkBox.setEnabled(true);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-BatchDownloadAdapter, reason: not valid java name */
    /* synthetic */ void m980xcc106b8e(Episode episode, CompoundButton compoundButton, boolean z) {
        if (!z) {
            this.selectedEpisodes.remove(episode);
        } else {
            if (this.selectedEpisodes.contains(episode)) {
                return;
            }
            this.selectedEpisodes.add(episode);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-BatchDownloadAdapter, reason: not valid java name */
    /* synthetic */ boolean m981x8efcd4ed(ViewHolder viewHolder, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        this.dragListener.onStartDrag(viewHolder);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.episodes.size();
    }

    public void onItemMove(int fromPosition, int toPosition) {
        if (fromPosition < toPosition) {
            int i = fromPosition;
            while (i < toPosition) {
                int i2 = i + 1;
                Collections.swap(this.episodes, i, i2);
                i = i2;
            }
        } else {
            for (int i3 = fromPosition; i3 > toPosition; i3--) {
                Collections.swap(this.episodes, i3, i3 - 1);
            }
        }
        notifyItemMoved(fromPosition, toPosition);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkBox;
        ImageView dragHandle;
        TextView status;
        TextView title;

        public ViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.ep_title);
            this.status = (TextView) itemView.findViewById(R.id.ep_status);
            this.checkBox = (CheckBox) itemView.findViewById(R.id.checkbox_select);
            this.dragHandle = (ImageView) itemView.findViewById(R.id.drag_handle);
        }
    }
}
