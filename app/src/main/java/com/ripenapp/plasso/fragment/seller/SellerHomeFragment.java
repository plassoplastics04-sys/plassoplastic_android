package com.ripenapp.plasso.fragment.seller;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.SelectUserActivity;
import com.ripenapp.plasso.activity.ViewAllActivity;
import com.ripenapp.plasso.adapter.AvailableScrapAdapter;
import com.ripenapp.plasso.adapter.RatingAdapter;
import com.ripenapp.plasso.adapter.RatingSellerAdapter;
import com.ripenapp.plasso.adapter.ViewPagerAdapter;
import com.ripenapp.plasso.databinding.FragmentBuyerHomeBinding;
import com.ripenapp.plasso.databinding.FragmentSellerHomeBinding;
import com.ripenapp.plasso.modelClass.accountStatus.StatusResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseProduct;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.modelClass.sellerHome.SellerHomeResponseWrapper;
import com.ripenapp.plasso.modelClass.tryAgain.TryAgainResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class SellerHomeFragment extends Fragment implements View.OnClickListener {
    FragmentSellerHomeBinding binding;
    private static final String TAG = "BuyerHomeFragment";
    private Handler handler;
    private int count,count1;
    private String lat="",lon="",address="";
    private LoginResponseData loginResponseData = new LoginResponseData();
    private ViewPagerAdapter viewPagerAdapter;
    private Context context;
    private RatingSellerAdapter ratingAdapter;
    private String tryAgain="";
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_home, container, false));
        context = getActivity();
        binding.shimmerViewContainer.startShimmer();
        return binding.getRoot();
    }

    @Override
    public void onStart() {
        super.onStart();
        setData();
    }

    private void setData() {
        checkAccountStatusAPI();
        loginResponseData = new Gson().fromJson(Preferences.getStringPreference(context, PrefEntity.RESPONSE),LoginResponseData.class);
        binding.userName.setText("Hi "+loginResponseData.getName()+",");

        binding.logOutButton.setOnClickListener(this);
        binding.notificationButton.setOnClickListener(this);
    }

    private void checkAccountStatusAPI() {
        new APIUtility().sellerAccountStatus(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<StatusResponseWrapper>() {
            @Override
            public void onReceiveResponse(StatusResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (response.getData().getIs_verified()==1)
                    {
                        if (isAdded()){
                            getActivity().findViewById(R.id.layoutBottom).setVisibility(View.VISIBLE);
                            getActivity().findViewById(R.id.requestImage).setVisibility(View.VISIBLE);
                            binding.homeVerified.setVisibility(View.VISIBLE);
                            binding.homeUnverified.setVisibility(View.GONE);
                            getHomeDataAPI();
                        }
                    }
                    else if (response.getData().getIs_verified()==0){
                        if (isAdded()){
                            getActivity().findViewById(R.id.layoutBottom).setVisibility(View.GONE);
                            getActivity().findViewById(R.id.requestImage).setVisibility(View.GONE);
                            binding.homeVerified.setVisibility(View.GONE);
                            binding.homeUnverified.setVisibility(View.VISIBLE);
                            binding.shimmerViewContainer.stopShimmer();
                            binding.shimmerViewContainer.setVisibility(View.GONE);
                            tryAgain = "logout";
                        }
                    }
                    else if (response.getData().getIs_verified()==2) {
                        if (isAdded()){
                            getActivity().findViewById(R.id.layoutBottom).setVisibility(View.GONE);
                            getActivity().findViewById(R.id.requestImage).setVisibility(View.GONE);
                            binding.homeVerified.setVisibility(View.GONE);
                            binding.homeUnverified.setVisibility(View.VISIBLE);
                            binding.shimmerViewContainer.stopShimmer();
                            binding.shimmerViewContainer.setVisibility(View.GONE);
                            binding.unverifyHeading.setText("Your account is rejected by admin");
                            binding.message.setText(response.getData().getMessage());
                            binding.logOutButton.setText(R.string.try_again);
                            tryAgain = "try";
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(StatusResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getHomeDataAPI() {
        new APIUtility().sellerHome(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<SellerHomeResponseWrapper>() {
            @Override
            public void onReceiveResponse(SellerHomeResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
                    if (response.getData().getBanner().size()>0) {
                        binding.bannerViewpager.setVisibility(View.VISIBLE);
                        binding.indicatorBanner.setVisibility(View.VISIBLE);
                        setBanner(response.getData().getBanner(), "banner");
                    }else {
                        binding.bannerViewpager.setVisibility(View.GONE);
                        binding.indicatorBanner.setVisibility(View.GONE);
                    }

                    if (response.getData().getAdvertisement().size()>0) {
                        binding.addViewPager.setVisibility(View.VISIBLE);
                        binding.indicatorAdd.setVisibility(View.VISIBLE);
                        setBanner(response.getData().getAdvertisement(), "add");
                    }else {
                        binding.addViewPager.setVisibility(View.GONE);
                        binding.indicatorAdd.setVisibility(View.GONE);
                    }
                    if (response.getData().getRating().size()>0)
                    {
                        binding.ratingLayout.setVisibility(View.VISIBLE);
                        ratingAdapter = new RatingSellerAdapter(context,response.getData().getRating());
                        binding.ratingRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.ratingRecycler.setAdapter(ratingAdapter);
                    }else
                        binding.ratingLayout.setVisibility(View.GONE);
                }
            }

            @Override
            public void onStatusFailed(SellerHomeResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setBanner(List<BuyerHomeResponseBanner> list, String type) {
        if (type.equals("banner")) {
            viewPagerAdapter = new ViewPagerAdapter(context, list, type);
            binding.bannerViewpager.setAdapter(viewPagerAdapter);
            binding.bannerViewpager.setPageMargin(40);
            handler = new Handler();
            count = 0;
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (count == list.size() - 1)
                        count = 0;
                    else
                        count++;
                    binding.bannerViewpager.setCurrentItem(count, true);
                    handler.postDelayed(this, 5000);
                }
            }, 5000);
        }else if (type.equals("add")){
            viewPagerAdapter = new ViewPagerAdapter(context, list, type);
            binding.addViewPager.setAdapter(viewPagerAdapter);
            binding.addViewPager.setPageMargin(40);

            handler = new Handler();
            count1 = 0;
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (count1 == list.size() - 1)
                        count1 = 0;
                    else
                        count1++;
                    binding.addViewPager.setCurrentItem(count1, true);
                    handler.postDelayed(this, 4000);
                }
            }, 4000);
        }
    }
    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.logOutButton:
                if (tryAgain.equals("logout"))
                    CommonUtils.logout(context);
                else if (tryAgain.equals("try"))
                    getTryAgainAPI();
                break;
            case R.id.notificationButton:
                CommonUtils.alert(context,"Under Development");
                break;
        }
    }

    private void getTryAgainAPI() {
        new APIUtility().sellerTryAgain(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<TryAgainResponseWrapper>() {
            @Override
            public void onReceiveResponse(TryAgainResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {
                    Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                    Preferences.removeAllPreference(context);
                    Preferences.removePreference(context, PrefEntity.IS_LOGIN);
                    Intent intent = new Intent(context, SelectUserActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    context.startActivity(intent);
                }
            }

            @Override
            public void onStatusFailed(TryAgainResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
}