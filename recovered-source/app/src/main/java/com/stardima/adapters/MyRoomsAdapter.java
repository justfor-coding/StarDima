package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.stardima.R;
import com.stardima.response.WatchPartyResponses;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MyRoomsAdapter extends RecyclerView.Adapter<MyRoomsAdapter.RoomVH> {
    private final String currentUserId;
    private List<WatchPartyResponses.CreateResponse.RoomData> list = new ArrayList();
    private final RoomActionListener listener;

    public interface RoomActionListener {
        void onExit(WatchPartyResponses.CreateResponse.RoomData room, boolean isHost);

        void onJoin(WatchPartyResponses.CreateResponse.RoomData room);
    }

    public MyRoomsAdapter(String currentUserId, RoomActionListener listener) {
        this.currentUserId = currentUserId;
        this.listener = listener;
    }

    public void setData(List<WatchPartyResponses.CreateResponse.RoomData> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RoomVH onCreateViewHolder(ViewGroup parent, int viewType) {
        return new RoomVH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_card, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RoomVH holder, int position) {
        final WatchPartyResponses.CreateResponse.RoomData roomData = this.list.get(position);
        final boolean zEquals = String.valueOf(roomData.host.id).equals(this.currentUserId);
        holder.title.setText(roomData.videoTitle);
        holder.subtitle.setText(roomData.videoSubtitle);
        Glide.with(holder.itemView).load(roomData.videoCover).transform(new CenterCrop()).placeholder(R.color.bg_dark).into(holder.cover);
        if (zEquals) {
            holder.badgeText.setText("مضيف");
            holder.badgeLayout.setBackgroundResource(R.drawable.bg_speed_pill);
            holder.hostAvatar.setVisibility(8);
        } else {
            holder.badgeText.setText(roomData.host.name);
            holder.badgeLayout.setBackgroundResource(R.drawable.bg_circle_glass);
            holder.hostAvatar.setVisibility(0);
            Glide.with(holder.itemView).load(roomData.host.name).into(holder.hostAvatar);
        }
        holder.btnAction.setImageResource(zEquals ? R.drawable.trash : R.drawable.ic_close);
        holder.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.MyRoomsAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1024lambda$onBindViewHolder$0$comstardimaadaptersMyRoomsAdapter(roomData, zEquals, view);
            }
        });
        holder.btnJoin.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.MyRoomsAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1025lambda$onBindViewHolder$1$comstardimaadaptersMyRoomsAdapter(roomData, view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.MyRoomsAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1026lambda$onBindViewHolder$2$comstardimaadaptersMyRoomsAdapter(roomData, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-MyRoomsAdapter, reason: not valid java name */
    /* synthetic */ void m1024lambda$onBindViewHolder$0$comstardimaadaptersMyRoomsAdapter(WatchPartyResponses.CreateResponse.RoomData roomData, boolean z, View view) {
        this.listener.onExit(roomData, z);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-MyRoomsAdapter, reason: not valid java name */
    /* synthetic */ void m1025lambda$onBindViewHolder$1$comstardimaadaptersMyRoomsAdapter(WatchPartyResponses.CreateResponse.RoomData roomData, View view) {
        this.listener.onJoin(roomData);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$2$com-stardima-adapters-MyRoomsAdapter, reason: not valid java name */
    /* synthetic */ void m1026lambda$onBindViewHolder$2$comstardimaadaptersMyRoomsAdapter(WatchPartyResponses.CreateResponse.RoomData roomData, View view) {
        this.listener.onJoin(roomData);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    static class RoomVH extends RecyclerView.ViewHolder {
        LinearLayout badgeLayout;
        TextView badgeText;
        ImageView btnAction;
        ImageView btnJoin;
        ImageView cover;
        ImageView hostAvatar;
        TextView subtitle;
        TextView title;

        RoomVH(View v) {
            super(v);
            this.cover = (ImageView) v.findViewById(R.id.img_room_cover);
            this.hostAvatar = (ImageView) v.findViewById(R.id.img_host_avatar);
            this.btnJoin = (ImageView) v.findViewById(R.id.btn_join);
            this.btnAction = (ImageView) v.findViewById(R.id.btn_action);
            this.title = (TextView) v.findViewById(R.id.tv_room_title);
            this.subtitle = (TextView) v.findViewById(R.id.tv_room_subtitle);
            this.badgeText = (TextView) v.findViewById(R.id.tv_badge_text);
            this.badgeLayout = (LinearLayout) v.findViewById(R.id.badge_host);
        }
    }
}
