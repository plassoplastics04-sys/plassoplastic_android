package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ImagesActivity;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseImage;

import java.util.ArrayList;
import java.util.List;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolderImage> {
    private List<String> imageList;
    private Context context;
    public ImageAdapter(Context context, List<String> imageList) {
        this.context = context;
        this.imageList = imageList;
    }

    @NonNull
    @Override
    public ViewHolderImage onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.image_card,parent,false);
        return new ViewHolderImage(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderImage holder, int position) {
        if (imageList.size()>0){
            Glide.with(context).load(imageList.get(position)).into(holder.itemImage);
        }

        holder.itemImage.setOnClickListener(v -> {
            ArrayList<String> list = new ArrayList<String>(imageList);
            Intent intent = new Intent(context, ImagesActivity.class);
            intent.putStringArrayListExtra("list",list);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return imageList.size();
    }

    public class ViewHolderImage extends RecyclerView.ViewHolder {
        ImageView itemImage;
        public ViewHolderImage(@NonNull View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.imageView);
        }
    }
}