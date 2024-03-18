package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.FullImageActivity;
import com.ripenapp.plasso.activity.commonActivity.VideoActivity;
import com.ripenapp.plasso.databinding.BannerCardBinding;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;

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
        BannerCardBinding binding = BannerCardBinding.bind(itemView);

//        if (type.equals("banner"))
//            binding.addButton.setVisibility(View.VISIBLE);
//        else
//            binding.addButton.setVisibility(View.GONE);

        if (list.get(position) != null) {
//            RequestOptions requestOptions = new RequestOptions();
//            requestOptions.isMemoryCacheable();
            String url="http://liweapp.s3.ap-south-1.amazonaws.com/posts/61efc60219200.mp4";
            Glide.with(context)
                    .load(list.get(position).getFile())
                    .apply(RequestOptions.placeholderOf(R.mipmap.image).dontAnimate().error(R.mipmap.image))
                    .into(binding.imageView);
           // Glide.with(context).setDefaultRequestOptions(requestOptions).load(list.get(position).getFile()).placeholder(R.mipmap.image).error(R.mipmap.image).into(imageView);
            if (list.get(position).getFile_type()==2) {
                binding.playButton.setVisibility(View.VISIBLE);
            }
            else {
                binding.playButton.setVisibility(View.GONE);
            }

            binding.imageView.setOnClickListener(view -> {
                Intent intent;
                if (list.get(position).getFile_type() == 1){
                    intent = new Intent(context, FullImageActivity.class);
                    intent.putExtra("image",list.get(position).getFile());
                    context.startActivity(intent);
                }
                else if (list.get(position).getFile_type()==2)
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
