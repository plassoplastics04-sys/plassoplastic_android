package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.CustomFullImageBinding;

import java.util.ArrayList;

public class FullImageAdapter extends RecyclerView.Adapter<FullImageAdapter.ViewHolder> {
    private final ArrayList<String> list;
    private Context context;
    private String pos;

    public FullImageAdapter(ArrayList<String> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public FullImageAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_full_image, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FullImageAdapter.ViewHolder holder, int position) {
        holder.binding.setData(list.get(position));
        Glide.with(holder.itemView).load(list.get(position)).placeholder(R.mipmap.placeholder).into(holder.binding.idImage);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder  {
        private CustomFullImageBinding binding;
        Context context;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
        }

    }

}
