package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;
import com.stardima.models.Tab;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TabsAdapter extends RecyclerView.Adapter<TabsAdapter.TabViewHolder> {
    private List<Tab> selectedTabs = new ArrayList();
    private List<Tab> tabList;

    public TabsAdapter(List<Tab> tabList) {
        this.tabList = tabList;
    }

    public List<Tab> getSelectedTabs() {
        return this.selectedTabs;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public TabViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new TabViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.add_tab_item, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final TabViewHolder holder, int position) {
        Tab tab = this.tabList.get(position);
        holder.tabTitle.setText(tab.getTitle());
        Glide.with(holder.tabImage.getContext()).load(tab.getImage()).placeholder(R.color.brand_red).centerCrop().into(holder.tabImage);
        holder.tabImage.setShapeAppearanceModel(holder.tabImage.getShapeAppearanceModel().toBuilder().setAllCorners(0, holder.dpToPx(12)).build());
        holder.selectionIndicator.setVisibility(this.selectedTabs.contains(tab) ? 0 : 4);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.TabsAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1037lambda$onBindViewHolder$0$comstardimaadaptersTabsAdapter(holder, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-TabsAdapter, reason: not valid java name */
    /* synthetic */ void m1037lambda$onBindViewHolder$0$comstardimaadaptersTabsAdapter(TabViewHolder tabViewHolder, View view) {
        int adapterPosition = tabViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return;
        }
        Tab tab = this.tabList.get(adapterPosition);
        if (this.selectedTabs.contains(tab)) {
            this.selectedTabs.remove(tab);
            tabViewHolder.selectionIndicator.setVisibility(4);
        } else {
            this.selectedTabs.add(tab);
            tabViewHolder.selectionIndicator.setVisibility(0);
        }
        notifyItemChanged(adapterPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabList.size();
    }

    static class TabViewHolder extends RecyclerView.ViewHolder {
        View selectionIndicator;
        LinearLayout tabContentLayout;
        ShapeableImageView tabImage;
        TextView tabTitle;

        public TabViewHolder(View itemView) {
            super(itemView);
            this.tabContentLayout = (LinearLayout) itemView.findViewById(R.id.tabContentLayout);
            this.tabTitle = (TextView) itemView.findViewById(R.id.tabTitle);
            this.tabImage = (ShapeableImageView) itemView.findViewById(R.id.tabImage);
            this.selectionIndicator = itemView.findViewById(R.id.selectionIndicator);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int dpToPx(int dp) {
            return Math.round(dp * this.itemView.getContext().getResources().getDisplayMetrics().density);
        }
    }
}
