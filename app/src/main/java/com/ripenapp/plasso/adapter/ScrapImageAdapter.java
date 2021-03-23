package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ImagesActivity;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeImage;

import java.util.ArrayList;
import java.util.List;

public class ScrapImageAdapter extends RecyclerView.Adapter<ScrapImageAdapter.ViewImage> {
    private Context context;
    private List<ScrapTypeImage> list;
    public ScrapImageAdapter(Context context, List<ScrapTypeImage> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewImage onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.scrap_image_card,parent,false);
        return new ViewImage(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewImage holder, int position) {
        if (list.get(position).getImage()!=null)
            Glide.with(context).load(list.get(position).getImage()).placeholder(R.mipmap.placeholder).into(holder.imageView);

        holder.imageView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ImagesActivity.class);
            intent.putExtra("image",list.get(position).getImage());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewImage extends RecyclerView.ViewHolder {
        ImageView imageView;
        public ViewImage(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}
