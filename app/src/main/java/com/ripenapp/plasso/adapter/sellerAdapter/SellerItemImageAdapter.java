package com.ripenapp.plasso.adapter.sellerAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.FullImageActivity;
import com.ripenapp.plasso.databinding.ImageCardBinding;
import com.ripenapp.plasso.databinding.SellerItemAdapterViewBinding;

import java.util.ArrayList;

public class SellerItemImageAdapter extends RecyclerView.Adapter<SellerItemImageAdapter.ImageClass> {
    private Context context;
    private ArrayList<String> orderImagesList;


    public SellerItemImageAdapter(Context context, ArrayList<String> orderImagesList) {
        this.context = context;
        this.orderImagesList = orderImagesList;
    }

    @NonNull
    @Override
    public SellerItemImageAdapter.ImageClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.seller_item_adapter_view, parent, false);
        return new ImageClass(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SellerItemImageAdapter.ImageClass holder, int position) {
        holder.binding.setPosition(position);
        holder.binding.setImage(orderImagesList.get(position));
        holder.binding.setClick(new ClickEvents());
    }

    @Override
    public int getItemCount() {
        return orderImagesList.size();
    }


    public class ImageClass extends RecyclerView.ViewHolder {
        SellerItemAdapterViewBinding binding;

        public ImageClass(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idRemove.setVisibility(View.GONE);
        }
    }

    public class ClickEvents {
        public void imageCLick(Integer position) {
            Intent intent = new Intent(context, FullImageActivity.class);
            intent.putStringArrayListExtra("list", orderImagesList);
            intent.putExtra("position", position);
            context.startActivity(intent);
        }
    }
}
