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
import com.ripenapp.plasso.activity.SellerStatusDetailsActivity;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseProduct;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseDataList;

import java.util.List;

public class SellerScrapAdapter extends RecyclerView.Adapter<SellerScrapAdapter.ViewAvailable> {
    private Context context;
    private String type="";
    private List<SellerStatusResponseDataList> list;
    public SellerScrapAdapter(Context context, String status, List<SellerStatusResponseDataList> lists) {
        this.context = context;
        this.list = lists;
        this.type = status;
    }


    @NonNull
    @Override
    public ViewAvailable onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.available_card,parent,false);
        return new ViewAvailable(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewAvailable holder, int position) {
        holder.scrapType.setText(list.get(position).getScrap_type().getScrap_type_name());
        holder.color.setText(list.get(position).getScrap_type_color().getColor_name());
        holder.quantity.setText(list.get(position).getQuantity()+" "+list.get(position).getQuantity_unit().getUnit_name());
        holder.validity.setText(list.get(position).getRequested_at());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void update(List<SellerStatusResponseDataList> list) {
        this.list=list;
        notifyDataSetChanged();
    }

    public class ViewAvailable extends RecyclerView.ViewHolder {
        TextView scrapType,color,quantity, validity,validityView;
        CardView cardView;
        public ViewAvailable(@NonNull View itemView) {
            super(itemView);
            scrapType = itemView.findViewById(R.id.scrapType);
            color = itemView.findViewById(R.id.colorName);
            quantity = itemView.findViewById(R.id.quantity);
            validity = itemView.findViewById(R.id.validity);
            validityView = itemView.findViewById(R.id.validityView);
            cardView = itemView.findViewById(R.id.availableCard);

            validityView.setText(context.getString(R.string.date));

            cardView.setOnClickListener(view -> {
                Intent intent = new Intent(context, SellerStatusDetailsActivity.class);
                intent.putExtra("id", String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.putExtra("type",type);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });
        }
    }
}
