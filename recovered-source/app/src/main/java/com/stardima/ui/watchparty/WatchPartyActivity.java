package com.stardima.ui.watchparty;

import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Rational;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.media3.common.C;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Tracks;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import androidx.palette.graphics.Palette;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.adapters.ChatAdapter;
import com.stardima.adapters.OnlineUsersAdapter;
import com.stardima.databinding.ActivityWatchPartyBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.WatchPartyManager;
import com.stardima.models.ChatMessage;
import com.stardima.models.User;
import com.stardima.response.WatchPartyResponses;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.ui.tools.TrackSelectionDialog;
import com.stardima.utils.ErrorMapper;
import java.util.ArrayList;
import java.util.Iterator;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyActivity extends BaseActivity {
    private static final String ACTION_PLAY_PAUSE = "ACTION_PLAY_PAUSE";
    private int PARTY_ID;
    private FirebaseAuthManager authManager;
    private ActivityWatchPartyBinding binding;
    private ChatAdapter chatAdapter;
    private String firebaseNode;
    private MediaController mediaController;
    private Runnable paletteRunnable;
    private String roomCode;
    private DatabaseReference roomRef;
    private OnlineUsersAdapter usersAdapter;
    private String videoCover;
    private int videoId;
    private String videoSubtitle;
    private String videoTitle;
    private String videoUrl;
    private boolean isHost = false;
    private boolean isFullscreen = false;
    private boolean isInPip = false;
    private boolean isDataLoaded = false;
    private final Handler paletteHandler = new Handler(Looper.getMainLooper());
    private boolean isHoldingForSpeed = false;
    private int lastPaletteColor = ViewCompat.MEASURED_STATE_MASK;
    private boolean isHeaderHidden = false;
    private final int HEADER_SCROLL_THRESHOLD = 20;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityWatchPartyBinding activityWatchPartyBindingInflate = ActivityWatchPartyBinding.inflate(getLayoutInflater());
        this.binding = activityWatchPartyBindingInflate;
        setContentView(activityWatchPartyBindingInflate.getRoot());
        this.authManager = new FirebaseAuthManager(this);
        String stringExtra = getIntent().getStringExtra("ROOM_CODE");
        this.roomCode = stringExtra;
        if (stringExtra == null || stringExtra.isEmpty()) {
            Toast.makeText(this, ErrorMapper.getFriendlyError("Room Code Missing"), 0).show();
            finish();
        } else {
            initViews();
            handleSafeAreas();
            setupInputStyles();
            fetchRoomDetails();
        }
    }

    private void fetchRoomDetails() {
        this.binding.shimmerLoadingLayout.setVisibility(0);
        this.binding.shimmerLoadingLayout.startShimmer();
        this.binding.contentContainer.setVisibility(8);
        this.binding.loadingVideo.setVisibility(0);
        WatchPartyManager.getInstance(this).join(this.roomCode, new Callback<WatchPartyResponses.JoinResponse>() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.1
            @Override // retrofit2.Callback
            public void onResponse(Call<WatchPartyResponses.JoinResponse> call, Response<WatchPartyResponses.JoinResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().success) {
                    WatchPartyResponses.CreateResponse.RoomData roomData = response.body().data;
                    WatchPartyActivity.this.firebaseNode = roomData.firebaseNode;
                    WatchPartyActivity.this.videoUrl = roomData.videoUrl;
                    WatchPartyActivity.this.videoTitle = roomData.videoTitle;
                    WatchPartyActivity.this.videoSubtitle = roomData.videoSubtitle;
                    WatchPartyActivity.this.videoCover = roomData.videoCover;
                    WatchPartyActivity.this.PARTY_ID = roomData.partyid;
                    WatchPartyActivity.this.videoId = roomData.videoId;
                    WatchPartyActivity.this.roomCode = roomData.roomCode;
                    String userID = WatchPartyActivity.this.authManager.getUserID();
                    WatchPartyActivity.this.isHost = String.valueOf(roomData.host.id).equals(userID);
                    Log.d("WatchParty", "I am Host: " + WatchPartyActivity.this.isHost + " (MyID: " + userID + ", HostID: " + roomData.host.id + ")");
                    WatchPartyActivity.this.onRoomDataLoaded();
                    return;
                }
                Toast.makeText(WatchPartyActivity.this, ErrorMapper.getFriendlyError("Failed to load room details"), 0).show();
                WatchPartyActivity.this.finish();
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<WatchPartyResponses.JoinResponse> call, Throwable t) {
                Toast.makeText(WatchPartyActivity.this, ErrorMapper.getFriendlyError(t), 0).show();
                WatchPartyActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRoomDataLoaded() {
        this.isDataLoaded = true;
        this.binding.shimmerLoadingLayout.stopShimmer();
        this.binding.shimmerLoadingLayout.setVisibility(8);
        this.binding.contentContainer.setVisibility(0);
        this.binding.tvChatVideoTitle.setText(this.videoTitle);
        this.binding.tvChatVideoSubtitle.setText(this.videoSubtitle);
        if (this.isHost) {
            this.binding.btnDeleteRoom.setVisibility(0);
            this.binding.btnInviteMore.setVisibility(0);
        } else {
            this.binding.btnDeleteRoom.setVisibility(8);
            this.binding.btnInviteMore.setVisibility(8);
        }
        if (SplashScreen.isWezeeShow(this)) {
            this.binding.btnWezeeShare.setVisibility(0);
        } else {
            this.binding.btnWezeeShare.setVisibility(8);
        }
        this.roomRef = FirebaseDatabase.getInstance().getReference(this.firebaseNode);
        setupHeaderAnimation();
        setupChat();
        setupOnlineUsers();
        registerPresence();
        setupRoomStateListener();
        checkPermissionsAndStartService();
    }

    private void setupRoomStateListener() {
        this.roomRef.child("room_state").addValueEventListener(new ValueEventListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.2
            @Override // com.google.firebase.database.ValueEventListener
            public void onCancelled(DatabaseError error) {
            }

            @Override // com.google.firebase.database.ValueEventListener
            public void onDataChange(DataSnapshot snapshot) {
                if (snapshot.exists() && "ended".equals((String) snapshot.getValue(String.class)) && !WatchPartyActivity.this.isHost) {
                    Toast.makeText(WatchPartyActivity.this, "أنهى المضيف هذه الغرفة", 1).show();
                    WatchPartyActivity.this.exitActivity();
                }
            }
        });
    }

    private void initViews() {
        this.binding.btnCloseParty.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1773lambda$initViews$0$comstardimauiwatchpartyWatchPartyActivity(view);
            }
        });
        this.binding.btnDeleteRoom.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1774lambda$initViews$1$comstardimauiwatchpartyWatchPartyActivity(view);
            }
        });
        applyTouchEffect(this.binding.btnSend);
        applyTouchEffect(this.binding.btnCloseParty);
        this.binding.btnSend.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1775lambda$initViews$2$comstardimauiwatchpartyWatchPartyActivity(view);
            }
        });
        this.binding.btnInviteMore.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1776lambda$initViews$3$comstardimauiwatchpartyWatchPartyActivity(view);
            }
        });
        this.binding.btnWezeeShare.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1777lambda$initViews$4$comstardimauiwatchpartyWatchPartyActivity(view);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) { // from class: com.stardima.ui.watchparty.WatchPartyActivity.3
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                WatchPartyActivity.this.enterPipMode();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$0$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1773lambda$initViews$0$comstardimauiwatchpartyWatchPartyActivity(View view) {
        handleExitRequest();
    }

    /* JADX INFO: renamed from: lambda$initViews$1$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1774lambda$initViews$1$comstardimauiwatchpartyWatchPartyActivity(View view) {
        handleExitRequest();
    }

    /* JADX INFO: renamed from: lambda$initViews$2$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1775lambda$initViews$2$comstardimauiwatchpartyWatchPartyActivity(View view) {
        sendMessage();
    }

    /* JADX INFO: renamed from: lambda$initViews$3$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1776lambda$initViews$3$comstardimauiwatchpartyWatchPartyActivity(View view) {
        inviteMore();
    }

    /* JADX INFO: renamed from: lambda$initViews$4$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1777lambda$initViews$4$comstardimauiwatchpartyWatchPartyActivity(View view) {
        shareToWezee();
    }

    private void handleExitRequest() {
        if (this.isHost) {
            new IOSDialog.Builder(this).setTitle("إنهاء الغرفة").setMessage("أنت المضيف. الخروج سيؤدي إلى إنهاء الغرفة لجميع المشاهدين. هل أنت متأكد؟").setPositiveButton("إنهاء للكل", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda16
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1770x54c78c32(dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda17
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        } else {
            new IOSDialog.Builder(this).setTitle("مغادرة الغرفة").setMessage("هل تريد مغادرة هذه الغرفة؟").setPositiveButton("مغادرة", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda18
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1771x3fbbd8b4(dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda19
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }
    }

    /* JADX INFO: renamed from: lambda$handleExitRequest$5$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1770x54c78c32(DialogInterface dialogInterface, int i) {
        performDestroyRoom();
    }

    /* JADX INFO: renamed from: lambda$handleExitRequest$7$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1771x3fbbd8b4(DialogInterface dialogInterface, int i) {
        performLeaveRoom();
    }

    private void performDestroyRoom() {
        if (this.PARTY_ID == 0) {
            exitActivity();
            return;
        }
        DatabaseReference databaseReference = this.roomRef;
        if (databaseReference != null) {
            databaseReference.child("room_state").setValue("ended");
        }
        WatchPartyManager.getInstance(this).destroyRoom(this.PARTY_ID, new Callback<Void>() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.4
            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                WatchPartyActivity.this.exitActivity();
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable t) {
                WatchPartyActivity.this.exitActivity();
            }
        });
    }

    private void performLeaveRoom() {
        if (this.PARTY_ID == 0) {
            exitActivity();
        } else {
            WatchPartyManager.getInstance(this).leaveRoom(this.PARTY_ID, new Callback<Void>() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.5
                @Override // retrofit2.Callback
                public void onResponse(Call<Void> call, Response<Void> response) {
                    WatchPartyActivity.this.exitActivity();
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<Void> call, Throwable t) {
                    WatchPartyActivity.this.exitActivity();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitActivity() {
        stopService(new Intent(this, (Class<?>) WatchPartyService.class));
        finish();
    }

    private void checkPermissionsAndStartService() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK") != 0) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK"}, 1001);
                return;
            } else {
                startWatchPartyService();
                return;
            }
        }
        startWatchPartyService();
    }

    private void startWatchPartyService() {
        Intent intent = new Intent(this, (Class<?>) WatchPartyService.class);
        intent.putExtra("FIREBASE_NODE", this.firebaseNode);
        intent.putExtra("VIDEO_URL", this.videoUrl);
        intent.putExtra("IS_HOST", this.isHost);
        intent.putExtra("VIDEO_TITLE", this.videoTitle);
        intent.putExtra("VIDEO_SUBTITLE", this.videoSubtitle);
        intent.putExtra("VIDEO_POSTER", this.videoCover);
        ContextCompat.startForegroundService(this, intent);
        final ListenableFuture<MediaController> listenableFutureBuildAsync = new MediaController.Builder(this, new SessionToken(this, new ComponentName(this, (Class<?>) WatchPartyService.class))).buildAsync();
        listenableFutureBuildAsync.addListener(new Runnable() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                m1784x89573b23(listenableFutureBuildAsync);
            }
        }, MoreExecutors.directExecutor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lambda$startWatchPartyService$9$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1784x89573b23(ListenableFuture listenableFuture) {
        try {
            this.mediaController = (MediaController) listenableFuture.get();
            this.binding.playerView.setPlayer(this.mediaController);
            setupMediaControllerListeners();
            setupGestures();
            linkAppleTVControls();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.stardima.ui.watchparty.WatchPartyActivity$6, reason: invalid class name */
    class AnonymousClass6 implements Player.Listener {
        AnonymousClass6() {
        }

        @Override // androidx.media3.common.Player.Listener
        public void onIsPlayingChanged(final boolean isPlaying) {
            WatchPartyActivity.this.runOnUiThread(new Runnable() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    m1787x342b5fff(isPlaying);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onIsPlayingChanged$0$com-stardima-ui-watchparty-WatchPartyActivity$6, reason: not valid java name */
        /* synthetic */ void m1787x342b5fff(boolean z) {
            WatchPartyActivity.this.updatePipParams();
            ImageView imageView = (ImageView) WatchPartyActivity.this.binding.playerView.findViewById(R.id.exo_play_pause);
            if (imageView != null) {
                imageView.setImageResource(z ? R.drawable.ic_pause_ios : R.drawable.play);
            }
            if (z) {
                WatchPartyActivity.this.startPaletteUpdates();
            } else {
                WatchPartyActivity.this.stopPaletteUpdates();
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackStateChanged(int state) {
            if (state == 3 || state == 2) {
                WatchPartyActivity.this.binding.loadingVideo.setVisibility(8);
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTracksChanged(Tracks tracks) {
            WatchPartyActivity.this.updateTrackIcons(tracks);
        }
    }

    private void setupMediaControllerListeners() {
        this.mediaController.addListener(new AnonymousClass6());
        this.binding.playerView.setControllerShowTimeoutMs(3000);
        this.binding.playerView.setShowBuffering(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrackIcons(Tracks tracks) {
        ImageView imageView = (ImageView) this.binding.playerView.findViewById(R.id.btn_audio_tracks);
        ImageView imageView2 = (ImageView) this.binding.playerView.findViewById(R.id.btn_subtitle);
        if (imageView == null || imageView2 == null) {
            return;
        }
        UnmodifiableIterator<Tracks.Group> it = tracks.getGroups().iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            Tracks.Group next = it.next();
            if (next.getType() == 1 && next.length > 1) {
                z = true;
            }
            if (next.getType() == 3) {
                z2 = true;
            }
        }
        imageView.setVisibility(z ? 0 : 8);
        imageView2.setVisibility(z2 ? 0 : 8);
    }

    private void linkAppleTVControls() {
        View viewFindViewById = this.binding.playerView.findViewById(R.id.btn_pip);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1778x99aa539d(view);
                }
            });
        }
        View viewFindViewById2 = this.binding.playerView.findViewById(R.id.btn_airplay);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1779xf2479de(view);
                }
            });
        }
        View viewFindViewById3 = this.binding.playerView.findViewById(R.id.exo_play_pause);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1780x849ea01f(view);
                }
            });
        }
        View viewFindViewById4 = this.binding.playerView.findViewById(R.id.btn_audio_tracks);
        View viewFindViewById5 = this.binding.playerView.findViewById(R.id.btn_subtitle);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1781xfa18c660(view);
                }
            });
        }
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1782x6f92eca1(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$linkAppleTVControls$10$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1778x99aa539d(View view) {
        enterPipMode();
    }

    /* JADX INFO: renamed from: lambda$linkAppleTVControls$11$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1779xf2479de(View view) {
        toggleFullscreen();
    }

    /* JADX INFO: renamed from: lambda$linkAppleTVControls$12$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1780x849ea01f(View view) {
        if (this.mediaController.isPlaying()) {
            this.mediaController.pause();
        } else {
            this.mediaController.play();
        }
    }

    /* JADX INFO: renamed from: lambda$linkAppleTVControls$13$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1781xfa18c660(View view) {
        new TrackSelectionDialog(this, this.mediaController, 1).show();
    }

    /* JADX INFO: renamed from: lambda$linkAppleTVControls$14$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1782x6f92eca1(View view) {
        new TrackSelectionDialog(this, this.mediaController, 3).show();
    }

    private void setupGestures() {
        final View videoSurfaceView = this.binding.playerView.getVideoSurfaceView();
        if (videoSurfaceView == null) {
            return;
        }
        final TextView textView = (TextView) this.binding.playerView.findViewById(R.id.tv_speed_indicator);
        final GestureDetector gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.7
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e) {
                if (WatchPartyActivity.this.binding.playerView.isControllerFullyVisible()) {
                    WatchPartyActivity.this.binding.playerView.hideController();
                    return true;
                }
                WatchPartyActivity.this.binding.playerView.showController();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent e) {
                if (WatchPartyActivity.this.mediaController != null) {
                    WatchPartyActivity.this.isHoldingForSpeed = true;
                    WatchPartyActivity.this.mediaController.setPlaybackParameters(new PlaybackParameters(2.0f));
                    TextView textView2 = textView;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    videoSurfaceView.performHapticFeedback(0);
                }
            }
        });
        videoSurfaceView.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return m1783x46d1a573(gestureDetector, textView, view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupGestures$15$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ boolean m1783x46d1a573(GestureDetector gestureDetector, TextView textView, View view, MotionEvent motionEvent) {
        gestureDetector.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.isHoldingForSpeed) {
            this.isHoldingForSpeed = false;
            this.mediaController.setPlaybackParameters(new PlaybackParameters(1.0f));
            if (textView != null) {
                textView.setVisibility(8);
            }
            view.performHapticFeedback(1);
        }
        return true;
    }

    private void setupHeaderAnimation() {
        this.binding.rvChat.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.8
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (dy > 20 && !WatchPartyActivity.this.isHeaderHidden) {
                    WatchPartyActivity.this.animateHeader(true);
                } else {
                    if (dy >= -20 || !WatchPartyActivity.this.isHeaderHidden) {
                        return;
                    }
                    WatchPartyActivity.this.animateHeader(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateHeader(boolean hide) {
        this.isHeaderHidden = hide;
        float f = -(getResources().getDisplayMetrics().density * 68.0f);
        if (hide) {
            this.binding.headerBar.animate().translationY(f).alpha(0.0f).setDuration(300L).start();
            this.binding.videoInfoArea.animate().translationY(f).setDuration(300L).start();
            this.binding.rvChat.animate().translationY(f).setDuration(300L).start();
        } else {
            this.binding.headerBar.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).start();
            this.binding.videoInfoArea.animate().translationY(0.0f).setDuration(300L).start();
            this.binding.rvChat.animate().translationY(0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPaletteUpdates() {
        if (this.paletteRunnable != null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.9
            @Override // java.lang.Runnable
            public void run() {
                WatchPartyActivity.this.updateGradientFromFrame();
                WatchPartyActivity.this.paletteHandler.postDelayed(this, 500L);
            }
        };
        this.paletteRunnable = runnable;
        this.paletteHandler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPaletteUpdates() {
        this.paletteHandler.removeCallbacks(this.paletteRunnable);
        this.paletteRunnable = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGradientFromFrame() {
        Bitmap bitmap;
        View videoSurfaceView = this.binding.playerView.getVideoSurfaceView();
        if ((videoSurfaceView instanceof TextureView) && (bitmap = ((TextureView) videoSurfaceView).getBitmap(100, 100)) != null) {
            Palette.from(bitmap).generate(new Palette.PaletteAsyncListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda15
                @Override // androidx.palette.graphics.Palette.PaletteAsyncListener
                public final void onGenerated(Palette palette) {
                    m1786x512492f1(palette);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$updateGradientFromFrame$16$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1786x512492f1(Palette palette) {
        int vibrantColor = palette.getVibrantColor(palette.getDominantColor(this.lastPaletteColor));
        if (Math.abs(vibrantColor - this.lastPaletteColor) > 100000) {
            animateGradient(this.lastPaletteColor, vibrantColor);
            this.lastPaletteColor = vibrantColor;
        }
    }

    private void animateGradient(int from, int to) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(from, to);
        valueAnimatorOfArgb.setDuration(500L);
        valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda12
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                m1769x5393acab(valueAnimator);
            }
        });
        valueAnimatorOfArgb.start();
    }

    /* JADX INFO: renamed from: lambda$animateGradient$17$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ void m1769x5393acab(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.binding.dynamicBgGradient.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(120, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)), ViewCompat.MEASURED_STATE_MASK}));
    }

    private void toggleFullscreen() {
        this.isFullscreen = !this.isFullscreen;
        WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(getWindow().getDecorView());
        if (windowInsetsController != null) {
            if (this.isFullscreen) {
                windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
                windowInsetsController.setSystemBarsBehavior(2);
            } else {
                windowInsetsController.show(WindowInsetsCompat.Type.systemBars());
            }
        }
        updateControllerInsets();
        int i = this.isFullscreen ? 8 : 0;
        if (this.isDataLoaded) {
            this.binding.contentContainer.setVisibility(i);
        }
        this.binding.dynamicBgGradient.setVisibility(i);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.binding.videoCard.getLayoutParams();
        if (this.isFullscreen) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.removeRule(3);
        } else {
            layoutParams.width = -1;
            layoutParams.height = dpToPx(220);
            layoutParams.addRule(3, R.id.status_bar);
        }
        this.binding.videoCard.setLayoutParams(layoutParams);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.mainRoot, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1772x2b9ff6c(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$18$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1772x2b9ff6c(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
        this.binding.statusBar.getLayoutParams().height = insets.top;
        this.binding.contentContainer.setPadding(0, 0, 0, Math.max(insets.bottom, insets2.bottom));
        return windowInsetsCompat;
    }

    private void updateControllerInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.playerView, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda20
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1785x6a201de9(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(this.binding.playerView);
    }

    /* JADX INFO: renamed from: lambda$updateControllerInsets$19$com-stardima-ui-watchparty-WatchPartyActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1785x6a201de9(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (this.isFullscreen) {
            view.setPadding(0, insets.top, 0, insets.bottom);
            return windowInsetsCompat;
        }
        view.setPadding(0, 0, 0, 0);
        return windowInsetsCompat;
    }

    private void setupInputStyles() {
        this.binding.etMessage.addTextChangedListener(new TextWatcher() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.10
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int x, int y, int z) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 0) {
                    WatchPartyActivity.this.binding.btnSend.animate().scaleX(1.1f).scaleY(1.1f).setDuration(150L).start();
                } else {
                    WatchPartyActivity.this.binding.btnSend.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                }
            }
        });
    }

    private void inviteMore() {
        if (!this.isHost || this.roomCode == null) {
            return;
        }
        new InviteUsersDialog(this, this.roomCode, this.videoId, 0, this.videoUrl, this.videoTitle).show();
    }

    private void shareToWezee() {
        if (this.videoUrl == null) {
            return;
        }
        try {
            String wezeePackage = SplashScreen.getWezeePackage(this);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("*/*");
            intent.setPackage(wezeePackage);
            intent.putExtra("android.intent.extra.TEXT", this.videoUrl);
            intent.putExtra("url", this.videoUrl);
            intent.putExtra("title", this.videoTitle);
            intent.putExtra("show_link", false);
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "تطبيق Wezee غير مثبت", 0).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void applyTouchEffect(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return WatchPartyActivity.lambda$applyTouchEffect$20(view2, motionEvent);
            }
        });
    }

    static /* synthetic */ boolean lambda$applyTouchEffect$20(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100L).start();
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        return false;
    }

    private void setupChat() {
        this.chatAdapter = new ChatAdapter(this.authManager.getUserID());
        this.binding.rvChat.setLayoutManager(new LinearLayoutManager(this));
        this.binding.rvChat.setAdapter(this.chatAdapter);
        this.roomRef.child("chat").addChildEventListener(new ChildEventListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.11
            @Override // com.google.firebase.database.ChildEventListener
            public void onCancelled(DatabaseError e) {
            }

            @Override // com.google.firebase.database.ChildEventListener
            public void onChildChanged(DataSnapshot s, String p) {
            }

            @Override // com.google.firebase.database.ChildEventListener
            public void onChildMoved(DataSnapshot s, String p) {
            }

            @Override // com.google.firebase.database.ChildEventListener
            public void onChildRemoved(DataSnapshot s) {
            }

            @Override // com.google.firebase.database.ChildEventListener
            public void onChildAdded(DataSnapshot s, String p) {
                ChatMessage chatMessage = (ChatMessage) s.getValue(ChatMessage.class);
                if (chatMessage != null) {
                    WatchPartyActivity.this.chatAdapter.addMessage(chatMessage);
                    WatchPartyActivity.this.binding.rvChat.smoothScrollToPosition(WatchPartyActivity.this.chatAdapter.getItemCount() - 1);
                }
            }
        });
    }

    private void sendMessage() {
        String strTrim = this.binding.etMessage.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        this.roomRef.child("chat").push().setValue(new ChatMessage(this.authManager.getUserID(), this.authManager.getUserName(), strTrim, this.authManager.getUserAvatar(), System.currentTimeMillis()));
        this.binding.etMessage.setText("");
    }

    private void setupOnlineUsers() {
        this.usersAdapter = new OnlineUsersAdapter();
        this.binding.rvOnlineUsers.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.binding.rvOnlineUsers.setAdapter(this.usersAdapter);
        this.roomRef.child("users").addValueEventListener(new ValueEventListener() { // from class: com.stardima.ui.watchparty.WatchPartyActivity.12
            @Override // com.google.firebase.database.ValueEventListener
            public void onCancelled(DatabaseError e) {
            }

            @Override // com.google.firebase.database.ValueEventListener
            public void onDataChange(DataSnapshot s) {
                ArrayList arrayList = new ArrayList();
                Iterator<DataSnapshot> it = s.getChildren().iterator();
                while (it.hasNext()) {
                    User user = (User) it.next().getValue(User.class);
                    if (user != null) {
                        arrayList.add(user);
                    }
                }
                WatchPartyActivity.this.usersAdapter.updateList(arrayList);
            }
        });
    }

    private void registerPresence() {
        String userID = this.authManager.getUserID();
        User user = new User();
        try {
            user.setId(Integer.parseInt(userID));
        } catch (Exception unused) {
            user.setId(0L);
        }
        user.setName(this.authManager.getUserName());
        user.setAvatar(this.authManager.getUserAvatar());
        DatabaseReference databaseReferenceChild = this.roomRef.child("users").child(userID);
        databaseReferenceChild.setValue(user);
        databaseReferenceChild.onDisconnect().removeValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePipParams() {
        if (this.isInPip) {
            ArrayList arrayList = new ArrayList();
            Intent intent = new Intent(this, (Class<?>) WatchPartyActivity.class);
            intent.setAction(ACTION_PLAY_PAUSE);
            intent.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
            PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
            MediaController mediaController = this.mediaController;
            arrayList.add(new RemoteAction(Icon.createWithResource(this, (mediaController == null || !mediaController.isPlaying()) ? R.drawable.ic_play_ios : R.drawable.ic_pause_ios), "Play/Pause", "Play/Pause", activity));
            setPictureInPictureParams(new PictureInPictureParams.Builder().setActions(arrayList).setAspectRatio(new Rational(16, 9)).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterPipMode() {
        updatePipParams();
        enterPictureInPictureMode(new PictureInPictureParams.Builder().setAspectRatio(new Rational(16, 9)).build());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
        this.isInPip = isInPictureInPictureMode;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.binding.videoCard.getLayoutParams();
        if (isInPictureInPictureMode) {
            this.binding.contentContainer.setVisibility(8);
            this.binding.shimmerLoadingLayout.setVisibility(8);
            this.binding.dynamicBgGradient.setVisibility(8);
            this.binding.statusBar.setVisibility(8);
            this.binding.navigationBar.setVisibility(8);
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.binding.videoCard.setPadding(0, 0, 0, 0);
        } else {
            if (this.isDataLoaded) {
                this.binding.contentContainer.setVisibility(0);
            }
            this.binding.dynamicBgGradient.setVisibility(0);
            this.binding.statusBar.setVisibility(0);
            this.binding.navigationBar.setVisibility(0);
            layoutParams.width = -1;
            layoutParams.height = dpToPx(220);
            this.binding.videoCard.setPadding(0, 0, 0, 0);
        }
        this.binding.videoCard.setLayoutParams(layoutParams);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        MediaController mediaController;
        super.onNewIntent(intent);
        setIntent(intent);
        if (!ACTION_PLAY_PAUSE.equals(intent.getAction()) || (mediaController = this.mediaController) == null) {
            return;
        }
        if (mediaController.isPlaying()) {
            this.mediaController.pause();
        } else {
            this.mediaController.play();
        }
        updatePipParams();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopPaletteUpdates();
        if (isFinishing()) {
            MediaController mediaController = this.mediaController;
            if (mediaController != null) {
                mediaController.release();
            }
            stopService(new Intent(this, (Class<?>) WatchPartyService.class));
        }
        DatabaseReference databaseReference = this.roomRef;
        if (databaseReference == null || this.authManager == null) {
            return;
        }
        databaseReference.child("users").child(this.authManager.getUserID()).removeValue();
    }
}
