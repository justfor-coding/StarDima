package com.stardima.ui.more.downlaod;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.DownloadedMoviesAdapter;
import com.stardima.adapters.VideoWithDownload;
import com.stardima.db.Entity.DownloadEntity;
import com.stardima.db.Entity.VideoEntity;
import com.stardima.managers.DownloadManage;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.SecureSettingsManager;
import com.stardima.network.ApiClient;
import com.stardima.network.ApiService;
import com.stardima.repository.MediaRepository;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.ui.tools.CryptoManager;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.utils.PlayerManager;
import com.tonyodev.fetch2.Download;
import com.tonyodev.fetch2.Error;
import com.tonyodev.fetch2.FetchListener;
import com.tonyodev.fetch2core.DownloadBlock;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class MoviesDownlaodsfragment extends Fragment {
    private DownloadedMoviesAdapter adapter;
    private View emptyStateLayout;
    private FetchListener fetchListener;
    SharedPreferences prefs;
    private RecyclerView recyclerView;
    private MediaRepository repository;

    public static MoviesDownlaodsfragment newInstance() {
        return new MoviesDownlaodsfragment();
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
        this.prefs = requireContext().getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0);
        this.repository = new MediaRepository(requireContext());
        setupRecyclerView();
        observeDownloads();
    }

    private void setupRecyclerView() {
        this.adapter = new DownloadedMoviesAdapter(requireContext(), new DownloadedMoviesAdapter.OnMovieClickListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment.1
            @Override // com.stardima.adapters.DownloadedMoviesAdapter.OnMovieClickListener
            public void onMovieClick(VideoWithDownload movie) {
                MoviesDownlaodsfragment.this.openVideo(movie);
            }

            @Override // com.stardima.adapters.DownloadedMoviesAdapter.OnMovieClickListener
            public void onMovieLongClick(VideoWithDownload movie) {
                MoviesDownlaodsfragment.this.handleLongClick(movie);
            }
        });
        this.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.recyclerView.setAdapter(this.adapter);
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (MoviesDownlaodsfragment.this.getActivity() instanceof MainActivity) {
                    MainActivity mainActivity = (MainActivity) MoviesDownlaodsfragment.this.getActivity();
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
    public void handleLongClick(final VideoWithDownload movie) {
        if (movie.video == null) {
            return;
        }
        if (movie.download != null) {
            new IOSDialog.Builder(requireContext()).setTitle("حذف الفيديو").setMessage("هل أنت متأكد أنك تريد حذف '" + movie.video.getVideoName() + "'؟").setPositiveButton("حذف", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1616xcd3a8997(movie, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        } else {
            new IOSDialog.Builder(requireContext()).setTitle("تنظيف السجل").setPositiveButton("إزالة", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1617x1fe33419(movie, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }
    }

    /* JADX INFO: renamed from: lambda$handleLongClick$0$com-stardima-ui-more-downlaod-MoviesDownlaodsfragment, reason: not valid java name */
    /* synthetic */ void m1616xcd3a8997(VideoWithDownload videoWithDownload, DialogInterface dialogInterface, int i) {
        DownloadManage.getInstance(requireContext()).getFetch().remove(videoWithDownload.download.getDownloadId());
        this.repository.deleteMovieAndAssociatedData(videoWithDownload.download.getDownloadId(), videoWithDownload.video.getVideoId(), videoWithDownload.download.getFile());
        deleteFromCloud(videoWithDownload.video.getVideoId(), -1);
        refreshDownloadsList();
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$handleLongClick$2$com-stardima-ui-more-downlaod-MoviesDownlaodsfragment, reason: not valid java name */
    /* synthetic */ void m1617x1fe33419(VideoWithDownload videoWithDownload, DialogInterface dialogInterface, int i) {
        this.repository.deleteOrphanedVideo(videoWithDownload.video.getVideoId());
        deleteFromCloud(videoWithDownload.video.getVideoId(), -1);
        refreshDownloadsList();
        dialogInterface.dismiss();
    }

    private void deleteFromCloud(int videoId, int episodeId) {
        String userToken = FirebaseAuthManager.getUserToken(requireContext());
        if (userToken == null || userToken.isEmpty()) {
            return;
        }
        ((ApiService) ApiClient.getRetrofit(requireContext()).create(ApiService.class)).deleteCloudDownload("Bearer " + userToken, videoId, Integer.valueOf(episodeId)).enqueue(new Callback<ResponseBody>() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment.3
            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
            }
        });
    }

    private void refreshDownloadsList() {
        observeDownloads();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    public void openVideo(VideoWithDownload movie) {
        boolean z;
        String string = SecureSettingsManager.getInstance(requireContext()).getString(CryptoManager.decrypt("Lg7cClvMwgA+FrgU3Yq3Hg=="), PlayerManager.PLAYER_PRO);
        if (movie.download == null) {
            z = false;
        } else {
            File file = new File(movie.download.getFile() != null ? movie.download.getFile() : "");
            if (!file.exists() || file.length() == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (movie.download == null || !"completed".equalsIgnoreCase(movie.download.getStatus()) || z) {
            Toast.makeText(requireContext(), "الملف غير متوفر حالياً، تم نقلك لصفحة الفيلم.", 1).show();
            MainActivity.openContentPage(movie.video.getVideoId(), requireActivity());
            return;
        }
        try {
            Uri uriForFile = FileProvider.getUriForFile(requireContext(), requireContext().getPackageName() + ".provider", new File(movie.download.getFile()));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, "video/*");
            intent.addFlags(268435457);
            intent.putExtra("video_title", movie.video.getVideoName());
            intent.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, "movie");
            intent.putExtra("video_id", String.valueOf(movie.video.getVideoId()));
            intent.putExtra("episode_id", (String) null);
            intent.putExtra("season_id", -1);
            intent.putExtra("episodes_list", "");
            intent.putExtra("episode_position", -1);
            intent.putExtra("hasActiveSubscription", SplashScreen.isUserSubscribed(requireContext()));
            intent.putExtra("userid", FirebaseAuthManager.getUserToken(requireContext()));
            String string2 = this.prefs.getString("server_url", "");
            String string3 = this.prefs.getString("api_key", "");
            intent.putExtra("server_url", string2);
            intent.putExtra("api_key", string3);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "normal");
            jSONObject.put("url", uriForFile.toString());
            jSONArray.put(jSONObject);
            intent.putExtra("servers_list", jSONArray.toString());
            intent.putExtra("server_position", 0);
            intent.setComponent(new ComponentName(string, string + ".MainActivity"));
            if (intent.resolveActivity(requireContext().getPackageManager()) != null) {
                startActivity(intent);
            } else {
                showDownloadPlayerDialog(string);
            }
        } catch (Exception unused) {
            Toast.makeText(requireContext(), "لا يمكن فتح الملف", 0).show();
        }
    }

    private void showDownloadPlayerDialog(final String packageName) {
        new AlertDialog.Builder(requireContext()).setTitle("المشغل غير موجود").setMessage("يجب تنزيل مشغل الفيديو المخصص.").setPositiveButton("تنزيل", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1620x8d09a35f(packageName, dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: lambda$showDownloadPlayerDialog$4$com-stardima-ui-more-downlaod-MoviesDownlaodsfragment, reason: not valid java name */
    /* synthetic */ void m1620x8d09a35f(String str, DialogInterface dialogInterface, int i) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://stardima.app")));
        } catch (Exception unused) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + str)));
        }
    }

    private void observeDownloads() {
        this.repository.getAllMovies(new Consumer() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda6
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                m1619x67260442((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observeDownloads$6$com-stardima-ui-more-downlaod-MoviesDownlaodsfragment, reason: not valid java name */
    /* synthetic */ void m1619x67260442(List list) {
        if (getContext() != null) {
            if (list == null || list.isEmpty()) {
                this.emptyStateLayout.setVisibility(0);
                this.recyclerView.setVisibility(8);
                this.adapter.submitList(Collections.emptyList());
                return;
            }
            final ArrayList arrayList = new ArrayList();
            final int[] iArr = {0};
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final VideoEntity videoEntity = (VideoEntity) it.next();
                final List list2 = list;
                this.repository.getDownloadForVideo(videoEntity.getVideoId(), null, new Consumer() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$$ExternalSyntheticLambda5
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        m1618x3dd1af01(arrayList, videoEntity, iArr, list2, (DownloadEntity) obj);
                    }
                });
                list = list2;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$observeDownloads$5$com-stardima-ui-more-downlaod-MoviesDownlaodsfragment, reason: not valid java name */
    /* synthetic */ void m1618x3dd1af01(List list, VideoEntity videoEntity, int[] iArr, List list2, DownloadEntity downloadEntity) {
        list.add(new VideoWithDownload(videoEntity, downloadEntity));
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == list2.size()) {
            this.emptyStateLayout.setVisibility(8);
            this.recyclerView.setVisibility(0);
            this.adapter.submitList(list);
            setupFetchListener();
        }
    }

    private void setupFetchListener() {
        if (this.fetchListener != null) {
            DownloadManage.getInstance(requireContext()).getFetch().removeListener(this.fetchListener);
        }
        this.fetchListener = new AnonymousClass4();
        DownloadManage.getInstance(requireContext()).getFetch().addListener(this.fetchListener);
    }

    /* JADX INFO: renamed from: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$4, reason: invalid class name */
    class AnonymousClass4 implements FetchListener {
        @Override // com.tonyodev.fetch2.FetchListener
        public void onAdded(Download d) {
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onDownloadBlockUpdated(Download d, DownloadBlock b, int i) {
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onStarted(Download d, List<? extends DownloadBlock> l, int i) {
        }

        AnonymousClass4() {
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onQueued(Download d, boolean b) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onProgress(Download d, long e, long s) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onCompleted(Download d) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onError(Download d, Error e, Throwable t) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onPaused(Download d) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onResumed(Download d) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onCancelled(Download d) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onRemoved(Download d) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onDeleted(Download d) {
            updateMovie(d);
        }

        @Override // com.tonyodev.fetch2.FetchListener
        public void onWaitingNetwork(Download d) {
            updateMovie(d);
        }

        private void updateMovie(Download download) {
            if (MoviesDownlaodsfragment.this.getActivity() == null || MoviesDownlaodsfragment.this.adapter == null) {
                return;
            }
            List<VideoWithDownload> currentList = MoviesDownlaodsfragment.this.adapter.getCurrentList();
            for (int i = 0; i < currentList.size(); i++) {
                final int index = i;
                VideoWithDownload videoWithDownload = currentList.get(i);
                if (videoWithDownload.download != null && videoWithDownload.download.getDownloadId() == download.getId()) {
                    videoWithDownload.download.setStatus(download.getStatus().name());
                    videoWithDownload.download.setProgress(download.getProgress());
                    if (MoviesDownlaodsfragment.this.getActivity() != null) {
                        MoviesDownlaodsfragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.stardima.ui.more.downlaod.MoviesDownlaodsfragment$4$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                m1621x1f2ef4ea(index);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: lambda$updateMovie$0$com-stardima-ui-more-downlaod-MoviesDownlaodsfragment$4, reason: not valid java name */
        /* synthetic */ void m1621x1f2ef4ea(int i) {
            MoviesDownlaodsfragment.this.adapter.notifyItemChanged(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.fetchListener != null) {
            DownloadManage.getInstance(requireContext()).getFetch().removeListener(this.fetchListener);
        }
    }
}
