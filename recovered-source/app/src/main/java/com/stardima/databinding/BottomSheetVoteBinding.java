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
public final class BottomSheetVoteBinding implements ViewBinding {
    public final TextView btnVoteMild;
    public final TextView btnVoteModerate;
    public final TextView btnVoteNone;
    public final TextView btnVoteSevere;
    public final TextView currentStatusText;
    public final TextView questionText;
    private final LinearLayout rootView;
    public final View statusIndicatorBar;
    public final TextView voteTitle;
    public final TextView votersCountText;

    private BottomSheetVoteBinding(LinearLayout rootView, TextView btnVoteMild, TextView btnVoteModerate, TextView btnVoteNone, TextView btnVoteSevere, TextView currentStatusText, TextView questionText, View statusIndicatorBar, TextView voteTitle, TextView votersCountText) {
        this.rootView = rootView;
        this.btnVoteMild = btnVoteMild;
        this.btnVoteModerate = btnVoteModerate;
        this.btnVoteNone = btnVoteNone;
        this.btnVoteSevere = btnVoteSevere;
        this.currentStatusText = currentStatusText;
        this.questionText = questionText;
        this.statusIndicatorBar = statusIndicatorBar;
        this.voteTitle = voteTitle;
        this.votersCountText = votersCountText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetVoteBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetVoteBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_vote, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetVoteBinding bind(View rootView) {
        int i = R.id.btn_vote_mild;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_vote_mild);
        if (textView != null) {
            i = R.id.btn_vote_moderate;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_vote_moderate);
            if (textView2 != null) {
                i = R.id.btn_vote_none;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_vote_none);
                if (textView3 != null) {
                    i = R.id.btn_vote_severe;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.btn_vote_severe);
                    if (textView4 != null) {
                        i = R.id.current_status_text;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.current_status_text);
                        if (textView5 != null) {
                            i = R.id.question_text;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.question_text);
                            if (textView6 != null) {
                                i = R.id.status_indicator_bar;
                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.status_indicator_bar);
                                if (viewFindChildViewById != null) {
                                    i = R.id.vote_title;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.vote_title);
                                    if (textView7 != null) {
                                        i = R.id.voters_count_text;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.voters_count_text);
                                        if (textView8 != null) {
                                            return new BottomSheetVoteBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, textView5, textView6, viewFindChildViewById, textView7, textView8);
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
