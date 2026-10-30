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
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentSearchBinding implements ViewBinding {
    public final MaterialButton btnRetry;
    public final ImageButton clearButton;
    public final LinearLayout emptyLayout;
    public final LinearLayout errorLayout;
    public final TextView errorText;
    public final ImageButton filterButton;
    public final LinearLayout loadingLayout;
    public final TextView loadingText;
    public final ImageView noTabsImage;
    public final TextView noTabsText;
    public final LinearProgressIndicator progressBottomLinear;
    public final LinearProgressIndicator progressTop;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final EditText searchBar;
    public final LinearLayout searchBarContainer;
    public final RecyclerView searchRecyclerView;
    public final ImageButton sortButton;

    private FragmentSearchBinding(RelativeLayout rootView, MaterialButton btnRetry, ImageButton clearButton, LinearLayout emptyLayout, LinearLayout errorLayout, TextView errorText, ImageButton filterButton, LinearLayout loadingLayout, TextView loadingText, ImageView noTabsImage, TextView noTabsText, LinearProgressIndicator progressBottomLinear, LinearProgressIndicator progressTop, RelativeLayout rootLayout, EditText searchBar, LinearLayout searchBarContainer, RecyclerView searchRecyclerView, ImageButton sortButton) {
        this.rootView = rootView;
        this.btnRetry = btnRetry;
        this.clearButton = clearButton;
        this.emptyLayout = emptyLayout;
        this.errorLayout = errorLayout;
        this.errorText = errorText;
        this.filterButton = filterButton;
        this.loadingLayout = loadingLayout;
        this.loadingText = loadingText;
        this.noTabsImage = noTabsImage;
        this.noTabsText = noTabsText;
        this.progressBottomLinear = progressBottomLinear;
        this.progressTop = progressTop;
        this.rootLayout = rootLayout;
        this.searchBar = searchBar;
        this.searchBarContainer = searchBarContainer;
        this.searchRecyclerView = searchRecyclerView;
        this.sortButton = sortButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSearchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSearchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_search, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSearchBinding bind(View rootView) {
        int i = R.id.btn_retry;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_retry);
        if (materialButton != null) {
            i = R.id.clear_button;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.clear_button);
            if (imageButton != null) {
                i = R.id.empty_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_layout);
                if (linearLayout != null) {
                    i = R.id.error_layout;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.error_layout);
                    if (linearLayout2 != null) {
                        i = R.id.error_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.error_text);
                        if (textView != null) {
                            i = R.id.filter_button;
                            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.filter_button);
                            if (imageButton2 != null) {
                                i = R.id.loading_layout;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.loading_layout);
                                if (linearLayout3 != null) {
                                    i = R.id.loading_text;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.loading_text);
                                    if (textView2 != null) {
                                        i = R.id.noTabsImage;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.noTabsImage);
                                        if (imageView != null) {
                                            i = R.id.noTabsText;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.noTabsText);
                                            if (textView3 != null) {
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
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.search_bar_container);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.search_recycler_view;
                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.search_recycler_view);
                                                                if (recyclerView != null) {
                                                                    i = R.id.sort_button;
                                                                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.sort_button);
                                                                    if (imageButton3 != null) {
                                                                        return new FragmentSearchBinding(relativeLayout, materialButton, imageButton, linearLayout, linearLayout2, textView, imageButton2, linearLayout3, textView2, imageView, textView3, linearProgressIndicator, linearProgressIndicator2, relativeLayout, editText, linearLayout4, recyclerView, imageButton3);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
