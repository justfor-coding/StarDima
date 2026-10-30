package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomsheetServersBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final LinearLayout serverListContainer;
    public final LinearLayout serverListRoot;
    public final TextView serverListTitle;

    private BottomsheetServersBinding(LinearLayout rootView, LinearLayout serverListContainer, LinearLayout serverListRoot, TextView serverListTitle) {
        this.rootView = rootView;
        this.serverListContainer = serverListContainer;
        this.serverListRoot = serverListRoot;
        this.serverListTitle = serverListTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomsheetServersBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomsheetServersBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottomsheet_servers, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomsheetServersBinding bind(View rootView) {
        int i = R.id.server_list_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.server_list_container);
        if (linearLayout != null) {
            LinearLayout linearLayout2 = (LinearLayout) rootView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.server_list_title);
            if (textView != null) {
                return new BottomsheetServersBinding(linearLayout2, linearLayout, linearLayout2, textView);
            }
            i = R.id.server_list_title;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
