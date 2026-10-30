package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityContentActivtiyBinding implements ViewBinding {
    public final ImageView addicon;
    public final LinearLayout bottomotlls;
    public final LinearLayout buttonAlert;
    public final ImageView buttonClose;
    public final LinearLayout buttonCom;
    public final LinearLayout buttonDownload;
    public final LinearLayout buttonLibrary;
    public final LinearLayout buttontawsia;
    public final RecyclerView categoriesRecyclerView;
    public final ImageView commentbtn;
    public final NestedScrollView contentScroll;
    public final TextView descriptionHeader;
    public final LinearLayout emptyState;
    public final ShapeableImageView imageContentPoster;
    public final ImageView imageContentThumbnail;
    public final ProgressBar progressBar;
    public final LinearLayout ratingContainer;
    public final TextView ratingTitle;
    public final TextView readMore;
    private final RelativeLayout rootView;
    public final RecyclerView rvContentRatings;
    public final LinearLayout sharwbtn;
    public final RecyclerView similarContentRv;
    public final TextView similarContentText;
    public final RecyclerView tagsRecyclerView;
    public final TextView tagsTitle;
    public final TextView tawsiatext;
    public final TextView textContentTitle;
    public final TextView textDescription;
    public final TextView textParent;
    public final TextView textStatus;
    public final TextView textTitle;
    public final TextView textTmdbRate;
    public final TextView textType;
    public final TextView textVoteCount;
    public final TextView textYear;
    public final RelativeLayout topContainer;
    public final ImageView votedicon;

    private ActivityContentActivtiyBinding(RelativeLayout rootView, ImageView addicon, LinearLayout bottomotlls, LinearLayout buttonAlert, ImageView buttonClose, LinearLayout buttonCom, LinearLayout buttonDownload, LinearLayout buttonLibrary, LinearLayout buttontawsia, RecyclerView categoriesRecyclerView, ImageView commentbtn, NestedScrollView contentScroll, TextView descriptionHeader, LinearLayout emptyState, ShapeableImageView imageContentPoster, ImageView imageContentThumbnail, ProgressBar progressBar, LinearLayout ratingContainer, TextView ratingTitle, TextView readMore, RecyclerView rvContentRatings, LinearLayout sharwbtn, RecyclerView similarContentRv, TextView similarContentText, RecyclerView tagsRecyclerView, TextView tagsTitle, TextView tawsiatext, TextView textContentTitle, TextView textDescription, TextView textParent, TextView textStatus, TextView textTitle, TextView textTmdbRate, TextView textType, TextView textVoteCount, TextView textYear, RelativeLayout topContainer, ImageView votedicon) {
        this.rootView = rootView;
        this.addicon = addicon;
        this.bottomotlls = bottomotlls;
        this.buttonAlert = buttonAlert;
        this.buttonClose = buttonClose;
        this.buttonCom = buttonCom;
        this.buttonDownload = buttonDownload;
        this.buttonLibrary = buttonLibrary;
        this.buttontawsia = buttontawsia;
        this.categoriesRecyclerView = categoriesRecyclerView;
        this.commentbtn = commentbtn;
        this.contentScroll = contentScroll;
        this.descriptionHeader = descriptionHeader;
        this.emptyState = emptyState;
        this.imageContentPoster = imageContentPoster;
        this.imageContentThumbnail = imageContentThumbnail;
        this.progressBar = progressBar;
        this.ratingContainer = ratingContainer;
        this.ratingTitle = ratingTitle;
        this.readMore = readMore;
        this.rvContentRatings = rvContentRatings;
        this.sharwbtn = sharwbtn;
        this.similarContentRv = similarContentRv;
        this.similarContentText = similarContentText;
        this.tagsRecyclerView = tagsRecyclerView;
        this.tagsTitle = tagsTitle;
        this.tawsiatext = tawsiatext;
        this.textContentTitle = textContentTitle;
        this.textDescription = textDescription;
        this.textParent = textParent;
        this.textStatus = textStatus;
        this.textTitle = textTitle;
        this.textTmdbRate = textTmdbRate;
        this.textType = textType;
        this.textVoteCount = textVoteCount;
        this.textYear = textYear;
        this.topContainer = topContainer;
        this.votedicon = votedicon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityContentActivtiyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityContentActivtiyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_content_activtiy, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityContentActivtiyBinding bind(View rootView) {
        int i = R.id.addicon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.addicon);
        if (imageView != null) {
            i = R.id.bottomotlls;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bottomotlls);
            if (linearLayout != null) {
                i = R.id.buttonAlert;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.buttonAlert);
                if (linearLayout2 != null) {
                    i = R.id.button_close;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close);
                    if (imageView2 != null) {
                        i = R.id.button_com;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.button_com);
                        if (linearLayout3 != null) {
                            i = R.id.button_download;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.button_download);
                            if (linearLayout4 != null) {
                                i = R.id.button_library;
                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.button_library);
                                if (linearLayout5 != null) {
                                    i = R.id.buttontawsia;
                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.buttontawsia);
                                    if (linearLayout6 != null) {
                                        i = R.id.categories_recycler_view;
                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.categories_recycler_view);
                                        if (recyclerView != null) {
                                            i = R.id.commentbtn;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.commentbtn);
                                            if (imageView3 != null) {
                                                i = R.id.content_scroll;
                                                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
                                                if (nestedScrollView != null) {
                                                    i = R.id.description_header;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.description_header);
                                                    if (textView != null) {
                                                        i = R.id.empty_state;
                                                        LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_state);
                                                        if (linearLayout7 != null) {
                                                            i = R.id.image_content_poster;
                                                            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.image_content_poster);
                                                            if (shapeableImageView != null) {
                                                                i = R.id.image_content_thumbnail;
                                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_content_thumbnail);
                                                                if (imageView4 != null) {
                                                                    i = R.id.progress_bar;
                                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                                                                    if (progressBar != null) {
                                                                        i = R.id.rating_container;
                                                                        LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.rating_container);
                                                                        if (linearLayout8 != null) {
                                                                            i = R.id.rating_title;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.rating_title);
                                                                            if (textView2 != null) {
                                                                                i = R.id.read_more;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.read_more);
                                                                                if (textView3 != null) {
                                                                                    i = R.id.rv_content_ratings;
                                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_content_ratings);
                                                                                    if (recyclerView2 != null) {
                                                                                        i = R.id.sharwbtn;
                                                                                        LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.sharwbtn);
                                                                                        if (linearLayout9 != null) {
                                                                                            i = R.id.similar_content_rv;
                                                                                            RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.similar_content_rv);
                                                                                            if (recyclerView3 != null) {
                                                                                                i = R.id.similar_content_text;
                                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.similar_content_text);
                                                                                                if (textView4 != null) {
                                                                                                    i = R.id.tags_recycler_view;
                                                                                                    RecyclerView recyclerView4 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.tags_recycler_view);
                                                                                                    if (recyclerView4 != null) {
                                                                                                        i = R.id.tags_title;
                                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tags_title);
                                                                                                        if (textView5 != null) {
                                                                                                            i = R.id.tawsiatext;
                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tawsiatext);
                                                                                                            if (textView6 != null) {
                                                                                                                i = R.id.textContentTitle;
                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textContentTitle);
                                                                                                                if (textView7 != null) {
                                                                                                                    i = R.id.text_description;
                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_description);
                                                                                                                    if (textView8 != null) {
                                                                                                                        i = R.id.text_parent;
                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_parent);
                                                                                                                        if (textView9 != null) {
                                                                                                                            i = R.id.text_status;
                                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_status);
                                                                                                                            if (textView10 != null) {
                                                                                                                                i = R.id.text_title;
                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_title);
                                                                                                                                if (textView11 != null) {
                                                                                                                                    i = R.id.text_tmdb_rate;
                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_tmdb_rate);
                                                                                                                                    if (textView12 != null) {
                                                                                                                                        i = R.id.text_type;
                                                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_type);
                                                                                                                                        if (textView13 != null) {
                                                                                                                                            i = R.id.text_vote_count;
                                                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_vote_count);
                                                                                                                                            if (textView14 != null) {
                                                                                                                                                i = R.id.text_year;
                                                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_year);
                                                                                                                                                if (textView15 != null) {
                                                                                                                                                    i = R.id.topContainer;
                                                                                                                                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topContainer);
                                                                                                                                                    if (relativeLayout != null) {
                                                                                                                                                        i = R.id.votedicon;
                                                                                                                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.votedicon);
                                                                                                                                                        if (imageView5 != null) {
                                                                                                                                                            return new ActivityContentActivtiyBinding((RelativeLayout) rootView, imageView, linearLayout, linearLayout2, imageView2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, recyclerView, imageView3, nestedScrollView, textView, linearLayout7, shapeableImageView, imageView4, progressBar, linearLayout8, textView2, textView3, recyclerView2, linearLayout9, recyclerView3, textView4, recyclerView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, relativeLayout, imageView5);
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
