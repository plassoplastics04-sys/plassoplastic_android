package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.request.target.ThumbnailImageViewTarget;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.OrderDetailActivity;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;

import java.util.ArrayList;
import java.util.List;

public class OrderRequestAdapter extends RecyclerView.Adapter<OrderRequestAdapter.ViewOrder> {
    private Context context;
    private List<OrderStatusRequestDataList> list;
    public OrderRequestAdapter(Context context, ArrayList<OrderStatusRequestDataList> list) {
        this.context =context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewOrder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_request_card,parent,false);
        return new ViewOrder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewOrder holder, int position) {
        if (list.size()>0){
            if (list.get(position).getProduct()!=null) {
                holder.scrapType.setText(list.get(position).getProduct().getScrap_type().getScrap_type_name());
                holder.color.setText(list.get(position).getProduct().getScrap_type_color().getColor_name());
                holder.requestDate.setText(list.get(position).getRequested_on());
                holder.quantity.setText(list.get(position).getQuantity() +" "+ list.get(position).getQuantity_unit().getUnit_name());
                holder.validity.setText(list.get(position).getProduct().getValidity());
            }else {
                holder.scrapType.setText(list.get(position).getScrap_type().getScrap_type_name());
                holder.color.setText(list.get(position).getScrap_type_color().getColor_name());
                holder.requestDate.setText(list.get(position).getRequested_on());
                holder.quantity.setText(list.get(position).getQuantity() +" "+ list.get(position).getQuantity_unit().getUnit_name());
                holder.validity.setVisibility(View.GONE);
                holder.validityView.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void update(ArrayList<OrderStatusRequestDataList> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    public class ViewOrder extends RecyclerView.ViewHolder {
        TextView scrapType,color,requestDate,quantity,validity,validityView;
        CardView requestCard;
        public ViewOrder(@NonNull View itemView) {
            super(itemView);
            scrapType = itemView.findViewById(R.id.scrapType);
            color = itemView.findViewById(R.id.colorName);
            requestDate =itemView.findViewById(R.id.requestOnDate);
            quantity = itemView.findViewById(R.id.quantity);
            validity = itemView.findViewById(R.id.validity);
            requestCard = itemView.findViewById(R.id.requestCard);
            validityView = itemView.findViewById(R.id.validityView);

            requestCard.setOnClickListener(view -> {
                Intent intent = new Intent(context, OrderDetailActivity.class);
                intent.putExtra("id",String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.putExtra("type","request");
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });

        }
    }
}
