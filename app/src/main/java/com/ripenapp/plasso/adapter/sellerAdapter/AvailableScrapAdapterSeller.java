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
import com.ripenapp.plasso.activity.sellerActivity.SellerItemDetailsActivity;
import com.ripenapp.plasso.databinding.SellerAvailableCardBinding;
import com.ripenapp.plasso.modelClass.sellerHome.BuyerRequestData;

import java.util.ArrayList;

public class AvailableScrapAdapterSeller extends RecyclerView.Adapter<AvailableScrapAdapterSeller.ScrapSellerClass> {
    private Context context;
    private ArrayList<BuyerRequestData> productList;
    private String type = "";


    public AvailableScrapAdapterSeller(Context context, ArrayList<BuyerRequestData> productList, String type) {
        this.context = context;
        this.productList = productList;
        this.type = type;
    }

    @NonNull
    @Override
    public AvailableScrapAdapterSeller.ScrapSellerClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.seller_available_card, parent, false);
        return new ScrapSellerClass(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AvailableScrapAdapterSeller.ScrapSellerClass holder, int position) {
        holder.binding.setData(productList.get(position));
    }

    @Override
    public int getItemCount() {
        if (type.equals("Home") && productList.size() > 4) {
            return 4;
        } else {
            return productList.size();
        }
    }

    public void notifyAdapter(ArrayList<BuyerRequestData> list) {
        this.productList = list;
        notifyDataSetChanged();
    }

    public void update(ArrayList<BuyerRequestData> sellerProductList) {
        productList = sellerProductList;
        notifyDataSetChanged();

    }

    public class ScrapSellerClass extends RecyclerView.ViewHolder {
        SellerAvailableCardBinding binding;

        public ScrapSellerClass(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idAvailableCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, SellerItemDetailsActivity.class);
                    intent.putExtra("id", String.valueOf(productList.get(getAdapterPosition()).getId()));
                    intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    context.startActivity(intent);
                }
            });
        }
    }
}
