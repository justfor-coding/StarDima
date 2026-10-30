package com.stardima.ui.tools;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public class DilingoDialogOption extends Dialog {
    public DilingoDialogOption(Context context) {
        super(context);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_dilingo_options);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        getWindow().setLayout(-1, -1);
        setupPressEffect(findViewById(R.id.option_surface));
    }

    private void setupPressEffect(View surface) {
        surface.setOnTouchListener(new View.OnTouchListener() { // from class: com.stardima.ui.tools.DilingoDialogOption$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DilingoDialogOption.lambda$setupPressEffect$0(view, motionEvent);
            }
        });
    }

    static /* synthetic */ boolean lambda$setupPressEffect$0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            view.setTranslationY(6.0f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        view.setTranslationY(0.0f);
        return false;
    }
}
