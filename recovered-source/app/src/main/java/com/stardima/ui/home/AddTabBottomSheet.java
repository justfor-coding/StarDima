package com.stardima.ui.home;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.stardima.R;
import com.stardima.adapters.TabsAdapter;
import com.stardima.models.Tab;
import com.stardima.repository.TabRepository;
import com.stardima.response.HomeResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AddTabBottomSheet extends BottomSheetDialogFragment {
    private static final String PREFS_NAME = "app_prefs";
    private static final String PREF_SHOW_TABS = "pref_show_tabs";
    private static final String PREF_TABS_POSITION = "pref_tabs_pos";
    private HomeViewModel homeViewModel;
    private OnTabAddedListener onTabAddedListener;
    private LinearLayout optionPosBottom;
    private LinearLayout optionPosTop;
    private ProgressBar progressBar;
    private RecyclerView recyclerView;
    private SwitchMaterial switchShowTabs;
    private TabRepository tabRepository;
    private TabsAdapter tabsAdapter;
    private List<Tab> tabsList = new ArrayList();
    private List<Tab> userTabsList = new ArrayList();

    public interface OnTabAddedListener {
        void onSettingsChanged();

        void onTabsAdded(List<Tab> addedTabs);
    }

    public void setOnTabAddedListener(OnTabAddedListener listener) {
        this.onTabAddedListener = listener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(savedInstanceState);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AddTabBottomSheet.lambda$onCreateDialog$0(dialogInterface);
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
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_add_tab, container, false);
        this.recyclerView = (RecyclerView) viewInflate.findViewById(R.id.tabsRecyclerView);
        this.progressBar = (ProgressBar) viewInflate.findViewById(R.id.progressBar);
        View viewFindViewById = viewInflate.findViewById(R.id.btn_close);
        View viewFindViewById2 = viewInflate.findViewById(R.id.btn_addtabs);
        this.switchShowTabs = (SwitchMaterial) viewInflate.findViewById(R.id.switch_show_tabs);
        this.optionPosTop = (LinearLayout) viewInflate.findViewById(R.id.option_pos_top);
        this.optionPosBottom = (LinearLayout) viewInflate.findViewById(R.id.option_pos_bottom);
        this.homeViewModel = (HomeViewModel) new ViewModelProvider(this).get(HomeViewModel.class);
        this.tabRepository = new TabRepository(requireContext());
        setupRecyclerView();
        setupSettingsLogic();
        loadData();
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1485lambda$onCreateView$1$comstardimauihomeAddTabBottomSheet(view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1486lambda$onCreateView$2$comstardimauihomeAddTabBottomSheet(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$1$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1485lambda$onCreateView$1$comstardimauihomeAddTabBottomSheet(View view) {
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$2$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1486lambda$onCreateView$2$comstardimauihomeAddTabBottomSheet(View view) {
        handleAddTabs();
    }

    private void setupRecyclerView() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        TabsAdapter tabsAdapter = new TabsAdapter(this.tabsList);
        this.tabsAdapter = tabsAdapter;
        this.recyclerView.setAdapter(tabsAdapter);
    }

    private void loadData() {
        this.progressBar.setVisibility(0);
        this.recyclerView.setVisibility(8);
        this.homeViewModel.fetchHomeData(true);
        this.homeViewModel.getHomeData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m1483lambda$loadData$3$comstardimauihomeAddTabBottomSheet((HomeResponse) obj);
            }
        });
        this.tabRepository.getAllTabs(new TabRepository.TabCallback() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda1
            @Override // com.stardima.repository.TabRepository.TabCallback
            public final void onTabsLoaded(List list) {
                m1484lambda$loadData$4$comstardimauihomeAddTabBottomSheet(list);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadData$3$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1483lambda$loadData$3$comstardimauihomeAddTabBottomSheet(HomeResponse homeResponse) {
        this.progressBar.setVisibility(8);
        this.recyclerView.setVisibility(0);
        if (homeResponse == null || homeResponse.getTabs() == null) {
            return;
        }
        this.tabsList.clear();
        this.tabsList.addAll(homeResponse.getTabs());
        this.tabsAdapter.notifyDataSetChanged();
        adjustRecyclerViewHeight();
    }

    /* JADX INFO: renamed from: lambda$loadData$4$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1484lambda$loadData$4$comstardimauihomeAddTabBottomSheet(List list) {
        this.userTabsList.clear();
        this.userTabsList.addAll(list);
    }

    private void setupSettingsLogic() {
        final SharedPreferences sharedPreferences = requireContext().getSharedPreferences("app_prefs", 0);
        this.switchShowTabs.setChecked(sharedPreferences.getBoolean(PREF_SHOW_TABS, true));
        this.switchShowTabs.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                m1487x53bcaed(sharedPreferences, compoundButton, z);
            }
        });
        updatePositionUI(sharedPreferences.getString(PREF_TABS_POSITION, "TOP"));
        this.optionPosTop.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1488x5c59bbcc(sharedPreferences, view);
            }
        });
        this.optionPosBottom.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.home.AddTabBottomSheet$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1489xb377acab(sharedPreferences, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSettingsLogic$5$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1487x53bcaed(SharedPreferences sharedPreferences, CompoundButton compoundButton, boolean z) {
        sharedPreferences.edit().putBoolean(PREF_SHOW_TABS, z).apply();
        OnTabAddedListener onTabAddedListener = this.onTabAddedListener;
        if (onTabAddedListener != null) {
            onTabAddedListener.onSettingsChanged();
        }
    }

    /* JADX INFO: renamed from: lambda$setupSettingsLogic$6$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1488x5c59bbcc(SharedPreferences sharedPreferences, View view) {
        sharedPreferences.edit().putString(PREF_TABS_POSITION, "TOP").apply();
        updatePositionUI("TOP");
        OnTabAddedListener onTabAddedListener = this.onTabAddedListener;
        if (onTabAddedListener != null) {
            onTabAddedListener.onSettingsChanged();
        }
    }

    /* JADX INFO: renamed from: lambda$setupSettingsLogic$7$com-stardima-ui-home-AddTabBottomSheet, reason: not valid java name */
    /* synthetic */ void m1489xb377acab(SharedPreferences sharedPreferences, View view) {
        sharedPreferences.edit().putString(PREF_TABS_POSITION, "BOTTOM").apply();
        updatePositionUI("BOTTOM");
        OnTabAddedListener onTabAddedListener = this.onTabAddedListener;
        if (onTabAddedListener != null) {
            onTabAddedListener.onSettingsChanged();
        }
    }

    private void updatePositionUI(String position) {
        int color = Color.parseColor("#272728");
        int color2 = Color.parseColor("#1AFFFFFF");
        if ("TOP".equals(position)) {
            this.optionPosTop.setBackgroundTintList(ColorStateList.valueOf(color));
            this.optionPosBottom.setBackgroundTintList(ColorStateList.valueOf(color2));
        } else {
            this.optionPosTop.setBackgroundTintList(ColorStateList.valueOf(color2));
            this.optionPosBottom.setBackgroundTintList(ColorStateList.valueOf(color));
        }
    }

    private void handleAddTabs() {
        List<Tab> selectedTabs = this.tabsAdapter.getSelectedTabs();
        if (selectedTabs.isEmpty()) {
            Toast.makeText(getContext(), "لم يتم اختيار أي تبويب", 0).show();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<Tab> it = this.userTabsList.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getTitle());
        }
        LinkedHashSet<Tab> linkedHashSet = new LinkedHashSet();
        Iterator<Tab> it2 = selectedTabs.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(it2.next());
        }
        ArrayList arrayList = new ArrayList();
        for (Tab tab : linkedHashSet) {
            if (!hashSet.contains(tab.getTitle())) {
                arrayList.add(tab);
            }
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(getContext(), "التبويبات موجودة بالفعل", 0).show();
        } else {
            OnTabAddedListener onTabAddedListener = this.onTabAddedListener;
            if (onTabAddedListener != null) {
                onTabAddedListener.onTabsAdded(arrayList);
            }
            Toast.makeText(getContext(), "تمت الإضافة", 0).show();
        }
        dismiss();
    }

    private void adjustRecyclerViewHeight() {
        this.recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.stardima.ui.home.AddTabBottomSheet.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                AddTabBottomSheet.this.recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int iCeil = (int) Math.ceil(((double) AddTabBottomSheet.this.recyclerView.getAdapter().getItemCount()) / ((double) ((GridLayoutManager) AddTabBottomSheet.this.recyclerView.getLayoutManager()).getSpanCount()));
                View viewFindViewByPosition = AddTabBottomSheet.this.recyclerView.getLayoutManager().findViewByPosition(0);
                if (viewFindViewByPosition != null) {
                    int height = viewFindViewByPosition.getHeight() * iCeil;
                    int i = (int) (AddTabBottomSheet.this.getResources().getDisplayMetrics().density * 220.0f);
                    ViewGroup.LayoutParams layoutParams = AddTabBottomSheet.this.recyclerView.getLayoutParams();
                    layoutParams.height = Math.min(height, i);
                    AddTabBottomSheet.this.recyclerView.setLayoutParams(layoutParams);
                }
            }
        });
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
