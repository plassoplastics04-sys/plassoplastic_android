package com.ripenapp.plasso.activity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.GetStartedAdapter;
import com.ripenapp.plasso.databinding.ActivityGetStartedBinding;

import java.util.ArrayList;
import java.util.List;

public class GetStartedActivity extends BaseActivity implements View.OnClickListener {
    ActivityGetStartedBinding binding;
    private List<String> imageList = new ArrayList();
    private Handler handler;
    private int count;
    private GetStartedAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
         binding = DataBindingUtil.setContentView(this,R.layout.activity_get_started);
         setListener();
    }

    private void setListener() {
        imageList.add("https://i1.wp.com/biofriendlyplanet.com/wp-content/uploads/2019/08/Why-you-should-recycle-scrap-metal.jpg?fit=680%2C377&ssl=1");
        imageList.add("https://c8.alamy.com/comp/2BTFMM3/scrap-metal-pile-junk-yard-waste-for-recycling-environment-2BTFMM3.jpg");
        imageList.add("https://thumbs.dreamstime.com/z/metal-scrap-recycle-ecological-factory-environment-13974123.jpg");

        adapter = new GetStartedAdapter(this, imageList);
        binding.viewPager.setAdapter(adapter);

       /* handler = new Handler();
        count = 0;
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (count == imageList.size() - 1) {
                    count = 0;
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_red)).into(binding.red);
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.blue);
                }
                else {
                    count++;
                    if (count==0) {
                        Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_red)).into(binding.red);
                        Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.blue);
                    }else if (count==1) {
                        Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.red);
                        Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_red)).into(binding.blue);
                    }else {
                        Glide.with(getApplicationContext()).load(getDrawable(R.drawable.round_blue)).into(binding.red);
                        Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.blue);
                    }
                }
                binding.viewPager.setCurrentItem(count, true);
                handler.postDelayed(this, 3000);
            }
        }, 3000);*/

        binding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                if (position==0) {
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_red)).into(binding.red);
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.blue);
                }else if (position==1) {
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.red);
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_red)).into(binding.blue);
                }else {
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.round_blue)).into(binding.red);
                    Glide.with(getApplicationContext()).load(getDrawable(R.drawable.half_light_blue)).into(binding.blue);
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        binding.viewPager.setPageTransformer(false, new ViewPager.PageTransformer() {
            @Override
            public void transformPage(@NonNull View page, float position) {
                page.setRotationY(position * -90);
            }
        });

        binding.getStartedButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.getStartedButton:
                Intent intent = new Intent(this, SelectUserActivity.class);
                startActivity(intent);
                break;
        }
    }
}