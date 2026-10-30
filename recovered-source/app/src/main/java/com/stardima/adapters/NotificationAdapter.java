package com.stardima.adapters;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.NotificationItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;
    private Context context;
    private List<Object> groupedList = new ArrayList();
    private OnNotificationClickListener listener;

    public interface OnNotificationClickListener {
        void onClick(NotificationItem item);
    }

    public NotificationAdapter(Context context, OnNotificationClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setData(List<NotificationItem> rawData) {
        this.groupedList = groupNotifications(rawData);
        notifyDataSetChanged();
    }

    private List<Object> groupNotifications(List<NotificationItem> items) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (NotificationItem notificationItem : items) {
            String lowerCase = notificationItem.getTimeAgo().toLowerCase();
            if (lowerCase.contains("second") || lowerCase.contains("minute") || lowerCase.contains("hour") || lowerCase.contains("now")) {
                if (!z) {
                    arrayList.add("اليوم");
                    z = true;
                }
            } else if (!lowerCase.contains("day") || getDays(lowerCase) >= 7) {
                if (!z2) {
                    arrayList.add("سابقاً");
                    z2 = true;
                }
            } else if (!z3) {
                arrayList.add("هذا الأسبوع");
                z3 = true;
            }
            arrayList.add(notificationItem);
        }
        return arrayList;
    }

    private int getDays(String time) {
        try {
            return Integer.parseInt(time.replaceAll("\\D+", ""));
        } catch (Exception unused) {
            return 10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return !(this.groupedList.get(i) instanceof String) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == 0) {
            return new HeaderViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_notification_header, parent, false));
        }
        return new ItemViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_notification_row, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        int i;
        if (getItemViewType(position) == 0) {
            ((HeaderViewHolder) holder).title.setText((String) this.groupedList.get(position));
            return;
        }
        ItemViewHolder itemViewHolder = (ItemViewHolder) holder;
        final NotificationItem notificationItem = (NotificationItem) this.groupedList.get(position);
        if (notificationItem.getActor() != null && notificationItem.getActor().avatar != null) {
            Glide.with(this.context).load(notificationItem.getActor().avatar).placeholder(R.drawable.logo).into(itemViewHolder.avatar);
        } else {
            itemViewHolder.avatar.setImageResource(R.drawable.logo);
        }
        String str = notificationItem.getActor() != null ? notificationItem.getActor().name : "مستخدم";
        String message = notificationItem.getMessage();
        if (!message.startsWith(str)) {
            message = str + " " + message;
        }
        SpannableString spannableString = new SpannableString(message);
        if (message.contains(str)) {
            spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        }
        itemViewHolder.message.setText(spannableString);
        itemViewHolder.time.setText(notificationItem.getTimeAgo());
        String type = notificationItem.getType() != null ? notificationItem.getType() : "";
        if (type.contains("like")) {
            i = R.drawable.heart_outline;
        } else if (type.contains("comment")) {
            i = R.drawable.comment;
        } else {
            i = type.contains("watch_party_invite") ? R.drawable.ic_airplay_ios : R.drawable.ic_notifications_black_24dp;
        }
        itemViewHolder.typeIcon.setImageResource(i);
        if (notificationItem.getVideo() != null && notificationItem.getVideo().cover != null) {
            itemViewHolder.videoCover.setVisibility(0);
            Glide.with(this.context).load(notificationItem.getVideo().cover).into(itemViewHolder.videoCover);
        } else {
            itemViewHolder.videoCover.setVisibility(8);
        }
        if (type.equals("watch_party_invite")) {
            itemViewHolder.itemView.setBackgroundColor(Color.parseColor("#1AEE1C24"));
        }
        itemViewHolder.unreadDot.setVisibility(notificationItem.isRead() ? 8 : 0);
        itemViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.NotificationAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1027xff43f343(notificationItem, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-NotificationAdapter, reason: not valid java name */
    /* synthetic */ void m1027xff43f343(NotificationItem notificationItem, View view) {
        this.listener.onClick(notificationItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.groupedList.size();
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView title;

        HeaderViewHolder(View view) {
            super(view);
            this.title = (TextView) view.findViewById(R.id.header_title);
        }
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {
        ImageView avatar;
        TextView message;
        TextView time;
        ImageView typeIcon;
        View unreadDot;
        ImageView videoCover;

        ItemViewHolder(View view) {
            super(view);
            this.avatar = (ImageView) view.findViewById(R.id.img_actor_avatar);
            this.videoCover = (ImageView) view.findViewById(R.id.img_video_cover);
            this.typeIcon = (ImageView) view.findViewById(R.id.img_type_icon);
            this.message = (TextView) view.findViewById(R.id.txt_message);
            this.time = (TextView) view.findViewById(R.id.txt_time);
            this.unreadDot = view.findViewById(R.id.view_unread_dot);
        }
    }
}
