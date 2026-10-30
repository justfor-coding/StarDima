package com.stardima.adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.stardima.ui.more.downlaod.MoviesDownlaodsfragment;
import com.stardima.ui.more.downlaod.SeriesDownloadsFragment;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadsPagerAdapter extends FragmentStateAdapter {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 2;
    }

    public DownloadsPagerAdapter(FragmentActivity activity) {
        super(activity);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        if (position == 0) {
            return SeriesDownloadsFragment.newInstance();
        }
        return MoviesDownlaodsfragment.newInstance();
    }
}
