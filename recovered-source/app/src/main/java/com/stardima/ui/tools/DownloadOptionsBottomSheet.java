package com.stardima.ui.tools;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.stardima.R;
import com.stardima.SplashScreen;
import com.stardima.managers.FirebaseAuthManager;
import com.stardima.models.Episode;
import com.stardima.ui.details.ContentActivtiy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadOptionsBottomSheet {
    private final List<Episode> allSeasonEpisodes;
    private final Set<String> availableQualities;
    private final Context context;
    private final Episode selectedEpisode;
    private String usertoken;
    private final String videoType;
    private String selectedQuality = null;
    private boolean isDownloadingSingleEpisode = false;

    public interface DownloadDecisionListener {
        void onDownloadMultipleEpisodes(List<Episode> episodes, String quality);

        void onDownloadSingleEpisode(Episode episode, String quality);
    }

    static /* synthetic */ void lambda$checkDownloadLimit$6(DialogInterface dialogInterface, int i) {
    }

    public DownloadOptionsBottomSheet(Context context, Episode selectedEpisode, List<Episode> allSeasonEpisodes, Set<String> availableQualities, String usertoken, String videoType) {
        this.context = context;
        this.selectedEpisode = selectedEpisode;
        this.allSeasonEpisodes = allSeasonEpisodes;
        this.availableQualities = availableQualities;
        this.usertoken = usertoken;
        this.videoType = videoType;
    }

    public void show(final DownloadDecisionListener listener) {
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.context, R.style.CustomBottomSheetDialogTheme);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.bottom_sheet_download_options_v2, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        final LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.initial_options_layout);
        final LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.quality_selection_layout);
        final LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.season_selection_layout);
        MaterialCardView materialCardView = (MaterialCardView) viewInflate.findViewById(R.id.btn_download_episode);
        TextView textView = (TextView) viewInflate.findViewById(R.id.server_name);
        MaterialCardView materialCardView2 = (MaterialCardView) viewInflate.findViewById(R.id.btn_download_season);
        if (this.usertoken != null) {
            materialCardView2.setVisibility(0);
        } else {
            materialCardView2.setVisibility(8);
        }
        final ChipGroup chipGroup = (ChipGroup) viewInflate.findViewById(R.id.quality_chip_group);
        final RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.season_episodes_recycler_view);
        final Button button = (Button) viewInflate.findViewById(R.id.btn_download_selected);
        final CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.checkbox_select_all);
        if ("movie".equalsIgnoreCase(this.videoType)) {
            textView.setText("تحميل الفيلم");
            materialCardView2.setVisibility(8);
        } else {
            textView.setText(String.format(Locale.getDefault(), "تحميل: م%s - ح%d", this.selectedEpisode.getSeason_number(), Integer.valueOf(this.selectedEpisode.getEpisodeNumber())));
            if (this.usertoken != null) {
                materialCardView2.setVisibility(0);
            } else {
                materialCardView2.setVisibility(8);
            }
        }
        textView.setText(String.format(Locale.getDefault(), "تحميل: م%s - ح%d", this.selectedEpisode.getSeason_number(), Integer.valueOf(this.selectedEpisode.getEpisodeNumber())));
        materialCardView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1699lambda$show$0$comstardimauitoolsDownloadOptionsBottomSheet(listener, bottomSheetDialog, view);
            }
        });
        materialCardView2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1701lambda$show$3$comstardimauitoolsDownloadOptionsBottomSheet(linearLayout, linearLayout2, linearLayout3, recyclerView, checkBox, chipGroup, button, listener, bottomSheetDialog, view);
            }
        });
        bottomSheetDialog.show();
    }

    /* JADX INFO: renamed from: lambda$show$0$com-stardima-ui-tools-DownloadOptionsBottomSheet, reason: not valid java name */
    /* synthetic */ void m1699lambda$show$0$comstardimauitoolsDownloadOptionsBottomSheet(DownloadDecisionListener downloadDecisionListener, BottomSheetDialog bottomSheetDialog, View view) {
        if (checkDownloadLimit(1)) {
            downloadDecisionListener.onDownloadSingleEpisode(this.selectedEpisode, this.availableQualities.stream().findFirst().orElse("backup"));
            bottomSheetDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: lambda$show$3$com-stardima-ui-tools-DownloadOptionsBottomSheet, reason: not valid java name */
    /* synthetic */ void m1701lambda$show$3$comstardimauitoolsDownloadOptionsBottomSheet(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, CheckBox checkBox, ChipGroup chipGroup, Button button, final DownloadDecisionListener downloadDecisionListener, final BottomSheetDialog bottomSheetDialog, View view) {
        this.isDownloadingSingleEpisode = false;
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(0);
        linearLayout3.setVisibility(0);
        final MultiSelectEpisodeAdapter multiSelectEpisodeAdapter = new MultiSelectEpisodeAdapter(this.allSeasonEpisodes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.context));
        recyclerView.setAdapter(multiSelectEpisodeAdapter);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                multiSelectEpisodeAdapter.selectAll(z);
            }
        });
        setupQualityChips(chipGroup);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                m1700lambda$show$2$comstardimauitoolsDownloadOptionsBottomSheet(multiSelectEpisodeAdapter, downloadDecisionListener, bottomSheetDialog, view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$show$2$com-stardima-ui-tools-DownloadOptionsBottomSheet, reason: not valid java name */
    /* synthetic */ void m1700lambda$show$2$comstardimauitoolsDownloadOptionsBottomSheet(MultiSelectEpisodeAdapter multiSelectEpisodeAdapter, DownloadDecisionListener downloadDecisionListener, BottomSheetDialog bottomSheetDialog, View view) {
        List<Episode> selectedEpisodes = multiSelectEpisodeAdapter.getSelectedEpisodes();
        if (this.selectedQuality == null) {
            Toast.makeText(this.context, "الرجاء اختيار جودة التحميل أولاً", 0).show();
            return;
        }
        if (selectedEpisodes.isEmpty()) {
            Toast.makeText(this.context, "الرجاء تحديد حلقة واحدة على الأقل", 0).show();
        } else if (checkDownloadLimit(selectedEpisodes.size())) {
            downloadDecisionListener.onDownloadMultipleEpisodes(selectedEpisodes, this.selectedQuality);
            bottomSheetDialog.dismiss();
        }
    }

    private void setupQualityChips(ChipGroup chipGroup) {
        if (this.availableQualities.isEmpty()) {
            Toast.makeText(this.context, "لا توجد جودات متاحة للتحميل", 0).show();
            return;
        }
        chipGroup.removeAllViews();
        for (final String str : this.availableQualities) {
            Chip chip = (Chip) LayoutInflater.from(this.context).inflate(R.layout.item_chip_choice, (ViewGroup) chipGroup, false);
            chip.setText(str);
            chip.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m1698x1ce3eddf(str, view);
                }
            });
            chipGroup.addView(chip);
        }
    }

    /* JADX INFO: renamed from: lambda$setupQualityChips$4$com-stardima-ui-tools-DownloadOptionsBottomSheet, reason: not valid java name */
    /* synthetic */ void m1698x1ce3eddf(String str, View view) {
        this.selectedQuality = str;
        Toast.makeText(this.context, "الجودة المحددة: " + str, 0).show();
    }

    private boolean checkDownloadLimit(int requestedDownloads) {
        boolean zIsUserSubscribed = SplashScreen.isUserSubscribed(this.context);
        if (zIsUserSubscribed) {
            return true;
        }
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(ContentActivtiy.PREF_DOWNLOADS, 0);
        String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        if (!str.equals(sharedPreferences.getString("last_date", ""))) {
            sharedPreferences.edit().putString("last_date", str).putInt("download_count", 0).apply();
        }
        int dailyDownloadLimit = getDailyDownloadLimit() - sharedPreferences.getInt("download_count", 0);
        if (requestedDownloads <= dailyDownloadLimit) {
            return true;
        }
        String str2 = "لقد طلبت تحميل " + requestedDownloads + " ملف.\nالحد المتبقي لك اليوم هو " + dailyDownloadLimit + " فقط.\n\nالرجاء تحديد عدد أقل أو المحاولة غداً.";
        if (zIsUserSubscribed) {
            new IOSDialog.Builder(this.context).setTitle("حد التحميل اليومي").setMessage("حدث خطأ في التحقق من اشتراكك.").setPositiveButton("موافق", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
            return false;
        }
        new IOSDialog.Builder(this.context).setTitle("حد التحميل اليومي").setMessage(str2).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DownloadOptionsBottomSheet.lambda$checkDownloadLimit$6(dialogInterface, i);
            }
        }).setPositiveButton("اشترك الآن", new DialogInterface.OnClickListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                m1697xe64f23bc(dialogInterface, i);
            }
        }).show();
        return false;
    }

    /* JADX INFO: renamed from: lambda$checkDownloadLimit$7$com-stardima-ui-tools-DownloadOptionsBottomSheet, reason: not valid java name */
    /* synthetic */ void m1697xe64f23bc(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://stardima.com/membership"));
        Context context = this.context;
        if (context instanceof Activity) {
            Toast.makeText(context, "جاري الانتقال لصفحة الاشتراك...", 0).show();
            this.context.startActivity(intent);
        } else {
            intent.addFlags(268435456);
            this.context.startActivity(intent);
        }
    }

    private int getDailyDownloadLimit() {
        return this.context.getSharedPreferences(FirebaseAuthManager.PREFS_NAME, 0).getInt("daily_download_limit", 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class MultiSelectEpisodeAdapter extends RecyclerView.Adapter<MultiSelectEpisodeAdapter.ViewHolder> {
        private final List<Episode> episodes;
        private CheckBox selectAllCheckbox;
        private final List<Episode> selectedEpisodes = new ArrayList();

        MultiSelectEpisodeAdapter(List<Episode> episodes) {
            this.episodes = episodes;
        }

        public void setSelectAllCheckbox(CheckBox selectAllCheckbox) {
            this.selectAllCheckbox = selectAllCheckbox;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_episode_multiselect, parent, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            final Episode episode = this.episodes.get(position);
            holder.episodeCheckBox.setText("الموسم " + episode.getSeason_number() + " - الحلقة " + episode.getEpisodeNumber());
            holder.episodeCheckBox.setOnCheckedChangeListener(null);
            holder.episodeCheckBox.setChecked(this.selectedEpisodes.contains(episode));
            holder.episodeCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$MultiSelectEpisodeAdapter$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    m1703x275567e5(episode, compoundButton, z);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-ui-tools-DownloadOptionsBottomSheet$MultiSelectEpisodeAdapter, reason: not valid java name */
        /* synthetic */ void m1703x275567e5(Episode episode, CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.selectedEpisodes.remove(episode);
            } else if (!this.selectedEpisodes.contains(episode)) {
                this.selectedEpisodes.add(episode);
            }
            if (this.selectAllCheckbox != null) {
                boolean z2 = this.selectedEpisodes.size() == this.episodes.size();
                this.selectedEpisodes.isEmpty();
                this.selectAllCheckbox.setOnCheckedChangeListener(null);
                this.selectAllCheckbox.setChecked(z2);
                this.selectAllCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stardima.ui.tools.DownloadOptionsBottomSheet$MultiSelectEpisodeAdapter$$ExternalSyntheticLambda1
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton2, boolean z3) {
                        m1702xe53e3a86(compoundButton2, z3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-ui-tools-DownloadOptionsBottomSheet$MultiSelectEpisodeAdapter, reason: not valid java name */
        /* synthetic */ void m1702xe53e3a86(CompoundButton compoundButton, boolean z) {
            selectAll(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.episodes.size();
        }

        public List<Episode> getSelectedEpisodes() {
            return this.selectedEpisodes;
        }

        public void selectAll(boolean checked) {
            this.selectedEpisodes.clear();
            if (checked) {
                this.selectedEpisodes.addAll(this.episodes);
            }
            notifyDataSetChanged();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            CheckBox episodeCheckBox;

            ViewHolder(View itemView) {
                super(itemView);
                this.episodeCheckBox = (CheckBox) itemView.findViewById(R.id.episode_checkbox);
            }
        }
    }
}
