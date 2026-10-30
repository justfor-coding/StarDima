package com.stardima.ui.home.notification;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.stardima.MainActivity;
import com.stardima.R;
import com.stardima.adapters.NotificationAdapter;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.NotificationItem;
import com.stardima.response.NotificationResponse;
import com.stardima.ui.BaseActivity;
import com.stardima.ui.details.comment.CommentActivity;
import com.stardima.ui.tools.IOSDialog;
import com.stardima.ui.watchparty.WatchPartyActivity;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationsActivity extends BaseActivity {
    private NotificationAdapter adapter;
    private TextView emptyText;
    private ProgressBar progressBar;
    private RecyclerView recyclerView;
    private ShimmerFrameLayout shimmerContainer;
    private String token;
    private NotificationViewModel viewModel;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);
        this.token = FirebaseAuthManager.getUserToken(this);
        initViews();
        setupRecyclerView();
        this.viewModel = (NotificationViewModel) new ViewModelProvider(this).get(NotificationViewModel.class);
        loadNotifications();
        this.viewModel.markAllRead("Bearer " + this.token);
    }

    private void initViews() {
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_notifications);
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        this.emptyText = (TextView) findViewById(R.id.txt_empty);
        this.shimmerContainer = (ShimmerFrameLayout) findViewById(R.id.shimmer_view_container);
        findViewById(R.id.btn_back).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.notification.NotificationsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1527x986d17e9(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$0$com-stardima-ui-home-notification-NotificationsActivity, reason: not valid java name */
    /* synthetic */ void m1527x986d17e9(View view) {
        finish();
    }

    private void setupRecyclerView() {
        this.adapter = new NotificationAdapter(this, new NotificationAdapter.OnNotificationClickListener() { // from class: com.stardima.ui.home.notification.NotificationsActivity$$ExternalSyntheticLambda4
            @Override // com.stardima.adapters.NotificationAdapter.OnNotificationClickListener
            public final void onClick(NotificationItem notificationItem) {
                onNotificationClick(notificationItem);
            }
        });
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.adapter);
    }

    private void loadNotifications() {
        this.shimmerContainer.setVisibility(0);
        this.shimmerContainer.startShimmer();
        this.recyclerView.setVisibility(8);
        this.viewModel.getNotifications("Bearer " + this.token, 1).observe(this, new Observer() { // from class: com.stardima.ui.home.notification.NotificationsActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1528x2b9f7f4e((NotificationResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadNotifications$1$com-stardima-ui-home-notification-NotificationsActivity, reason: not valid java name */
    /* synthetic */ void m1528x2b9f7f4e(NotificationResponse notificationResponse) {
        this.shimmerContainer.stopShimmer();
        this.shimmerContainer.setVisibility(8);
        if (notificationResponse != null && notificationResponse.getData() != null && !notificationResponse.getData().isEmpty()) {
            this.adapter.setData(notificationResponse.getData());
            this.recyclerView.setVisibility(0);
            this.emptyText.setVisibility(8);
        } else {
            this.recyclerView.setVisibility(8);
            this.emptyText.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNotificationClick(final NotificationItem item) {
        if ("watch_party_invite".equals(item.getType())) {
            if (item.getRoomCode() != null && !item.getRoomCode().isEmpty()) {
                Intent intent = new Intent(this, (Class<?>) WatchPartyActivity.class);
                intent.putExtra("ROOM_CODE", item.getRoomCode());
                startActivity(intent);
                return;
            }
            new IOSDialog.Builder(this).setTitle("رابط منتهي").setMessage("هذه الغرفة لم تعد موجودة أو انتهت صلاحية الدعوة. هل تريد الانتقال إلى صفحة الفيديو للمشاهدة بمفردك؟").setPositiveButton("مشاهدة الفيديو", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.home.notification.NotificationsActivity$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    m1529xa3093e2b(item, dialogInterface, i);
                }
            }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.home.notification.NotificationsActivity$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
            return;
        }
        if (item.getVideo() != null) {
            startActivity(CommentActivity.newIntent(this, String.valueOf(item.getVideo().id)));
        }
    }

    /* JADX INFO: renamed from: lambda$onNotificationClick$2$com-stardima-ui-home-notification-NotificationsActivity, reason: not valid java name */
    /* synthetic */ void m1529xa3093e2b(NotificationItem notificationItem, DialogInterface dialogInterface, int i) {
        if (notificationItem.getVideo() != null) {
            MainActivity.openContentPage(notificationItem.getVideo().id, this);
        }
    }
}
