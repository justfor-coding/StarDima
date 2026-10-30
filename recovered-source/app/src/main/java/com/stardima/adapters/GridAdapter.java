package com.stardima.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.palette.graphics.Palette;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.BitmapTransitionOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.models.video;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GridAdapter extends ListAdapter<video, GridAdapter.GridViewHolder> {
    private static final DiffUtil.ItemCallback<video> DIFF_CALLBACK = new DiffUtil.ItemCallback<video>() { // from class: com.stardima.adapters.GridAdapter.1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(video oldItem, video newItem) {
            return oldItem.getVideoId() == newItem.getVideoId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(video oldItem, video newItem) {
            return oldItem.equals(newItem);
        }
    };
    private final OnEpisodeActionListener actionListener;
    private final Context context;

    public interface OnEpisodeActionListener {
        void onDownloadEpisode(video videoItem);

        void onShowDetails(video videoItem);

        void onWatchEpisode(video videoItem);
    }

    public GridAdapter(Context context, OnEpisodeActionListener actionListener) {
        super(DIFF_CALLBACK);
        this.context = context;
        this.actionListener = actionListener;
    }

    public void addMore(List<video> newVideos) {
        ArrayList arrayList = new ArrayList(getCurrentList());
        arrayList.addAll(newVideos);
        submitList(arrayList);
    }

    public void clearList() {
        submitList(new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public GridViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new GridViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_video_grid, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(GridViewHolder holder, int position) {
        final video item = getItem(position);
        holder.textTitle.setText(item.getVideoName());
        holder.videoparent.setText(item.getVideoQuality());
        if (item.getEpisode_number() >= 0 && item.getSeason_number() != null && !item.getSeason_number().isEmpty()) {
            holder.epetitle.setVisibility(0);
            holder.imagePlayIcon.setVisibility(0);
            holder.epetitle.setText(" الحلقة " + item.getEpisode_number() + " الموسم " + item.getSeason_number());
        } else {
            holder.epetitle.setVisibility(8);
            holder.imagePlayIcon.setVisibility(8);
        }
        Glide.with(holder.imagePoster.getContext()).asBitmap().load(item.getVideoCover()).placeholder(R.color.brand_red).transition(BitmapTransitionOptions.withCrossFade()).centerCrop().into(new AnonymousClass2(holder));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.GridAdapter$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1015lambda$onBindViewHolder$0$comstardimaadaptersGridAdapter(item, view);
            }
        });
    }

    /* JADX INFO: renamed from: com.stardima.adapters.GridAdapter$2, reason: invalid class name */
    class AnonymousClass2 extends CustomTarget<Bitmap> {
        final /* synthetic */ GridViewHolder val$holder;

        AnonymousClass2(final GridViewHolder val$holder) {
            this.val$holder = val$holder;
        }

        public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
            this.val$holder.imagePoster.setImageBitmap(resource);
            Palette.Builder builderFrom = Palette.from(resource);
            final GridViewHolder gridViewHolder = this.val$holder;
            builderFrom.generate(new Palette.PaletteAsyncListener() { // from class: com.stardima.adapters.GridAdapter$2$$ExternalSyntheticLambda0
                @Override // androidx.palette.graphics.Palette.PaletteAsyncListener
                public final void onGenerated(Palette palette) {
                    GridAdapter.AnonymousClass2.lambda$onResourceReady$0(gridViewHolder, palette);
                }
            });
        }

        static /* synthetic */ void lambda$onResourceReady$0(GridViewHolder gridViewHolder, Palette palette) {
            if (palette != null) {
                gridViewHolder.gradientOverlay.setColorFilter(palette.getDarkVibrantColor(gridViewHolder.itemView.getContext().getResources().getColor(R.color.black)));
            }
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable placeholder) {
            this.val$holder.imagePoster.setImageDrawable(placeholder);
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-GridAdapter, reason: not valid java name */
    /* synthetic */ void m1015lambda$onBindViewHolder$0$comstardimaadaptersGridAdapter(video videoVar, View view) {
        MainActivity.openContentPage(videoVar.getVideoId(), this.context);
    }

    private void showEpisodeOptionsDialog(final video videoItem) {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.context, R.style.BottomDialogTheme);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.dialog_episode_options, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(android.R.color.transparent);
        }
        if (viewFindViewById != null) {
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.dialog_margin_ios);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.context.getResources().getColor(R.color.bg_dark));
            gradientDrawable.setCornerRadius(40.0f);
            viewFindViewById.setBackground(new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize));
            viewFindViewById.setElevation(12.0f);
        }
        bottomSheetDialog.setCancelable(true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.btn_close);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title_options);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.subtitle_options);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.btn_watch);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.btn_download);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.btn_details);
        textView.setText("الحلقة " + videoItem.getEpisode_number() + " • الموسم " + videoItem.getSeason_number());
        textView2.setText("اختر ما ترغب بفعله مع هذه الحلقة");
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.GridAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.GridAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1016xf18921e5(bottomSheetDialog, videoItem, view);
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.GridAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1017x5861e1a6(bottomSheetDialog, videoItem, view);
            }
        });
        linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.GridAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1018xbf3aa167(bottomSheetDialog, videoItem, view);
            }
        });
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$showEpisodeOptionsDialog$2$com-stardima-adapters-GridAdapter, reason: not valid java name */
    /* synthetic */ void m1016xf18921e5(BottomSheetDialog bottomSheetDialog, video videoVar, View view) {
        bottomSheetDialog.dismiss();
        OnEpisodeActionListener onEpisodeActionListener = this.actionListener;
        if (onEpisodeActionListener != null) {
            onEpisodeActionListener.onWatchEpisode(videoVar);
        }
    }

    /* JADX INFO: renamed from: lambda$showEpisodeOptionsDialog$3$com-stardima-adapters-GridAdapter, reason: not valid java name */
    /* synthetic */ void m1017x5861e1a6(BottomSheetDialog bottomSheetDialog, video videoVar, View view) {
        bottomSheetDialog.dismiss();
        OnEpisodeActionListener onEpisodeActionListener = this.actionListener;
        if (onEpisodeActionListener != null) {
            onEpisodeActionListener.onDownloadEpisode(videoVar);
        }
    }

    /* JADX INFO: renamed from: lambda$showEpisodeOptionsDialog$4$com-stardima-adapters-GridAdapter, reason: not valid java name */
    /* synthetic */ void m1018xbf3aa167(BottomSheetDialog bottomSheetDialog, video videoVar, View view) {
        bottomSheetDialog.dismiss();
        OnEpisodeActionListener onEpisodeActionListener = this.actionListener;
        if (onEpisodeActionListener != null) {
            onEpisodeActionListener.onShowDetails(videoVar);
        }
    }

    static class GridViewHolder extends RecyclerView.ViewHolder {
        TextView epetitle;
        ImageView gradientOverlay;
        ImageView imagePlayIcon;
        ImageView imagePoster;
        TextView textTitle;
        TextView videoparent;

        public GridViewHolder(View itemView) {
            super(itemView);
            this.gradientOverlay = (ImageView) itemView.findViewById(R.id.image_gradient_overlay);
            this.imagePoster = (ImageView) itemView.findViewById(R.id.imagePoster);
            this.textTitle = (TextView) itemView.findViewById(R.id.textTitle);
            this.epetitle = (TextView) itemView.findViewById(R.id.epetitle);
            this.imagePlayIcon = (ImageView) itemView.findViewById(R.id.imagePlayIcon);
            this.videoparent = (TextView) itemView.findViewById(R.id.videoparent);
        }
    }
}
