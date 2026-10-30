package com.stardima.ui.tools;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import com.bumptech.glide.Glide;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class PrettyDialog extends DialogFragment {
    private static final String ARG_CLICK = "click_url";
    private static final String ARG_IMG = "img_url";

    public static PrettyDialog newInstance(String imageUrl, String clickUrl) {
        PrettyDialog prettyDialog = new PrettyDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_IMG, imageUrl);
        bundle.putString(ARG_CLICK, clickUrl);
        prettyDialog.setArguments(bundle);
        return prettyDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        String string = getArguments().getString(ARG_IMG);
        final String string2 = getArguments().getString(ARG_CLICK);
        View viewFindViewById = view.findViewById(R.id.dialog_container);
        ImageView imageView = (ImageView) view.findViewById(R.id.adImage);
        View viewFindViewById2 = view.findViewById(R.id.btn_action);
        View viewFindViewById3 = view.findViewById(R.id.btn_close);
        Glide.with(this).load(string).centerInside().into(imageView);
        viewFindViewById.setAlpha(0.0f);
        viewFindViewById.setScaleX(0.7f);
        viewFindViewById.setScaleY(0.7f);
        viewFindViewById.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(500L).setInterpolator(new OvershootInterpolator(1.2f)).start();
        m1710lambda$startPulseAnimation$3$comstardimauitoolsPrettyDialog(viewFindViewById2);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.stardima.ui.tools.PrettyDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1708lambda$onViewCreated$1$comstardimauitoolsPrettyDialog(string2, view2);
            }
        };
        viewFindViewById2.setOnClickListener(onClickListener);
        imageView.setOnClickListener(onClickListener);
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.PrettyDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1709lambda$onViewCreated$2$comstardimauitoolsPrettyDialog(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-stardima-ui-tools-PrettyDialog, reason: not valid java name */
    /* synthetic */ void m1708lambda$onViewCreated$1$comstardimauitoolsPrettyDialog(final String str, View view) {
        view.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100L).withEndAction(new Runnable() { // from class: com.stardima.ui.tools.PrettyDialog$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m1707lambda$onViewCreated$0$comstardimauitoolsPrettyDialog(str);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-stardima-ui-tools-PrettyDialog, reason: not valid java name */
    /* synthetic */ void m1707lambda$onViewCreated$0$comstardimauitoolsPrettyDialog(String str) {
        if (str != null) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-stardima-ui-tools-PrettyDialog, reason: not valid java name */
    /* synthetic */ void m1709lambda$onViewCreated$2$comstardimauitoolsPrettyDialog(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: startPulseAnimation, reason: merged with bridge method [inline-methods] */
    public void m1710lambda$startPulseAnimation$3$comstardimauitoolsPrettyDialog(final View view) {
        view.animate().scaleX(1.05f).scaleY(1.05f).setDuration(800L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.stardima.ui.tools.PrettyDialog$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                m1711lambda$startPulseAnimation$4$comstardimauitoolsPrettyDialog(view);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$startPulseAnimation$4$com-stardima-ui-tools-PrettyDialog, reason: not valid java name */
    /* synthetic */ void m1711lambda$startPulseAnimation$4$comstardimauitoolsPrettyDialog(final View view) {
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(800L).withEndAction(new Runnable() { // from class: com.stardima.ui.tools.PrettyDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m1710lambda$startPulseAnimation$3$comstardimauitoolsPrettyDialog(view);
            }
        }).start();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        getDialog().getWindow().setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().getWindow().setDimAmount(0.85f);
    }
}
