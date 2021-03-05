package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityGetStartedBinding;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;

import java.util.List;

public class GetStartedAdapter extends PagerAdapter{
    private List<String> list;
    private Context context;

    public GetStartedAdapter(Context context, List<String> list) {
        this.context = context;
        this.list = list;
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
        View itemView = LayoutInflater.from(context).inflate(R.layout.onboarding_card,container,false);
        ImageView imageView = itemView.findViewById(R.id.getStartedImage);
        if (list.get(position) != null) {
            Glide.with(context).load(list.get(position)).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
        }
        container.addView(itemView);
        return itemView;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
