package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.models.video;

/* JADX INFO: loaded from: classes3.dex */
public class ImageGridAdapter extends ListAdapter<video, RecyclerView.ViewHolder> {
    private static final DiffUtil.ItemCallback<video> DIFF_CALLBACK = new DiffUtil.ItemCallback<video>() { // from class: com.stardima.adapters.ImageGridAdapter.2
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(video oldItem, video newItem) {
            return oldItem.getVideoId() == newItem.getVideoId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(video oldItem, video newItem) {
            return oldItem.equals(newItem);
        }
    };
    private static final int VIEW_TYPE_GRID = 1;
    private static final int VIEW_TYPE_LIST = 2;
    private boolean isListView;

    public ImageGridAdapter() {
        super(DIFF_CALLBACK);
        this.isListView = false;
    }

    public void setListView(boolean listView) {
        this.isListView = listView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.isListView ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 2) {
            return new ListViewHolder(layoutInflaterFrom.inflate(R.layout.item_search_list, parent, false));
        }
        return new GridViewHolder(layoutInflaterFrom.inflate(R.layout.item_search_image, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder holder, int position) {
        final video item = getItem(position);
        if (holder.getItemViewType() == 2) {
            ListViewHolder listViewHolder = (ListViewHolder) holder;
            Glide.with(listViewHolder.itemView.getContext()).load(item.getVideoCover()).placeholder(R.color.shimmer_background).into(listViewHolder.poster);
            listViewHolder.title.setText(item.getVideoName());
            listViewHolder.description.setText(item.getVideoDescription());
            listViewHolder.year.setText(item.getVideoRelease());
            listViewHolder.quality.setText(item.getVideoQuality());
            listViewHolder.gener.setText(item.getVideoParent());
        } else {
            GridViewHolder gridViewHolder = (GridViewHolder) holder;
            Glide.with(gridViewHolder.itemView.getContext()).load(item.getVideoCover()).placeholder(R.color.shimmer_background).error(R.color.brand_red).into(gridViewHolder.imageView);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ImageGridAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity.openContentPage(item.getVideoId(), holder.itemView.getContext());
            }
        });
    }

    static class GridViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        GridViewHolder(View itemView) {
            super(itemView);
            this.imageView = (ImageView) itemView.findViewById(R.id.img_card);
        }
    }

    static class ListViewHolder extends RecyclerView.ViewHolder {
        TextView description;
        TextView gener;
        ImageView poster;
        TextView quality;
        TextView title;
        TextView year;

        ListViewHolder(View itemView) {
            super(itemView);
            this.poster = (ImageView) itemView.findViewById(R.id.item_poster_image);
            this.title = (TextView) itemView.findViewById(R.id.item_title);
            this.description = (TextView) itemView.findViewById(R.id.item_description);
            this.year = (TextView) itemView.findViewById(R.id.item_year);
            this.quality = (TextView) itemView.findViewById(R.id.item_quality);
            this.gener = (TextView) itemView.findViewById(R.id.item_gener);
        }
    }
}
