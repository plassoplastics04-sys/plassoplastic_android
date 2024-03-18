package com.ripenapp.plasso.adapter.sellerAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.RatingCardBinding;
import com.ripenapp.plasso.databinding.SellerRatingCardBinding;
import com.ripenapp.plasso.modelClass.sellerHome.SellerHomeRate;

import java.util.List;

public class RatingSellerAdapter extends RecyclerView.Adapter<RatingSellerAdapter.ViewRating> {
    private Context context;
    private List<SellerHomeRate> rateList;

    public RatingSellerAdapter(Context context, List<SellerHomeRate> rating) {
        this.context = context;
        this.rateList = rating;
    }

    @NonNull
    @Override
    public ViewRating onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.seller_rating_card, parent, false);
        return new ViewRating(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewRating holder, int position) {
        holder.binding.setData(rateList.get(position));
    }

    @Override
    public int getItemCount() {
        return rateList.size();
    }

    public class ViewRating extends RecyclerView.ViewHolder {
        private SellerRatingCardBinding binding;

        public ViewRating(@NonNull View itemView) {
            super(itemView);
            binding = SellerRatingCardBinding.bind(itemView);

        }
    }
}
