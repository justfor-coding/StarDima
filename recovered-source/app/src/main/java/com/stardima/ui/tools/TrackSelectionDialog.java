package com.stardima.ui.tools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.collect.UnmodifiableIterator;
import com.stardima.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class TrackSelectionDialog extends BottomSheetDialog {
    private final Player player;
    private final int trackType;

    public TrackSelectionDialog(Context context, Player player, int trackType) {
        super(context, R.style.iOSBottomSheetDialog);
        this.player = player;
        this.trackType = trackType;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_track_selection, (ViewGroup) null);
        setContentView(viewInflate);
        ((TextView) viewInflate.findViewById(R.id.tv_title)).setText(trackType == 1 ? "الصوت (Audio)" : "الترجمة (Subtitles)");
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_tracks);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(new TrackAdapter(getTracks(), player));
    }

    private List<TrackInfo> getTracks() {
        ArrayList arrayList = new ArrayList();
        if (this.trackType == 3) {
            arrayList.add(new TrackInfo(null, -1, "إيقاف (Off)", false));
        }
        UnmodifiableIterator<Tracks.Group> it = this.player.getCurrentTracks().getGroups().iterator();
        while (it.hasNext()) {
            Tracks.Group next = it.next();
            if (next.getType() == this.trackType) {
                for (int i = 0; i < next.length; i++) {
                    if (next.isTrackSupported(i)) {
                        arrayList.add(new TrackInfo(next.getMediaTrackGroup(), i, buildLabel(next.getTrackFormat(i)), next.isTrackSelected(i)));
                    }
                }
            }
        }
        return arrayList;
    }

    private String buildLabel(Format format) {
        if (format.label != null) {
            return format.label;
        }
        return format.language != null ? new Locale(format.language).getDisplayLanguage() : "Unknown Track";
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class TrackInfo {
        TrackGroup group;
        int index;
        boolean isSelected;
        String name;

        public TrackInfo(TrackGroup group, int index, String name, boolean isSelected) {
            this.group = group;
            this.index = index;
            this.name = name;
            this.isSelected = isSelected;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class TrackAdapter extends RecyclerView.Adapter<TrackAdapter.VH> {
        List<TrackInfo> items;
        Player player;

        public TrackAdapter(List<TrackInfo> items, Player player) {
            this.items = items;
            this.player = player;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public VH onCreateViewHolder(ViewGroup parent, int viewType) {
            return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_track_selection, parent, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(VH holder, int position) {
            final TrackInfo trackInfo = this.items.get(position);
            holder.name.setText(trackInfo.name);
            holder.check.setVisibility(trackInfo.isSelected ? 0 : 8);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.TrackSelectionDialog$TrackAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1725x7e40db3c(trackInfo, view);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-ui-tools-TrackSelectionDialog$TrackAdapter, reason: not valid java name */
        /* synthetic */ void m1725x7e40db3c(TrackInfo trackInfo, View view) {
            if (trackInfo.index == -1) {
                Player player = this.player;
                player.setTrackSelectionParameters(player.getTrackSelectionParameters().buildUpon().setTrackTypeDisabled(TrackSelectionDialog.this.trackType, true).build());
            } else {
                Player player2 = this.player;
                player2.setTrackSelectionParameters(player2.getTrackSelectionParameters().buildUpon().setTrackTypeDisabled(TrackSelectionDialog.this.trackType, false).setOverrideForType(new TrackSelectionOverride(trackInfo.group, trackInfo.index)).build());
            }
            TrackSelectionDialog.this.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.items.size();
        }

        class VH extends RecyclerView.ViewHolder {
            ImageView check;
            TextView name;

            VH(View v) {
                super(v);
                this.name = (TextView) v.findViewById(R.id.tv_track_name);
                this.check = (ImageView) v.findViewById(R.id.img_check);
            }
        }
    }
}
