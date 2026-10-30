package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.response.UserStatsResponse;
import com.stardima.ui.tools.QuestDetailsDialog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BadgeAdapter extends RecyclerView.Adapter<BadgeAdapter.ViewHolder> {
    private List<UserStatsResponse.BadgeItem> items = new ArrayList();

    public void submitList(List<UserStatsResponse.BadgeItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_badge_grid, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        final UserStatsResponse.BadgeItem badgeItem = this.items.get(position);
        holder.name.setText(badgeItem.name);
        Glide.with(holder.itemView).load(badgeItem.icon).into(holder.icon);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.BadgeAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestDetailsDialog.showBadge(view.getContext(), badgeItem);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UserStatsResponse.BadgeItem> list = this.items;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView icon;
        TextView name;

        public ViewHolder(View itemView) {
            super(itemView);
            this.icon = (ImageView) itemView.findViewById(R.id.img_badge);
            this.name = (TextView) itemView.findViewById(R.id.tv_badge_name);
        }
    }
}
