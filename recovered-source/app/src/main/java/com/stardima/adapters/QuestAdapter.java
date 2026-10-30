package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;
import com.stardima.models.QuestItem;
import com.stardima.ui.tools.QuestDetailsDialog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class QuestAdapter extends RecyclerView.Adapter<QuestAdapter.ViewHolder> {
    private List<QuestItem> items = new ArrayList();
    private final OnClaimListener listener;

    public interface OnClaimListener {
        void onClaim(QuestItem quest);
    }

    public QuestAdapter(OnClaimListener listener) {
        this.listener = listener;
    }

    public void submitList(List<QuestItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quest, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        final QuestItem questItem = this.items.get(position);
        holder.desc.setText(questItem.description);
        holder.progressBar.setProgress(questItem.getProgressPercent());
        holder.progressText.setText(questItem.currentCount + " / " + questItem.targetCount);
        holder.rewardAmount.setText("+" + questItem.rewardCoins);
        if (questItem.isClaimed) {
            holder.btnClaim.setVisibility(8);
            holder.rewardLayout.setVisibility(8);
            holder.imgCompleted.setVisibility(0);
            holder.progressBar.setAlpha(0.5f);
        } else if (questItem.currentCount >= questItem.targetCount) {
            holder.btnClaim.setVisibility(0);
            holder.rewardLayout.setVisibility(8);
            holder.imgCompleted.setVisibility(8);
            holder.progressBar.setAlpha(1.0f);
        } else {
            holder.btnClaim.setVisibility(8);
            holder.rewardLayout.setVisibility(0);
            holder.imgCompleted.setVisibility(8);
            holder.progressBar.setAlpha(1.0f);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.QuestAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestDetailsDialog.showQuest(view.getContext(), questItem);
            }
        });
        holder.btnClaim.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.QuestAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1029lambda$onBindViewHolder$1$comstardimaadaptersQuestAdapter(questItem, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-QuestAdapter, reason: not valid java name */
    /* synthetic */ void m1029lambda$onBindViewHolder$1$comstardimaadaptersQuestAdapter(QuestItem questItem, View view) {
        this.listener.onClaim(questItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<QuestItem> list = this.items;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialButton btnClaim;
        TextView desc;
        ImageView imgCompleted;
        LinearProgressIndicator progressBar;
        TextView progressText;
        TextView rewardAmount;
        LinearLayout rewardLayout;

        public ViewHolder(View itemView) {
            super(itemView);
            this.desc = (TextView) itemView.findViewById(R.id.tv_quest_desc);
            this.progressText = (TextView) itemView.findViewById(R.id.tv_progress_text);
            this.progressBar = (LinearProgressIndicator) itemView.findViewById(R.id.quest_progress);
            this.rewardLayout = (LinearLayout) itemView.findViewById(R.id.layout_reward_info);
            this.rewardAmount = (TextView) itemView.findViewById(R.id.tv_reward_amount);
            this.btnClaim = (MaterialButton) itemView.findViewById(R.id.btn_claim);
            this.imgCompleted = (ImageView) itemView.findViewById(R.id.img_completed);
        }
    }
}
