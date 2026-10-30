package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivitySearchBinding implements ViewBinding {
    public final ImageButton clearButton;
    public final LinearLayout emptyLayout;
    public final ImageButton filterButton;
    public final ImageView noTabsImage;
    public final TextView noTabsText;
    public final LinearProgressIndicator progressBottomLinear;
    public final LinearProgressIndicator progressTop;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final EditText searchBar;
    public final LinearLayout searchBarContainer;
    public final RecyclerView searchRecyclerView;
    public final LinearLayout statusbar;

    private ActivitySearchBinding(RelativeLayout rootView, ImageButton clearButton, LinearLayout emptyLayout, ImageButton filterButton, ImageView noTabsImage, TextView noTabsText, LinearProgressIndicator progressBottomLinear, LinearProgressIndicator progressTop, RelativeLayout rootLayout, EditText searchBar, LinearLayout searchBarContainer, RecyclerView searchRecyclerView, LinearLayout statusbar) {
        this.rootView = rootView;
        this.clearButton = clearButton;
        this.emptyLayout = emptyLayout;
        this.filterButton = filterButton;
        this.noTabsImage = noTabsImage;
        this.noTabsText = noTabsText;
        this.progressBottomLinear = progressBottomLinear;
        this.progressTop = progressTop;
        this.rootLayout = rootLayout;
        this.searchBar = searchBar;
        this.searchBarContainer = searchBarContainer;
        this.searchRecyclerView = searchRecyclerView;
        this.statusbar = statusbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySearchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivitySearchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_search, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySearchBinding bind(View rootView) {
        int i = R.id.clear_button;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.clear_button);
        if (imageButton != null) {
            i = R.id.empty_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_layout);
            if (linearLayout != null) {
                i = R.id.filter_button;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.filter_button);
                if (imageButton2 != null) {
                    i = R.id.noTabsImage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.noTabsImage);
                    if (imageView != null) {
                        i = R.id.noTabsText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.noTabsText);
                        if (textView != null) {
                            i = R.id.progress_bottom_linear;
                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.progress_bottom_linear);
                            if (linearProgressIndicator != null) {
                                i = R.id.progress_top;
                                LinearProgressIndicator linearProgressIndicator2 = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.progress_top);
                                if (linearProgressIndicator2 != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                    i = R.id.search_bar;
                                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.search_bar);
                                    if (editText != null) {
                                        i = R.id.search_bar_container;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.search_bar_container);
                                        if (linearLayout2 != null) {
                                            i = R.id.search_recycler_view;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.search_recycler_view);
                                            if (recyclerView != null) {
                                                i = R.id.statusbar;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.statusbar);
                                                if (linearLayout3 != null) {
                                                    return new ActivitySearchBinding(relativeLayout, imageButton, linearLayout, imageButton2, imageView, textView, linearProgressIndicator, linearProgressIndicator2, relativeLayout, editText, linearLayout2, recyclerView, linearLayout3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
