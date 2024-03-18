package com.ripenapp.plasso.activity.buyerActivity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.ChatActivity;
import com.ripenapp.plasso.activity.commonActivity.MapActivity;
import com.ripenapp.plasso.adapter.commonAdapter.ImageAdapter;
import com.ripenapp.plasso.databinding.ActivityOrderDetailBinding;
import com.ripenapp.plasso.modelClass.buyerRequestNow.Request;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseData;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.orderRequest.request.OrderRequest;
import com.ripenapp.plasso.modelClass.orderRequest.response.OrderRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.productDetails.request.ProductDetailRequest;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseData;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerProductRequest.RequestNowResponse;
import com.ripenapp.plasso.modelClass.sellerProductStatus.response.SellerProductResponse;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.GPSTracker;

import java.util.ArrayList;
import java.util.List;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;

public class OrderDetailActivity extends BaseActivity implements View.OnClickListener, LocationListener {
    ActivityOrderDetailBinding binding;
    private List<String> imageList = new ArrayList<>();
    private String productId = "", type = "", credit = "0", orderId = "", scrapType = "";
    private Context context;
    private ImageAdapter imageAdapter;
    private String creditStatus = "", address = "", city = "", state = "", pinCode = "";
    private BottomSheetDialog bottomSheetDialog;
    private boolean isInitial;
    private ProductDetailResponseData data;
    private double lat = 0, lon = 0;
    private LocationManager locationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_order_detail);
        context = OrderDetailActivity.this;
        setListener();
        requestPermission();

    }

    private void setListener() {
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, this);

        bottomSheetDialog = new BottomSheetDialog(context, R.style.SheetDialog);
        binding.backButton.setOnClickListener(this);
        binding.requestButton.setOnClickListener(this);
        binding.creditCheck.setOnClickListener(this);
        binding.supportButton.setOnClickListener(this);
        binding.locationView.setOnClickListener(this);
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (getIntent().getStringExtra("id") != null && !getIntent().getStringExtra("id").equals(""))
            productId = getIntent().getStringExtra("id");

        type = getIntent().getStringExtra("type");
        creditStatus = Preferences.getStringPreference(context, PrefEntity.CREDIT_OPTTION);
        if (type.equals("home")) {
            if (creditStatus.equals("0"))
                binding.creditCheck.setVisibility(View.GONE);
            else
                binding.creditCheck.setVisibility(View.VISIBLE);
            binding.homeDetails.setVisibility(View.VISIBLE);
            binding.requestDetails.setVisibility(View.GONE);
            binding.supportButton.setVisibility(View.GONE);
            binding.requestButton.setVisibility(View.VISIBLE);

            getHomeProductDetails(productId);
        } else {
            binding.homeDetails.setVisibility(View.GONE);
            // binding.requestDetails.setVisibility(View.VISIBLE);
            binding.supportButton.setVisibility(View.VISIBLE);
            binding.requestButton.setVisibility(View.GONE);
            getRequestedOrderDetails(productId);
        }
    }

    private void getRequestedOrderDetails(String productId) {
        OrderStatusDetailRequest request = new OrderStatusDetailRequest();
        request.setRequest_id(productId);
        request.setOrder_status_type("2");

        new APIUtility().orderStatusDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SellerProductResponse>() {
            @Override
            public void onReceiveResponse(SellerProductResponse response) {
                if (response != null && response.getStatus() == 200) {
                    imageList.clear();
                    if (response.getData() != null && response.getData().getQuantity() != null) {

                    }

                    //  setRequestedData(response.getData());
                    else {
                        showDialog(getString(R.string.your_product_already_accepted));
                    }
                    Log.d("TAG", "onReceiveResponse: " + new Gson().toJson(response));
                }
            }

            @Override
            public void onStatusFailed(SellerProductResponse response) {
                CommonUtils.alert(context, response.getMessage());

            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void showDialog(String string) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(string);

        View view = dialog.findViewById(R.id.viewCenter);
        view.setVisibility(View.GONE);

        TextView dialogButton = dialog.findViewById(R.id.okCenter);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setGravity(Gravity.CENTER_HORIZONTAL);
        dialogButton.setOnClickListener(v -> {
            dialog.dismiss();
            onBackPressed();
        });
        dialog.show();
    }

    @SuppressLint("SetTextI18n")
    private void setRequestedData(OrderStatusDetailResponseData data) {
        orderId = String.valueOf(data.getId());
        binding.getRequestQuantity.setText(data.getQuantity() + " " + data.getQuantity_unit().getUnit_name());
        if (data.getProduct() != null) {
            scrapType = data.getProduct().getScrap_type().getScrap_type_name();
            binding.scrapType.setText(data.getProduct().getScrap_type().getScrap_type_name());
            binding.validity.setText(data.getProduct().getValidity());
            binding.colorName.setText(data.getProduct().getScrap_type_color());
            binding.quantity.setText(data.getProduct().getQuantity() + " " + data.getQuantity_unit().getUnit_name());
            if (data.getProduct().getWash_type() == 0) {
                binding.washType.setText(getString(R.string.unwashed));
                binding.shortageView.setText(getString(R.string.shortage));
                binding.shortagePercent.setText(data.getProduct().getShortage() + "%");
            } else if (data.getProduct().getWash_type() == 1) {
                binding.washType.setText(getString(R.string.washed));
                binding.shortageView.setText(getString(R.string.moisture));
                binding.shortagePercent.setText(data.getProduct().getMoisture() + "%");
            }
            binding.application.setText(data.getProduct().getApplication());
            for (int i = 0; i < data.getProduct().getProduct_images().size(); i++)
                imageList.add(data.getProduct().getProduct_images().get(i).getImage());


            if (data.getProduct().getProduct_images().size() > 0) {
                binding.imageLayout.setVisibility(View.VISIBLE);
                imageAdapter = new ImageAdapter(context, imageList, null, true);
                binding.imageRecycler.setLayoutManager(new GridLayoutManager(context, 2));
                binding.imageRecycler.setAdapter(imageAdapter);
            } else {
                binding.imageLayout.setVisibility(View.GONE);
            }

            binding.getRequestQuantity.setText(data.getQuantity() + " " + data.getQuantity_unit().getUnit_name());

            if (data.getProduct().getPrice() != null && !data.getProduct().getPrice().equals("")) {
                binding.priceLayout.setVisibility(View.VISIBLE);
                binding.price.setText(getString(R.string.rupees) + " " + data.getProduct().getPrice());
            } else
                binding.priceLayout.setVisibility(View.GONE);

            if (data.getProduct().getCondition_of_scrap() != null && !data.getProduct().getCondition_of_scrap().equals("")) {
                binding.fromLayout.setVisibility(View.VISIBLE);
                binding.scrapFrom.setText(data.getProduct().getCondition_of_scrap());
            } else
                binding.fromLayout.setVisibility(View.GONE);

            if (data.getProduct().getSupply_type() != null && !data.getProduct().getSupply_type().equals("")) {
                binding.supplyLayout.setVisibility(View.VISIBLE);
                binding.supply.setText(data.getProduct().getSupply_type());
            } else
                binding.supplyLayout.setVisibility(View.GONE);

            if (data.getProduct().getApplication() != null && !data.getProduct().getApplication().equals("")) {
                binding.applicationLayout.setVisibility(View.VISIBLE);
                binding.application.setText(data.getProduct().getApplication());
            } else
                binding.applicationLayout.setVisibility(View.GONE);

        } else {
            scrapType = data.getScrap_type().getScrap_type_name();
            binding.scrapType.setText(data.getScrap_type().getScrap_type_name());
//            binding.validity.setText(data.getRequested_at());
            binding.validityView.setVisibility(View.GONE);
            binding.validity.setVisibility(View.GONE);
            binding.colorName.setText(data.getScrap_type_color());
            binding.quantity.setText(data.getQuantity() + " " + data.getQuantity_unit().getUnit_name());
            if (data.getWash_type().equals("0")) {
                binding.washType.setText(getString(R.string.unwashed));
                binding.shortageView.setText(getString(R.string.shortage));
                binding.shortagePercent.setText(data.getShortage() + "%");
            } else {
                binding.washType.setText(getString(R.string.washed));
                binding.shortageView.setText(getString(R.string.moisture));
                binding.shortagePercent.setText(data.getMoisture() + "%");
            }

            if (data.getOrder_image().size() > 0) {
                for (int i = 0; i < data.getOrder_image().size(); i++)
                    imageList.add(data.getOrder_image().get(i).getImage());

                binding.imageLayout.setVisibility(View.VISIBLE);
                imageAdapter = new ImageAdapter(context, imageList, null, true);
                binding.imageRecycler.setLayoutManager(new GridLayoutManager(context, 2));
                binding.imageRecycler.setAdapter(imageAdapter);
            } else {
                binding.imageLayout.setVisibility(View.GONE);
            }
            if (data.getPrice() != null && !data.getPrice().equals("")) {
                binding.priceLayout.setVisibility(View.VISIBLE);
                binding.price.setText(getString(R.string.rupees) + " " + data.getPrice());
            } else
                binding.priceLayout.setVisibility(View.GONE);

            if (data.getCondition_of_scrap() != null && !data.getCondition_of_scrap().equals("")) {
                binding.fromLayout.setVisibility(View.VISIBLE);
                binding.scrapFrom.setText(data.getCondition_of_scrap());
            } else
                binding.fromLayout.setVisibility(View.GONE);

            if (data.getSupply_type() != null && !data.getSupply_type().equals("")) {
                binding.supplyLayout.setVisibility(View.VISIBLE);
                binding.supply.setText(data.getSupply_type());
            } else
                binding.supplyLayout.setVisibility(View.GONE);

            if (data.getApplication() != null && !data.getApplication().equals("")) {
                binding.applicationLayout.setVisibility(View.VISIBLE);
                binding.application.setText(data.getApplication());
            } else
                binding.applicationLayout.setVisibility(View.GONE);
        }
    }

    private void getHomeProductDetails(String requestId) {
        ProductDetailRequest request = new ProductDetailRequest();
        request.setRequest_id(requestId);

        new APIUtility().productDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<ProductDetailResponseWrapper>() {
            @Override
            public void onReceiveResponse(ProductDetailResponseWrapper response) {
                imageList.clear();
                if (response != null && response.getStatus() == 200)
                    if (response.getData() != null) {
                        binding.setData(response.getData());
                        data = response.getData();
                        setHomeData(data);
                    } else
                        CommonUtils.alert(context, "Your product is already accepted");

            }

            @Override
            public void onStatusFailed(ProductDetailResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setHomeData(ProductDetailResponseData data) {
        for (int i = 0; i < data.getRequestImages().size(); i++)
            imageList.add(data.getRequestImages().get(i).getImage());
        if (data.getRequestImages().size() > 0) {
            binding.imageLayout.setVisibility(View.VISIBLE);
            imageAdapter = new ImageAdapter(context, imageList, null, true);
            binding.imageRecycler.setLayoutManager(new GridLayoutManager(context, 2));
            binding.imageRecycler.setAdapter(imageAdapter);
        } else {
            binding.imageLayout.setVisibility(View.GONE);
        }
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.backButton:
                onBackPressed();
                finish();
                break;
            case R.id.requestButton:
                if (binding.requredQuantity.getText().toString().trim().isEmpty())
                    CommonUtils.alert(context, getString(R.string.enter_require_quantity));
                else if (Integer.parseInt(binding.requredQuantity.getText().toString().trim()) <= 0)
                    CommonUtils.alert(context, getString(R.string.required_quantity_greater_than));
                else if (Float.parseFloat(binding.requredQuantity.getText().toString()) > Float.parseFloat(data.getQuantity())) {
                    CommonUtils.alert(context, "please enter quantity less then given quantity");
                } else if (address.equals(""))
                    CommonUtils.alert(context, getString(R.string.delivery_address));
                else
                    getOrderRequestAPI();
                break;
            case R.id.creditCheck:
                if (binding.creditCheck.isChecked()) {
                    binding.creditCheck.setChecked(true);
                    credit = "1";
                } else {
                    binding.creditCheck.setChecked(false);
                    credit = "0";
                }
                break;
            case R.id.supportButton:
                filterBottom();
                break;
            case R.id.locationView:
                Intent intent = new Intent(context, MapActivity.class);
                startActivityForResult(intent, 200);
                break;

        }

    }

    private void filterBottom() {
        View view = LayoutInflater.from(context).inflate(R.layout.support_bottom, null);
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.show();
        LinearLayout call = view.findViewById(R.id.callLayout);
        LinearLayout chat = view.findViewById(R.id.chatLayout);
        call.setOnClickListener(view1 -> setCalling());
        chat.setOnClickListener(view12 -> {
            Intent intent = new Intent(context, ChatActivity.class);
            intent.putExtra("id", orderId);
            intent.putExtra("type", "0");
            intent.putExtra("productType", scrapType);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }

    private void setCalling() {
        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED)) {
            String[] permission = new String[]{Manifest.permission.CALL_PHONE};
            CommonUtils.requestMultiplePermissions(this, permission);
        } else {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            String temp = "tel:" + "+91" + Preferences.getStringPreference(context, PrefEntity.ADMIN_NUMBER);
            intent.setData(Uri.parse(temp));
            startActivity(intent);
        }
    }

    private void getOrderRequestAPI() {
        Request request = new Request();
        request.setRequest_id(productId);
        request.setLatitude(String.valueOf(lat));
        request.setLongitude(String.valueOf(lon));
        request.setAddress(address);
        if (!binding.requredQuantity.getText().toString().isEmpty()) {
            request.setQuantity(binding.requredQuantity.getText().toString());
        }
        if (!binding.pricePerUnit.getText().toString().isEmpty()) {
            request.setPrice(binding.pricePerUnit.getText().toString());
        }
//        orderRequest
        new APIUtility().buyerRequestNowApi(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<RequestNowResponse>() {
            @Override
            public void onReceiveResponse(RequestNowResponse response) {
                if (response != null && response.getStatus() == 200) {
                    onBackPressed();
                    Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }   

            @Override
            public void onStatusFailed(RequestNowResponse response) {
                CommonUtils.alert(context, response.getMessage());
                Log.e("TAG", "onStatusFailed: "+response.getMessage());

            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    public void requestPermission() {
        Dexter.withContext(context)
                .withPermissions(ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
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

    private void xsetCurrentLocation() {
        GPSTracker gpsTracker = new GPSTracker(context);
        lat = gpsTracker.getLatitude();
        lon = gpsTracker.getLongitude();
        if (lat == 0 && lon == 0) {
            gpsTracker.getLocation();
            lat = gpsTracker.getLatitude();
            lon = gpsTracker.getLongitude();
        }
        getAddress(lat, lon);
    }

    public void getAddress(double latitude, double lng) {
        Geocoder geocoder = new Geocoder(context);
        try {
            List<Address> addresses = geocoder.getFromLocation(latitude, lng, 1);
            Address obj = addresses.get(0);
            address = obj.getAddressLine(0);
            Log.d("TAG", "getAddress: " + address);
            lat = obj.getLatitude();
            lon = obj.getLongitude();
            city = obj.getLocality();
            state = obj.getAdminArea();
            pinCode = obj.getPostalCode();
            binding.locationView.setText(address);

        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200 && resultCode == RESULT_OK) {
            if (data != null || data.getStringExtra("address") != null || data.getStringExtra("address").length() > 0) {
                binding.locationView.setText(data.getStringExtra("address"));
                lat = data.getDoubleExtra("lat", 0);
                lon = data.getDoubleExtra("lon", 0);
                city = data.getStringExtra("city");
                state = data.getStringExtra("state");
                pinCode = data.getStringExtra("pincode");
                address = data.getStringExtra("address");
            }
        }
    }

    @Override
    public void onLocationChanged(@NonNull Location location) {
        if (isInitial) {
            lat = location.getLatitude();
            lon = location.getLongitude();
            Log.d("MY_Location3", new Gson().toJson(lat) + "--->" + lon);

            Geocoder geocoder = new Geocoder(context);//gooole class can access google libarry
            try {
                List<Address> adr = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                isInitial = false;
                address = adr.get(0).getAddressLine(0);
                lat = adr.get(0).getLatitude();
                lon = adr.get(0).getLongitude();
                city = adr.get(0).getLocality();
                state = adr.get(0).getAdminArea();
                pinCode = adr.get(0).getPostalCode();
                binding.locationView.setText(address);
                LatLng latLng = new LatLng(lat, lon);

            } catch (Exception e) {
            }
        }
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(@NonNull String provider) {

    }

    @Override
    public void onProviderDisabled(@NonNull String provider) {

    }
}