package com.ripenapp.plasso.activity.commonActivity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.GetStartedActivity;
import com.ripenapp.plasso.activity.sellerActivity.SellerDashboardActivity;
import com.ripenapp.plasso.modelClass.appVersion.VersionRequest;
import com.ripenapp.plasso.modelClass.appVersion.VersionResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.Constant;
import com.ripenapp.plasso.utils.InternetConnected;

public class SplashActivity extends BaseActivity implements InternetConnected.NetworkChangeCallback{
    private String loginAs="";
    private InternetConnected internetConnected;
    private String packageName="com.ripenapp.plasso";
    private Context context;
    PackageManager packageManager ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        internetConnected=new InternetConnected(this);
        setContentView(R.layout.activity_splash);
        packageManager = getPackageManager();

        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
        context = SplashActivity.this;
    }

    private String getAppVersion1() {
        try {
            // Get package info
            PackageInfo packageInfo = packageManager.getPackageInfo(getPackageName(), 0);

            // Get version name and version code
            String versionName = packageInfo.versionName;
            int versionCode = packageInfo.versionCode;

            return versionName;
            // Display version name and version code

        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }

    }


    private void startTimer() {

//        int a = 100/0;
//        Log.e("TAG", "startTimer: "+a );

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

    @Override
    public void onNetworkChanged(boolean status) {
        if(status){
            getAppVersion();
        }else {
            CommonUtils.alert(this,getString(R.string.no_internet));
        }
    }

    private void getAppVersion() {

        new APIUtility().appVersion(this, false,new APIUtility.APIResponseListener<VersionResponseWrapper>() {
            @Override
            public void onReceiveResponse(VersionResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {

                    // For Dev
                    //startTimer();

                    if (response.getData().getApp_version().equals(getAppVersion1()))
                        startTimer();
                    else
                    {
                        Intent intent;
                        try {
                            intent =new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + packageName));
                        } catch (android.content.ActivityNotFoundException anfe) {
                            intent =new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + packageName));                        }
                        CommonUtils.showDialog(context, getString(R.string.update_application),intent);
                    }
                }else
                    CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onStatusFailed(VersionResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(internetConnected, intentFilter);
    }
}
