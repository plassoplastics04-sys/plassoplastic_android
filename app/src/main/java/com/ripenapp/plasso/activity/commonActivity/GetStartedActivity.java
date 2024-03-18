package com.ripenapp.plasso.activity.commonActivity;

import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.commonAdapter.GetStartedAdapter;
import com.ripenapp.plasso.databinding.ActivityGetStartedBinding;
import com.ripenapp.plasso.modelClass.OnboardingClass;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class GetStartedActivity extends BaseActivity implements View.OnClickListener {
    ActivityGetStartedBinding binding;
    private List<OnboardingClass> list = new ArrayList();
    private GetStartedAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_get_started);
        setListener();
    }

    private void setListener() {
        list.add(new OnboardingClass(getString(R.string.get_started_revolution), "", R.mipmap.revolution));
        list.add(new OnboardingClass(getString(R.string.create_account_buyer), getString(R.string.create_buyer_accout_explain), R.mipmap.seller_account_img));
        list.add(new OnboardingClass(getString(R.string.create_account_seller), getString(R.string.create_seller_accout_explain), R.mipmap.buyer_account_img));
        list.add(new OnboardingClass(getString(R.string.get_support), getString(R.string.get_support_message), R.mipmap.get_support));
        list.add(new OnboardingClass(getString(R.string.get_update), getString(R.string.update_message), R.mipmap.get_update));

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
                if (position == list.size() - 1) {
                    if (position == 0) {

                    }
                    binding.buttonLayout.setVisibility(View.GONE);
                    binding.idGetStartedText.setVisibility(View.VISIBLE);
                } else {
                    binding.buttonLayout.setVisibility(View.VISIBLE);
                    binding.idGetStartedText.setVisibility(View.GONE);
                }

            }
            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        binding.skip.setOnClickListener(this);
        binding.next.setOnClickListener(this);
        binding.idGetStartedText.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.skip:
            case R.id.idGetStartedText:
                CommonUtils.startAnActivity(mContext, SelectUserActivity.class);
                break;
            case R.id.next:
                binding.viewPager.setCurrentItem(binding.viewPager.getCurrentItem() + 1, true);
                break;
        }
    }
}