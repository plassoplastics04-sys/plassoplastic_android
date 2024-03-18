package com.ripenapp.plasso.adapter.sellerAdapter;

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
import com.ripenapp.plasso.activity.sellerActivity.SellerStatusDetailsActivity;
import com.ripenapp.plasso.databinding.RequestStatusViewBinding;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListData;

import java.util.ArrayList;

public class SellerRequestAdapter extends RecyclerView.Adapter<SellerRequestAdapter.SellerRequest> {
    private Context context;
    private ArrayList<SellerRequestListData> list;
    private Integer requestType;

    public SellerRequestAdapter(Context context, ArrayList<SellerRequestListData> list,Integer requestType) {
        this.context = context;
        this.list = list;
        this.requestType = requestType;
    }

    @NonNull
    @Override
    public SellerRequestAdapter.SellerRequest onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.request_status_view, parent, false);
        return new SellerRequest(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SellerRequestAdapter.SellerRequest holder, int position) {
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

    public class SellerRequest extends RecyclerView.ViewHolder {
        RequestStatusViewBinding binding;

        public SellerRequest(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idSuperLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    context = v.getContext();
                    Intent intent = new Intent(context, SellerStatusDetailsActivity.class);
                    intent.putExtra("id", list.get(getAdapterPosition()).getId().toString());
                    intent.putExtra("type", "status");
                    intent.putExtra("requestType",requestType);
                    intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    context.startActivity(intent);
                }
            });
        }
    }
}
