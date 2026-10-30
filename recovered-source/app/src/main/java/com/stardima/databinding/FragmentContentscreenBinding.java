package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.tabs.TabLayout;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentContentscreenBinding implements ViewBinding {
    public final LinearLayout addtonylistbtn;
    public final TextView ayamal3ardtxt;
    public final ImageView buttonAlert;
    public final ImageView buttonClose;
    public final LinearLayout buttonDownload;
    public final LinearLayout buttonPlay;
    public final LinearLayout commentbtn;
    public final NestedScrollView contentScroll;
    public final RecyclerView epeandmorerv;
    public final ImageView imageTrailerThumbnail;
    public final ProgressBar progressBar;
    private final FrameLayout rootView;
    public final ChipGroup seasonChipGroup;
    public final LinearLayout sharwbtn;
    public final TabLayout tabLayout;
    public final TextView tawsiatext;
    public final TextView textDescription;
    public final TextView textGener;
    public final TextView textSeasons;
    public final TextView textStatus;
    public final TextView textTitle;
    public final TextView textYear;
    public final LinearLayout votebtn;
    public final ImageView votedicon;

    private FragmentContentscreenBinding(FrameLayout rootView, LinearLayout addtonylistbtn, TextView ayamal3ardtxt, ImageView buttonAlert, ImageView buttonClose, LinearLayout buttonDownload, LinearLayout buttonPlay, LinearLayout commentbtn, NestedScrollView contentScroll, RecyclerView epeandmorerv, ImageView imageTrailerThumbnail, ProgressBar progressBar, ChipGroup seasonChipGroup, LinearLayout sharwbtn, TabLayout tabLayout, TextView tawsiatext, TextView textDescription, TextView textGener, TextView textSeasons, TextView textStatus, TextView textTitle, TextView textYear, LinearLayout votebtn, ImageView votedicon) {
        this.rootView = rootView;
        this.addtonylistbtn = addtonylistbtn;
        this.ayamal3ardtxt = ayamal3ardtxt;
        this.buttonAlert = buttonAlert;
        this.buttonClose = buttonClose;
        this.buttonDownload = buttonDownload;
        this.buttonPlay = buttonPlay;
        this.commentbtn = commentbtn;
        this.contentScroll = contentScroll;
        this.epeandmorerv = epeandmorerv;
        this.imageTrailerThumbnail = imageTrailerThumbnail;
        this.progressBar = progressBar;
        this.seasonChipGroup = seasonChipGroup;
        this.sharwbtn = sharwbtn;
        this.tabLayout = tabLayout;
        this.tawsiatext = tawsiatext;
        this.textDescription = textDescription;
        this.textGener = textGener;
        this.textSeasons = textSeasons;
        this.textStatus = textStatus;
        this.textTitle = textTitle;
        this.textYear = textYear;
        this.votebtn = votebtn;
        this.votedicon = votedicon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentContentscreenBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentContentscreenBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_contentscreen, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentContentscreenBinding bind(View rootView) {
        int i = R.id.addtonylistbtn;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.addtonylistbtn);
        if (linearLayout != null) {
            i = R.id.ayamal3ardtxt;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.ayamal3ardtxt);
            if (textView != null) {
                i = R.id.button_alert;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_alert);
                if (imageView != null) {
                    i = R.id.button_close;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close);
                    if (imageView2 != null) {
                        i = R.id.button_download;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.button_download);
                        if (linearLayout2 != null) {
                            i = R.id.button_play;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.button_play);
                            if (linearLayout3 != null) {
                                i = R.id.commentbtn;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.commentbtn);
                                if (linearLayout4 != null) {
                                    i = R.id.content_scroll;
                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
                                    if (nestedScrollView != null) {
                                        i = R.id.epeandmorerv;
                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.epeandmorerv);
                                        if (recyclerView != null) {
                                            i = R.id.image_trailer_thumbnail;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_trailer_thumbnail);
                                            if (imageView3 != null) {
                                                i = R.id.progress_bar;
                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                                                if (progressBar != null) {
                                                    i = R.id.seasonChipGroup;
                                                    ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(rootView, R.id.seasonChipGroup);
                                                    if (chipGroup != null) {
                                                        i = R.id.sharwbtn;
                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.sharwbtn);
                                                        if (linearLayout5 != null) {
                                                            i = R.id.tab_layout;
                                                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tab_layout);
                                                            if (tabLayout != null) {
                                                                i = R.id.tawsiatext;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tawsiatext);
                                                                if (textView2 != null) {
                                                                    i = R.id.text_description;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_description);
                                                                    if (textView3 != null) {
                                                                        i = R.id.text_gener;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_gener);
                                                                        if (textView4 != null) {
                                                                            i = R.id.text_seasons;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_seasons);
                                                                            if (textView5 != null) {
                                                                                i = R.id.text_status;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_status);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.text_title;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_title);
                                                                                    if (textView7 != null) {
                                                                                        i = R.id.text_year;
                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_year);
                                                                                        if (textView8 != null) {
                                                                                            i = R.id.votebtn;
                                                                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.votebtn);
                                                                                            if (linearLayout6 != null) {
                                                                                                i = R.id.votedicon;
                                                                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.votedicon);
                                                                                                if (imageView4 != null) {
                                                                                                    return new FragmentContentscreenBinding((FrameLayout) rootView, linearLayout, textView, imageView, imageView2, linearLayout2, linearLayout3, linearLayout4, nestedScrollView, recyclerView, imageView3, progressBar, chipGroup, linearLayout5, tabLayout, textView2, textView3, textView4, textView5, textView6, textView7, textView8, linearLayout6, imageView4);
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
