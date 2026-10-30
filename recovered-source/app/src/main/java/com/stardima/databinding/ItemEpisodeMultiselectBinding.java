package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.viewbinding.ViewBinding;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemEpisodeMultiselectBinding implements ViewBinding {
    public final CheckBox episodeCheckbox;
    private final CheckBox rootView;

    private ItemEpisodeMultiselectBinding(CheckBox rootView, CheckBox episodeCheckbox) {
        this.rootView = rootView;
        this.episodeCheckbox = episodeCheckbox;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CheckBox getRoot() {
        return this.rootView;
    }

    public static ItemEpisodeMultiselectBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemEpisodeMultiselectBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_episode_multiselect, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemEpisodeMultiselectBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        CheckBox checkBox = (CheckBox) rootView;
        return new ItemEpisodeMultiselectBinding(checkBox, checkBox);
    }
}
