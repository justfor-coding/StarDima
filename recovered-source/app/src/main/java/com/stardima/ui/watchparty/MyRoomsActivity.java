package com.stardima.ui.watchparty;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.database.FirebaseDatabase;
import com.stardima.adapters.MyRoomsAdapter;
import com.stardima.databinding.ActivityMyroomsBinding;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.managers.WatchPartyManager;
import com.stardima.response.WatchPartyResponses;
import com.stardima.ui.tools.IOSDialog;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class MyRoomsActivity extends AppCompatActivity {
    private MyRoomsAdapter adapter;
    private ActivityMyroomsBinding binding;
    private WatchPartyManager manager;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityMyroomsBinding activityMyroomsBindingInflate = ActivityMyroomsBinding.inflate(getLayoutInflater());
        this.binding = activityMyroomsBindingInflate;
        setContentView(activityMyroomsBindingInflate.getRoot());
        this.manager = WatchPartyManager.getInstance(this);
        FirebaseAuthManager firebaseAuthManager = new FirebaseAuthManager(this);
        handleSafeAreas();
        setupScrollAnimation();
        setupRecycler(firebaseAuthManager.getUserID());
        this.binding.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.MyRoomsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1739lambda$onCreate$0$comstardimauiwatchpartyMyRoomsActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-stardima-ui-watchparty-MyRoomsActivity, reason: not valid java name */
    /* synthetic */ void m1739lambda$onCreate$0$comstardimauiwatchpartyMyRoomsActivity(View view) {
        finish();
    }

    private void handleSafeAreas() {
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.topheader, new OnApplyWindowInsetsListener() { // from class: com.stardima.ui.watchparty.MyRoomsActivity$$ExternalSyntheticLambda3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return m1738x3f04290b(view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleSafeAreas$1$com-stardima-ui-watchparty-MyRoomsActivity, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m1738x3f04290b(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        int iDpToPx = insets.top + dpToPx(60);
        view.getLayoutParams().height = iDpToPx;
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), 0);
        this.binding.largeHeaderContainer.setPadding(this.binding.largeHeaderContainer.getPaddingLeft(), iDpToPx + dpToPx(20), this.binding.largeHeaderContainer.getPaddingRight(), this.binding.largeHeaderContainer.getPaddingBottom());
        return WindowInsetsCompat.CONSUMED;
    }

    private void setupScrollAnimation() {
        this.binding.contentScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.stardima.ui.watchparty.MyRoomsActivity$$ExternalSyntheticLambda4
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                m1740xf2b1dd67(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupScrollAnimation$2$com-stardima-ui-watchparty-MyRoomsActivity, reason: not valid java name */
    /* synthetic */ void m1740xf2b1dd67(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        float f = i2;
        float fMin = Math.min(1.0f, f / dpToPx(100));
        this.binding.stickyTitle.setAlpha(fMin);
        this.binding.topheader.getBackground().setAlpha((int) (255.0f * fMin));
        this.binding.largeHeaderContainer.setAlpha(1.0f - fMin);
        this.binding.largeHeaderContainer.setTranslationY(f * 0.5f);
    }

    private void setupRecycler(final String userId) {
        this.adapter = new MyRoomsAdapter(userId, new MyRoomsAdapter.RoomActionListener() { // from class: com.stardima.ui.watchparty.MyRoomsActivity.1
            @Override // com.stardima.adapters.MyRoomsAdapter.RoomActionListener
            public void onJoin(WatchPartyResponses.CreateResponse.RoomData room) {
                Intent intent = new Intent(MyRoomsActivity.this, (Class<?>) WatchPartyActivity.class);
                intent.putExtra("ROOM_CODE", room.roomCode);
                intent.putExtra("FIREBASE_NODE", room.firebaseNode);
                intent.putExtra("VIDEO_URL", room.videoUrl);
                intent.putExtra("VIDEO_TITLE", room.videoTitle);
                intent.putExtra("VIDEO_SUBTITLE", room.videoSubtitle);
                intent.putExtra("VIDEO_ID", room.videoId);
                intent.putExtra("PARTY_ID", room.partyid);
                intent.putExtra("IS_HOST", String.valueOf(room.host.id).equals(userId));
                MyRoomsActivity.this.startActivity(intent);
            }

            @Override // com.stardima.adapters.MyRoomsAdapter.RoomActionListener
            public void onExit(WatchPartyResponses.CreateResponse.RoomData room, boolean isHost) {
                MyRoomsActivity.this.showExitConfirmation(room, isHost);
            }
        });
        this.binding.rvRooms.setLayoutManager(new LinearLayoutManager(this));
        this.binding.rvRooms.setAdapter(this.adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadRooms() {
        this.binding.loadingRooms.setVisibility(0);
        this.manager.getMyRooms(new Callback<WatchPartyResponses.RoomsListResponse>() { // from class: com.stardima.ui.watchparty.MyRoomsActivity.2
            @Override // retrofit2.Callback
            public void onResponse(Call<WatchPartyResponses.RoomsListResponse> call, Response<WatchPartyResponses.RoomsListResponse> response) {
                MyRoomsActivity.this.binding.loadingRooms.setVisibility(8);
                if (!response.isSuccessful() || response.body() == null) {
                    return;
                }
                List<WatchPartyResponses.CreateResponse.RoomData> list = response.body().data;
                MyRoomsActivity.this.adapter.setData(list);
                MyRoomsActivity.this.binding.tvActiveCount.setText(list.size() + " غرف نشطة");
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<WatchPartyResponses.RoomsListResponse> call, Throwable t) {
                MyRoomsActivity.this.binding.loadingRooms.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showExitConfirmation(final WatchPartyResponses.CreateResponse.RoomData room, final boolean isHost) {
        new IOSDialog.Builder(this).setTitle(isHost ? "حذف الغرفة" : "مغادرة الغرفة").setMessage(isHost ? "هل أنت متأكد من حذف الغرفة؟ سيتم طرد جميع المشاهدين." : "هل تريد مغادرة هذه الغرفة؟").setPositiveButton("نعم", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.watchparty.MyRoomsActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1741x23a35ff0(room, isHost, dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.watchparty.MyRoomsActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$showExitConfirmation$3$com-stardima-ui-watchparty-MyRoomsActivity, reason: not valid java name */
    /* synthetic */ void m1741x23a35ff0(WatchPartyResponses.CreateResponse.RoomData roomData, boolean z, DialogInterface dialogInterface, int i) {
        executeExit(roomData, z);
    }

    private void executeExit(WatchPartyResponses.CreateResponse.RoomData room, boolean isHost) {
        Callback<Void> callback = new Callback<Void>() { // from class: com.stardima.ui.watchparty.MyRoomsActivity.3
            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                MyRoomsActivity.this.loadRooms();
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable t) {
                MyRoomsActivity.this.loadRooms();
            }
        };
        if (isHost) {
            if (room.firebaseNode != null && !room.firebaseNode.isEmpty()) {
                FirebaseDatabase.getInstance().getReference(room.firebaseNode).child("room_state").setValue("ended");
            }
            this.manager.destroyRoom(room.partyid, callback);
            return;
        }
        this.manager.leaveRoom(room.partyid, callback);
    }

    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(1, dp, getResources().getDisplayMetrics());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        loadRooms();
    }
}
