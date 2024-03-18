package com.ripenapp.plasso.adapter.buyerAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.request.target.ThumbnailImageViewTarget;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.OrderDetailActivity;
import com.ripenapp.plasso.databinding.AvailableCardBinding;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;

import java.util.ArrayList;
import java.util.List;

public class OrderRequestAdapter extends RecyclerView.Adapter<OrderRequestAdapter.ViewOrder> {
    private Context context;
    private List<OrderStatusRequestDataList> list;

    public OrderRequestAdapter(Context context, ArrayList<OrderStatusRequestDataList> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewOrder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.available_card, parent, false);
        return new ViewOrder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewOrder holder, int position) {

        holder.binding.setData(list.get(position));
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
        private AvailableCardBinding binding;

        public ViewOrder(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idSuperLayout.setOnClickListener(view -> {
                Intent intent = new Intent(context, OrderDetailActivity.class);
                intent.putExtra("id", String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.putExtra("type", "request");
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });

        }
    }
}
