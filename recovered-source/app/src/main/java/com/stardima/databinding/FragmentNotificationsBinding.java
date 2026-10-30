package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.stardima.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentNotificationsBinding implements ViewBinding {
    public final ConstraintLayout accountshow;
    public final ConstraintLayout accountsub;
    public final ImageView arrowAppInfo;
    public final ImageView arrowAppInfo2;
    public final ImageView arrowFb;
    public final ImageView arrowIg;
    public final ImageView arrowPlayer;
    public final ImageView arrowTg;
    public final ImageView arrowTk;
    public final MaterialButton btnEditProfile;
    public final ConstraintLayout btnMyRooms;
    public final ConstraintLayout btnOpenBuycoin;
    public final ConstraintLayout btnOpenQuests;
    public final ConstraintLayout btnOpenShop;
    public final ImageButton btnShareProfile;
    public final ImageView cbuycoinArrow;
    public final ImageView cccArrow;
    public final ImageView coinbutCcc;
    public final ConstraintLayout contactustelegram;
    public final TextView countComments;
    public final TextView countLibrary;
    public final TextView countWatching;
    public final ImageView emailArrow;
    public final ImageView emailArrow428;
    public final ImageView emailArrow6;
    public final ImageView emailCcc;
    public final ImageView emailIcon;
    public final ImageView emailIcon428;
    public final ImageView emailIcon6;
    public final ImageView emailIcon7;
    public final MaterialCardView gamistat;
    public final ImageView icPremiumBadge;
    public final ImageView icVerified;
    public final ImageView iconAppInfo;
    public final ImageView iconAppInfo2;
    public final ImageView iconFb;
    public final ImageView iconIg;
    public final ImageView iconPlayer;
    public final ImageView iconRooms;
    public final ImageView iconTg;
    public final ImageView iconTk;
    public final ImageView ivCoverPhoto;
    public final TextView jointxt;
    public final ConstraintLayout loginshow;
    public final MaterialCardView logoutButton;
    public final NestedScrollView mainScrollView;
    public final TextView nameTextSmall;
    public final TextView nameTextView;
    public final RelativeLayout profileImageContainer;
    public final CircularProgressIndicator profileLevelProgress;
    public final CircleImageView profimg;
    public final CircleImageView profimgSmall;
    public final ProgressBar progressBar;
    public final ImageView questArrow;
    public final ImageView questCcc;
    public final ImageView roomsArrow;
    public final View roomsDivider;
    private final CoordinatorLayout rootView;
    public final RecyclerView rvBadges;
    public final ConstraintLayout serviceAppInfo;
    public final ConstraintLayout serviceFacebook;
    public final ConstraintLayout serviceInstagram;
    public final ConstraintLayout serviceTelegram;
    public final ConstraintLayout serviceTiktok;
    public final ConstraintLayout settingsPlayerChoice;
    public final LinearLayout statsContainer;
    public final TextView subscripstatutte;
    public final RelativeLayout topheader;
    public final TextView tvAppCopyright;
    public final TextView tvAppLastVersion;
    public final TextView tvAppName;
    public final TextView tvAppVersion;
    public final TextView tvBio;
    public final TextView tvCoinsVal;
    public final TextView tvCurrentPlayer;
    public final TextView tvRoomsCount;
    public final TextView tvRoomsSubtitle;
    public final TextView tvStreakVal;
    public final TextView tvUserLevel;
    public final TextView tvXpVal;
    public final LinearLayout userInfoLayout;
    public final TextView usernameHandleText;
    public final LinearProgressIndicator xpProgressBar;

    private FragmentNotificationsBinding(CoordinatorLayout rootView, ConstraintLayout accountshow, ConstraintLayout accountsub, ImageView arrowAppInfo, ImageView arrowAppInfo2, ImageView arrowFb, ImageView arrowIg, ImageView arrowPlayer, ImageView arrowTg, ImageView arrowTk, MaterialButton btnEditProfile, ConstraintLayout btnMyRooms, ConstraintLayout btnOpenBuycoin, ConstraintLayout btnOpenQuests, ConstraintLayout btnOpenShop, ImageButton btnShareProfile, ImageView cbuycoinArrow, ImageView cccArrow, ImageView coinbutCcc, ConstraintLayout contactustelegram, TextView countComments, TextView countLibrary, TextView countWatching, ImageView emailArrow, ImageView emailArrow428, ImageView emailArrow6, ImageView emailCcc, ImageView emailIcon, ImageView emailIcon428, ImageView emailIcon6, ImageView emailIcon7, MaterialCardView gamistat, ImageView icPremiumBadge, ImageView icVerified, ImageView iconAppInfo, ImageView iconAppInfo2, ImageView iconFb, ImageView iconIg, ImageView iconPlayer, ImageView iconRooms, ImageView iconTg, ImageView iconTk, ImageView ivCoverPhoto, TextView jointxt, ConstraintLayout loginshow, MaterialCardView logoutButton, NestedScrollView mainScrollView, TextView nameTextSmall, TextView nameTextView, RelativeLayout profileImageContainer, CircularProgressIndicator profileLevelProgress, CircleImageView profimg, CircleImageView profimgSmall, ProgressBar progressBar, ImageView questArrow, ImageView questCcc, ImageView roomsArrow, View roomsDivider, RecyclerView rvBadges, ConstraintLayout serviceAppInfo, ConstraintLayout serviceFacebook, ConstraintLayout serviceInstagram, ConstraintLayout serviceTelegram, ConstraintLayout serviceTiktok, ConstraintLayout settingsPlayerChoice, LinearLayout statsContainer, TextView subscripstatutte, RelativeLayout topheader, TextView tvAppCopyright, TextView tvAppLastVersion, TextView tvAppName, TextView tvAppVersion, TextView tvBio, TextView tvCoinsVal, TextView tvCurrentPlayer, TextView tvRoomsCount, TextView tvRoomsSubtitle, TextView tvStreakVal, TextView tvUserLevel, TextView tvXpVal, LinearLayout userInfoLayout, TextView usernameHandleText, LinearProgressIndicator xpProgressBar) {
        this.rootView = rootView;
        this.accountshow = accountshow;
        this.accountsub = accountsub;
        this.arrowAppInfo = arrowAppInfo;
        this.arrowAppInfo2 = arrowAppInfo2;
        this.arrowFb = arrowFb;
        this.arrowIg = arrowIg;
        this.arrowPlayer = arrowPlayer;
        this.arrowTg = arrowTg;
        this.arrowTk = arrowTk;
        this.btnEditProfile = btnEditProfile;
        this.btnMyRooms = btnMyRooms;
        this.btnOpenBuycoin = btnOpenBuycoin;
        this.btnOpenQuests = btnOpenQuests;
        this.btnOpenShop = btnOpenShop;
        this.btnShareProfile = btnShareProfile;
        this.cbuycoinArrow = cbuycoinArrow;
        this.cccArrow = cccArrow;
        this.coinbutCcc = coinbutCcc;
        this.contactustelegram = contactustelegram;
        this.countComments = countComments;
        this.countLibrary = countLibrary;
        this.countWatching = countWatching;
        this.emailArrow = emailArrow;
        this.emailArrow428 = emailArrow428;
        this.emailArrow6 = emailArrow6;
        this.emailCcc = emailCcc;
        this.emailIcon = emailIcon;
        this.emailIcon428 = emailIcon428;
        this.emailIcon6 = emailIcon6;
        this.emailIcon7 = emailIcon7;
        this.gamistat = gamistat;
        this.icPremiumBadge = icPremiumBadge;
        this.icVerified = icVerified;
        this.iconAppInfo = iconAppInfo;
        this.iconAppInfo2 = iconAppInfo2;
        this.iconFb = iconFb;
        this.iconIg = iconIg;
        this.iconPlayer = iconPlayer;
        this.iconRooms = iconRooms;
        this.iconTg = iconTg;
        this.iconTk = iconTk;
        this.ivCoverPhoto = ivCoverPhoto;
        this.jointxt = jointxt;
        this.loginshow = loginshow;
        this.logoutButton = logoutButton;
        this.mainScrollView = mainScrollView;
        this.nameTextSmall = nameTextSmall;
        this.nameTextView = nameTextView;
        this.profileImageContainer = profileImageContainer;
        this.profileLevelProgress = profileLevelProgress;
        this.profimg = profimg;
        this.profimgSmall = profimgSmall;
        this.progressBar = progressBar;
        this.questArrow = questArrow;
        this.questCcc = questCcc;
        this.roomsArrow = roomsArrow;
        this.roomsDivider = roomsDivider;
        this.rvBadges = rvBadges;
        this.serviceAppInfo = serviceAppInfo;
        this.serviceFacebook = serviceFacebook;
        this.serviceInstagram = serviceInstagram;
        this.serviceTelegram = serviceTelegram;
        this.serviceTiktok = serviceTiktok;
        this.settingsPlayerChoice = settingsPlayerChoice;
        this.statsContainer = statsContainer;
        this.subscripstatutte = subscripstatutte;
        this.topheader = topheader;
        this.tvAppCopyright = tvAppCopyright;
        this.tvAppLastVersion = tvAppLastVersion;
        this.tvAppName = tvAppName;
        this.tvAppVersion = tvAppVersion;
        this.tvBio = tvBio;
        this.tvCoinsVal = tvCoinsVal;
        this.tvCurrentPlayer = tvCurrentPlayer;
        this.tvRoomsCount = tvRoomsCount;
        this.tvRoomsSubtitle = tvRoomsSubtitle;
        this.tvStreakVal = tvStreakVal;
        this.tvUserLevel = tvUserLevel;
        this.tvXpVal = tvXpVal;
        this.userInfoLayout = userInfoLayout;
        this.usernameHandleText = usernameHandleText;
        this.xpProgressBar = xpProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentNotificationsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNotificationsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_notifications, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNotificationsBinding bind(View rootView) {
        int i = R.id.accountshow;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.accountshow);
        if (constraintLayout != null) {
            i = R.id.accountsub;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.accountsub);
            if (constraintLayout2 != null) {
                i = R.id.arrow_app_info;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_app_info);
                if (imageView != null) {
                    i = R.id.arrow_app_info2;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_app_info2);
                    if (imageView2 != null) {
                        i = R.id.arrow_fb;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_fb);
                        if (imageView3 != null) {
                            i = R.id.arrow_ig;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_ig);
                            if (imageView4 != null) {
                                i = R.id.arrow_player;
                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_player);
                                if (imageView5 != null) {
                                    i = R.id.arrow_tg;
                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_tg);
                                    if (imageView6 != null) {
                                        i = R.id.arrow_tk;
                                        ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow_tk);
                                        if (imageView7 != null) {
                                            i = R.id.btn_edit_profile;
                                            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, R.id.btn_edit_profile);
                                            if (materialButton != null) {
                                                i = R.id.btn_my_rooms;
                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.btn_my_rooms);
                                                if (constraintLayout3 != null) {
                                                    i = R.id.btn_open_buycoin;
                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.btn_open_buycoin);
                                                    if (constraintLayout4 != null) {
                                                        i = R.id.btn_open_quests;
                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.btn_open_quests);
                                                        if (constraintLayout5 != null) {
                                                            i = R.id.btn_open_shop;
                                                            ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.btn_open_shop);
                                                            if (constraintLayout6 != null) {
                                                                i = R.id.btn_share_profile;
                                                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.btn_share_profile);
                                                                if (imageButton != null) {
                                                                    i = R.id.cbuycoin_arrow;
                                                                    ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.cbuycoin_arrow);
                                                                    if (imageView8 != null) {
                                                                        i = R.id.ccc_arrow;
                                                                        ImageView imageView9 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.ccc_arrow);
                                                                        if (imageView9 != null) {
                                                                            i = R.id.coinbut_ccc;
                                                                            ImageView imageView10 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.coinbut_ccc);
                                                                            if (imageView10 != null) {
                                                                                i = R.id.contactustelegram;
                                                                                ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.contactustelegram);
                                                                                if (constraintLayout7 != null) {
                                                                                    i = R.id.count_comments;
                                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.count_comments);
                                                                                    if (textView != null) {
                                                                                        i = R.id.count_library;
                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.count_library);
                                                                                        if (textView2 != null) {
                                                                                            i = R.id.count_watching;
                                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.count_watching);
                                                                                            if (textView3 != null) {
                                                                                                i = R.id.email_arrow;
                                                                                                ImageView imageView11 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_arrow);
                                                                                                if (imageView11 != null) {
                                                                                                    i = R.id.email_arrow428;
                                                                                                    ImageView imageView12 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_arrow428);
                                                                                                    if (imageView12 != null) {
                                                                                                        i = R.id.email_arrow6;
                                                                                                        ImageView imageView13 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_arrow6);
                                                                                                        if (imageView13 != null) {
                                                                                                            i = R.id.email_ccc;
                                                                                                            ImageView imageView14 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_ccc);
                                                                                                            if (imageView14 != null) {
                                                                                                                i = R.id.email_icon;
                                                                                                                ImageView imageView15 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_icon);
                                                                                                                if (imageView15 != null) {
                                                                                                                    i = R.id.email_icon428;
                                                                                                                    ImageView imageView16 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_icon428);
                                                                                                                    if (imageView16 != null) {
                                                                                                                        i = R.id.email_icon6;
                                                                                                                        ImageView imageView17 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_icon6);
                                                                                                                        if (imageView17 != null) {
                                                                                                                            i = R.id.email_icon7;
                                                                                                                            ImageView imageView18 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.email_icon7);
                                                                                                                            if (imageView18 != null) {
                                                                                                                                i = R.id.gamistat;
                                                                                                                                MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.gamistat);
                                                                                                                                if (materialCardView != null) {
                                                                                                                                    i = R.id.ic_premium_badge;
                                                                                                                                    ImageView imageView19 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.ic_premium_badge);
                                                                                                                                    if (imageView19 != null) {
                                                                                                                                        i = R.id.ic_verified;
                                                                                                                                        ImageView imageView20 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.ic_verified);
                                                                                                                                        if (imageView20 != null) {
                                                                                                                                            i = R.id.icon_app_info;
                                                                                                                                            ImageView imageView21 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_app_info);
                                                                                                                                            if (imageView21 != null) {
                                                                                                                                                i = R.id.icon_app_info2;
                                                                                                                                                ImageView imageView22 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_app_info2);
                                                                                                                                                if (imageView22 != null) {
                                                                                                                                                    i = R.id.icon_fb;
                                                                                                                                                    ImageView imageView23 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_fb);
                                                                                                                                                    if (imageView23 != null) {
                                                                                                                                                        i = R.id.icon_ig;
                                                                                                                                                        ImageView imageView24 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_ig);
                                                                                                                                                        if (imageView24 != null) {
                                                                                                                                                            i = R.id.icon_player;
                                                                                                                                                            ImageView imageView25 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_player);
                                                                                                                                                            if (imageView25 != null) {
                                                                                                                                                                i = R.id.icon_rooms;
                                                                                                                                                                ImageView imageView26 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_rooms);
                                                                                                                                                                if (imageView26 != null) {
                                                                                                                                                                    i = R.id.icon_tg;
                                                                                                                                                                    ImageView imageView27 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_tg);
                                                                                                                                                                    if (imageView27 != null) {
                                                                                                                                                                        i = R.id.icon_tk;
                                                                                                                                                                        ImageView imageView28 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon_tk);
                                                                                                                                                                        if (imageView28 != null) {
                                                                                                                                                                            i = R.id.iv_cover_photo;
                                                                                                                                                                            ImageView imageView29 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.iv_cover_photo);
                                                                                                                                                                            if (imageView29 != null) {
                                                                                                                                                                                i = R.id.jointxt;
                                                                                                                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.jointxt);
                                                                                                                                                                                if (textView4 != null) {
                                                                                                                                                                                    i = R.id.loginshow;
                                                                                                                                                                                    ConstraintLayout constraintLayout8 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.loginshow);
                                                                                                                                                                                    if (constraintLayout8 != null) {
                                                                                                                                                                                        i = R.id.logout_button;
                                                                                                                                                                                        MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.logout_button);
                                                                                                                                                                                        if (materialCardView2 != null) {
                                                                                                                                                                                            i = R.id.main_scroll_view;
                                                                                                                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.main_scroll_view);
                                                                                                                                                                                            if (nestedScrollView != null) {
                                                                                                                                                                                                i = R.id.name_text_small;
                                                                                                                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.name_text_small);
                                                                                                                                                                                                if (textView5 != null) {
                                                                                                                                                                                                    i = R.id.name_text_view;
                                                                                                                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.name_text_view);
                                                                                                                                                                                                    if (textView6 != null) {
                                                                                                                                                                                                        i = R.id.profile_image_container;
                                                                                                                                                                                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.profile_image_container);
                                                                                                                                                                                                        if (relativeLayout != null) {
                                                                                                                                                                                                            i = R.id.profile_level_progress;
                                                                                                                                                                                                            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.profile_level_progress);
                                                                                                                                                                                                            if (circularProgressIndicator != null) {
                                                                                                                                                                                                                i = R.id.profimg;
                                                                                                                                                                                                                CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.profimg);
                                                                                                                                                                                                                if (circleImageView != null) {
                                                                                                                                                                                                                    i = R.id.profimg_small;
                                                                                                                                                                                                                    CircleImageView circleImageView2 = (CircleImageView) ViewBindings.findChildViewById(rootView, R.id.profimg_small);
                                                                                                                                                                                                                    if (circleImageView2 != null) {
                                                                                                                                                                                                                        i = R.id.progressBar;
                                                                                                                                                                                                                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                                                                                                                                                                                                                        if (progressBar != null) {
                                                                                                                                                                                                                            i = R.id.quest_arrow;
                                                                                                                                                                                                                            ImageView imageView30 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.quest_arrow);
                                                                                                                                                                                                                            if (imageView30 != null) {
                                                                                                                                                                                                                                i = R.id.quest_ccc;
                                                                                                                                                                                                                                ImageView imageView31 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.quest_ccc);
                                                                                                                                                                                                                                if (imageView31 != null) {
                                                                                                                                                                                                                                    i = R.id.rooms_arrow;
                                                                                                                                                                                                                                    ImageView imageView32 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.rooms_arrow);
                                                                                                                                                                                                                                    if (imageView32 != null) {
                                                                                                                                                                                                                                        i = R.id.rooms_divider;
                                                                                                                                                                                                                                        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, R.id.rooms_divider);
                                                                                                                                                                                                                                        if (viewFindChildViewById != null) {
                                                                                                                                                                                                                                            i = R.id.rv_badges;
                                                                                                                                                                                                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.rv_badges);
                                                                                                                                                                                                                                            if (recyclerView != null) {
                                                                                                                                                                                                                                                i = R.id.service_app_info;
                                                                                                                                                                                                                                                ConstraintLayout constraintLayout9 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.service_app_info);
                                                                                                                                                                                                                                                if (constraintLayout9 != null) {
                                                                                                                                                                                                                                                    i = R.id.service_facebook;
                                                                                                                                                                                                                                                    ConstraintLayout constraintLayout10 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.service_facebook);
                                                                                                                                                                                                                                                    if (constraintLayout10 != null) {
                                                                                                                                                                                                                                                        i = R.id.service_instagram;
                                                                                                                                                                                                                                                        ConstraintLayout constraintLayout11 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.service_instagram);
                                                                                                                                                                                                                                                        if (constraintLayout11 != null) {
                                                                                                                                                                                                                                                            i = R.id.service_telegram;
                                                                                                                                                                                                                                                            ConstraintLayout constraintLayout12 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.service_telegram);
                                                                                                                                                                                                                                                            if (constraintLayout12 != null) {
                                                                                                                                                                                                                                                                i = R.id.service_tiktok;
                                                                                                                                                                                                                                                                ConstraintLayout constraintLayout13 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.service_tiktok);
                                                                                                                                                                                                                                                                if (constraintLayout13 != null) {
                                                                                                                                                                                                                                                                    i = R.id.settings_player_choice;
                                                                                                                                                                                                                                                                    ConstraintLayout constraintLayout14 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.settings_player_choice);
                                                                                                                                                                                                                                                                    if (constraintLayout14 != null) {
                                                                                                                                                                                                                                                                        i = R.id.stats_container;
                                                                                                                                                                                                                                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stats_container);
                                                                                                                                                                                                                                                                        if (linearLayout != null) {
                                                                                                                                                                                                                                                                            i = R.id.subscripstatutte;
                                                                                                                                                                                                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subscripstatutte);
                                                                                                                                                                                                                                                                            if (textView7 != null) {
                                                                                                                                                                                                                                                                                i = R.id.topheader;
                                                                                                                                                                                                                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.topheader);
                                                                                                                                                                                                                                                                                if (relativeLayout2 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.tv_app_copyright;
                                                                                                                                                                                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_app_copyright);
                                                                                                                                                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.tv_app_last_version;
                                                                                                                                                                                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_app_last_version);
                                                                                                                                                                                                                                                                                        if (textView9 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.tv_app_name;
                                                                                                                                                                                                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_app_name);
                                                                                                                                                                                                                                                                                            if (textView10 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.tv_app_version;
                                                                                                                                                                                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_app_version);
                                                                                                                                                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                                                                                                                                                    i = R.id.tv_bio;
                                                                                                                                                                                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_bio);
                                                                                                                                                                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                                                                                                                                                                        i = R.id.tv_coins_val;
                                                                                                                                                                                                                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_coins_val);
                                                                                                                                                                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                                                                                                                                                                            i = R.id.tv_current_player;
                                                                                                                                                                                                                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_current_player);
                                                                                                                                                                                                                                                                                                            if (textView14 != null) {
                                                                                                                                                                                                                                                                                                                i = R.id.tv_rooms_count;
                                                                                                                                                                                                                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_rooms_count);
                                                                                                                                                                                                                                                                                                                if (textView15 != null) {
                                                                                                                                                                                                                                                                                                                    i = R.id.tvRoomsSubtitle;
                                                                                                                                                                                                                                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tvRoomsSubtitle);
                                                                                                                                                                                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                                                                                                                                                                                        i = R.id.tv_streak_val;
                                                                                                                                                                                                                                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_streak_val);
                                                                                                                                                                                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                                                                                                                                                                                            i = R.id.tv_user_level;
                                                                                                                                                                                                                                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_user_level);
                                                                                                                                                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                                                                                                                                                i = R.id.tv_xp_val;
                                                                                                                                                                                                                                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tv_xp_val);
                                                                                                                                                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                                                                                                                                                    i = R.id.user_info_layout;
                                                                                                                                                                                                                                                                                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.user_info_layout);
                                                                                                                                                                                                                                                                                                                                    if (linearLayout2 != null) {
                                                                                                                                                                                                                                                                                                                                        i = R.id.username_handle_text;
                                                                                                                                                                                                                                                                                                                                        TextView textView20 = (TextView) ViewBindings.findChildViewById(rootView, R.id.username_handle_text);
                                                                                                                                                                                                                                                                                                                                        if (textView20 != null) {
                                                                                                                                                                                                                                                                                                                                            i = R.id.xp_progress_bar;
                                                                                                                                                                                                                                                                                                                                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.xp_progress_bar);
                                                                                                                                                                                                                                                                                                                                            if (linearProgressIndicator != null) {
                                                                                                                                                                                                                                                                                                                                                return new FragmentNotificationsBinding((CoordinatorLayout) rootView, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, materialButton, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, imageButton, imageView8, imageView9, imageView10, constraintLayout7, textView, textView2, textView3, imageView11, imageView12, imageView13, imageView14, imageView15, imageView16, imageView17, imageView18, materialCardView, imageView19, imageView20, imageView21, imageView22, imageView23, imageView24, imageView25, imageView26, imageView27, imageView28, imageView29, textView4, constraintLayout8, materialCardView2, nestedScrollView, textView5, textView6, relativeLayout, circularProgressIndicator, circleImageView, circleImageView2, progressBar, imageView30, imageView31, imageView32, viewFindChildViewById, recyclerView, constraintLayout9, constraintLayout10, constraintLayout11, constraintLayout12, constraintLayout13, constraintLayout14, linearLayout, textView7, relativeLayout2, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, linearLayout2, textView20, linearProgressIndicator);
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
