package com.stardima.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.stardima.R;
import com.stardima.models.Library;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LibraryHorizontalAdapter extends RecyclerView.Adapter<LibraryHorizontalAdapter.ViewHolder> {
    private final Context context;
    private final List<Library> items = new ArrayList();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Library item);

        void onItemLongClick(Library item, int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public LibraryHorizontalAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_video, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, final int position) {
        final Library library = this.items.get(position);
        holder.textTitle.setText(library.getTitle());
        Glide.with(this.context).load(library.getBackgroundUrl()).placeholder(R.color.shimmer_background).error(R.color.brand_red).into(holder.poster);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.LibraryHorizontalAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1022xb47cfb11(library, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.stardima.adapters.LibraryHorizontalAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return m1023xee479cf0(library, position, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-LibraryHorizontalAdapter, reason: not valid java name */
    /* synthetic */ void m1022xb47cfb11(Library library, View view) {
        OnItemClickListener onItemClickListener = this.listener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(library);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-LibraryHorizontalAdapter, reason: not valid java name */
    /* synthetic */ boolean m1023xee479cf0(Library library, int i, View view) {
        OnItemClickListener onItemClickListener = this.listener;
        if (onItemClickListener == null) {
            return false;
        }
        onItemClickListener.onItemLongClick(library, i);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    public void setData(List<Library> newItems) {
        if (newItems == null) {
            return;
        }
        this.items.clear();
        this.items.addAll(newItems);
        notifyDataSetChanged();
    }

    public void addData(List<Library> moreItems) {
        if (moreItems == null || moreItems.isEmpty()) {
            return;
        }
        int size = this.items.size();
        this.items.addAll(moreItems);
        notifyItemRangeInserted(size, moreItems.size());
    }

    public void removeItem(int position) {
        if (position < 0 || position >= this.items.size()) {
            return;
        }
        this.items.remove(position);
        notifyItemRemoved(position);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView poster;
        TextView textTitle;

        ViewHolder(View itemView) {
            super(itemView);
            this.poster = (ImageView) itemView.findViewById(R.id.imagePoster);
            this.textTitle = (TextView) itemView.findViewById(R.id.textTitle);
        }
    }
}
