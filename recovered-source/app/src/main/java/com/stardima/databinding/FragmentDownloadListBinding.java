package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDownloadListBinding implements ViewBinding {
    public final ImageView ivEmptyState;
    public final LinearLayout layoutEmptyState;
    public final RecyclerView recyclerViewDownloads;
    private final RelativeLayout rootView;
    public final TextView tvEmptyState;

    private FragmentDownloadListBinding(RelativeLayout rootView, ImageView ivEmptyState, LinearLayout layoutEmptyState, RecyclerView recyclerViewDownloads, TextView tvEmptyState) {
        this.rootView = rootView;
        this.ivEmptyState = ivEmptyState;
        this.layoutEmptyState = layoutEmptyState;
        this.recyclerViewDownloads = recyclerViewDownloads;
        this.tvEmptyState = tvEmptyState;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDownloadListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDownloadListBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_download_list, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDownloadListBinding bind(View rootView) {
        int i = R.id.iv_empty_state;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_empty_state);
        if (imageView != null) {
            i = R.id.layout_empty_state;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.layout_empty_state);
            if (linearLayout != null) {
                i = R.id.recycler_view_downloads;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.recycler_view_downloads);
                if (recyclerView != null) {
                    i = R.id.tv_empty_state;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_empty_state);
                    if (textView != null) {
                        return new FragmentDownloadListBinding((RelativeLayout) rootView, imageView, linearLayout, recyclerView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
