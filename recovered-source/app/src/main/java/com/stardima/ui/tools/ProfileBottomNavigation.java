package com.stardima.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class ProfileBottomNavigation {
    public static void setupProfileMenuItem(Context context, BottomNavigationView bottomNavigationView, String imageUrl, int profileMenuItemId) {
        MenuItem menuItemFindItem = bottomNavigationView.getMenu().findItem(profileMenuItemId);
        if (menuItemFindItem != null) {
            loadProfileImage(context, imageUrl, menuItemFindItem, bottomNavigationView);
        }
    }

    private static void loadProfileImage(final Context context, String imageUrl, final MenuItem menuItem, final BottomNavigationView bottomNavigationView) {
        Glide.with(context).asBitmap().load(imageUrl).apply((BaseRequestOptions<?>) RequestOptions.circleCropTransform()).into(new CustomTarget<Bitmap>() { // from class: com.stardima.ui.tools.ProfileBottomNavigation.1

            public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
                menuItem.setIcon(new BitmapDrawable(context.getResources(), resource));
                menuItem.setIconTintList(null);
                menuItem.setIconTintMode(null);
                ProfileBottomNavigation.removeTintFromSingleItem(bottomNavigationView, menuItem.getItemId());
            }

            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
                menuItem.setIcon(R.drawable.morev);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeTintFromSingleItem(BottomNavigationView navView, int menuItemId) {
        if (navView.getChildCount() > 0) {
            if (navView.getChildAt(0) instanceof NavigationBarMenuView) {
                NavigationBarMenuView navigationBarMenuView = (NavigationBarMenuView) navView.getChildAt(0);
                for (int i = 0; i < navigationBarMenuView.getChildCount(); i++) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) navigationBarMenuView.getChildAt(i);
                    if (navigationBarItemView.getItemData().getItemId() == menuItemId) {
                        navigationBarItemView.setIconTintList(null);
                        return;
                    }
                }
            }
        }
    }
}
