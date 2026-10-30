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
import com.stardima.ui.tools.NestedHorizontalRecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDetailsBinding implements ViewBinding {
    public final ImageView addicon;
    public final LinearLayout bottomotlls;
    public final TextView btnRateNow;
    public final TextView btnViewAllComments;
    public final LinearLayout buttonAlert;
    public final ImageView buttonClose;
    public final ImageView buttonClose2;
    public final LinearLayout buttonCom;
    public final LinearLayout buttonDownload;
    public final LinearLayout buttonLibrary;
    public final LinearLayout buttontawsia;
    public final LinearLayout cardCommunityRating;
    public final RecyclerView categoriesRecyclerView;
    public final ImageView commentbtn;
    public final LinearLayout containerCommentsPreview;
    public final NestedScrollView contentScroll;
    public final TextView descriptionHeader;
    public final TextView dotprentvv;
    public final LinearLayout emptyState;
    public final ShapeableImageView imageContentPoster;
    public final ShapeableImageView imageContentPoster2;
    public final ImageView imageContentThumbnail;
    public final ProgressBar progressBar;
    public final LinearLayout ratingContainer;
    public final TextView ratingTitle;
    public final TextView readMore;
    private final RelativeLayout rootView;
    public final ViewRatingStatRowBinding rowArt;
    public final ViewRatingStatRowBinding rowChars;
    public final ViewRatingStatRowBinding rowSound;
    public final ViewRatingStatRowBinding rowStory;
    public final NestedHorizontalRecyclerView rvCommentsPreview;
    public final RecyclerView rvContentRatings;
    public final LinearLayout sharwbtn;
    public final NestedHorizontalRecyclerView similarContentRv;
    public final TextView similarContentText;
    public final NestedHorizontalRecyclerView tagsRecyclerView;
    public final TextView tagsTitle;
    public final TextView tawsiatext;
    public final TextView textContentTitle2;
    public final TextView textDescription;
    public final TextView textFinalAvg;
    public final TextView textParent;
    public final TextView textStatus;
    public final TextView textTitle;
    public final TextView textTmdbRate;
    public final TextView textTotalVoters;
    public final TextView textType;
    public final TextView textVoteCount;
    public final TextView textYear;
    public final RelativeLayout topContainer;
    public final RelativeLayout topheader;
    public final ImageView votedicon;

    private FragmentDetailsBinding(RelativeLayout rootView, ImageView addicon, LinearLayout bottomotlls, TextView btnRateNow, TextView btnViewAllComments, LinearLayout buttonAlert, ImageView buttonClose, ImageView buttonClose2, LinearLayout buttonCom, LinearLayout buttonDownload, LinearLayout buttonLibrary, LinearLayout buttontawsia, LinearLayout cardCommunityRating, RecyclerView categoriesRecyclerView, ImageView commentbtn, LinearLayout containerCommentsPreview, NestedScrollView contentScroll, TextView descriptionHeader, TextView dotprentvv, LinearLayout emptyState, ShapeableImageView imageContentPoster, ShapeableImageView imageContentPoster2, ImageView imageContentThumbnail, ProgressBar progressBar, LinearLayout ratingContainer, TextView ratingTitle, TextView readMore, ViewRatingStatRowBinding rowArt, ViewRatingStatRowBinding rowChars, ViewRatingStatRowBinding rowSound, ViewRatingStatRowBinding rowStory, NestedHorizontalRecyclerView rvCommentsPreview, RecyclerView rvContentRatings, LinearLayout sharwbtn, NestedHorizontalRecyclerView similarContentRv, TextView similarContentText, NestedHorizontalRecyclerView tagsRecyclerView, TextView tagsTitle, TextView tawsiatext, TextView textContentTitle2, TextView textDescription, TextView textFinalAvg, TextView textParent, TextView textStatus, TextView textTitle, TextView textTmdbRate, TextView textTotalVoters, TextView textType, TextView textVoteCount, TextView textYear, RelativeLayout topContainer, RelativeLayout topheader, ImageView votedicon) {
        this.rootView = rootView;
        this.addicon = addicon;
        this.bottomotlls = bottomotlls;
        this.btnRateNow = btnRateNow;
        this.btnViewAllComments = btnViewAllComments;
        this.buttonAlert = buttonAlert;
        this.buttonClose = buttonClose;
        this.buttonClose2 = buttonClose2;
        this.buttonCom = buttonCom;
        this.buttonDownload = buttonDownload;
        this.buttonLibrary = buttonLibrary;
        this.buttontawsia = buttontawsia;
        this.cardCommunityRating = cardCommunityRating;
        this.categoriesRecyclerView = categoriesRecyclerView;
        this.commentbtn = commentbtn;
        this.containerCommentsPreview = containerCommentsPreview;
        this.contentScroll = contentScroll;
        this.descriptionHeader = descriptionHeader;
        this.dotprentvv = dotprentvv;
        this.emptyState = emptyState;
        this.imageContentPoster = imageContentPoster;
        this.imageContentPoster2 = imageContentPoster2;
        this.imageContentThumbnail = imageContentThumbnail;
        this.progressBar = progressBar;
        this.ratingContainer = ratingContainer;
        this.ratingTitle = ratingTitle;
        this.readMore = readMore;
        this.rowArt = rowArt;
        this.rowChars = rowChars;
        this.rowSound = rowSound;
        this.rowStory = rowStory;
        this.rvCommentsPreview = rvCommentsPreview;
        this.rvContentRatings = rvContentRatings;
        this.sharwbtn = sharwbtn;
        this.similarContentRv = similarContentRv;
        this.similarContentText = similarContentText;
        this.tagsRecyclerView = tagsRecyclerView;
        this.tagsTitle = tagsTitle;
        this.tawsiatext = tawsiatext;
        this.textContentTitle2 = textContentTitle2;
        this.textDescription = textDescription;
        this.textFinalAvg = textFinalAvg;
        this.textParent = textParent;
        this.textStatus = textStatus;
        this.textTitle = textTitle;
        this.textTmdbRate = textTmdbRate;
        this.textTotalVoters = textTotalVoters;
        this.textType = textType;
        this.textVoteCount = textVoteCount;
        this.textYear = textYear;
        this.topContainer = topContainer;
        this.topheader = topheader;
        this.votedicon = votedicon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDetailsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDetailsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_details, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDetailsBinding bind(View rootView) {
        int i = R.id.addicon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.addicon);
        if (imageView != null) {
            i = R.id.bottomotlls;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bottomotlls);
            if (linearLayout != null) {
                i = R.id.btn_rate_now;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_rate_now);
                if (textView != null) {
                    i = R.id.btn_view_all_comments;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_view_all_comments);
                    if (textView2 != null) {
                        i = R.id.buttonAlert;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.buttonAlert);
                        if (linearLayout2 != null) {
                            i = R.id.button_close;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close);
                            if (imageView2 != null) {
                                i = R.id.button_close2;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.button_close2);
                                if (imageView3 != null) {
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
                                                    i = R.id.card_community_rating;
                                                    LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.card_community_rating);
                                                    if (linearLayout7 != null) {
                                                        i = R.id.categories_recycler_view;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.categories_recycler_view);
                                                        if (recyclerView != null) {
                                                            i = R.id.commentbtn;
                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.commentbtn);
                                                            if (imageView4 != null) {
                                                                i = R.id.container_comments_preview;
                                                                LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.container_comments_preview);
                                                                if (linearLayout8 != null) {
                                                                    i = R.id.content_scroll;
                                                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.content_scroll);
                                                                    if (nestedScrollView != null) {
                                                                        i = R.id.description_header;
                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.description_header);
                                                                        if (textView3 != null) {
                                                                            i = R.id.dotprentvv;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.dotprentvv);
                                                                            if (textView4 != null) {
                                                                                i = R.id.empty_state;
                                                                                LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.empty_state);
                                                                                if (linearLayout9 != null) {
                                                                                    i = R.id.image_content_poster;
                                                                                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.image_content_poster);
                                                                                    if (shapeableImageView != null) {
                                                                                        i = R.id.image_content_poster2;
                                                                                        ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.image_content_poster2);
                                                                                        if (shapeableImageView2 != null) {
                                                                                            i = R.id.image_content_thumbnail;
                                                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image_content_thumbnail);
                                                                                            if (imageView5 != null) {
                                                                                                i = R.id.progress_bar;
                                                                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progress_bar);
                                                                                                if (progressBar != null) {
                                                                                                    i = R.id.rating_container;
                                                                                                    LinearLayout linearLayout10 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.rating_container);
                                                                                                    if (linearLayout10 != null) {
                                                                                                        i = R.id.rating_title;
                                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.rating_title);
                                                                                                        if (textView5 != null) {
                                                                                                            i = R.id.read_more;
                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.read_more);
                                                                                                            if (textView6 != null) {
                                                                                                                i = R.id.row_art;
                                                                                                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.row_art);
                                                                                                                if (viewFindChildViewById != null) {
                                                                                                                    ViewRatingStatRowBinding viewRatingStatRowBindingBind = ViewRatingStatRowBinding.bind(viewFindChildViewById);
                                                                                                                    i = R.id.row_chars;
                                                                                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.row_chars);
                                                                                                                    if (viewFindChildViewById2 != null) {
                                                                                                                        ViewRatingStatRowBinding viewRatingStatRowBindingBind2 = ViewRatingStatRowBinding.bind(viewFindChildViewById2);
                                                                                                                        i = R.id.row_sound;
                                                                                                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.row_sound);
                                                                                                                        if (viewFindChildViewById3 != null) {
                                                                                                                            ViewRatingStatRowBinding viewRatingStatRowBindingBind3 = ViewRatingStatRowBinding.bind(viewFindChildViewById3);
                                                                                                                            i = R.id.row_story;
                                                                                                                            View viewFindChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.row_story);
                                                                                                                            if (viewFindChildViewById4 != null) {
                                                                                                                                ViewRatingStatRowBinding viewRatingStatRowBindingBind4 = ViewRatingStatRowBinding.bind(viewFindChildViewById4);
                                                                                                                                i = R.id.rv_comments_preview;
                                                                                                                                NestedHorizontalRecyclerView nestedHorizontalRecyclerView = (NestedHorizontalRecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_comments_preview);
                                                                                                                                if (nestedHorizontalRecyclerView != null) {
                                                                                                                                    i = R.id.rv_content_ratings;
                                                                                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_content_ratings);
                                                                                                                                    if (recyclerView2 != null) {
                                                                                                                                        i = R.id.sharwbtn;
                                                                                                                                        LinearLayout linearLayout11 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.sharwbtn);
                                                                                                                                        if (linearLayout11 != null) {
                                                                                                                                            i = R.id.similar_content_rv;
                                                                                                                                            NestedHorizontalRecyclerView nestedHorizontalRecyclerView2 = (NestedHorizontalRecyclerView) ViewBindings.findChildViewById(rootView, R.id.similar_content_rv);
                                                                                                                                            if (nestedHorizontalRecyclerView2 != null) {
                                                                                                                                                i = R.id.similar_content_text;
                                                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.similar_content_text);
                                                                                                                                                if (textView7 != null) {
                                                                                                                                                    i = R.id.tags_recycler_view;
                                                                                                                                                    NestedHorizontalRecyclerView nestedHorizontalRecyclerView3 = (NestedHorizontalRecyclerView) ViewBindings.findChildViewById(rootView, R.id.tags_recycler_view);
                                                                                                                                                    if (nestedHorizontalRecyclerView3 != null) {
                                                                                                                                                        i = R.id.tags_title;
                                                                                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tags_title);
                                                                                                                                                        if (textView8 != null) {
                                                                                                                                                            i = R.id.tawsiatext;
                                                                                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tawsiatext);
                                                                                                                                                            if (textView9 != null) {
                                                                                                                                                                i = R.id.textContentTitle2;
                                                                                                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textContentTitle2);
                                                                                                                                                                if (textView10 != null) {
                                                                                                                                                                    i = R.id.text_description;
                                                                                                                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_description);
                                                                                                                                                                    if (textView11 != null) {
                                                                                                                                                                        i = R.id.text_final_avg;
                                                                                                                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_final_avg);
                                                                                                                                                                        if (textView12 != null) {
                                                                                                                                                                            i = R.id.text_parent;
                                                                                                                                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_parent);
                                                                                                                                                                            if (textView13 != null) {
                                                                                                                                                                                i = R.id.text_status;
                                                                                                                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_status);
                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                    i = R.id.text_title;
                                                                                                                                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_title);
                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                        i = R.id.text_tmdb_rate;
                                                                                                                                                                                        TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_tmdb_rate);
                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                            i = R.id.text_total_voters;
                                                                                                                                                                                            TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_total_voters);
                                                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                                                i = R.id.text_type;
                                                                                                                                                                                                TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_type);
                                                                                                                                                                                                if (textView18 != null) {
                                                                                                                                                                                                    i = R.id.text_vote_count;
                                                                                                                                                                                                    TextView textView19 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_vote_count);
                                                                                                                                                                                                    if (textView19 != null) {
                                                                                                                                                                                                        i = R.id.text_year;
                                                                                                                                                                                                        TextView textView20 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text_year);
                                                                                                                                                                                                        if (textView20 != null) {
                                                                                                                                                                                                            i = R.id.topContainer;
                                                                                                                                                                                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topContainer);
                                                                                                                                                                                                            if (relativeLayout != null) {
                                                                                                                                                                                                                i = R.id.topheader;
                                                                                                                                                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topheader);
                                                                                                                                                                                                                if (relativeLayout2 != null) {
                                                                                                                                                                                                                    i = R.id.votedicon;
                                                                                                                                                                                                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.votedicon);
                                                                                                                                                                                                                    if (imageView6 != null) {
                                                                                                                                                                                                                        return new FragmentDetailsBinding((RelativeLayout) rootView, imageView, linearLayout, textView, textView2, linearLayout2, imageView2, imageView3, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, recyclerView, imageView4, linearLayout8, nestedScrollView, textView3, textView4, linearLayout9, shapeableImageView, shapeableImageView2, imageView5, progressBar, linearLayout10, textView5, textView6, viewRatingStatRowBindingBind, viewRatingStatRowBindingBind2, viewRatingStatRowBindingBind3, viewRatingStatRowBindingBind4, nestedHorizontalRecyclerView, recyclerView2, linearLayout11, nestedHorizontalRecyclerView2, textView7, nestedHorizontalRecyclerView3, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, relativeLayout, relativeLayout2, imageView6);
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
