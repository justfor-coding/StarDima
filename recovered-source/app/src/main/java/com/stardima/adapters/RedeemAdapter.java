package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.models.RedeemOptionsResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class RedeemAdapter extends RecyclerView.Adapter<RedeemAdapter.ViewHolder> {
    private final OnRedeemClickListener listener;
    private final List<Map.Entry<String, RedeemOptionsResponse.OptionDetails>> optionsList;

    public interface OnRedeemClickListener {
        void onRedeemClick(String key, int price);
    }

    public RedeemAdapter(Map<String, RedeemOptionsResponse.OptionDetails> options, OnRedeemClickListener listener) {
        this.optionsList = new ArrayList(options.entrySet());
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_redeem_option, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Map.Entry<String, RedeemOptionsResponse.OptionDetails> entry = this.optionsList.get(position);
        final String key = entry.getKey();
        final RedeemOptionsResponse.OptionDetails value = entry.getValue();
        holder.tvLabel.setText(value.label);
        holder.btnExchange.setText(value.coins + " عملة");
        if (value.days == 1) {
            holder.tvDesc.setText("عضوية يوم كامل خالية تماماً من الإعلانات");
            holder.imgIcon.setImageResource(R.drawable.starfill);
        } else if (value.days <= 7) {
            holder.tvDesc.setText("العضوية الأكثر توفيراً للمتابعة الأسبوعية");
            holder.imgIcon.setImageResource(R.drawable.starfill);
        } else {
            holder.tvDesc.setText("عضوية بلاتينية غير محدودة لمشاهدة لا نهائية");
            holder.imgIcon.setImageResource(R.drawable.starfill);
        }
        holder.btnExchange.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.RedeemAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1030lambda$onBindViewHolder$0$comstardimaadaptersRedeemAdapter(key, value, view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.RedeemAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1031lambda$onBindViewHolder$1$comstardimaadaptersRedeemAdapter(key, value, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-RedeemAdapter, reason: not valid java name */
    /* synthetic */ void m1030lambda$onBindViewHolder$0$comstardimaadaptersRedeemAdapter(String str, RedeemOptionsResponse.OptionDetails optionDetails, View view) {
        this.listener.onRedeemClick(str, optionDetails.coins);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-RedeemAdapter, reason: not valid java name */
    /* synthetic */ void m1031lambda$onBindViewHolder$1$comstardimaadaptersRedeemAdapter(String str, RedeemOptionsResponse.OptionDetails optionDetails, View view) {
        this.listener.onRedeemClick(str, optionDetails.coins);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.optionsList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        Button btnExchange;
        ImageView imgIcon;
        TextView tvDesc;
        TextView tvLabel;

        public ViewHolder(View itemView) {
            super(itemView);
            this.tvLabel = (TextView) itemView.findViewById(R.id.tv_option_label);
            this.tvDesc = (TextView) itemView.findViewById(R.id.tv_option_desc);
            this.btnExchange = (Button) itemView.findViewById(R.id.btn_exchange);
            this.imgIcon = (ImageView) itemView.findViewById(R.id.img_gift_icon);
        }
    }
}
