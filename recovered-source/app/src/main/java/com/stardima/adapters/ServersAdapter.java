package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.extractor.util.ServerUtils;
import com.stardima.models.Server;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ServersAdapter extends RecyclerView.Adapter<ServersAdapter.ServerViewHolder> {
    public static final int ACTION_DOWNLOAD = 1;
    public static final int ACTION_WATCH = 0;
    public static final int ACTION_WATCH_PARTY = 2;
    private boolean isUserLoggedIn;
    private boolean isUserSubscribed;
    private final OnServerClickListener listener;
    private boolean openDirectWatch;
    private final List<Server> servers;

    public interface OnServerClickListener {
        void onServerClick(Server server, int actionType);
    }

    public ServersAdapter(OnServerClickListener listener) {
        this.servers = new ArrayList();
        this.openDirectWatch = false;
        this.isUserLoggedIn = false;
        this.isUserSubscribed = false;
        this.listener = listener;
    }

    public ServersAdapter(OnServerClickListener listener, boolean openDirectWatch) {
        this.servers = new ArrayList();
        this.isUserLoggedIn = false;
        this.isUserSubscribed = false;
        this.listener = listener;
        this.openDirectWatch = openDirectWatch;
    }

    public void setAuthState(boolean isLoggedIn, boolean isSubscribed) {
        this.isUserLoggedIn = isLoggedIn;
        this.isUserSubscribed = isSubscribed;
        notifyDataSetChanged();
    }

    public void setData(List<Server> list) {
        this.servers.clear();
        if (list != null) {
            this.servers.addAll(list);
            sortServers();
        }
        notifyDataSetChanged();
    }

    private void sortServers() {
        Collections.sort(this.servers, new Comparator() { // from class: com.stardima.adapters.ServersAdapter$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ServersAdapter.lambda$sortServers$0((Server) obj, (Server) obj2);
            }
        });
    }

    static /* synthetic */ int lambda$sortServers$0(Server server, Server server2) {
        String upperCase = server.getLabel() != null ? server.getLabel().trim().toUpperCase() : "";
        String upperCase2 = server2.getLabel() != null ? server2.getLabel().trim().toUpperCase() : "";
        boolean zContains = upperCase.contains("BACKUP");
        boolean zContains2 = upperCase2.contains("BACKUP");
        if (zContains && !zContains2) {
            return -1;
        }
        if (!zContains && zContains2) {
            return 1;
        }
        boolean z = upperCase.startsWith("VI") || upperCase.startsWith("GO");
        boolean z2 = upperCase2.startsWith("VI") || upperCase2.startsWith("GO");
        if (!z || z2) {
            return (z || !z2) ? 0 : 1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ServerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ServerViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_server, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ServerViewHolder holder, int position) {
        holder.bind(this.servers.get(position), this.listener, this.openDirectWatch, this.isUserLoggedIn, this.isUserSubscribed);
    }

    public void addServers(List<Server> newServers) {
        if (newServers == null || newServers.isEmpty()) {
            return;
        }
        this.servers.addAll(newServers);
        sortServers();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.servers.size();
    }

    static class ServerViewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout btnDownload;
        private final LinearLayout btnWatch;
        private final TextView desc;
        private final FrameLayout icon_container;
        private final ImageView ivDownloadLock;
        private final TextView name;
        private final TextView tvVipBadge;

        ServerViewHolder(View itemView) {
            super(itemView);
            this.name = (TextView) itemView.findViewById(R.id.server_name);
            this.desc = (TextView) itemView.findViewById(R.id.server_quality);
            this.tvVipBadge = (TextView) itemView.findViewById(R.id.tv_vip_badge);
            this.btnWatch = (LinearLayout) itemView.findViewById(R.id.btn_watch);
            this.btnDownload = (LinearLayout) itemView.findViewById(R.id.btn_download);
            this.ivDownloadLock = (ImageView) itemView.findViewById(R.id.iv_download_lock);
            this.icon_container = (FrameLayout) itemView.findViewById(R.id.icon_container);
        }

        void bind(final Server server, final OnServerClickListener listener, boolean openDirectWatch, boolean isUserLoggedIn, boolean isUserSubscribed) {
            String upperCase = server.getLabel() != null ? server.getLabel().trim().toUpperCase() : "";
            boolean zIsBackupServer = ServerUtils.isBackupServer(server);
            if (upperCase.contains("BACKUP")) {
                this.name.setText(openDirectWatch ? "سيرفر مجاني" : "VIP سيرفر");
                this.desc.setText("جودة عالية • سريع جداً");
            } else if (upperCase.startsWith("VI") || upperCase.startsWith("GO")) {
                this.name.setText("سيرفر متعدد");
                this.desc.setText("1080p • 720p • 480p");
            } else {
                TextView textView = this.name;
                if (upperCase.isEmpty()) {
                    upperCase = "سيرفر مشاهدة";
                }
                textView.setText(upperCase);
                this.desc.setText("جودة قياسية");
            }
            if (zIsBackupServer) {
                this.tvVipBadge.setVisibility(0);
            } else {
                this.tvVipBadge.setVisibility(8);
            }
            if (ServerUtils.isSupportedForDownload(server) || SplashScreen.isWezeeShow(this.itemView.getContext())) {
                this.btnDownload.setVisibility(0);
                setBounceAnimation(this.btnDownload);
                this.ivDownloadLock.setVisibility(8);
                this.btnDownload.setAlpha(1.0f);
                this.btnDownload.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ServersAdapter$ServerViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        listener.onServerClick(server, 1);
                    }
                });
            } else {
                this.btnDownload.setVisibility(8);
            }
            setBounceAnimation(this.btnWatch);
            this.btnWatch.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ServersAdapter$ServerViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    listener.onServerClick(server, 0);
                }
            });
            setBounceAnimation(this.icon_container);
            this.icon_container.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.ServersAdapter$ServerViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    listener.onServerClick(server, 2);
                }
            });
        }

        private void setBounceAnimation(View view) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.adapters.ServersAdapter$ServerViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return ServersAdapter.ServerViewHolder.lambda$setBounceAnimation$3(view2, motionEvent);
                }
            });
        }

        static /* synthetic */ boolean lambda$setBounceAnimation$3(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                view.animate().scaleX(0.92f).scaleY(0.92f).setDuration(100L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
                return false;
            }
            if (action != 1 && action != 3) {
                return false;
            }
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            return false;
        }
    }
}
