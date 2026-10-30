package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomsheetAddToMylistBinding implements ViewBinding {
    public final LinearLayout optionFavorites;
    public final LinearLayout optionWatchLater;
    public final LinearLayout optionWatchingNow;
    private final FrameLayout rootView;
    public final TextView textWatchLater;
    public final TextView textWatched;
    public final TextView textWatchingNow;
    public final TextView titleAddToList;
    public final ImageView toggleFavorites;
    public final ImageView toggleWatchLater;
    public final ImageView toggleWatchingNow;

    private BottomsheetAddToMylistBinding(FrameLayout rootView, LinearLayout optionFavorites, LinearLayout optionWatchLater, LinearLayout optionWatchingNow, TextView textWatchLater, TextView textWatched, TextView textWatchingNow, TextView titleAddToList, ImageView toggleFavorites, ImageView toggleWatchLater, ImageView toggleWatchingNow) {
        this.rootView = rootView;
        this.optionFavorites = optionFavorites;
        this.optionWatchLater = optionWatchLater;
        this.optionWatchingNow = optionWatchingNow;
        this.textWatchLater = textWatchLater;
        this.textWatched = textWatched;
        this.textWatchingNow = textWatchingNow;
        this.titleAddToList = titleAddToList;
        this.toggleFavorites = toggleFavorites;
        this.toggleWatchLater = toggleWatchLater;
        this.toggleWatchingNow = toggleWatchingNow;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static BottomsheetAddToMylistBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomsheetAddToMylistBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottomsheet_add_to_mylist, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomsheetAddToMylistBinding bind(View rootView) {
        int i = R.id.option_favorites;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.option_favorites);
        if (linearLayout != null) {
            i = R.id.option_watch_later;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.option_watch_later);
            if (linearLayout2 != null) {
                i = R.id.option_watching_now;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.option_watching_now);
                if (linearLayout3 != null) {
                    i = R.id.text_watch_later;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_watch_later);
                    if (textView != null) {
                        i = R.id.text_watched;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_watched);
                        if (textView2 != null) {
                            i = R.id.text_watching_now;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_watching_now);
                            if (textView3 != null) {
                                i = R.id.title_add_to_list;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title_add_to_list);
                                if (textView4 != null) {
                                    i = R.id.toggle_favorites;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.toggle_favorites);
                                    if (imageView != null) {
                                        i = R.id.toggle_watch_later;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.toggle_watch_later);
                                        if (imageView2 != null) {
                                            i = R.id.toggle_watching_now;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.toggle_watching_now);
                                            if (imageView3 != null) {
                                                return new BottomsheetAddToMylistBinding((FrameLayout) rootView, linearLayout, linearLayout2, linearLayout3, textView, textView2, textView3, textView4, imageView, imageView2, imageView3);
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
