package com.stardima.adapters;

import android.graphics.Color;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.models.Plan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PlansAdapter extends RecyclerView.Adapter<PlansAdapter.PlanViewHolder> {
    private final List<Plan> allPlans;
    private final OnPlanClickListener listener;
    private int selectedPosition = -1;
    private List<Plan> displayedPlans = new ArrayList();

    public interface OnPlanClickListener {
        void onPlanSelect(Plan plan);
    }

    public PlansAdapter(List<Plan> plans, OnPlanClickListener listener) {
        this.allPlans = new ArrayList(plans);
        this.listener = listener;
        filterByDuration(0);
    }

    public void filterByDuration(int tabIndex) {
        this.displayedPlans.clear();
        this.selectedPosition = -1;
        for (Plan plan : this.allPlans) {
            int duration = plan.getDuration();
            if (tabIndex == 0 && duration <= 31) {
                this.displayedPlans.add(plan);
            } else if (tabIndex == 1 && duration > 31 && duration <= 100) {
                this.displayedPlans.add(plan);
            } else if (tabIndex == 2 && duration > 100 && duration <= 366) {
                this.displayedPlans.add(plan);
            } else if (tabIndex == 3 && duration >= 3650) {
                this.displayedPlans.add(plan);
            }
        }
        Collections.sort(this.displayedPlans, new Comparator() { // from class: com.stardima.adapters.PlansAdapter$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PlansAdapter.lambda$filterByDuration$0((Plan) obj, (Plan) obj2);
            }
        });
        notifyDataSetChanged();
    }

    static /* synthetic */ int lambda$filterByDuration$0(Plan plan, Plan plan2) {
        try {
            return Double.compare(Double.parseDouble(plan.getPrice()), Double.parseDouble(plan2.getPrice()));
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PlanViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new PlanViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plan_staggered, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final PlanViewHolder holder, int position) {
        final Plan plan = this.displayedPlans.get(position);
        boolean z = position == this.selectedPosition;
        holder.name.setText(plan.getName());
        holder.price.setText(plan.getPrice() + "$");
        holder.desc.setText(plan.getDescription());
        int duration = plan.getDuration();
        if (duration <= 31) {
            holder.period.setText("/ شهري");
        } else if (duration <= 100) {
            holder.period.setText("/ 90 يوم");
        } else if (duration >= 3650) {
            holder.period.setText("/ مدى الحياة");
        } else {
            holder.period.setText("/ سنوي");
        }
        try {
            double d = Double.parseDouble(plan.getPrice());
            holder.badge.setVisibility((d <= 15.0d || d >= 50.0d) ? 8 : 0);
        } catch (Exception unused) {
            holder.badge.setVisibility(8);
        }
        if (z) {
            holder.rootCard.setBackgroundResource(R.drawable.bg_plan_card_selected);
            holder.imgCheck.setImageResource(R.drawable.ic_check_circle);
            holder.imgCheck.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(), R.color.brand_red));
            holder.expandableSection.setVisibility(0);
        } else {
            holder.rootCard.setBackgroundResource(R.drawable.bg_plan_card_default);
            holder.imgCheck.setImageResource(R.drawable.ic_radio_button_unchecked);
            holder.imgCheck.setColorFilter(Color.parseColor("#555555"));
            holder.expandableSection.setVisibility(8);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.PlansAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1028lambda$onBindViewHolder$1$comstardimaadaptersPlansAdapter(holder, plan, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-PlansAdapter, reason: not valid java name */
    /* synthetic */ void m1028lambda$onBindViewHolder$1$comstardimaadaptersPlansAdapter(PlanViewHolder planViewHolder, Plan plan, View view) {
        if (this.selectedPosition == planViewHolder.getAdapterPosition()) {
            return;
        }
        TransitionManager.beginDelayedTransition((ViewGroup) planViewHolder.itemView.getRootView(), new AutoTransition());
        int i = this.selectedPosition;
        this.selectedPosition = planViewHolder.getAdapterPosition();
        notifyItemChanged(i);
        notifyItemChanged(this.selectedPosition);
        this.listener.onPlanSelect(plan);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.displayedPlans.size();
    }

    static class PlanViewHolder extends RecyclerView.ViewHolder {
        TextView badge;
        TextView desc;
        LinearLayout expandableSection;
        ImageView imgCheck;
        TextView name;
        TextView period;
        TextView price;
        View rootCard;

        public PlanViewHolder(View itemView) {
            super(itemView);
            this.rootCard = itemView.findViewById(R.id.root_card);
            this.expandableSection = (LinearLayout) itemView.findViewById(R.id.expandable_section);
            this.name = (TextView) itemView.findViewById(R.id.plan_name);
            this.price = (TextView) itemView.findViewById(R.id.plan_price);
            this.period = (TextView) itemView.findViewById(R.id.lbl_period);
            this.desc = (TextView) itemView.findViewById(R.id.plan_desc);
            this.badge = (TextView) itemView.findViewById(R.id.badge_popular);
            this.imgCheck = (ImageView) itemView.findViewById(R.id.img_check);
        }
    }
}
