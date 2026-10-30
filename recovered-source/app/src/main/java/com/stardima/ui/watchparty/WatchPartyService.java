package com.stardima.ui.watchparty;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.stardima.managers.FirebaseAuthManager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyService extends MediaSessionService {
    private static final String CHANNEL_ID = "watch_party_channel_id";
    private static final int NOTIFICATION_ID = 101;
    private String currentUserId;
    private MediaSession mediaSession;
    private ExoPlayer player;
    private DatabaseReference roomRef;
    private DefaultTrackSelector trackSelector;
    private String videoPoster;
    private String videoSubtitle;
    private String videoTitle;
    private String videoUrl;
    private boolean isHost = false;
    private boolean isSyncing = false;
    private final Handler hostSyncHandler = new Handler(Looper.getMainLooper());
    private final Runnable hostSyncRunnable = new Runnable() { // from class: com.stardima.ui.watchparty.WatchPartyService.1
        @Override // java.lang.Runnable
        public void run() {
            if (WatchPartyService.this.player != null && WatchPartyService.this.player.isPlaying() && WatchPartyService.this.isHost && !WatchPartyService.this.isSyncing) {
                WatchPartyService.this.updateFirebaseStatus();
            }
            WatchPartyService.this.hostSyncHandler.postDelayed(this, 2000L);
        }
    };

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        this.currentUserId = new FirebaseAuthManager(this).getUserID();
        initializePlayer();
    }

    private void initializePlayer() {
        this.trackSelector = new DefaultTrackSelector(this);
        this.player = new ExoPlayer.Builder(this).setTrackSelector(this.trackSelector).setMediaSourceFactory(new DefaultMediaSourceFactory(new DefaultDataSource.Factory(this))).build();
        this.mediaSession = new MediaSession.Builder(this, this.player).setSessionActivity(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) WatchPartyActivity.class), 201326592)).build();
        setMediaNotificationProvider(new CustomNotificationProvider(this));
        setupPlayerListeners();
    }

    private void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, "Watch Party Playback", 2);
        notificationChannel.setDescription("Shows controls for the active watch party");
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    private class CustomNotificationProvider extends DefaultMediaNotificationProvider {
        public CustomNotificationProvider(Context context) {
            super(context);
        }

        @Override // androidx.media3.session.DefaultMediaNotificationProvider
        public CharSequence getNotificationContentTitle(MediaMetadata metadata) {
            return metadata.title != null ? metadata.title : "Watch Party";
        }

        @Override // androidx.media3.session.DefaultMediaNotificationProvider
        public CharSequence getNotificationContentText(MediaMetadata metadata) {
            return metadata.artist != null ? metadata.artist : "Streaming...";
        }
    }

    private void setupPlayerListeners() {
        this.player.addListener(new Player.Listener() { // from class: com.stardima.ui.watchparty.WatchPartyService.2
            @Override // androidx.media3.common.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                if (!WatchPartyService.this.isHost || WatchPartyService.this.isSyncing) {
                    return;
                }
                WatchPartyService.this.updateFirebaseStatus();
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPositionDiscontinuity(Player.PositionInfo oldPosition, Player.PositionInfo newPosition, int reason) {
                if (WatchPartyService.this.isHost && !WatchPartyService.this.isSyncing && reason == 1) {
                    WatchPartyService.this.updateFirebaseStatus();
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int state) {
                if (state == 4 && WatchPartyService.this.isHost) {
                    WatchPartyService.this.player.seekTo(0L);
                    WatchPartyService.this.player.pause();
                    WatchPartyService.this.updateFirebaseStatus();
                }
            }
        });
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        if (intent != null && intent.hasExtra("VIDEO_URL")) {
            String stringExtra = intent.getStringExtra("FIREBASE_NODE");
            boolean z = false;
            this.isHost = intent.getBooleanExtra("IS_HOST", false);
            String stringExtra2 = intent.getStringExtra("VIDEO_URL");
            this.videoTitle = intent.getStringExtra("VIDEO_TITLE");
            this.videoSubtitle = intent.getStringExtra("VIDEO_SUBTITLE");
            this.videoPoster = intent.getStringExtra("VIDEO_POSTER");
            if (stringExtra2 != null) {
                this.videoUrl = stringExtra2;
                if (this.roomRef == null && stringExtra != null) {
                    this.roomRef = FirebaseDatabase.getInstance().getReference(stringExtra);
                    setupFirebaseSync();
                }
                MediaItem currentMediaItem = this.player.getCurrentMediaItem();
                if (currentMediaItem != null && currentMediaItem.localConfiguration != null && currentMediaItem.localConfiguration.uri.toString().equals(this.videoUrl)) {
                    z = true;
                }
                if (this.player.getPlaybackState() == 1 || !z) {
                    loadMediaWithMetadata();
                }
            }
        }
        return 1;
    }

    private void loadMediaWithMetadata() {
        MediaMetadata.Builder builder = new MediaMetadata.Builder();
        String str = this.videoTitle;
        if (str == null) {
            str = "Watch Party";
        }
        MediaMetadata.Builder title = builder.setTitle(str);
        String str2 = this.videoSubtitle;
        if (str2 == null) {
            str2 = "Stardima";
        }
        MediaMetadata.Builder artist = title.setArtist(str2);
        String str3 = this.videoPoster;
        if (str3 != null && !str3.isEmpty()) {
            artist.setArtworkUri(Uri.parse(this.videoPoster));
        }
        this.player.setMediaItem(new MediaItem.Builder().setUri(this.videoUrl).setMediaMetadata(artist.build()).build());
        this.player.prepare();
        this.player.setPlayWhenReady(true);
    }

    private void setupFirebaseSync() {
        if (this.isHost) {
            this.hostSyncHandler.post(this.hostSyncRunnable);
        } else {
            this.roomRef.child("status").addValueEventListener(new AnonymousClass3());
        }
    }

    /* JADX INFO: renamed from: com.stardima.ui.watchparty.WatchPartyService$3, reason: invalid class name */
    class AnonymousClass3 implements ValueEventListener {
        @Override // com.google.firebase.database.ValueEventListener
        public void onCancelled(DatabaseError error) {
        }

        AnonymousClass3() {
        }

        @Override // com.google.firebase.database.ValueEventListener
        public void onDataChange(DataSnapshot snapshot) {
            if (!snapshot.exists() || WatchPartyService.this.isHost) {
                return;
            }
            boolean zEquals = Boolean.TRUE.equals(snapshot.child("isPlaying").getValue(Boolean.class));
            long jLongValue = (snapshot.child("position").getValue(Long.class) != null ? ((Long) snapshot.child("position").getValue(Long.class)).longValue() : 0L) + (zEquals ? System.currentTimeMillis() - (snapshot.child("timestamp").getValue(Long.class) != null ? ((Long) snapshot.child("timestamp").getValue(Long.class)).longValue() : System.currentTimeMillis()) : 0L);
            if (Math.abs(WatchPartyService.this.player.getCurrentPosition() - jLongValue) > 2000) {
                WatchPartyService.this.isSyncing = true;
                WatchPartyService.this.player.seekTo(jLongValue);
                WatchPartyService.this.player.setPlayWhenReady(zEquals);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.stardima.ui.watchparty.WatchPartyService$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m1794x48ab60dc();
                    }
                }, 1000L);
                return;
            }
            if (WatchPartyService.this.player.isPlaying() != zEquals) {
                ExoPlayer exoPlayer = WatchPartyService.this.player;
                if (zEquals) {
                    exoPlayer.play();
                } else {
                    exoPlayer.pause();
                }
            }
        }

        /* JADX INFO: renamed from: lambda$onDataChange$0$com-stardima-ui-watchparty-WatchPartyService$3, reason: not valid java name */
        /* synthetic */ void m1794x48ab60dc() {
            WatchPartyService.this.isSyncing = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFirebaseStatus() {
        if (this.roomRef == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("isPlaying", Boolean.valueOf(this.player.isPlaying()));
        map.put("position", Long.valueOf(this.player.getCurrentPosition()));
        map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        this.roomRef.child("status").updateChildren(map);
    }

    @Override // androidx.media3.session.MediaSessionService
    public MediaSession onGetSession(MediaSession.ControllerInfo controllerInfo) {
        return this.mediaSession;
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onDestroy() {
        this.hostSyncHandler.removeCallbacks(this.hostSyncRunnable);
        MediaSession mediaSession = this.mediaSession;
        if (mediaSession != null) {
            mediaSession.release();
            this.mediaSession = null;
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.player = null;
        }
        super.onDestroy();
    }
}
