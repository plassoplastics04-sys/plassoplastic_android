package com.ripenapp.plasso.adapter.buyerAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.OrderHistoryActivity;
import com.ripenapp.plasso.databinding.AvailableCardBinding;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseDataList;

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
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.available_card, parent, false);
        return new ViewAvailable(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewAvailable holder, int position) {
        if (list.size() > 0) {
            if (list.get(position).getProduct() != null) {
                if (list.get(position).getProduct().getProduct_images().size() > 0)
                    Glide.with(context).load(list.get(position).getProduct().getProduct_images().get(0).getImage()).placeholder(R.mipmap.placeholder).into(holder.binding.idImageView);
                holder.binding.idScrapType.setText(list.get(position).getProduct().getScrap_type().getScrap_type_name());
                holder.binding.idScrapPrice.setText(list.get(position).getProduct().getPrice());
                holder.binding.idQuantity.setText(list.get(position).getProduct().getQuantity() + " " + list.get(position).getQuantity_unit().getUnit_name());
                holder.binding.idRequestDate.setText(list.get(position).getRequested_on());

                if (list.get(position).getProduct().getValidity() != null)
                    holder.binding.idValidity.setText(context.getString(R.string.valid_till) + " " + list.get(position).getProduct().getValidity());
                else
                    holder.binding.idValidity.setVisibility(View.GONE);
            } else {
                if (list.get(position).getProduct_images() != null)
                    Glide.with(context).load(list.get(position).getProduct_images().get(0).getImage()).placeholder(R.mipmap.placeholder).into(holder.binding.idImageView);
                holder.binding.idScrapType.setText(list.get(position).getScrap_type().getScrap_type_name());
                holder.binding.idScrapPrice.setText(list.get(position).getPrice());
                holder.binding.idQuantity.setText(list.get(position).getQuantity() + " " + list.get(position).getQuantity_unit().getUnit_name());
                holder.binding.idRequestDate.setText(list.get(position).getRequested_on());
                holder.binding.idValidity.setVisibility(View.GONE);
            }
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
        AvailableCardBinding binding;

        public ViewAvailable(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idSuperLayout.setOnClickListener(view -> {
                Intent intent = new Intent(context, OrderHistoryActivity.class);
                intent.putExtra("id", String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });
        }
    }
}
