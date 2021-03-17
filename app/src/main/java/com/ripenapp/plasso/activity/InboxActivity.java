package com.ripenapp.plasso.activity;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.InboxAdapter;
import com.ripenapp.plasso.databinding.ActivityInboxBinding;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxData;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxWrapper;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseData;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class InboxActivity extends BaseActivity {
    ActivityInboxBinding binding;
    private Context context;
    private InboxAdapter adapter;
    private List<BuyerInboxData> buyerList = new ArrayList<>();
    private List<InboxResponseData> sellerList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_inbox);
        binding.shimmerViewContainer.startShimmer();
        context = InboxActivity.this;
    }

    @Override
    protected void onStart() {
        super.onStart();
        setData();
    }

    private void setData() {
        binding.backButton.setOnClickListener(view -> onBackPressed());

        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
            getSellerInbox();
        else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
            getBuyerInbox();

    }

    private void getBuyerInbox() {
        new APIUtility().buyerInbox(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<BuyerInboxWrapper>() {
            @Override
            public void onReceiveResponse(BuyerInboxWrapper response) {
                binding.shimmerViewContainer.stopShimmer();
                binding.shimmerViewContainer.setVisibility(View.GONE);
                if (response!=null && response.getStatus()==200)
                {
                    buyerList.clear();
                    if (response.getData().size()>0) {
                        buyerList.addAll(response.getData());
                        binding.inboxRecycler.setVisibility(View.VISIBLE);
                        adapter = new InboxAdapter(context, buyerList, sellerList);
                        binding.inboxRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.inboxRecycler.setAdapter(adapter);
                    }else {
                        binding.inboxRecycler.setVisibility(View.GONE);
                        binding.noDataLayout.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onStatusFailed(BuyerInboxWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getSellerInbox() {
        new APIUtility().sellerInbox(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<InboxResponseWrapper>() {
            @Override
            public void onReceiveResponse(InboxResponseWrapper response) {
                binding.shimmerViewContainer.stopShimmer();
                binding.shimmerViewContainer.setVisibility(View.GONE);
                if (response!=null && response.getStatus()==200)
                {
                    sellerList.clear();
                    if (response.getData().size()>0) {
                        sellerList.addAll(response.getData());
                        binding.inboxRecycler.setVisibility(View.VISIBLE);
                        adapter = new InboxAdapter(context, buyerList, sellerList);
                        binding.inboxRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.inboxRecycler.setAdapter(adapter);
                    }else {
                        binding.inboxRecycler.setVisibility(View.GONE);
                        binding.noDataLayout.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onStatusFailed(InboxResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
}