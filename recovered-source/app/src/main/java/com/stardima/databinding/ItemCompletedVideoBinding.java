package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCompletedVideoBinding implements ViewBinding {
    private final CardView rootView;
    public final TextView videoDesc;
    public final TextView videoDownloadCount;
    public final ImageView videoPoster;
    public final TextView videoTitle;

    private ItemCompletedVideoBinding(CardView rootView, TextView videoDesc, TextView videoDownloadCount, ImageView videoPoster, TextView videoTitle) {
        this.rootView = rootView;
        this.videoDesc = videoDesc;
        this.videoDownloadCount = videoDownloadCount;
        this.videoPoster = videoPoster;
        this.videoTitle = videoTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemCompletedVideoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCompletedVideoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_completed_video, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemCompletedVideoBinding bind(View rootView) {
        int i = R.id.video_desc;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.video_desc);
        if (textView != null) {
            i = R.id.video_download_count;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.video_download_count);
            if (textView2 != null) {
                i = R.id.video_poster;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.video_poster);
                if (imageView != null) {
                    i = R.id.video_title;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.video_title);
                    if (textView3 != null) {
                        return new ItemCompletedVideoBinding((CardView) rootView, textView, textView2, imageView, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
