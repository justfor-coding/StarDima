package com.stardima.ui.auth;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class DialogAuth extends BottomSheetDialogFragment {
    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(savedInstanceState);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.stardima.ui.auth.DialogAuth$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DialogAuth.lambda$onCreateDialog$0(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    static /* synthetic */ void lambda$onCreateDialog$0(DialogInterface dialogInterface) {
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(android.R.color.transparent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.dialog_auth, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.btn_login);
        View viewFindViewById2 = viewInflate.findViewById(R.id.btn_register);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.btn_close);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.DialogAuth$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1140lambda$onCreateView$1$comstardimauiauthDialogAuth(view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.DialogAuth$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1141lambda$onCreateView$2$comstardimauiauthDialogAuth(view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.auth.DialogAuth$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1142lambda$onCreateView$3$comstardimauiauthDialogAuth(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$1$com-stardima-ui-auth-DialogAuth, reason: not valid java name */
    /* synthetic */ void m1140lambda$onCreateView$1$comstardimauiauthDialogAuth(View view) {
        startActivity(new Intent(requireContext(), (Class<?>) LoginActivity.class));
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$2$com-stardima-ui-auth-DialogAuth, reason: not valid java name */
    /* synthetic */ void m1141lambda$onCreateView$2$comstardimauiauthDialogAuth(View view) {
        startActivity(new Intent(requireContext(), (Class<?>) RegisterActivity.class));
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$3$com-stardima-ui-auth-DialogAuth, reason: not valid java name */
    /* synthetic */ void m1142lambda$onCreateView$3$comstardimauiauthDialogAuth(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        View viewFindViewById = getDialog().findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dialog_margin_ios);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(getResources().getColor(R.color.bg_dark));
            gradientDrawable.setCornerRadius(40.0f);
            viewFindViewById.setBackground(new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize));
            viewFindViewById.setElevation(12.0f);
        }
        setStyle(0, R.style.BottomDialogTheme);
        getDialog().getWindow().setLayout(-1, -2);
    }
}
