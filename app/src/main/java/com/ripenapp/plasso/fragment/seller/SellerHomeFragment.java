package com.ripenapp.plasso.fragment.seller;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.app.Activity.RESULT_OK;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.gson.Gson;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.MapActivity;
import com.ripenapp.plasso.activity.commonActivity.NotificationActivity;
import com.ripenapp.plasso.activity.commonActivity.SelectUserActivity;
import com.ripenapp.plasso.activity.sellerActivity.SellerViewAllActivity;
import com.ripenapp.plasso.adapter.sellerAdapter.AvailableScrapAdapterSeller;
import com.ripenapp.plasso.adapter.sellerAdapter.RatingSellerAdapter;
import com.ripenapp.plasso.adapter.commonAdapter.ViewPagerAdapter;
import com.ripenapp.plasso.databinding.FragmentSellerHomeBinding;
import com.ripenapp.plasso.modelClass.buyerHome.request.BuyerHomeRequest;
import com.ripenapp.plasso.modelClass.sellerHome.BuyerRequestData;
import com.ripenapp.plasso.modelClass.updateToken.request.UpdateTokenRequest;
import com.ripenapp.plasso.modelClass.updateToken.response.UpdateTokenResponseWrapper;
import com.ripenapp.plasso.modelClass.accountStatus.StatusResponseWrapper;
import com.ripenapp.plasso.modelClass.adminNumber.NumberResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.modelClass.sellerHome.SellerHomeResponseWrapper;
import com.ripenapp.plasso.modelClass.tryAgain.TryAgainResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.InternetConnected;

import java.util.ArrayList;
import java.util.List;

public class SellerHomeFragment extends Fragment implements View.OnClickListener, InternetConnected.NetworkChangeCallback {
    FragmentSellerHomeBinding binding;
    private static final String TAG = "BuyerHomeFragment";
    private Handler handler;
    private int count;
    private int count1;
    private String lat = "", lon = "", address = "", tryAgain = "";
    private AvailableScrapAdapterSeller availableScrapAdapterSeller;
    private LoginResponseData loginResponseData = new LoginResponseData();
    private ViewPagerAdapter viewPagerAdapter;
    private Context context;
    private RatingSellerAdapter ratingAdapter;
    private InternetConnected internetConnected;
    private ArrayList<BuyerRequestData> sellerProductList = new ArrayList<>();
    private List<BuyerHomeResponseBanner> bannerList = new ArrayList<>();
    private List<BuyerHomeResponseBanner> addList = new ArrayList<>();
    private Runnable runnable;

    private Runnable runnable1 = new Runnable() {
        @Override
        public void run() {
            if (count1 == addList.size() - 1)
                count1 = 0;
            else
                count1++;
            binding.addViewPager.setCurrentItem(count1, true);
            handler.postDelayed(this, 5000);
        }
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        internetConnected = new InternetConnected(this);
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_home, container, false));
        context = getActivity();
        setRunnable();
        binding.shimmerViewContainer.startShimmer();
        return binding.getRoot();
    }

    private void setRunnable() {
        runnable = new Runnable() {
            @Override
            public void run() {
                if (count == bannerList.size() - 1)
                    count = 0;
                else
                    count++;
                binding.bannerViewpager.setCurrentItem(count, true);
                handler.postDelayed(this, 7000);
            }
        };
    }

    @Override
    public void onStart() {
        super.onStart();
        setData();
    }

    @Override
    public void onPause() {
        super.onPause();
        handler = new Handler();
        handler.removeCallbacks(runnable);
        // handler.removeCallbacks(runnable1);
    }

    private void setData() {
        updateToken();
        lat = Preferences.getStringPreference(context, PrefEntity.LAT);
        lon = Preferences.getStringPreference(context, PrefEntity.LNG);
        loginResponseData = new Gson().fromJson(Preferences.getStringPreference(context, PrefEntity.RESPONSE), LoginResponseData.class);
        binding.userName.setText("Hi " + loginResponseData.getName() + ",");
        binding.address.setText(Preferences.getStringPreference(context, PrefEntity.ADDRESS));

        binding.logOutButton.setOnClickListener(this);
        binding.notificationButton.setOnClickListener(this);
        binding.locationLayout.setOnClickListener(this);
        binding.idViewAll.setOnClickListener(this);
    }

    private void updateToken() {
        UpdateTokenRequest request = new UpdateTokenRequest();
        request.setDevice_token(Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN));

        new APIUtility().sellerToken(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<UpdateTokenResponseWrapper>() {
            @Override
            public void onReceiveResponse(UpdateTokenResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {

                } else
                    Log.i("TAG", "onReceiveResponse: " + response.getMessage());
            }

            @Override
            public void onStatusFailed(UpdateTokenResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void checkAccountStatusAPI() {
        new APIUtility().sellerAccountStatus(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<StatusResponseWrapper>() {
            @Override
            public void onReceiveResponse(StatusResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    if (response.getData().getIs_verified() == 1) {
                        if (isAdded()) {
                            Log.e(TAG, "onReceiveResponse: 1" );
                            getActivity().findViewById(R.id.layoutBottom).setVisibility(View.VISIBLE);
                            getActivity().findViewById(R.id.requestImage).setVisibility(View.VISIBLE);
                            binding.homeVerified.setVisibility(View.VISIBLE);
                            binding.homeUnverified.setVisibility(View.GONE);
                            getHomeDataAPI(Preferences.getStringPreference(context, PrefEntity.LAT), Preferences.getStringPreference(context, PrefEntity.LNG));
                        }
                    } else if (response.getData().getIs_verified() == 0) {
                        Log.e(TAG, "onReceiveResponse: 2" );

                        if (isAdded()) {
                            binding.homeVerified.setVisibility(View.GONE);


                            getActivity().findViewById(R.id.layoutBottom).setVisibility(View.GONE);
                            getActivity().findViewById(R.id.requestImage).setVisibility(View.GONE);
                            binding.homeUnverified.setVisibility(View.VISIBLE);
                            binding.shimmerViewContainer.stopShimmer();
                            binding.shimmerViewContainer.setVisibility(View.GONE);
                            tryAgain = "logout";
                        }
                    } else if (response.getData().getIs_verified() == 2) {
                        Log.e(TAG, "onReceiveResponse: 3" );

                        if (isAdded()) {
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
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getHomeDataAPI(String lat, String lng) {
        BuyerHomeRequest sellerHomeRequest = new BuyerHomeRequest();
        sellerHomeRequest.setLatitude(lat);
        sellerHomeRequest.setLongitude(lng);
        new APIUtility().sellerHome(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), sellerHomeRequest, new APIUtility.APIResponseListener<SellerHomeResponseWrapper>() {
            @Override
            public void onReceiveResponse(SellerHomeResponseWrapper response) {
                Log.d(TAG, "onReceiveResponsdsddsasasse: " + new Gson().toJson(response));

                if (response != null && response.getStatus() == 200) {
                    if (isAdded()) {
                        binding.shimmerViewContainer.stopShimmer();
                        binding.shimmerViewContainer.setVisibility(View.GONE);
                        getAdminNumber();
                        if (response.getData().getBanner().size() > 0) {
                            binding.bannerViewpager.setVisibility(View.VISIBLE);
                            binding.indicatorBanner.setVisibility(View.VISIBLE);
                            setBanner(response.getData().getBanner(), "banner");
                        } else {
                            binding.bannerViewpager.setVisibility(View.GONE);
                            binding.indicatorBanner.setVisibility(View.GONE);
                        }

                        /*changes by aman*/
                       if (response.getData().getAdvertisement().size() > 0) {
                            binding.addViewPager.setVisibility(View.VISIBLE);
                            binding.indicatorAdd.setVisibility(View.VISIBLE);
                            setBanner(response.getData().getAdvertisement(), "add");
                        } else {
                            binding.addViewPager.setVisibility(View.GONE);
                            binding.indicatorAdd.setVisibility(View.GONE);
                        }
                        if (response.getData().getBuyerRequestDataList().size() > 0) {
                            binding.availableLayout.setVisibility(View.VISIBLE);
                            sellerProductList.clear();
                            sellerProductList.addAll(response.getData().getBuyerRequestDataList());
                           // availableScrapAdapterSeller.update(sellerProductList);
                        } else {
                            binding.availableLayout.setVisibility(View.GONE);
                        }
                        if (response.getData().getRating().size() > 0) {
                            /*commeted by aman*/
                          //  binding.ratingLayout.setVisibility(View.VISIBLE);
                            ratingAdapter = new RatingSellerAdapter(context, response.getData().getRating());
                            binding.ratingRecycler.setLayoutManager(new LinearLayoutManager(context));
                            binding.ratingRecycler.setAdapter(ratingAdapter);

                        } else
                            binding.ratingLayout.setVisibility(View.GONE);
                        Log.e(TAG, "onReceiveResponadsdsdse: "+response.getData().getBuyerRequestDataList().size() );
                        if (response.getData().getBuyerRequestDataList().size() > 0) {
                            Log.d(TAG, "onReceiveRespone: "+new Gson().toJson(response.getData().getBuyerRequestDataList()));
                            sellerProductList.clear();
                            binding.availableRecycler.setVisibility(View.VISIBLE);
                            sellerProductList.addAll(response.getData().getBuyerRequestDataList());
                            textVisibility();
                            availableScrapAdapterSeller = new AvailableScrapAdapterSeller(context, sellerProductList, "Home");
                            binding.availableRecycler.setLayoutManager(new GridLayoutManager(context, 2));
                            binding.availableRecycler.setAdapter(availableScrapAdapterSeller);
                            availableScrapAdapterSeller.notifyAdapter(sellerProductList);
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(SellerHomeResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void textVisibility() {
        if (sellerProductList.size() > 0) {
          //  binding.idRequiredMaterialText.setVisibility(View.VISIBLE);
         //   binding.idViewAll.setVisibility(View.VISIBLE);
        }

    }

    private void getAdminNumber() {
        new APIUtility().adminNumber(context, false, new APIUtility.APIResponseListener<NumberResponseWrapper>() {
            @Override
            public void onReceiveResponse(NumberResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    Preferences.setStringPreference(context, PrefEntity.ADMIN_NUMBER, response.getData().getMobile_no());
                }
            }

            @Override
            public void onStatusFailed(NumberResponseWrapper response) {

            }

            @Override
            public void onFailure() {

            }
        });
    }

    private void setBanner(List<BuyerHomeResponseBanner> list, String type) {
        if (type.equals("banner")) {
            bannerList = list;
            viewPagerAdapter = new ViewPagerAdapter(context, list, type);
            binding.bannerViewpager.setAdapter(viewPagerAdapter);
            binding.bannerViewpager.setPageMargin(40);
            handler = new Handler();
            count = 0;
            handler.post(runnable);

        } else if (type.equals("add")) {
            addList.clear();
            addList = list;
            viewPagerAdapter = new ViewPagerAdapter(context, list, type);
            binding.addViewPager.setAdapter(viewPagerAdapter);
            binding.addViewPager.setPageMargin(40);
            handler = new Handler();
            count1 = 0;
            handler.post(runnable1);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200) {
            if (resultCode == RESULT_OK) {
                if (data != null || data.getStringExtra("address") != null || data.getStringExtra("address").length() > 0) {
                    binding.address.setText(data.getStringExtra("address"));
                    lat = String.valueOf(data.getDoubleExtra("lat", 0));
                    lon = String.valueOf(data.getDoubleExtra("lon", 0));
                    address = data.getStringExtra("address");
                    Preferences.setStringPreference(context, PrefEntity.LAT, lat);
                    Preferences.setStringPreference(context, PrefEntity.LNG, lon);
                    Preferences.setStringPreference(context, PrefEntity.ADDRESS, address);
                    getHomeDataAPI(lat, lon);
//                    REALME MOBILE TELECOMMUNICATIONS (INDIA) PRIVATE LIMITED
                }
            }
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.logOutButton:
                if (tryAgain.equals("logout"))
                    CommonUtils.logout(context);
                else if (tryAgain.equals("try"))
                    getTryAgainAPI();
                break;
            case R.id.notificationButton:
                Intent nIntent = new Intent(context, NotificationActivity.class);
                nIntent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(nIntent);
                break;

            case R.id.locationLayout:
                requestPermission();
                break;
            case R.id.idViewAll:
                Intent intent1 = new Intent(context, SellerViewAllActivity.class);
                intent1.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent1);
        }
    }

    private void requestPermission() {
        Dexter.withContext(context)
                .withPermissions(ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent intent = new Intent(context, MapActivity.class);
                            startActivityForResult(intent, 200);
                        } else {
                            Intent intent = new Intent();
                            intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                            Uri uri = Uri.fromParts("package", context.getPackageName(), null);
                            intent.setData(uri);
                            CommonUtils.showDialog(context, getString(R.string.you_have_to_turn_location), intent);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).withErrorListener(error -> CommonUtils.alert(context, getString(R.string.somethingwentwrong)))
                .onSameThread()
                .check();
    }

    private void getTryAgainAPI() {
        new APIUtility().sellerTryAgain(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<TryAgainResponseWrapper>() {
            @Override
            public void onReceiveResponse(TryAgainResponseWrapper response) {
                String deviceToken = Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN);

                if (response != null && response.getStatus() == 200) {
                    Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                    Preferences.removeAllPreference(context);
                    Preferences.removePreference(context, PrefEntity.IS_LOGIN);
                    Preferences.setStringPreference(context, PrefEntity.DEVICE_TOKEN, deviceToken);
                    Intent intent = new Intent(context, SelectUserActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    context.startActivity(intent);
                }
            }

            @Override
            public void onStatusFailed(TryAgainResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    public void onNetworkChanged(boolean status) {
        if (status) {
            if (isAdded())
                checkAccountStatusAPI();
        } else {
            if (isAdded())
                CommonUtils.alert(context, getString(R.string.no_internet));
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        context.registerReceiver(internetConnected, intentFilter);
    }
}