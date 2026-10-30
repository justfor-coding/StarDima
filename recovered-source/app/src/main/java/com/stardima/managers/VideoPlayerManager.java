package com.stardima.managers;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class VideoPlayerManager {
    private static final String TAG = "VideoPlayerManager";
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private final Context context;
    private ExoPlayer player;
    private DefaultTrackSelector trackSelector;

    public VideoPlayerManager(Context context) {
        this.context = context.getApplicationContext();
        initializePlayer();
    }

    private void initializePlayer() {
        this.trackSelector = new DefaultTrackSelector(this.context);
        HashMap map = new HashMap();
        map.put(HttpHeaders.USER_AGENT, USER_AGENT);
        map.put(HttpHeaders.ACCEPT, "video/webm,video/ogg,video/*;q=0.9,application/ogg;q=0.7,audio/*;q=0.6,*/*;q=0.5");
        map.put(HttpHeaders.ACCEPT_LANGUAGE, "en-US,en;q=0.5");
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this.context).setTrackSelector(this.trackSelector).setMediaSourceFactory(new DefaultMediaSourceFactory(new DefaultDataSource.Factory(this.context, new DefaultHttpDataSource.Factory().setUserAgent(USER_AGENT).setAllowCrossProtocolRedirects(true).setKeepPostFor302Redirects(true).setDefaultRequestProperties((Map<String, String>) map).setConnectTimeoutMs(10000).setReadTimeoutMs(10000)))).build();
        this.player = exoPlayerBuild;
        exoPlayerBuild.addListener(new Player.Listener() { // from class: com.stardima.managers.VideoPlayerManager.1
            @Override // androidx.media3.common.Player.Listener
            public void onPlayerError(PlaybackException error) {
                Log.e(VideoPlayerManager.TAG, "Player Error: " + error.getMessage());
            }
        });
    }

    public ExoPlayer getPlayer() {
        return this.player;
    }

    public void loadVideo(String url) {
        if (this.player == null || url == null || url.isEmpty()) {
            Log.e(TAG, "Invalid URL or player not initialized");
            return;
        }
        try {
            String strEncodeUrl = encodeUrl(url);
            Log.d(TAG, "Loading video from: " + strEncodeUrl);
            this.player.setMediaItem(new MediaItem.Builder().setUri(Uri.parse(strEncodeUrl)).setMimeType(MimeTypes.VIDEO_MATROSKA).setTag("MKV_STREAM").build());
            this.player.prepare();
            this.player.play();
            Log.d(TAG, "Video preparation started");
        } catch (Exception e) {
            Log.e(TAG, "Error loading video: " + e.getMessage(), e);
        }
    }

    private String encodeUrl(String url) {
        try {
            return url.replace(" ", "%20").replace("[", "%5B").replace("]", "%5D").replace("|", "%7C");
        } catch (Exception e) {
            Log.e(TAG, "URL encoding error: " + e.getMessage());
            return url;
        }
    }

    public void release() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.player = null;
            Log.d(TAG, "Player released");
        }
    }

    public void pause() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    public void play() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
    }

    public boolean isPlaying() {
        ExoPlayer exoPlayer = this.player;
        return exoPlayer != null && exoPlayer.isPlaying();
    }
}
