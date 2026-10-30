package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogEditCommentBinding implements ViewBinding {
    public final Button btnUpdate;
    public final EditText inputComment;
    private final ConstraintLayout rootView;

    private DialogEditCommentBinding(ConstraintLayout rootView, Button btnUpdate, EditText inputComment) {
        this.rootView = rootView;
        this.btnUpdate = btnUpdate;
        this.inputComment = inputComment;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogEditCommentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogEditCommentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_edit_comment, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogEditCommentBinding bind(View rootView) {
        int i = R.id.btn_update;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.btn_update);
        if (button != null) {
            i = R.id.input_comment;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.input_comment);
            if (editText != null) {
                return new DialogEditCommentBinding((ConstraintLayout) rootView, button, editText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
