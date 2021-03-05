package com.ripenapp.plasso.adapter;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ImagesActivity;
import com.ripenapp.plasso.activity.VideoActivity;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;

import java.io.File;
import java.util.HashMap;
import java.util.List;

public class ViewPagerAdapter extends PagerAdapter{
    private List<BuyerHomeResponseBanner> list;
    private Context context;
    private String type ="";

    public ViewPagerAdapter(Context context, List<BuyerHomeResponseBanner> list, String type) {
        this.context = context;
        this.list = list;
        this.type = type;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.banner_card,container,false);
        ImageView imageView = itemView.findViewById(R.id.imageView);
        ImageView play = itemView.findViewById(R.id.playButton);
        TextView add = itemView.findViewById(R.id.addButton);

        if (type.equals("banner"))
            add.setVisibility(View.VISIBLE);
        else
            add.setVisibility(View.GONE);

        if (list.get(position) != null) {
            Glide.with(context).load(list.get(position).getFile()).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
            if (list.get(position).getFile_type()==2) {
                play.setVisibility(View.VISIBLE);
            }
            else {
                play.setVisibility(View.GONE);
            }

            imageView.setOnClickListener(view -> {
                Intent intent;
                if (list.get(position).getFile_type() == 1){
                    intent = new Intent(context, ImagesActivity.class);
                    intent.putExtra("image",list.get(position).getFile());
                    context.startActivity(intent);
                }else if (list.get(position).getFile_type()==2)
                {
                    intent = new Intent(context, VideoActivity.class);
                    intent.putExtra("video",list.get(position).getFile());
                    context.startActivity(intent);
                }
            });
        }
        container.addView(itemView);
        return itemView;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
