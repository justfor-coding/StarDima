package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class HomeSectionShimmerAdapter extends RecyclerView.Adapter<HomeSectionShimmerAdapter.ShimmerViewHolder> {
    private final int itemCount;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ShimmerViewHolder holder, int position) {
    }

    public HomeSectionShimmerAdapter(int itemCount) {
        this.itemCount = itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ShimmerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ShimmerViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_section_shimmer, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemCount;
    }

    static class ShimmerViewHolder extends RecyclerView.ViewHolder {
        public ShimmerViewHolder(View itemView) {
            super(itemView);
        }
    }
}
