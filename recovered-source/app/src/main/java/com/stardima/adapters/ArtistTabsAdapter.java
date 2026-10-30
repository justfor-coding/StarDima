package com.stardima.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;
import com.stardima.models.Tab;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ArtistTabsAdapter extends RecyclerView.Adapter<ArtistTabsAdapter.ViewHolder> {
    private static final int VIEW_TYPE_ADD_BUTTON = 1;
    public static final int VIEW_TYPE_TAB = 0;
    private final Context context;
    private final OnTabClickListener listener;
    private final OnTabLongClickListener longClickListener;
    private int selectedPosition = 0;
    private List<Tab> tabs;

    public interface OnTabClickListener {
        void onArtistTabClick(Tab tab, int position);
    }

    public interface OnTabLongClickListener {
        void onArtistTabLongClick(Tab tab, int position);
    }

    public ArtistTabsAdapter(Context context, List<Tab> tabs, OnTabClickListener listener, OnTabLongClickListener longClickListener) {
        this.context = context;
        this.tabs = tabs;
        this.listener = listener;
        this.longClickListener = longClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new TabViewHolder(LayoutInflater.from(this.context).inflate(R.layout.tab_item, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        ((TabViewHolder) holder).bindTab(this.tabs.get(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabs.size();
    }

    public List<Tab> getTabs() {
        return this.tabs;
    }

    public void setTabs(List<Tab> newTabs) {
        this.tabs = newTabs;
        if (this.selectedPosition >= newTabs.size() && !newTabs.isEmpty()) {
            this.selectedPosition = newTabs.size() - 1;
        } else if (newTabs.isEmpty()) {
            this.selectedPosition = 0;
        }
        notifyDataSetChanged();
    }

    public int getSelectedPosition() {
        return this.selectedPosition;
    }

    public void setSelectedPosition(int position) {
        this.selectedPosition = position;
    }

    public static abstract class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View itemView) {
            super(itemView);
        }
    }

    class TabViewHolder extends ViewHolder {
        View indicatorView;
        LinearLayout tabContentLayout;
        ShapeableImageView tabImage;
        TextView tabTitle;

        TabViewHolder(View itemView) {
            super(itemView);
            this.tabImage = (ShapeableImageView) itemView.findViewById(R.id.tabImage);
            this.tabTitle = (TextView) itemView.findViewById(R.id.tabTitle);
            this.tabContentLayout = (LinearLayout) itemView.findViewById(R.id.tabContentLayout);
            this.indicatorView = itemView.findViewById(R.id.indicatorView);
        }

        void bindTab(final Tab tab, final int position) {
            this.tabTitle.setText(tab.getTitle());
            Glide.with(this.tabImage.getContext()).load(tab.getImage()).placeholder(R.color.brand_red).centerCrop().into(this.tabImage);
            float fDpToPx = dpToPx(12);
            ShapeableImageView shapeableImageView = this.tabImage;
            shapeableImageView.setShapeAppearanceModel(shapeableImageView.getShapeAppearanceModel().toBuilder().setAllCorners(0, fDpToPx).build());
            if (ArtistTabsAdapter.this.selectedPosition == position) {
                this.tabImage.setStrokeWidth(dpToPx(2));
                this.tabImage.setStrokeColor(ContextCompat.getColorStateList(this.itemView.getContext(), R.color.brand_red));
                this.indicatorView.setVisibility(0);
                animateView(this.tabContentLayout);
            } else {
                this.tabImage.setStrokeWidth(dpToPx(0));
                this.indicatorView.setVisibility(4);
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ArtistTabsAdapter$TabViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m978xec2ad35c(tab, view);
                }
            });
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.ArtistTabsAdapter$TabViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return m979x157f289d(tab, view);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$bindTab$0$com-stardima-adapters-ArtistTabsAdapter$TabViewHolder, reason: not valid java name */
        /* synthetic */ void m978xec2ad35c(Tab tab, View view) {
            ArtistTabsAdapter.this.listener.onArtistTabClick(tab, getAdapterPosition());
        }

        /* JADX INFO: renamed from: lambda$bindTab$1$com-stardima-adapters-ArtistTabsAdapter$TabViewHolder, reason: not valid java name */
        /* synthetic */ boolean m979x157f289d(Tab tab, View view) {
            if (ArtistTabsAdapter.this.longClickListener == null) {
                return false;
            }
            ArtistTabsAdapter.this.longClickListener.onArtistTabLongClick(tab, getAdapterPosition());
            return true;
        }

        private void animateView(View view) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
            alphaAnimation.setDuration(300L);
            view.startAnimation(alphaAnimation);
        }

        private int dpToPx(int dp) {
            return Math.round(dp * this.itemView.getContext().getResources().getDisplayMetrics().density);
        }
    }
}
