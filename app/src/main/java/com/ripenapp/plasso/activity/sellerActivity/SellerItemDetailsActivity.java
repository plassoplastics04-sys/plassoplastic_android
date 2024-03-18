package com.ripenapp.plasso.activity.sellerActivity;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static androidx.databinding.DataBindingUtil.bind;
import static androidx.databinding.DataBindingUtil.setContentView;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.maps.model.LatLng;
import com.google.gson.Gson;
import com.jaiselrahman.filepicker.activity.FilePickerActivity;
import com.jaiselrahman.filepicker.config.Configurations;
import com.jaiselrahman.filepicker.model.MediaFile;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.activity.commonActivity.MapActivity;
import com.ripenapp.plasso.adapter.commonAdapter.ImageAdapter;
import com.ripenapp.plasso.databinding.ActivitySellerItemDetailsBinding;
import com.ripenapp.plasso.utils.CurrentLocationMapClass;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.sellerAdapter.SellerItemImageAdapter;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.sellerHome.OrderImage;
import com.ripenapp.plasso.modelClass.sellerItemDetails.ItemData;
import com.ripenapp.plasso.modelClass.sellerItemDetails.SellerItemDetailResponse;
import com.ripenapp.plasso.modelClass.sellerProductRequest.ProductRequest;
import com.ripenapp.plasso.modelClass.sellerProductRequest.RequestNowResponse;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.GPSTracker;

import java.util.ArrayList;
import java.util.List;

public class SellerItemDetailsActivity extends AppCompatActivity implements View.OnClickListener, LocationListener {
    private ActivitySellerItemDetailsBinding binding;
    private Context context;
    private ArrayList<OrderImage> orderImageList = new ArrayList<>();
    private String productId = "";
    private String creditStatus = "", address = "", city = "", state = "", pinCode = "";
    private boolean isInitial, isTrue;
    private ItemData data;
    private double lat = 0, lon = 0;
    private SellerItemImageAdapter imageAdapter;
    private ArrayList<MediaFile> docList = new ArrayList<MediaFile>();
    private ArrayList<String> imageList = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_seller_item_details);
        context = SellerItemDetailsActivity.this;
        getProductId();
        getHomeProductDetails(productId);
        setClickListeners();
        // CurrentLocationMapClass.requestPermission(context);
        getAddress();
        requestPermission();
        checkCameraPermission();
    }


    private void getProductId() {
        if (getIntent().getStringExtra("id") != null && !getIntent().getStringExtra("id").equals("")) {
            productId = getIntent().getStringExtra("id");
        }
    }

    private void setClickListeners() {
        binding.backButton.setOnClickListener(this);
        binding.idRequestButton.setOnClickListener(this);
        binding.idLocationView.setOnClickListener(this);
        binding.addImageButton.setOnClickListener(this);

    }

    private void requestPermission() {
        Dexter.withContext(context)
                .withPermissions(ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            setCurrentLocation();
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

    private void checkCameraPermission() {
        String[] permission = new String[]{
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};
        isTrue = CommonUtils.requestMultiplePermissions(context, permission);
    }

    private void setCurrentLocation() {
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
            lat = obj.getLatitude();
            lon = obj.getLongitude();
            city = obj.getLocality();
            state = obj.getAdminArea();
            pinCode = obj.getPostalCode();
            binding.idLocationView.setText(address);

        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void getAddress() {
        try {
            address = CurrentLocationMapClass.getAddress();
            binding.idLocationView.setText(CurrentLocationMapClass.getAddress());

        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
    }

    private void getHomeProductDetails(String productId) {
        OrderStatusDetailRequest request = new OrderStatusDetailRequest();
        request.setRequest_id(productId);
        new APIUtility().sellerItemDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SellerItemDetailResponse>() {
            @Override
            public void onReceiveResponse(SellerItemDetailResponse response) {
                if (response != null && response.getStatus() == 200) {
                    data = response.getData();
                    setRequestedData(data);

                }
            }

            @Override
            public void onStatusFailed(SellerItemDetailResponse response) {
                CommonUtils.alert(context, response.getMessage());
//                Toast.makeText(getApplicationContext(), "onStatusFailed", Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });

    }

    private void setRequestedData(ItemData data) {
        if (data != null) {
            if (data.getProduct_code() != null) {
                binding.idProductCode.setText(data.getProduct_code());
            }
            binding.idScrapType.setText(data.getDetails().getScrapType().getScrapTypeName());
            binding.idColorName.setText(data.getDetails().getScrapColor());
            binding.idApplication.setText(data.getDetails().getApplication());
            binding.idScrapFrom.setText(data.getDetails().getScrapForm().getScrap_form_name());
            binding.idSupply.setText(data.getDetails().getSupply_type());
            if (data.getRemaining_quantity() != null && !data.getRemaining_quantity().equals("0.0")) {
                binding.idQuantity.setText(data.getRemaining_quantity() + " " + data.getQuantityUnit().getUnitName());
            } else {
                binding.idQuantity.setText(data.getQuantity() + " " + data.getQuantityUnit().getUnitName());
            }
            if (data.getIs_price_visible().equals("1")) {
                binding.idExpectedPriceLayout.setVisibility(View.VISIBLE);
                binding.idExpectedPrice.setText("₹ " + data.getPrice());
            }
            binding.idQuantityUnit.setText(data.getQuantityUnit().getUnitName());
            if (data.getReserved_quantity() != null && !data.getReserved_quantity().isEmpty()) {
                //binding.idReservedQuantityContainer.setVisibility(View.VISIBLE);
                binding.idReservedQuantity.setText(data.getReserved_quantity());
            }
            if (data.getDetails().getWash_type() == 1) {
                binding.idWashType.setText(R.string.washed);
                binding.idShortageView.setText(getString(R.string.moisture));
                binding.idShortagePercent.setText(data.getDetails().getMoisture() + " %");
            } else if (data.getDetails().getWash_type() == 0) {
                binding.idWashType.setText(R.string.unwashed);
                binding.idShortageView.setText(getString(R.string.shortage));
                binding.idShortagePercent.setText(data.getDetails().getShortage() + " %");
            }
            setImageAdapter(data);
        }


    }


    private void setImageAdapter(ItemData data) {
        if (data.getRequestImages().size() > 0) {
            binding.idImageRecycler.setVisibility(View.VISIBLE);
            orderImageList = data.getRequestImages();
            ArrayList<String> imageList = new ArrayList<>();
            for (int i = 0; i < orderImageList.size(); i++) {
                imageList.add(orderImageList.get(i).getImage());
            }
            imageAdapter = new SellerItemImageAdapter(context, imageList);
            binding.idImageRecycler.setAdapter(imageAdapter);
        } else {
            binding.idImageRecycler.setVisibility(View.GONE);
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.backButton:
//                Intent intent = new Intent(this, SellerDashboardActivity.class);
//                startActivity(intent);
                finish();
                break;
            case R.id.idRequestButton:
                validation();
                break;
            case R.id.idLocationView:
                Intent mapIntent = new Intent(this, MapActivity.class);
                startActivityForResult(mapIntent, 200);
                break;
            case R.id.addImageButton:
                if (!isTrue) {
                    checkCameraPermission();
                }
                selectImages();
                break;
        }
    }

    private void selectImages() {
        Intent intent = new Intent(this, FilePickerActivity.class);
        intent.putExtra(FilePickerActivity.CONFIGS, new Configurations.Builder()
                .setCheckPermission(isTrue)
                .setSuffixes("jpg,png")
                .setSingleChoiceMode(false)
                .setSelectedMediaFiles(docList)
                .setShowFiles(false)
                .setShowImages(true)
                .setShowAudios(false)
                .setShowVideos(false)
                .setIgnoreNoMedia(false)
                .enableVideoCapture(false)
                .enableImageCapture(true)
                .setIgnoreHiddenFile(true)
                .setMaxSelection(5)
                .build());
        someActivityResultLauncher.launch(intent);

    }


    ActivityResultLauncher<Intent> someActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        imageList.clear();
                        // docList = new ArrayList<>();
                        docList = data.getParcelableArrayListExtra(FilePickerActivity.MEDIA_FILES);
                        if (docList.size() > 0) {
                            for (int i = 0; i < docList.size(); i++) {
                                imageList.add(String.valueOf(CommonUtils.createFileSmall(docList.get(i).getPath(), context)));
                                setImageAdapter();
                            }
                        } else {
                            Toast.makeText(context, getString(R.string.image_not_selected), Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });


    private void setImageAdapter() {
        ImageAdapter imageAdapter = new ImageAdapter(context, imageList, docList, false);
        binding.imageRecycler.setLayoutManager(new LinearLayoutManager(context, RecyclerView.HORIZONTAL, false));
        binding.imageRecycler.setAdapter(imageAdapter);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200 && resultCode == RESULT_OK) {
            if (data != null || data.getStringExtra("address") != null || data.getStringExtra("address").length() > 0) {
                binding.idLocationView.setText(data.getStringExtra("address"));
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
                binding.idLocationView.setText(address);
                LatLng latLng = new LatLng(lat, lon);

            } catch (Exception e) {
            }
        }
    }

    private void validation() {
        if (binding.idRequiredQuantity.getText().toString().trim().isEmpty())
            CommonUtils.alert(context, getString(R.string.enter_require_quantity));
        else if (Integer.parseInt(binding.idRequiredQuantity.getText().toString().trim()) <= 0)
            CommonUtils.alert(context, getString(R.string.required_quantity_greater_than));
        else if (binding.idLocationView.equals(""))
            CommonUtils.alert(context, getString(R.string.delivery_address));
        else if (binding.idPricePerUnit.getText().toString().trim().isEmpty()) {
            CommonUtils.alert(context, getString(R.string.your_price_unit));
        } else if (Integer.parseInt(binding.idPricePerUnit.getText().toString().trim()) <= 0) {
            CommonUtils.alert(context, getString(R.string.price_geater_than_zero));
        } else if (Float.parseFloat(binding.idRequiredQuantity.getText().toString()) > Float.parseFloat(data.getQuantity())) {
            CommonUtils.alert(context, "please enter quantity less then given quantity");
        } else if (imageList.size() <= 0) {
            CommonUtils.alert(context, "please Add Images");
        } else {
            getOrderRequestAPI();
        }

    }

    private void getOrderRequestAPI() {

        LoginResponseData loginResponseData = new Gson().fromJson(Preferences.getStringPreference(context, PrefEntity.RESPONSE), LoginResponseData.class);

        ProductRequest request = new ProductRequest();
        request.setSeller_id(String.valueOf(loginResponseData.getId()));
        request.setOrder_id(productId);
        request.setLatitude(String.valueOf(lat));
        request.setLongitude(String.valueOf(lon));
        request.setQuantity(binding.idRequiredQuantity.getText().toString());
        request.setPrice(binding.idPricePerUnit.getText().toString());
        request.setAddress(binding.idLocationView.getText().toString());
        Log.d("TAG", "getOrderRequestAPI: " + new Gson().toJson(request));
        new APIUtility().sellerRequestNow(context, true, Preferences.getStringPreference(this, PrefEntity.TOKEN), request, imageList, new APIUtility.APIResponseListener<RequestNowResponse>() {
            @Override
            public void onReceiveResponse(RequestNowResponse response) {
                if (response != null && response.getStatus() == 200) {
                    Toast.makeText(context, "Request sent successfully", Toast.LENGTH_SHORT).show();
                    finish();

                } else {
                    Toast.makeText(context, "Request not sent successfully", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onStatusFailed(RequestNowResponse response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {

            }
        });
    }
}