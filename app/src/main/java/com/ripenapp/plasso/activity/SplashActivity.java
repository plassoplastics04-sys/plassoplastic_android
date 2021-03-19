package com.ripenapp.plasso.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.Toast;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.Constant;

import java.text.DecimalFormat;
import java.util.Map;

import static android.view.animation.Animation.ABSOLUTE;

public class SplashActivity extends BaseActivity {
    private String loginAs="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      //  getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);
        startTimer();
    }

    private void startTimer() {
        loginAs = Preferences.getStringPreference(this,PrefEntity.LOGIN_AS);

        new Handler().postDelayed(() -> {
            if (Preferences.getStringPreference(SplashActivity.this, PrefEntity.IS_LOGIN).equals("true")) {
                if (loginAs.equals("1"))
                    startActivity(new Intent(SplashActivity.this, SellerDashboardActivity.class));
                else if (loginAs.equals("2"))
                    startActivity(new Intent(SplashActivity.this, BuyerDashboardActivity.class));
            } else {
                startActivity(new Intent(SplashActivity.this, GetStartedActivity.class));
            }
            finish();
        }, Constant.SPLASH_TIMER_TIMEOUT_LIMIT);
    }
}