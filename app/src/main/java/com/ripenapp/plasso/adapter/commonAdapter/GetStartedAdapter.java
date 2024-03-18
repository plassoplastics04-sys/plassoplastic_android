package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityGetStartedBinding;
import com.ripenapp.plasso.modelClass.OnboardingClass;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.List;

public class GetStartedAdapter extends PagerAdapter{
    private List<OnboardingClass> list;
    private Context context;

    public GetStartedAdapter(Context context, List<OnboardingClass> list) {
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
        ImageView image = itemView.findViewById(R.id.image);
        TextView heading = itemView.findViewById(R.id.heading);
        TextView message = itemView.findViewById(R.id.message);
        TextView learnMore = itemView.findViewById(R.id.learnMoreButtom);

//        if (position == list.size()-1)
//            learnMore.setVisibility(View.VISIBLE);
//        else
//            learnMore.setVisibility(View.GONE);

        learnMore.setOnClickListener(view -> CommonUtils.alert(context,"Under development"));

        Glide.with(context).load(list.get(position).getImageView()).into(image);
        heading.setText(list.get(position).getHeading());
        message.setText(list.get(position).getMessage());
        container.addView(itemView);
        return itemView;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
