package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.User;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OnlineUsersAdapter extends RecyclerView.Adapter<OnlineUsersAdapter.VH> {
    private List<User> users = new ArrayList();

    public void updateList(List<User> newList) {
        this.users = newList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VH onCreateViewHolder(ViewGroup p, int t) {
        return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_user_circle_small, p, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH h, int pos) {
        Glide.with(h.itemView).load(this.users.get(pos).getAvatar()).placeholder(R.drawable.profile).into(h.img);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.users.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;

        VH(View v) {
            super(v);
            this.img = (ImageView) v.findViewById(R.id.user_avatar);
        }
    }
}
