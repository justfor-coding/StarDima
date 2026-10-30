package com.stardima.player;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.ui.PlayerView;
import com.stardima.R;
import com.stardima.utils.ErrorMapper;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class VideoPlayerActivity extends AppCompatActivity {
    private Map<String, String> headers;
    private ExoPlayer player;
    private PlayerView playerView;
    private ProgressBar progressBar;
    private String videoUrl;
    private boolean playWhenReady = true;
    private int currentWindow = 0;
    private long playbackPosition = 0;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);
        this.videoUrl = getIntent().getStringExtra("video_url");
        this.headers = (Map) getIntent().getSerializableExtra("video_headers");
        String stringExtra = getIntent().getStringExtra("video_title");
        if (stringExtra != null) {
            setTitle(stringExtra);
        }
        this.playerView = (PlayerView) findViewById(R.id.player_view);
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        hideSystemUI();
        if (savedInstanceState != null) {
            this.currentWindow = savedInstanceState.getInt("current_window");
            this.playbackPosition = savedInstanceState.getLong("playback_position");
            this.playWhenReady = savedInstanceState.getBoolean("play_when_ready");
        }
    }

    private void hideSystemUI() {
        getWindow().setFlags(1024, 1024);
        getWindow().getDecorView().setSystemUiVisibility(5638);
    }

    private void initializePlayer() {
        if (this.player == null) {
            final DefaultHttpDataSource.Factory allowCrossProtocolRedirects = new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(true);
            DataSource.Factory factory = new DataSource.Factory() { // from class: com.stardima.player.VideoPlayerActivity$$ExternalSyntheticLambda0
                @Override // androidx.media3.datasource.DataSource.Factory
                public final DataSource createDataSource() {
                    return m1102x3772d02b(allowCrossProtocolRedirects);
                }
            };
            MediaItem mediaItemBuild = new MediaItem.Builder().setUri(this.videoUrl).build();
            ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).setMediaSourceFactory(new DefaultMediaSourceFactory(this).setDataSourceFactory(factory)).build();
            this.player = exoPlayerBuild;
            this.playerView.setPlayer(exoPlayerBuild);
            this.playerView.setShowNextButton(false);
            this.playerView.setShowPreviousButton(false);
            this.playerView.setControllerAutoShow(false);
            this.player.addListener(new Player.Listener() { // from class: com.stardima.player.VideoPlayerActivity.1
                @Override // androidx.media3.common.Player.Listener
                public void onPlaybackStateChanged(int playbackState) {
                    if (playbackState == 2) {
                        VideoPlayerActivity.this.progressBar.setVisibility(0);
                    } else if (playbackState == 3) {
                        VideoPlayerActivity.this.progressBar.setVisibility(8);
                    } else if (playbackState == 4) {
                        VideoPlayerActivity.this.finish();
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                public void onPlayerError(PlaybackException error) {
                    VideoPlayerActivity.this.progressBar.setVisibility(8);
                    Toast.makeText(VideoPlayerActivity.this, ErrorMapper.getFriendlyError(error), 0).show();
                }
            });
            this.player.setMediaItem(mediaItemBuild);
            this.player.setPlayWhenReady(this.playWhenReady);
            this.player.seekTo(this.currentWindow, this.playbackPosition);
            this.player.prepare();
        }
    }

    /* JADX INFO: renamed from: lambda$initializePlayer$0$com-stardima-player-VideoPlayerActivity, reason: not valid java name */
    /* synthetic */ DataSource m1102x3772d02b(DefaultHttpDataSource.Factory factory) {
        DefaultHttpDataSource defaultHttpDataSourceCreateDataSource = factory.createDataSource();
        Map<String, String> map = this.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                defaultHttpDataSourceCreateDataSource.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return defaultHttpDataSourceCreateDataSource;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        initializePlayer();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.player == null) {
            initializePlayer();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        releasePlayer();
    }

    private void releasePlayer() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            this.playWhenReady = exoPlayer.getPlayWhenReady();
            this.currentWindow = this.player.getCurrentMediaItemIndex();
            this.playbackPosition = this.player.getCurrentPosition();
            this.player.release();
            this.player = null;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("current_window", this.currentWindow);
        outState.putLong("playback_position", this.playbackPosition);
        outState.putBoolean("play_when_ready", this.playWhenReady);
    }
}
