package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.jsibbold.zoomage.ZoomageView;
import java.util.ArrayList;
import java.util.List;

import static android.os.Build.VERSION_CODES.R;

public class ViewPagerImage extends PagerAdapter {
    private Context context;
    private List<String> list;

    public ViewPagerImage(ArrayList<String> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        ZoomageView imageView = new ZoomageView(context);
        imageView.setDoubleTapToZoom(true);

        Glide.with(context).load(list.get(position)).into(imageView);
        ((ViewPager) container).addView(imageView, 0);
        return imageView;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == ((ZoomageView) object);
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        ((ViewPager) container).removeView((View) object);
    }
}
