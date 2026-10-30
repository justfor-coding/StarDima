package com.stardima.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stardima.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetDownloadSettingsBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final Button saveButton;
    public final Space spacyya;
    public final TextView titleSettings;
    public final SwitchCompat wifiOnlySwitch;

    private BottomSheetDownloadSettingsBinding(FrameLayout rootView, Button saveButton, Space spacyya, TextView titleSettings, SwitchCompat wifiOnlySwitch) {
        this.rootView = rootView;
        this.saveButton = saveButton;
        this.spacyya = spacyya;
        this.titleSettings = titleSettings;
        this.wifiOnlySwitch = wifiOnlySwitch;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static BottomSheetDownloadSettingsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetDownloadSettingsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_download_settings, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetDownloadSettingsBinding bind(View rootView) {
        int i = R.id.save_button;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.save_button);
        if (button != null) {
            i = R.id.spacyya;
            Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.spacyya);
            if (space != null) {
                i = R.id.title_settings;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.title_settings);
                if (textView != null) {
                    i = R.id.wifi_only_switch;
                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(rootView, R.id.wifi_only_switch);
                    if (switchCompat != null) {
                        return new BottomSheetDownloadSettingsBinding((FrameLayout) rootView, button, space, textView, switchCompat);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
