package com.stardima.adapters;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.palette.graphics.Palette;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.BitmapTransitionOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.models.video;

/* JADX INFO: loaded from: classes3.dex */
public class SliderAdapter extends ListAdapter<video, SliderAdapter.SliderViewHolder> {
    private static final DiffUtil.ItemCallback<video> DIFF_CALLBACK = new DiffUtil.ItemCallback<video>() { // from class: com.stardima.adapters.SliderAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(video oldItem, video newItem) {
            return oldItem.getVideoId() == newItem.getVideoId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(video oldItem, video newItem) {
            return oldItem.equals(newItem);
        }
    };

    public SliderAdapter() {
        super(DIFF_CALLBACK);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SliderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new SliderViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_slider, parent, false));
    }

    public int getRealPosition(int position) {
        int itemCount = super.getItemCount();
        if (itemCount == 0) {
            return 0;
        }
        return position % itemCount;
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int itemCount = super.getItemCount();
        if (itemCount > 1) {
            return Integer.MAX_VALUE;
        }
        return itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final SliderViewHolder holder, int position) {
        final video videoVar = getCurrentList().get(getRealPosition(position));
        Glide.with(holder.imageThumbnail.getContext()).asBitmap().load(videoVar.getVideoCover()).placeholder(R.color.brand_red).transition(BitmapTransitionOptions.withCrossFade()).centerCrop().into(new AnonymousClass2(holder));
        holder.title.setText(videoVar.getVideoName());
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.SliderAdapter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity.openContentPage(videoVar.getVideoId(), holder.itemView.getContext());
            }
        });
        String videoParent = videoVar.getVideoParent();
        if (videoParent != null && !videoParent.isEmpty()) {
            holder.tagText.setText(videoParent);
            holder.tagText.setVisibility(0);
        } else {
            holder.tagText.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.stardima.adapters.SliderAdapter$2, reason: invalid class name */
    class AnonymousClass2 extends CustomTarget<Bitmap> {
        final /* synthetic */ SliderViewHolder val$holder;

        AnonymousClass2(final SliderViewHolder val$holder) {
            this.val$holder = val$holder;
        }

        public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
            this.val$holder.imageThumbnail.setImageBitmap(resource);
            Palette.Builder builderFrom = Palette.from(resource);
            final SliderViewHolder sliderViewHolder = this.val$holder;
            builderFrom.generate(new Palette.PaletteAsyncListener() { // from class: com.stardima.adapters.SliderAdapter$2$$ExternalSyntheticLambda0
                @Override // androidx.palette.graphics.Palette.PaletteAsyncListener
                public final void onGenerated(Palette palette) {
                    SliderAdapter.AnonymousClass2.lambda$onResourceReady$0(sliderViewHolder, palette);
                }
            });
        }

        static /* synthetic */ void lambda$onResourceReady$0(SliderViewHolder sliderViewHolder, Palette palette) {
            if (palette != null) {
                sliderViewHolder.gradientOverlay.setColorFilter(palette.getDarkVibrantColor(sliderViewHolder.itemView.getContext().getResources().getColor(R.color.black)));
            }
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable placeholder) {
            this.val$holder.imageThumbnail.setImageDrawable(placeholder);
        }
    }

    static class SliderViewHolder extends RecyclerView.ViewHolder {
        ImageView gradientOverlay;
        ImageView imageThumbnail;
        TextView tagText;
        TextView title;

        public SliderViewHolder(View itemView) {
            super(itemView);
            this.imageThumbnail = (ImageView) itemView.findViewById(R.id.image_thumbnail);
            this.gradientOverlay = (ImageView) itemView.findViewById(R.id.image_gradient_overlay);
            this.title = (TextView) itemView.findViewById(R.id.title);
            this.tagText = (TextView) itemView.findViewById(R.id.text_tag);
        }
    }
}
