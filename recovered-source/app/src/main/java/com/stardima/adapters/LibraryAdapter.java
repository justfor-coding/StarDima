package com.stardima.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.models.Library;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LibraryAdapter extends RecyclerView.Adapter<LibraryAdapter.GridViewHolder> {
    private final Context context;
    private OnLibraryItemLongClickListener longClickListener;
    private final List<Library> videoList;

    public interface OnLibraryItemLongClickListener {
        void onItemLongPressed(Library library, int position);
    }

    public void setOnLibraryItemLongClickListener(OnLibraryItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public LibraryAdapter(Context context, List<Library> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    public void addMore(List<Library> newItems) {
        int size = this.videoList.size();
        this.videoList.addAll(newItems);
        notifyItemRangeInserted(size, newItems.size());
    }

    public void clear() {
        this.videoList.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public GridViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new GridViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_video_grid, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(GridViewHolder holder, final int position) {
        final Library library = this.videoList.get(position);
        holder.textTitle.setText(library.getTitle());
        Glide.with(this.context).load(library.getBackgroundUrl()).placeholder(R.color.shimmer_background).error(R.color.brand_red).into(holder.imagePoster);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.LibraryAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1020lambda$onBindViewHolder$0$comstardimaadaptersLibraryAdapter(library, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.LibraryAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return m1021lambda$onBindViewHolder$1$comstardimaadaptersLibraryAdapter(library, position, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-LibraryAdapter, reason: not valid java name */
    /* synthetic */ void m1020lambda$onBindViewHolder$0$comstardimaadaptersLibraryAdapter(Library library, View view) {
        if (library.getContentType().equals("series") || library.getContentType().equals("movie")) {
            MainActivity.openContentPage(library.getId(), this.context);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-LibraryAdapter, reason: not valid java name */
    /* synthetic */ boolean m1021lambda$onBindViewHolder$1$comstardimaadaptersLibraryAdapter(Library library, int i, View view) {
        OnLibraryItemLongClickListener onLibraryItemLongClickListener = this.longClickListener;
        if (onLibraryItemLongClickListener == null) {
            return false;
        }
        onLibraryItemLongClickListener.onItemLongPressed(library, i);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Library> list = this.videoList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public static class GridViewHolder extends RecyclerView.ViewHolder {
        TextView epetitle;
        ImageView imagePoster;
        TextView textTitle;

        public GridViewHolder(View itemView) {
            super(itemView);
            this.imagePoster = (ImageView) itemView.findViewById(R.id.imagePoster);
            this.textTitle = (TextView) itemView.findViewById(R.id.textTitle);
            this.epetitle = (TextView) itemView.findViewById(R.id.epetitle);
        }
    }

    public void setData(List<Library> newVideoList) {
        this.videoList.clear();
        if (newVideoList != null) {
            this.videoList.addAll(newVideoList);
        }
        notifyDataSetChanged();
    }

    public void appendData(List<Library> newVideoList) {
        if (newVideoList != null) {
            int size = this.videoList.size();
            this.videoList.addAll(newVideoList);
            notifyItemRangeInserted(size, newVideoList.size());
        }
    }

    public void updateData(List<Library> newVideoList) {
        this.videoList.clear();
        if (newVideoList != null) {
            this.videoList.addAll(newVideoList);
        }
        notifyDataSetChanged();
    }

    public void removeItem(int position) {
        if (position < 0 || position >= this.videoList.size()) {
            return;
        }
        this.videoList.remove(position);
        notifyItemRemoved(position);
    }
}
