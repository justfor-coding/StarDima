package com.stardima.ui.more;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.adapters.DownloadsPagerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadFragment extends Fragment {
    private TextView tabMovies;
    private TextView tabSeries;
    private View toggleContainer;
    private View toggleSelector;
    private ViewPager2 viewPager;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_downloads, container, false);
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) requireActivity()).showStatusBar();
        }
        this.viewPager = (ViewPager2) viewInflate.findViewById(R.id.view_pager);
        this.toggleContainer = viewInflate.findViewById(R.id.toggle_container);
        this.toggleSelector = viewInflate.findViewById(R.id.toggle_selector);
        this.tabSeries = (TextView) viewInflate.findViewById(R.id.tab_series);
        this.tabMovies = (TextView) viewInflate.findViewById(R.id.tab_movies);
        this.viewPager.setAdapter(new DownloadsPagerAdapter(requireActivity()));
        this.tabSeries.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.DownloadFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1548lambda$onCreateView$0$comstardimauimoreDownloadFragment(view);
            }
        });
        this.tabMovies.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.more.DownloadFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1549lambda$onCreateView$1$comstardimauimoreDownloadFragment(view);
            }
        });
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.stardima.ui.more.DownloadFragment.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                if (DownloadFragment.this.toggleContainer.getWidth() <= 0 || DownloadFragment.this.toggleSelector.getWidth() <= 0) {
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) DownloadFragment.this.toggleSelector.getLayoutParams();
                float width = (position + positionOffset) * ((DownloadFragment.this.toggleContainer.getWidth() - DownloadFragment.this.toggleSelector.getWidth()) - (marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd()));
                if (DownloadFragment.this.toggleContainer.getLayoutDirection() == 1) {
                    DownloadFragment.this.toggleSelector.setTranslationX(-width);
                } else {
                    DownloadFragment.this.toggleSelector.setTranslationX(width);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                DownloadFragment.this.updateTabColors(position);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-stardima-ui-more-DownloadFragment, reason: not valid java name */
    /* synthetic */ void m1548lambda$onCreateView$0$comstardimauimoreDownloadFragment(View view) {
        this.viewPager.setCurrentItem(0, true);
    }

    /* JADX INFO: renamed from: lambda$onCreateView$1$com-stardima-ui-more-DownloadFragment, reason: not valid java name */
    /* synthetic */ void m1549lambda$onCreateView$1$comstardimauimoreDownloadFragment(View view) {
        this.viewPager.setCurrentItem(1, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTabColors(int position) {
        if (position == 0) {
            this.tabSeries.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            this.tabMovies.setTextColor(-1);
        } else {
            this.tabSeries.setTextColor(-1);
            this.tabMovies.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
