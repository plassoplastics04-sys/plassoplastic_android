package com.ripenapp.plasso.activity.commonActivity;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.LoginActivity;
import com.ripenapp.plasso.databinding.ActivitySelectUserBinding;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;

public class SelectUserActivity extends BaseActivity implements View.OnClickListener {
    ActivitySelectUserBinding binding;
    private boolean clicked;
    private static int business_type = 0;

    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_select_user);
        setListener();
    }

    private void setListener() {
        binding.continueButton.setOnClickListener(this);
        binding.buyerLayout.setOnClickListener(this);
        binding.sellerLayout.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.continueButton:
                if (clicked) {
                    Preferences.setIntegerPreference(this, "business_type", business_type);
                    CommonUtils.startAnActivity(this, LoginActivity.class);
                } else
                    CommonUtils.alert(this, getString(R.string.select_user_type));
                break;

            case R.id.buyerLayout:
                clicked = true;
                business_type = 1;
                Preferences.setStringPreference(this, PrefEntity.LOGIN_AS, "2");

                binding.buyer.setImageResource(R.mipmap.buyer_selected);
                binding.buyerTick.setVisibility(View.VISIBLE);
//                binding.buyerText.setTextColor(ContextCompat.getColor(this, R.color.colorPrimary));
                binding.buyerTick.setImageResource(R.mipmap.green_tick);
                binding.continueButton.setBackgroundResource(R.drawable.button_color);
                binding.seller.setImageResource(R.mipmap.seller_unselected);
                binding.sellerTick.setVisibility(View.INVISIBLE);
                binding.sellerText.setTextColor(ContextCompat.getColor(this, R.color.buttonGrayColor));
                break;

            case R.id.sellerLayout:
                clicked = true;
                business_type = 2;
                Preferences.setStringPreference(this, PrefEntity.LOGIN_AS, "1");
                binding.seller.setImageResource(R.mipmap.seller_selected);
                binding.sellerTick.setVisibility(View.VISIBLE);
                binding.sellerTick.setImageResource(R.mipmap.green_tick);
//                binding.sellerText.setTextColor(ContextCompat.getColor(this, R.color.colorPrimary));
                binding.continueButton.setBackgroundResource(R.drawable.button_color);
                binding.buyer.setImageResource(R.mipmap.buyer_unselected);
                binding.buyerTick.setVisibility(View.INVISIBLE);
                binding.buyerText.setTextColor(ContextCompat.getColor(this, R.color.buttonGrayColor));
                break;
        }
    }
}