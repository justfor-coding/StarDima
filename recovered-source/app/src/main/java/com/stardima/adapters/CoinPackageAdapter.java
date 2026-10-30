package com.stardima.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.stardima.R;
import com.stardima.models.CoinPackage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CoinPackageAdapter extends RecyclerView.Adapter<CoinPackageAdapter.ViewHolder> {
    private List<CoinPackage> list = new ArrayList();
    private final OnPackageClickListener listener;

    public interface OnPackageClickListener {
        void onPackageClick(CoinPackage pkg);
    }

    public CoinPackageAdapter(OnPackageClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<CoinPackage> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_coin_package, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        final CoinPackage coinPackage = this.list.get(position);
        holder.txtBaseCoins.setText(String.valueOf(coinPackage.getCoins()));
        if (coinPackage.getBonusCoins() > 0) {
            holder.txtBonus.setVisibility(0);
            holder.txtBonus.setText("+" + coinPackage.getBonusCoins());
        } else {
            holder.txtBonus.setVisibility(8);
        }
        holder.txtValueExplanation.setText("شاهد حوالي " + ((coinPackage.getCoins() + coinPackage.getBonusCoins()) / 8) + " حلقة");
        holder.btnPrice.setText(coinPackage.getPrice() + "$");
        holder.btnPrice.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CoinPackageAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m982x27d6fddb(coinPackage, view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stardima.adapters.CoinPackageAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m983x2f3c32fa(coinPackage, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-stardima-adapters-CoinPackageAdapter, reason: not valid java name */
    /* synthetic */ void m982x27d6fddb(CoinPackage coinPackage, View view) {
        this.listener.onPackageClick(coinPackage);
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-stardima-adapters-CoinPackageAdapter, reason: not valid java name */
    /* synthetic */ void m983x2f3c32fa(CoinPackage coinPackage, View view) {
        this.listener.onPackageClick(coinPackage);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        Button btnPrice;
        TextView txtBaseCoins;
        TextView txtBonus;
        TextView txtValueExplanation;

        public ViewHolder(View itemView) {
            super(itemView);
            this.txtBaseCoins = (TextView) itemView.findViewById(R.id.txt_base_coins);
            this.txtBonus = (TextView) itemView.findViewById(R.id.txt_bonus_badge);
            this.txtValueExplanation = (TextView) itemView.findViewById(R.id.txt_value_explanation);
            this.btnPrice = (Button) itemView.findViewById(R.id.btn_buy_price);
        }
    }
}
