package com.ripenapp.plasso.adapter.buyerAdapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.OngoingOrderDetailsActivity;
import com.ripenapp.plasso.activity.buyerActivity.OrderDetailActivity;
import com.ripenapp.plasso.databinding.AvailableCardBinding;
import com.ripenapp.plasso.databinding.OngoingAvaliableCardBinding;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseProduct;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;

import java.util.List;

public class OngoingOrderAdapter extends RecyclerView.Adapter<OngoingOrderAdapter.ViewAvailable> {
    private Context context;
    private List<OrderStatusRequestDataList> list;
    private String type;

    public OngoingOrderAdapter(Context context, List<OrderStatusRequestDataList> list,String type) {
        this.context = context;
        this.list = list;
        this.type = type;
    }

    @NonNull
    @Override
    public ViewAvailable onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.available_card, parent, false);
        return new ViewAvailable(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewAvailable holder, int position) {
        holder.binding.setData(list.get(position));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void update(List<OrderStatusRequestDataList> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    public class ViewAvailable extends RecyclerView.ViewHolder {
        private AvailableCardBinding binding;

        public ViewAvailable(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);

            binding.idSuperLayout.setOnClickListener(view -> {
                Intent intent = new Intent(context, OngoingOrderDetailsActivity.class);
                intent.putExtra("id", String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.putExtra("type",type);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });
        }
    }
}
