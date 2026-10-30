package com.stardima.ui.details;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.ServersAdapter;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.util.PatternHelper;
import com.stardima.extractor.viewmodel.ExtractorViewModel;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.Server;
import com.stardima.ui.details.Episodes.SingleEpisodeActivity;
import com.stardima.utils.PlayerManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ServersManager {
    private ServersAdapter adapter;
    private BottomSheetDialog bottomSheetDialog;
    private final Context context;
    private String episodeId;
    private int episodePosition;
    private String episodesJson;
    private ExtractorViewModel extractorViewModel;
    private int seasonId;
    private String seriesId;
    private String videoTitle;
    private String videoType;
    private final List<Server> serversList = new ArrayList();
    private boolean downloadMode = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoading(Boolean isLoading) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServersManager(Context context) {
        this.context = context;
        ExtractorViewModel extractorViewModel = (ExtractorViewModel) new ViewModelProvider((ViewModelStoreOwner) context).get(ExtractorViewModel.class);
        this.extractorViewModel = extractorViewModel;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        extractorViewModel.getExtractorLinks().observe(lifecycleOwner, new Observer() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                playVideo((List) obj);
            }
        });
        this.extractorViewModel.getErrorMessage().observe(lifecycleOwner, new Observer() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                showError((String) obj);
            }
        });
        this.extractorViewModel.getIsLoading().observe(lifecycleOwner, new Observer() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                showLoading((Boolean) obj);
            }
        });
    }

    public void show(List<Server> servers, String videoTitle, String videoType, String episodeId, String seriesId, int seasonId, String episodesJson, int episodePosition, boolean isDownload) {
        this.serversList.clear();
        this.serversList.addAll(servers);
        this.videoTitle = videoTitle;
        this.videoType = videoType;
        this.episodeId = episodeId;
        this.seriesId = seriesId;
        this.seasonId = seasonId;
        this.episodesJson = episodesJson;
        this.episodePosition = episodePosition;
        this.downloadMode = isDownload;
        this.bottomSheetDialog = new BottomSheetDialog(this.context, R.style.CustomBottomSheetDialogTheme);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.fragment_servers_content, (ViewGroup) null);
        this.bottomSheetDialog.setContentView(viewInflate);
        setupViews(viewInflate);
        this.bottomSheetDialog.show();
    }

    private void setupViews(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.servers_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.context));
        ServersAdapter serversAdapter = new ServersAdapter(new ServersAdapter.OnServerClickListener() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda0
            @Override // com.stardima.adapters.ServersAdapter.OnServerClickListener
            public final void onServerClick(Server server, int i) {
                m1369lambda$setupViews$0$comstardimauidetailsServersManager(server, i);
            }
        });
        this.adapter = serversAdapter;
        recyclerView.setAdapter(serversAdapter);
        this.serversList.sort(new Comparator() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m1370lambda$setupViews$1$comstardimauidetailsServersManager((Server) obj, (Server) obj2);
            }
        });
        this.adapter.setData(this.serversList);
    }

    /* JADX INFO: renamed from: lambda$setupViews$0$com-stardima-ui-details-ServersManager, reason: not valid java name */
    /* synthetic */ void m1369lambda$setupViews$0$comstardimauidetailsServersManager(Server server, int i) {
        BottomSheetDialog bottomSheetDialog = this.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        if (i != 0) {
            if (i != 1) {
                return;
            }
            startDownload(server);
        } else if (PatternHelper.KEY_UQLOAD.equalsIgnoreCase(server.getLabel()) || "Mixdrop".equalsIgnoreCase(server.getLabel())) {
            this.extractorViewModel.extractVideoLinks(server.getUrl());
        } else {
            if ("backup".equalsIgnoreCase(server.getLabel())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ExtractorLink("buckup", "buckup", server.getUrl(), "normal", new HashMap()));
                playVideo(arrayList);
                return;
            }
            playEmbed(server.getUrl());
        }
    }

    /* JADX INFO: renamed from: lambda$setupViews$1$com-stardima-ui-details-ServersManager, reason: not valid java name */
    /* synthetic */ int m1370lambda$setupViews$1$comstardimauidetailsServersManager(Server server, Server server2) {
        return Integer.compare(extractQuality(server2.getLabel()), extractQuality(server.getLabel()));
    }

    private void startDownload(Server server) {
        Toast.makeText(this.context, "Download started for: " + server.getLabel(), 0).show();
        BottomSheetDialog bottomSheetDialog = this.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    private int extractQuality(String label) {
        try {
            return Integer.parseInt(label.replaceAll("\\D", ""));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playVideo(List<ExtractorLink> links) {
        ExtractorLink extractorLink;
        String str;
        JSONArray jSONArray;
        if (links == null || links.isEmpty()) {
            return;
        }
        ExtractorLink extractorLink2 = links.get(0);
        Log.d("ServersManager", "Video URL: " + extractorLink2.getUrl());
        try {
            SharedPreferences sharedPreferences = this.context.getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0);
            String string = sharedPreferences.getString("admob_banner_id", null);
            String string2 = sharedPreferences.getString("admob_interstitial_id", null);
            String string3 = sharedPreferences.getString("admob_rewarded_id", null);
            JSONArray jSONArray2 = new JSONArray();
            for (Server server : this.serversList) {
                JSONObject jSONObject = new JSONObject();
                extractorLink = extractorLink2;
                try {
                    jSONObject.put("name", server.getLabel());
                    jSONObject.put("url", server.getUrl());
                    jSONArray2.put(jSONObject);
                    extractorLink2 = extractorLink;
                } catch (Exception e) {
                    e = e;
                    Log.e("ServersManager", "Error opening player", e);
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setDataAndType(Uri.parse(extractorLink.getUrl()), "video/*");
                        this.context.startActivity(intent);
                        return;
                    } catch (Exception e2) {
                        Log.e("ServersManager", "No video player available", e2);
                        Toast.makeText(this.context, "No video player available", 0).show();
                        return;
                    }
                }
            }
            ExtractorLink extractorLink3 = extractorLink2;
            if (PatternHelper.KEY_GOODSTREAM.equalsIgnoreCase(extractorLink3.getSource())) {
                str = "com.wiplayer.plus.activities.WebviewPlayer";
            } else {
                str = "com.wiplayer.plus.activities.VideoPlayerActivity";
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(extractorLink3.getUrl()));
            intent2.setComponent(new ComponentName(PlayerManager.PLAYER_PRO, str));
            if (extractorLink3.getHeaders() != null) {
                Bundle bundle = new Bundle();
                Iterator<Map.Entry<String, String>> it = extractorLink3.getHeaders().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    bundle.putString(next.getKey(), next.getValue());
                    Log.d("VIDEO_URL", "Video Headers: " + next.getKey() + " - " + next.getValue());
                    it = it;
                    jSONArray2 = jSONArray2;
                }
                jSONArray = jSONArray2;
                intent2.putExtra("video_headers", bundle);
            } else {
                jSONArray = jSONArray2;
            }
            intent2.putExtra("video_title", this.videoTitle);
            intent2.putExtra("video_url", extractorLink3.getUrl());
            intent2.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, this.videoType);
            intent2.putExtra("episode_id", this.episodeId);
            intent2.putExtra("video_id", this.seriesId);
            intent2.putExtra("season_id", this.seasonId);
            intent2.putExtra("servers_list", jSONArray.toString());
            intent2.putExtra("episodes_list", this.episodesJson);
            intent2.putExtra("episode_position", this.episodePosition);
            intent2.putExtra("admob_banner_id", string);
            intent2.putExtra("admob_interstitial_id", string2);
            intent2.putExtra("admob_rewarded_id", string3);
            intent2.putExtra("hasActiveSubscription", SplashScreen.isUserSubscribed(this.context));
            if (intent2.resolveActivity(this.context.getPackageManager()) != null) {
                Log.d("ServersManager", "Starting player activity...");
                this.context.startActivity(intent2);
                BottomSheetDialog bottomSheetDialog = this.bottomSheetDialog;
                if (bottomSheetDialog != null) {
                    bottomSheetDialog.dismiss();
                    return;
                }
                return;
            }
            Log.w("ServersManager", "Player app not found, using system chooser...");
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.setDataAndType(Uri.parse(extractorLink3.getUrl()), "video/*");
            this.context.startActivity(Intent.createChooser(intent3, "Choose video player"));
            BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
            if (bottomSheetDialog2 != null) {
                bottomSheetDialog2.dismiss();
            }
        } catch (Exception e3) {
            Exception e = e3;
            extractorLink = extractorLink2;
        }
    }

    private void playEmbed(String videoUrl) {
        if (videoUrl == null || videoUrl.isEmpty()) {
            Toast.makeText(this.context, "رابط الفيديو غير متوفر", 0).show();
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.context.getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0);
            String string = sharedPreferences.getString("admob_banner_id", null);
            String string2 = sharedPreferences.getString("admob_interstitial_id", null);
            String string3 = sharedPreferences.getString("admob_rewarded_id", null);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(videoUrl));
            intent.setComponent(new ComponentName(PlayerManager.PLAYER_PRO, "com.wiplayer.plus.activities.WebviewPlayer"));
            intent.putExtra("video_title", this.videoTitle);
            intent.putExtra("video_url", videoUrl);
            intent.putExtra(SingleEpisodeActivity.EXTRA_VIDEO_TYPE, this.videoType);
            intent.putExtra("episode_id", this.episodeId);
            intent.putExtra("video_id", this.seriesId);
            intent.putExtra("season_id", this.seasonId);
            intent.putExtra("episodes_list", this.episodesJson);
            intent.putExtra("episode_position", this.episodePosition);
            intent.putExtra("admob_banner_id", string);
            intent.putExtra("admob_interstitial_id", string2);
            intent.putExtra("admob_rewarded_id", string3);
            intent.putExtra("hasActiveSubscription", SplashScreen.isUserSubscribed(this.context));
            Log.e("ServersManager", "video_url  " + videoUrl);
            if (intent.resolveActivity(this.context.getPackageManager()) != null) {
                this.context.startActivity(intent);
                BottomSheetDialog bottomSheetDialog = this.bottomSheetDialog;
                if (bottomSheetDialog != null) {
                    bottomSheetDialog.dismiss();
                    return;
                }
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setDataAndType(Uri.parse(videoUrl), "video/*");
            this.context.startActivity(Intent.createChooser(intent2, "اختر مشغل فيديو"));
            BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
            if (bottomSheetDialog2 != null) {
                bottomSheetDialog2.dismiss();
            }
        } catch (Exception e) {
            Log.e("ServersManager", "Error opening player", e);
            try {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.setDataAndType(Uri.parse(videoUrl), "video/*");
                this.context.startActivity(intent3);
            } catch (Exception e2) {
                Log.e("ServersManager", "No video player available", e2);
                Toast.makeText(this.context, "لا يوجد مشغل فيديو متاح", 0).show();
            }
        }
    }

    private void showDownloadDialog(final String packageName) {
        new AlertDialog.Builder(this.context).setTitle("المشغل غير موجود").setMessage("يجب تنزيل مشغل الفيديو لمتابعة العرض.\nهل تريد الانتقال إلى متجر التطبيقات؟").setPositiveButton("تنزيل", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1371x22c8f8d7(packageName, dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.details.ServersManager$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showDownloadDialog$2$com-stardima-ui-details-ServersManager, reason: not valid java name */
    /* synthetic */ void m1371x22c8f8d7(String str, DialogInterface dialogInterface, int i) {
        try {
            this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + str)));
        } catch (ActivityNotFoundException unused) {
            this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showError(String message) {
        Log.e("VIDEO_URL", "Error message: " + message);
    }

    public class SerializableHashMap extends HashMap<String, String> implements Serializable {
        public SerializableHashMap() {
        }

        public SerializableHashMap(Map<? extends String, ? extends String> m) {
            super(m);
        }
    }
}
