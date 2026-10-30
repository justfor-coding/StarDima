package com.stardima.adapters;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.ChatMessage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatVH> {
    private final String currentUserId;
    private final List<ChatMessage> messages = new ArrayList();
    private final SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault());

    public ChatAdapter(String currentUserId) {
        this.currentUserId = currentUserId;
    }

    public void addMessage(ChatMessage msg) {
        this.messages.add(msg);
        notifyItemInserted(this.messages.size() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.messages.get(i).getSenderId().equals(this.currentUserId) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ChatVH onCreateViewHolder(ViewGroup p, int t) {
        return new ChatVH(LayoutInflater.from(p.getContext()).inflate(t == 1 ? R.layout.item_chat_me : R.layout.item_chat_msg, p, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ChatVH h, int pos) {
        final ChatMessage chatMessage = this.messages.get(pos);
        h.text.setText(chatMessage.getMessage());
        if (h.time != null) {
            h.time.setText(this.timeFormat.format(new Date(chatMessage.getTimestamp())));
        }
        if (h.avatar != null) {
            Glide.with(h.itemView).load(chatMessage.getAvatar()).placeholder(R.drawable.profile).into(h.avatar);
        }
        if (h.senderName != null) {
            h.senderName.setText(chatMessage.getSenderName());
        }
        h.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.ChatAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ChatAdapter.lambda$onBindViewHolder$0(chatMessage, view);
            }
        });
        setAnimation(h.itemView);
    }

    static /* synthetic */ boolean lambda$onBindViewHolder$0(ChatMessage chatMessage, View view) {
        ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("chat_msg", chatMessage.getMessage()));
        Toast.makeText(view.getContext(), "تم نسخ النص", 0).show();
        return true;
    }

    private void setAnimation(View viewToAnimate) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(viewToAnimate.getContext(), android.R.anim.fade_in);
        animationLoadAnimation.setDuration(400L);
        viewToAnimate.startAnimation(animationLoadAnimation);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.messages.size();
    }

    static class ChatVH extends RecyclerView.ViewHolder {
        ImageView avatar;
        TextView senderName;
        TextView text;
        TextView time;

        ChatVH(View v) {
            super(v);
            this.text = (TextView) v.findViewById(R.id.chat_text);
            this.time = (TextView) v.findViewById(R.id.chat_time);
            this.avatar = (ImageView) v.findViewById(R.id.chat_avatar);
            this.senderName = (TextView) v.findViewById(R.id.chat_user_name);
        }
    }
}
