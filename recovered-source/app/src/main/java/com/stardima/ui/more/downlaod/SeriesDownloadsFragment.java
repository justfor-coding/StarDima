package com.stardima.ui.more.downlaod;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.adapters.SeriesAdapter;
import com.stardima.db.Entity.VideoEntity;
import com.stardima.repository.MediaRepository;
import com.stardima.ui.tools.IOSDialog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes3.dex */
public class SeriesDownloadsFragment extends Fragment {
    private SeriesAdapter adapter;
    private View emptyStateLayout;
    private RecyclerView recyclerView;
    private MediaRepository repository;

    public static SeriesDownloadsFragment newInstance() {
        return new SeriesDownloadsFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_download_list, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view_downloads);
        this.emptyStateLayout = view.findViewById(R.id.layout_empty_state);
        this.repository = new MediaRepository(requireContext());
        setupRecyclerView();
        refreshSeriesList();
    }

    private void setupRecyclerView() {
        this.adapter = new SeriesAdapter(new SeriesAdapter.OnSeriesClickListener() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment.1
            @Override // com.stardima.adapters.SeriesAdapter.OnSeriesClickListener
            public void onSeriesClick(VideoEntity series) {
                Intent intent = new Intent(SeriesDownloadsFragment.this.requireContext(), (Class<?>) DownloadedSeriesActivity.class);
                intent.putExtra("SERIES_ID", series.getVideoId());
                intent.putExtra("SERIES_NAME", series.getVideoName());
                intent.putExtra("SERIES_POSTER", series.getVideoPoster());
                SeriesDownloadsFragment.this.startActivity(intent);
            }

            @Override // com.stardima.adapters.SeriesAdapter.OnSeriesClickListener
            public void onSeriesLongClick(VideoEntity series) {
                SeriesDownloadsFragment.this.handleSeriesLongClick(series);
            }
        });
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (SeriesDownloadsFragment.this.getActivity() instanceof MainActivity) {
                    MainActivity mainActivity = (MainActivity) SeriesDownloadsFragment.this.getActivity();
                    if (dy > 15) {
                        mainActivity.hideBottomNav();
                    } else if (dy < -15) {
                        mainActivity.showBottomNav();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSeriesLongClick(final VideoEntity series) {
        if (this.adapter.getEpisodeCountMap().getOrDefault(Integer.valueOf(series.getVideoId()), 0).intValue() > 0) {
            new IOSDialog.Builder(requireContext()).setTitle("حذف المسلسل").setMessage("هل أنت متأكد أنك تريد حذف '" + series.getVideoName() + "'؟ سيتم حذف جميع الحلقات والملفات المرتبطة به نهائيًا.").setPositiveButton("حذف الكل", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1623x448ae1b0(series, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        } else {
            new IOSDialog.Builder(requireContext()).setTitle("تنظيف السجل").setMessage("هذا المسلسل لا يحتوي على أي حلقات محملة. هل تريد إزالته من القائمة؟").setPositiveButton("إزالة", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1624x97338c32(series, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }
    }

    /* JADX INFO: renamed from: lambda$handleSeriesLongClick$0$com-stardima-ui-more-downlaod-SeriesDownloadsFragment, reason: not valid java name */
    /* synthetic */ void m1623x448ae1b0(VideoEntity videoEntity, DialogInterface dialogInterface, int i) {
        this.repository.deleteSeriesAndAllData(videoEntity.getVideoId(), requireContext());
        Toast.makeText(requireContext(), "تم حذف المسلسل بنجاح", 0).show();
        dialogInterface.dismiss();
        refreshSeriesList();
    }

    /* JADX INFO: renamed from: lambda$handleSeriesLongClick$2$com-stardima-ui-more-downlaod-SeriesDownloadsFragment, reason: not valid java name */
    /* synthetic */ void m1624x97338c32(VideoEntity videoEntity, DialogInterface dialogInterface, int i) {
        this.repository.deleteOrphanedVideo(videoEntity.getVideoId());
        Toast.makeText(requireContext(), "تمت إزالة السجل", 0).show();
        dialogInterface.dismiss();
        refreshSeriesList();
    }

    private void refreshSeriesList() {
        this.repository.getAllSeries(new Consumer() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment$$ExternalSyntheticLambda5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                m1626x156910f8((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$refreshSeriesList$5$com-stardima-ui-more-downlaod-SeriesDownloadsFragment, reason: not valid java name */
    /* synthetic */ void m1626x156910f8(final List list) {
        if (getContext() != null) {
            if (list == null || list.isEmpty()) {
                this.emptyStateLayout.setVisibility(0);
                this.recyclerView.setVisibility(8);
                this.adapter.submitSeriesList(Collections.emptyList(), null);
            } else {
                final HashMap map = new HashMap();
                final int[] iArr = {0};
                final int size = list.size();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    final VideoEntity videoEntity = (VideoEntity) it.next();
                    this.repository.getEpisodeCountForSeries(videoEntity.getVideoId(), new Consumer() { // from class: com.stardima.ui.more.downlaod.SeriesDownloadsFragment$$ExternalSyntheticLambda4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            m1625xec14bbb7(map, videoEntity, iArr, size, list, (Integer) obj);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$refreshSeriesList$4$com-stardima-ui-more-downlaod-SeriesDownloadsFragment, reason: not valid java name */
    /* synthetic */ void m1625xec14bbb7(Map map, VideoEntity videoEntity, int[] iArr, int i, List list, Integer num) {
        map.put(Integer.valueOf(videoEntity.getVideoId()), num);
        int i2 = iArr[0] + 1;
        iArr[0] = i2;
        if (i2 == i) {
            this.emptyStateLayout.setVisibility(8);
            this.recyclerView.setVisibility(0);
            this.adapter.submitSeriesList(list, map);
        }
    }
}
