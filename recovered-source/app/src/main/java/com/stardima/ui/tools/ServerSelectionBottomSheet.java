package com.stardima.ui.tools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.stardima.R;
import com.stardima.models.Server;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ServerSelectionBottomSheet {
    private final Context context;
    private final List<Server> servers;

    public interface OnServerSelectedListener {
        void onServerSelected(String url);
    }

    public ServerSelectionBottomSheet(Context context, List<Server> servers) {
        this.context = context;
        this.servers = servers;
    }

    public void show(final OnServerSelectedListener listener) {
        List<Server> list = this.servers;
        if (list == null || list.isEmpty()) {
            Toast.makeText(this.context, "لا يوجد سيرفرات متاحة.", 0).show();
            return;
        }
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.context, R.style.CustomBottomSheetDialogTheme);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.bottomsheet_servers, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.server_list_container);
        viewFindViewById.setFocusable(true);
        viewFindViewById.setFocusableInTouchMode(true);
        if (viewFindViewById instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) viewFindViewById;
            linearLayout.removeAllViews();
            int i = (int) (this.context.getResources().getDisplayMetrics().density * 8.0f);
            for (final Server server : this.servers) {
                View viewInflate2 = LayoutInflater.from(this.context).inflate(R.layout.item_server, (ViewGroup) null);
                ((TextView) viewInflate2.findViewById(R.id.server_name)).setText(server.getLabel());
                viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.ServerSelectionBottomSheet$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ServerSelectionBottomSheet.lambda$show$0(listener, server, bottomSheetDialog, view);
                    }
                });
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, 0, 0, i);
                viewInflate2.setLayoutParams(layoutParams);
                linearLayout.addView(viewInflate2);
            }
        }
        bottomSheetDialog.show();
    }

    static /* synthetic */ void lambda$show$0(OnServerSelectedListener onServerSelectedListener, Server server, BottomSheetDialog bottomSheetDialog, View view) {
        onServerSelectedListener.onServerSelected(server.getUrl());
        bottomSheetDialog.dismiss();
    }
}
