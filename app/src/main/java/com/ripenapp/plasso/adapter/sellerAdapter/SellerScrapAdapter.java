package com.ripenapp.plasso.adapter.sellerAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.sellerActivity.SellerStatusDetailsActivity;
import com.ripenapp.plasso.databinding.RequestStatusViewBinding;
import com.ripenapp.plasso.databinding.SellerRequestAdapterViewBinding;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListData;

import java.util.ArrayList;
import java.util.List;

public class SellerScrapAdapter extends RecyclerView.Adapter<SellerScrapAdapter.ViewAvailable> {
    private Context context;
    private String type = "";
    private ArrayList<SellerRequestListData> list;

    public SellerScrapAdapter(Context context, String status, ArrayList<SellerRequestListData> lists) {
        this.context = context;
        this.list = lists;
        this.type = status;
    }

    @NonNull
    @Override
    public ViewAvailable onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.request_status_view, parent, false);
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

    public void update(ArrayList<SellerRequestListData> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    public class ViewAvailable extends RecyclerView.ViewHolder {
        RequestStatusViewBinding binding;

        public ViewAvailable(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idSuperLayout.setOnClickListener(view -> {
                Intent intent = new Intent(context, SellerStatusDetailsActivity.class);
                intent.putExtra("id", String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.putExtra("type", type);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });
        }
    }
}
