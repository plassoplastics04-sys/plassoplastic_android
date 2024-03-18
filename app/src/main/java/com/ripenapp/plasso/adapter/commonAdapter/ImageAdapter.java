package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.content.Intent;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.jaiselrahman.filepicker.model.MediaFile;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.FullImageActivity;
import com.ripenapp.plasso.databinding.ImageCardBinding;

import java.util.ArrayList;
import java.util.List;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolderImage> {
    private List<String> imageList;
    private Context context;
    private ArrayList<MediaFile> docList;
    private boolean check;

    public ImageAdapter(Context context, List<String> imageList,ArrayList<MediaFile>docList,boolean check) {
        this.context = context;
        this.imageList = imageList;
        this.docList = docList;
        this.check = check;

    }

    @NonNull
    @Override
    public ViewHolderImage onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.image_card,parent,false);
        return new ViewHolderImage(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderImage holder, int position) {
        if(check)
        {
            holder.binding.idRemove.setVisibility(View.GONE);
        }
        if (imageList.size()>0){
            Glide.with(context).load(imageList.get(position)).into(holder.binding.imageView);
        }

        holder.binding.imageView.setOnClickListener(v -> {
            ArrayList<String> list = new ArrayList<String>(imageList);
            Intent intent = new Intent(context, FullImageActivity.class);
            intent.putStringArrayListExtra("list",list);
            context.startActivity(intent);
            int i = 0;

        });
    }

    @Override
    public int getItemCount() {
        return imageList.size();
    }

    public class ViewHolderImage extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageCardBinding binding;
        public ViewHolderImage(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
            binding.idRemove.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if(view == binding.idRemove)
            {
                imageList.remove(getAdapterPosition());
//                docList.remove(getAdapterPosition());
                notifyDataSetChanged();
            }


        }
    }
    }