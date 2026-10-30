package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class InviteUsersAdapter extends RecyclerView.Adapter<InviteUsersAdapter.VH> {
    private List<User> list = new ArrayList();
    private final Set<Long> selectedIds = new HashSet();

    public void setData(List<User> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    public List<Long> getSelectedIds() {
        return new ArrayList(this.selectedIds);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VH onCreateViewHolder(ViewGroup p, int t) {
        return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_user_invite, p, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH holder, final int pos) {
        final User user = this.list.get(pos);
        holder.name.setText(user.getName());
        holder.handle.setText("@" + (user.getUsername() != null ? user.getUsername() : "user" + user.getId()));
        Glide.with(holder.itemView).load(user.getAvatar()).placeholder(R.drawable.profile).into(holder.avatar);
        final boolean zContains = this.selectedIds.contains(Long.valueOf(user.getId()));
        holder.unselectedRing.setVisibility(zContains ? 8 : 0);
        holder.checkBadge.setVisibility(zContains ? 0 : 8);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.InviteUsersAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1019xbcc99a91(zContains, user, pos, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-InviteUsersAdapter, reason: not valid java name */
    /* synthetic */ void m1019xbcc99a91(boolean z, User user, int i, View view) {
        if (z) {
            this.selectedIds.remove(Long.valueOf(user.getId()));
        } else {
            this.selectedIds.add(Long.valueOf(user.getId()));
        }
        notifyItemChanged(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView avatar;
        ImageView checkBadge;
        TextView handle;
        TextView name;
        View unselectedRing;

        VH(View v) {
            super(v);
            this.avatar = (ImageView) v.findViewById(R.id.user_avatar);
            this.checkBadge = (ImageView) v.findViewById(R.id.check_badge);
            this.unselectedRing = v.findViewById(R.id.unselected_ring);
            this.name = (TextView) v.findViewById(R.id.user_name);
            this.handle = (TextView) v.findViewById(R.id.user_handle);
        }
    }
}
