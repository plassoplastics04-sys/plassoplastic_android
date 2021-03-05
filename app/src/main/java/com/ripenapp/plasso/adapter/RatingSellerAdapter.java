package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseRate;
import com.ripenapp.plasso.modelClass.sellerHome.SellerHomeRate;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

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
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rating_card,parent,false);
        return new ViewRating(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewRating holder, int position) {
        if (rateList.size()>0)
        {
            if (rateList.get(position).getSeller().getImage()!=null)
                Glide.with(context).load(rateList.get(position).getSeller().getImage()).placeholder(R.mipmap.bitmap).into(holder.imageView);
            holder.name.setText(rateList.get(position).getSeller().getName());
            holder.ratingBar.setRating(Float.parseFloat(rateList.get(position).getRating()));
            holder.review.setText(rateList.get(position).getReview());
        }
    }

    @Override
    public int getItemCount() {
        return rateList.size();
    }

    public class ViewRating extends RecyclerView.ViewHolder {
        CircleImageView imageView;
        TextView name,review;
        RatingBar ratingBar;
        public ViewRating(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.satisfiedImage);
            name = itemView.findViewById(R.id.satisfiedName);
            review = itemView.findViewById(R.id.feedback);
            ratingBar = itemView.findViewById(R.id.ratingbar);
        }
    }
}
