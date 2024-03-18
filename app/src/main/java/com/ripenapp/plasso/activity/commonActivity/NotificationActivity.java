package com.ripenapp.plasso.activity.commonActivity;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.adapter.commonAdapter.NotificationDateAdapter;
import com.ripenapp.plasso.databinding.ActivityNotificationBinding;
import com.ripenapp.plasso.modelClass.notification.buyer.BuyerNotificationWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class NotificationActivity extends BaseActivity {
    ActivityNotificationBinding binding;
    NotificationDateAdapter adapter;
    private Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_notification);
        context = NotificationActivity.this;
        setData();
        binding.backButton.setOnClickListener(view -> onBackPressed());
    }

    private void setData() {
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
            getBuyerNotification();
        else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
            getSellerNotification();
    }

    private void getSellerNotification() {
        new APIUtility().sellerNotification(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<BuyerNotificationWrapper>() {
            @Override
            public void onReceiveResponse(BuyerNotificationWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if(response.getData().getNotification().size()>0) {
                        binding.notificationDateRecycler.setVisibility(View.VISIBLE);
                        binding.noDataLayout.setVisibility(View.GONE);
                        adapter = new NotificationDateAdapter(context, response.getData().getNotification());
                        binding.notificationDateRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.notificationDateRecycler.setAdapter(adapter);
                    }else{
                        binding.notificationDateRecycler.setVisibility(View.GONE);
                        binding.noDataLayout.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onStatusFailed(BuyerNotificationWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getBuyerNotification() {
        new APIUtility().buyerNotification(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<BuyerNotificationWrapper>() {
            @Override
            public void onReceiveResponse(BuyerNotificationWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (response.getData().getNotification().size()>0) {
                        binding.notificationDateRecycler.setVisibility(View.VISIBLE);
                        binding.noDataLayout.setVisibility(View.GONE);
                        adapter = new NotificationDateAdapter(context, response.getData().getNotification());
                        binding.notificationDateRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.notificationDateRecycler.setAdapter(adapter);
                    }else{
                        binding.notificationDateRecycler.setVisibility(View.GONE);
                        binding.noDataLayout.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onStatusFailed(BuyerNotificationWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
}