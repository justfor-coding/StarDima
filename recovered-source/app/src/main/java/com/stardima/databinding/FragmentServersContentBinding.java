package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentServersContentBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView serverListTitle;
    public final RecyclerView serversRecycler;
    public final LinearLayout serversRoot;

    private FragmentServersContentBinding(LinearLayout rootView, TextView serverListTitle, RecyclerView serversRecycler, LinearLayout serversRoot) {
        this.rootView = rootView;
        this.serverListTitle = serverListTitle;
        this.serversRecycler = serversRecycler;
        this.serversRoot = serversRoot;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentServersContentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentServersContentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_servers_content, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentServersContentBinding bind(View rootView) {
        int i = R.id.server_list_title;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.server_list_title);
        if (textView != null) {
            i = R.id.servers_recycler;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.servers_recycler);
            if (recyclerView != null) {
                LinearLayout linearLayout = (LinearLayout) rootView;
                return new FragmentServersContentBinding(linearLayout, textView, recyclerView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
