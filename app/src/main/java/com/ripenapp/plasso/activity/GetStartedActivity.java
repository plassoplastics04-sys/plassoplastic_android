package com.ripenapp.plasso.activity;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.GetStartedAdapter;
import com.ripenapp.plasso.databinding.ActivityGetStartedBinding;
import com.ripenapp.plasso.modelClass.OnboardingClass;

import java.util.ArrayList;
import java.util.List;

public class GetStartedActivity extends BaseActivity implements View.OnClickListener {
    ActivityGetStartedBinding binding;
    private List<OnboardingClass> list = new ArrayList();
    private GetStartedAdapter adapter;
    private Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
         binding = DataBindingUtil.setContentView(this,R.layout.activity_get_started);
         setListener();
    }

    private void setListener() {
        list.add(new OnboardingClass(getString(R.string.create_account),getString(R.string.create_account_message),R.mipmap.create));
        list.add(new OnboardingClass(getString(R.string.place_request),getString(R.string.request_message),R.mipmap.place_request));
        list.add(new OnboardingClass(getString(R.string.get_support),getString(R.string.get_support_message),R.mipmap.get_support));
        list.add(new OnboardingClass(getString(R.string.get_update),getString(R.string.update_message),R.mipmap.get_updates));
        list.add(new OnboardingClass(getString(R.string.earn_reward),getString(R.string.earn_reward_message),R.mipmap.earn_rewards));

        binding.viewPager.setPageMargin(50);
        adapter = new GetStartedAdapter(this, list);
        binding.viewPager.setAdapter(adapter);
        binding.pageIndicator.setViewPager(binding.viewPager);

        binding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        binding.skip.setOnClickListener(this);
        binding.next.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.skip:
                intent = new Intent(this, SelectUserActivity.class);
                startActivity(intent);
                break;
            case R.id.next:
                if (binding.viewPager.getCurrentItem() < list.size() - 1) {
                    binding.viewPager.setCurrentItem(binding.viewPager.getCurrentItem() + 1, true);
                } else {
                    intent = new Intent(GetStartedActivity.this, SelectUserActivity.class);
                    startActivity(intent);
                }
                break;
        }
    }
}