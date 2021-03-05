package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivitySelectUserBinding;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;

public class SelectUserActivity extends BaseActivity implements View.OnClickListener {
    ActivitySelectUserBinding binding;
    private boolean clicked;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_select_user);

        setListener();
    }

    private void setListener() {
        binding.continueButton.setOnClickListener(this);
        binding.buyerLayout.setOnClickListener(this);
        binding.sellerLayout.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId())
        {
            case R.id.continueButton:
                if (clicked)
                {
                    Intent intent = new Intent(this,LoginActivity.class);
                    startActivity(intent);
                }else
                    CommonUtils.alert(this,getString(R.string.select_user_type));
                break;

            case R.id.buyerLayout:
                clicked = true;
                Preferences.setStringPreference(this, PrefEntity.LOGIN_AS,"2");
                binding.buyerLayout.setBackgroundResource(R.drawable.round_selected);
                binding.buyerLayout.setElevation(20);
                binding.buyer.setImageResource(R.mipmap.buyer_selected);
                binding.buyerTick.setVisibility(View.VISIBLE);
                binding.buyerTick.setImageResource(R.mipmap.green_tick);
                binding.continueButton.setBackgroundResource(R.drawable.button_color);

                binding.sellerLayout.setBackgroundResource(R.drawable.round_login);
                binding.seller.setImageResource(R.mipmap.seler_unselect);
                binding.sellerLayout.setElevation(0);
                binding.sellerTick.setVisibility(View.INVISIBLE);
                break;

            case R.id.sellerLayout:
                clicked = true;
                Preferences.setStringPreference(this,PrefEntity.LOGIN_AS,"1");
                binding.sellerLayout.setBackgroundResource(R.drawable.round_selected);
                binding.seller.setImageResource(R.mipmap.seler_select);
                binding.sellerLayout.setElevation(20);
                binding.sellerTick.setVisibility(View.VISIBLE);
                binding.sellerTick.setImageResource(R.mipmap.green_tick);
                binding.continueButton.setBackgroundResource(R.drawable.button_color);

                binding.buyerLayout.setBackgroundResource(R.drawable.round_login);
                binding.buyerLayout.setElevation(0);
                binding.buyer.setImageResource(R.mipmap.buyer_unselected);
                binding.buyerTick.setVisibility(View.INVISIBLE);
                break;
        }
    }
}