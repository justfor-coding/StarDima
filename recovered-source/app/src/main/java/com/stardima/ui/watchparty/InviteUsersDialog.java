package com.stardima.ui.watchparty;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.R;
import com.stardima.adapters.InviteUsersAdapter;
import com.stardima.managers.WatchPartyManager;
import com.stardima.request.WatchPartyCreateRequest;
import com.stardima.response.WatchPartyResponses;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class InviteUsersDialog extends BottomSheetDialog {
    private final InviteUsersAdapter adapter;
    private final int episodeId;
    private final WatchPartyManager manager;
    private final String roomCode;
    private final int videoId;
    private final String videoTitle;
    private final String videoUrl;

    public InviteUsersDialog(Context context, String roomCode, int vId, int eId, String url, String title) {
        super(context, R.style.iOSBottomSheetDialog);
        this.roomCode = roomCode;
        this.videoId = vId;
        this.episodeId = eId;
        this.videoUrl = url;
        this.videoTitle = title;
        this.manager = WatchPartyManager.getInstance(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_invite_users, (ViewGroup) null);
        setContentView(viewInflate);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_users);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setNestedScrollingEnabled(false);
        InviteUsersAdapter inviteUsersAdapter = new InviteUsersAdapter();
        this.adapter = inviteUsersAdapter;
        recyclerView.setAdapter(inviteUsersAdapter);
        setupSearch((EditText) viewInflate.findViewById(R.id.et_search), viewInflate);
        setupModernButton(viewInflate);
    }

    private void setupModernButton(View view) {
        View viewFindViewById = view.findViewById(R.id.btn_send_invite);
        ((TextView) view.findViewById(R.id.btn_text)).setText(this.roomCode == null ? "إنشاء غرفة والمشاهدة" : "إرسال دعوات الانضمام");
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.watchparty.InviteUsersDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return InviteUsersDialog.lambda$setupModernButton$0(view2, motionEvent);
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.watchparty.InviteUsersDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1732x8cc8d95a(view2);
            }
        });
    }

    static /* synthetic */ boolean lambda$setupModernButton$0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        view.performHapticFeedback(3);
        return false;
    }

    /* JADX INFO: renamed from: lambda$setupModernButton$1$com-stardima-ui-watchparty-InviteUsersDialog, reason: not valid java name */
    /* synthetic */ void m1732x8cc8d95a(View view) {
        if (this.roomCode == null) {
            createNewRoom();
        } else {
            inviteToExisting();
        }
    }

    private void createNewRoom() {
        if (this.adapter.getSelectedIds().isEmpty()) {
            Toast.makeText(getContext(), "اختر صديقاً واحداً على الأقل", 0).show();
        } else {
            this.manager.getRepository().createRoom(this.manager.getUserToken(), new WatchPartyCreateRequest(Integer.valueOf(this.videoId), Integer.valueOf(this.episodeId), this.videoUrl, this.videoTitle, "private", this.adapter.getSelectedIds())).enqueue(new Callback<WatchPartyResponses.CreateResponse>() { // from class: com.stardima.ui.watchparty.InviteUsersDialog.1
                @Override // retrofit2.Callback
                public void onFailure(Call<WatchPartyResponses.CreateResponse> call, Throwable t) {
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<WatchPartyResponses.CreateResponse> call, Response<WatchPartyResponses.CreateResponse> response) {
                    if (!response.isSuccessful() || response.body() == null) {
                        return;
                    }
                    Log.d("room", response.body().data.toString());
                    InviteUsersDialog.this.dismiss();
                    Intent intent = new Intent(InviteUsersDialog.this.getContext(), (Class<?>) WatchPartyActivity.class);
                    intent.putExtra("PARTY_ID", response.body().data.partyid);
                    intent.putExtra("ROOM_CODE", response.body().data.roomCode);
                    intent.putExtra("FIREBASE_NODE", response.body().data.firebaseNode);
                    intent.putExtra("VIDEO_URL", InviteUsersDialog.this.videoUrl);
                    intent.putExtra("VIDEO_TITLE", InviteUsersDialog.this.videoTitle);
                    intent.putExtra("VIDEO_SUBTITLE", response.body().data.videoSubtitle);
                    intent.putExtra("VIDEO_ID", InviteUsersDialog.this.videoId);
                    intent.putExtra("IS_HOST", true);
                    InviteUsersDialog inviteUsersDialog = InviteUsersDialog.this;
                    Activity activityFromContext = inviteUsersDialog.getActivityFromContext(inviteUsersDialog.getContext());
                    if (activityFromContext != null) {
                        activityFromContext.startActivity(intent);
                    }
                }
            });
        }
    }

    private void inviteToExisting() {
        if (this.adapter.getSelectedIds().isEmpty()) {
            return;
        }
        this.manager.inviteMembers(this.roomCode, this.videoTitle, this.videoId, this.adapter.getSelectedIds(), new Callback<WatchPartyResponses.BaseResponse>() { // from class: com.stardima.ui.watchparty.InviteUsersDialog.2
            @Override // retrofit2.Callback
            public void onResponse(Call<WatchPartyResponses.BaseResponse> call, Response<WatchPartyResponses.BaseResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(InviteUsersDialog.this.getContext(), "تم إرسال الدعوات", 0).show();
                    InviteUsersDialog.this.dismiss();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<WatchPartyResponses.BaseResponse> call, Throwable t) {
                Log.d("invite more", t.toString());
            }
        });
    }

    private void setupSearch(EditText search, View rootView) {
        final View viewFindViewById = rootView.findViewById(R.id.empty_state_container);
        final View viewFindViewById2 = rootView.findViewById(R.id.label_suggested);
        final RecyclerView recyclerView = (RecyclerView) rootView.findViewById(R.id.rv_users);
        search.addTextChangedListener(new TextWatcher() { // from class: com.stardima.ui.watchparty.InviteUsersDialog.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int x, int y, int z) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 1) {
                    InviteUsersDialog.this.manager.search(s.toString(), new Callback<WatchPartyResponses.UserSearchResponse>() { // from class: com.stardima.ui.watchparty.InviteUsersDialog.3.1
                        @Override // retrofit2.Callback
                        public void onResponse(Call<WatchPartyResponses.UserSearchResponse> call, Response<WatchPartyResponses.UserSearchResponse> response) {
                            if (response.isSuccessful() && response.body() != null && !response.body().users.isEmpty()) {
                                InviteUsersDialog.this.adapter.setData(response.body().users);
                                viewFindViewById.setVisibility(8);
                                recyclerView.setVisibility(0);
                                viewFindViewById2.setVisibility(0);
                                return;
                            }
                            showEmpty();
                        }

                        @Override // retrofit2.Callback
                        public void onFailure(Call<WatchPartyResponses.UserSearchResponse> call, Throwable t) {
                            showEmpty();
                        }
                    });
                } else {
                    showEmpty();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void showEmpty() {
                viewFindViewById.setVisibility(0);
                recyclerView.setVisibility(8);
                viewFindViewById2.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity getActivityFromContext(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivityFromContext(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}
