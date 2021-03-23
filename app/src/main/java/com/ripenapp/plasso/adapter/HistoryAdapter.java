package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.OngoingOrderDetailsActivity;
import com.ripenapp.plasso.activity.OrderHistoryActivity;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseDataList;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewAvailable> {
    private Context context;
    private List<HistoryResponseDataList> list;

    public HistoryAdapter(Context context, List<HistoryResponseDataList> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewAvailable onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.available_card,parent,false);
        return new ViewAvailable(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewAvailable holder, int position) {
        if (list.size() > 0) {
            if (list.get(position).getProduct()!=null) {
                holder.scrapType.setText(list.get(position).getProduct().getScrap_type().getScrap_type_name());
                holder.color.setText(list.get(position).getProduct().getScrap_type_color().getColor_name());
            }else {
                holder.scrapType.setText(list.get(position).getScrap_type().getScrap_type_name());
                holder.color.setText(list.get(position).getScrap_type_color().getColor_name());
            }
            holder.quantity.setText(list.get(position).getQuantity() + " "+list.get(position).getQuantity_unit().getUnit_name());
            holder.validty.setText(list.get(position).getRequested_on());
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void update(List<HistoryResponseDataList> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    public class ViewAvailable extends RecyclerView.ViewHolder {
        TextView scrapType,color,quantity,validty,validityView;
        CardView cardView;
        public ViewAvailable(@NonNull View itemView) {
            super(itemView);
            scrapType = itemView.findViewById(R.id.scrapType);
            color = itemView.findViewById(R.id.colorName);
            quantity = itemView.findViewById(R.id.quantity);
            validty = itemView.findViewById(R.id.validity);
            validityView = itemView.findViewById(R.id.validityView);
            cardView = itemView.findViewById(R.id.availableCard);

            validityView.setText(R.string.date);

            cardView.setOnClickListener(view -> {
                Intent intent = new Intent(context, OrderHistoryActivity.class);
                intent.putExtra("id",String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });
        }
    }
}
