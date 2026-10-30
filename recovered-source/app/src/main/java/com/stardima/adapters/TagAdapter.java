package com.stardima.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.ui.dashboard.SearchActivity;
import com.vanniktech.ui.ColorKt;

/* JADX INFO: loaded from: classes3.dex */
public class TagAdapter extends ListAdapter<String, TagAdapter.TagViewHolder> {
    private static final DiffUtil.ItemCallback<String> DIFF_CALLBACK = new DiffUtil.ItemCallback<String>() { // from class: com.stardima.adapters.TagAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(String oldItem, String newItem) {
            return oldItem.equals(newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(String oldItem, String newItem) {
            return oldItem.equals(newItem);
        }
    };

    public TagAdapter() {
        super(DIFF_CALLBACK);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public TagViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new TagViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tag, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(TagViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class TagViewHolder extends RecyclerView.ViewHolder {
        TextView tagText;

        public TagViewHolder(View itemView) {
            super(itemView);
            this.tagText = (TextView) itemView.findViewById(R.id.tag_text);
        }

        public void bind(final String tag) {
            this.tagText.setText(ColorKt.HEX_PREFIX + tag);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.TagAdapter$TagViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TagAdapter.TagViewHolder.lambda$bind$0(tag, view);
                }
            });
        }

        static /* synthetic */ void lambda$bind$0(String str, View view) {
            Context context = view.getContext();
            Intent intent = new Intent(context, (Class<?>) SearchActivity.class);
            intent.putExtra("search_query", ColorKt.HEX_PREFIX + str);
            context.startActivity(intent);
        }
    }
}
