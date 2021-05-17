package com.ripenapp.plasso.fragment.seller;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;
import com.jaiselrahman.filepicker.activity.FilePickerActivity;
import com.jaiselrahman.filepicker.config.Configurations;
import com.jaiselrahman.filepicker.model.MediaFile;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.MapActivity;
import com.ripenapp.plasso.activity.ScrapTypeActivity;
import com.ripenapp.plasso.activity.SellerDashboardActivity;
import com.ripenapp.plasso.adapter.ImageAdapter;
import com.ripenapp.plasso.databinding.FragmentSellerRequestBinding;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseData;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseWrapper;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseData;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseWrapper;
import com.ripenapp.plasso.modelClass.saleProduct.SaleProductResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapColor.request.ScrapColorRequest;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseData;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.ImageUtils;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.app.Activity.RESULT_OK;

public class SellerRequestFragment extends Fragment implements View.OnClickListener {
    FragmentSellerRequestBinding binding;
    private static final int CUSTOM_REQUEST_CODE = 1;
    private List<String> colorList = new ArrayList<>();
    private List<String> washedList = new ArrayList<>();
    private List<String> application = new ArrayList<>();
    private List<ApplicationResponseData> applicationList = new ArrayList<>();
    private Context context;
    private String scrapTypeId="",scrapTypeName="",colorId="",washedId="",applicationId="",unitId="",supplyType="",condition="";
    private List<ScrapColorResponseData> colorData = new ArrayList<>();
    private ArrayList<MediaFile> docList = new ArrayList<>();
    private List<String> imageList = new ArrayList<>();
    private String path="",lat="0.0",lon="0.0";
    private DatePickerDialog picker;
    private String dateValue="";
    SellerDashboardActivity activity;
    private List<String> unitList = new ArrayList<>();
    private List<UnitResponseData> unitData = new ArrayList<>();
    private List<ScrapTypeData> scrapTypeList= new ArrayList<>();
    private List<String> scrapList = new ArrayList<>();
    private List<String> supplyList = new ArrayList<>();
    private List<String> conditionList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_request,container,false));
        setListener();
        activity = (SellerDashboardActivity) getActivity();
        return binding.getRoot();
    }

    private void setListener() {
        context = getActivity();
        checkPermission();
        getScrapType();
//        setScrapColor();
        getApplication();
        setApplicationType();
        setWashedData();
        setUnit();
        getUnitAPI();
        setSupplyType();
        setCondition();
        binding.shortage.setVisibility(View.GONE);
        binding.postButton.setOnClickListener(this);
        binding.addImageButton.setOnClickListener(this);
        binding.validity.setOnClickListener(this);
        binding.scrapType.setOnClickListener(this);
        binding.locationView.setOnClickListener(this);
    }

    private void getScrapType() {
        new APIUtility().scrapType(context, true, new APIUtility.APIResponseListener<ScrapTypeWrapper>() {
            @Override
            public void onReceiveResponse(ScrapTypeWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (isAdded()) {
                        scrapTypeList.clear();
                        scrapTypeList.addAll(response.getData());
                        setScrapSpinner();
                    }
                }
            }

            @Override
            public void onStatusFailed(ScrapTypeWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setScrapSpinner() {
        scrapList.clear();
        scrapList.add(getString(R.string.type_of_scrap));
        for (int i=0;i<scrapTypeList.size();i++)
            scrapList.add(scrapTypeList.get(i).getScrap_type_name());

        ArrayAdapter scrapAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,scrapList);
        scrapAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.scrapTypeSpinner.setAdapter(scrapAdapter);

        binding.scrapTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0)
                    scrapTypeId = String.valueOf(scrapTypeList.get(i-1).getId());
                else
                    scrapTypeId="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
    private void getUnitAPI() {
        new APIUtility().quantityUnit(context, false, new APIUtility.APIResponseListener<UnitResponseWrapper>() {
            @Override
            public void onReceiveResponse(UnitResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (isAdded()) {
                        unitData.clear();
                        unitData.addAll(response.getData());
                        setUnit();
                    }
                }
            }

            @Override
            public void onStatusFailed(UnitResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setUnit() {
        unitList.clear();
        unitList.add(getString(R.string.select_unit_type));
        for (int i=0;i<unitData.size();i++)
            unitList.add(unitData.get(i).getUnit_name());

        ArrayAdapter unitAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,unitList);
        unitAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.unitSpinner.setAdapter(unitAdapter);

        binding.unitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0)
                    unitId = String.valueOf(unitData.get(i-1).getId());
                else
                    unitId="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void getScrapColorAPI(String scrapTypeId) {
        ScrapColorRequest colorRequest= new ScrapColorRequest();
        colorRequest.setScrap_type(Integer.parseInt(scrapTypeId));

        new APIUtility().scrapColor(context, true, new APIUtility.APIResponseListener<ScrapColorResponseWrapper>() {
            @Override
            public void onReceiveResponse(ScrapColorResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {
                    colorData.clear();
                    colorData.addAll(response.getData());
                    setScrapColor();
                }
            }

            @Override
            public void onStatusFailed(ScrapColorResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setScrapColor() {
        colorList.clear();
        colorList.add(getString(R.string.color_of_scrap));
        for (int i=0;i<colorData.size();i++)
            colorList.add(colorData.get(i).getColor_name());

        ArrayAdapter colorAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,colorList);
        colorAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.colorSpinner.setAdapter(colorAdapter);

        binding.colorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0)
                    colorId = String.valueOf(colorData.get(i-1).getId());
                else
                    colorId="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void getApplication(){
        new APIUtility().applicationType(context, false, new APIUtility.APIResponseListener<ApplicationResponseWrapper>() {
            @Override
            public void onReceiveResponse(ApplicationResponseWrapper response) {
                if (response!=null && response.getStatus()==200){
                    if (isAdded()) {
                        applicationList.clear();
                        applicationList.addAll(response.getData());
                        setApplicationType();
                    }
                }
            }

            @Override
            public void onStatusFailed(ApplicationResponseWrapper response) {

            }

            @Override
            public void onFailure() {

            }
        });
    }

    private void setApplicationType() {
        application.clear();
        application.add(getString(R.string.select_application));
        for(int i=0;i<applicationList.size();i++)
            application.add(applicationList.get(i).getApplication_name());

        ArrayAdapter appAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item, application);
        appAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.applicationSpinner.setAdapter(appAdapter);

        binding.applicationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0) {
                    applicationId = binding.applicationSpinner.getSelectedItem().toString();
                }else
                    applicationId="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
    private void setWashedData() {
        washedList.clear();
        washedList.add(getString(R.string.select_washed_type));
        washedList.add(getString(R.string.washed));
        washedList.add(getString(R.string.unwashed));

        ArrayAdapter washedAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,washedList);
        washedAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.washedSpinner.setAdapter(washedAdapter);

        binding.washedSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0) {
                    if (binding.washedSpinner.getSelectedItem().equals(getString(R.string.washed))) {
                        washedId = "1";
                        binding.shortage.setVisibility(View.VISIBLE);
                        binding.shortage.setHint(getString(R.string.enter_moisture));
                    }
                    else if (binding.washedSpinner.getSelectedItem().equals(getString(R.string.unwashed))) {
                        washedId = "0";
                        binding.shortage.setVisibility(View.VISIBLE);
                        binding.shortage.setHint(getString(R.string.enter_shortage));
                    }else {
                        binding.shortage.setVisibility(View.GONE);
                    }
                }else {
                    binding.shortage.setVisibility(View.GONE);
                    washedId ="";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.postButton:
                validate();
                break;
            case R.id.addImageButton:
                selectImage();
                break;
            case R.id.validity:
                selectDate();
                break;
            case R.id.scrapType:
                Intent intent = new Intent(context, ScrapTypeActivity.class);
                startActivityForResult(intent,201);
                break;
            case R.id.locationView:
                requestPermission();
                break;
        }
    }

    public void requestPermission() {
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


    private void selectDate() {
        final Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        int month = calendar.get(Calendar.MONTH);
        int year = calendar.get(Calendar.YEAR);

        picker = new DatePickerDialog(context,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    int month1 = monthOfYear + 1;
                    String formattedMonth = "" + month1;
                    String formattedDayOfMonth = "" + dayOfMonth;
                    if (month1 < 10) {
                        formattedMonth = "0" + month1;
                    }
                    if (dayOfMonth < 10) {
                        formattedDayOfMonth = "0" + dayOfMonth;
                    }
                    dateValue = year1 + "-" + formattedMonth + "-" + formattedDayOfMonth;
                    binding.validityText.setText(dateValue);
                }, year, month, day);
        picker.getDatePicker().setMinDate(calendar.getTimeInMillis());

        picker.show();
    }

    private void checkPermission() {
        String[] permission = new String[]{
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};
        CommonUtils.requestMultiplePermissions(context, permission);
    }

    private void selectImage() {
        Intent intent = new Intent(getActivity(), FilePickerActivity.class);
        intent.putExtra(FilePickerActivity.CONFIGS, new Configurations.Builder()
                .setCheckPermission(true)
                .setSelectedMediaFiles(docList)
                .setSuffixes("jpg,png")
                .setSingleChoiceMode(false)
                .setShowFiles(true)
                .setShowImages(true)
                .setShowAudios(false)
                .setShowVideos(false)
                .setIgnoreNoMedia(false)
                .enableVideoCapture(false)
                .enableImageCapture(true)
                .setIgnoreHiddenFile(true)
                .setMaxSelection(20)
                .build());
        startActivityForResult(intent, CUSTOM_REQUEST_CODE);
    }

    private void validate() {
        if (scrapTypeId.equals("") || scrapTypeId==null)
            CommonUtils.alert(context,getString(R.string.select_type_of_scrap));
//        else if (colorId.equals("") || colorId==null)
//            CommonUtils.alert(context,getString(R.string.select_type_of_color));
        else if (binding.scrapTypeColor.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_scrap_type_color));
        else if (applicationId.equals("") || applicationId==null)
            CommonUtils.alert(context,getString(R.string.select_application));
        else if (unitId.equals("") || unitId==null)
            CommonUtils.alert(context,getString(R.string.select_unit_type));
        else if (binding.quantity.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_quantity_kg));
        else if (binding.quantity.getText().toString().trim().equals("0"))
            CommonUtils.alert(context,getString(R.string.quantity_geater_than_zero));
        else if (washedId.equals("") || washedId==null)
            CommonUtils.alert(context,getString(R.string.select_washedtype));
        else if (binding.shortage.getText().toString().trim().isEmpty()) {
            if (washedId.equals("1"))
                CommonUtils.alert(context,getString(R.string.enter_moisture));
            else if (washedId.equals("0"))
                CommonUtils.alert(context,getString(R.string.enter_shortage));
        }else if (binding.price.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_price));
        else if (binding.price.getText().toString().trim().equals("0"))
            CommonUtils.alert(context,getString(R.string.price_geater_than_zero));
        else if (supplyType.equals("") || supplyType==null)
            CommonUtils.alert(context,getString(R.string.select_supply_type));
        else if (binding.locationView.getText().toString().trim().equals(""))
            CommonUtils.alert(context,getString(R.string.select_scrap_location));
        else if (condition.equals("") || condition==null)
            CommonUtils.alert(context,getString(R.string.please_select_condition));
        else if (imageList.size()<=0)
            CommonUtils.alert(context,getString(R.string.please_add_scrap_photos));
        else {
            postRequestAPI(binding.quantity.getText().toString().trim(),binding.price.getText().toString().trim(),binding.shortage.getText().toString().trim());
        }
    }

    private void postRequestAPI(String quantity, String price, String shortage) {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        builder.addFormDataPart("scrap_type_id",scrapTypeId);
//        builder.addFormDataPart("scrap_type_color_id",colorId);
        builder.addFormDataPart("scrap_color",binding.scrapTypeColor.getText().toString().trim());
        builder.addFormDataPart("application",applicationId);
        builder.addFormDataPart("quantity",quantity);
        builder.addFormDataPart("quantity_unit_id",unitId);
        builder.addFormDataPart("expected_price",binding.expectedPrice.getText().toString().trim());
        builder.addFormDataPart("wash_type",washedId);
        if (washedId.equals("0"))
            builder.addFormDataPart("shortage",shortage);
        else if (washedId.equals("1"))
            builder.addFormDataPart("moisture",shortage);
        builder.addFormDataPart("price",price);
        builder.addFormDataPart("additional_information",binding.information.getText().toString().trim());
        builder.addFormDataPart("latitude",lat);
        builder.addFormDataPart("longitude",lon);
        builder.addFormDataPart("condition_of_scrap",condition);
        builder.addFormDataPart("supply_type",supplyType);
        if (dateValue!=null || dateValue.length()>0)
            builder.addFormDataPart("validity",dateValue);

        for (int i = 0; i < imageList.size(); i++) {
            File file = new File(imageList.get(i));
            builder.addFormDataPart("images[]", file.getName() + System.currentTimeMillis(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        }

        final MultipartBody requestBody = builder.build();

        new APIUtility().saleProduct(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), requestBody, new APIUtility.APIResponseListener<SaleProductResponseWrapper>() {
            @Override
            public void onReceiveResponse(SaleProductResponseWrapper response) {
                if (response != null){
                    if (response.getStatus() == 200) {
                        CommonUtils.alert(context,response.getMessage());
                        Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                        TabLayout tabLayout = getActivity().findViewById(R.id.tabs);
                        activity.isRequestClick = false;
                        tabLayout.getTabAt(0).select();
                    } else CommonUtils.alert(context, response.getMessage());
                }
            }

            @Override
            public void onStatusFailed(SaleProductResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200) {
            if (resultCode == RESULT_OK) {
                if (data != null || data.getStringExtra("address") != null || data.getStringExtra("address").length() > 0) {
                    binding.locationView.setText(data.getStringExtra("address"));
                    lat = String.valueOf(data.getDoubleExtra("lat", 0));
                    lon = String.valueOf(data.getDoubleExtra("lon", 0));

                }
            }
        }
        if (requestCode==201){
            if (data!=null) {
                scrapTypeId = data.getStringExtra("id");
                scrapTypeName = data.getStringExtra("name");
                binding.scrapType.setText(scrapTypeName);
//                getScrapColorAPI(scrapTypeId);
            }
        }

        if (requestCode == CUSTOM_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            docList =new ArrayList<>();
            docList = data.getParcelableArrayListExtra(FilePickerActivity.MEDIA_FILES);
            if (docList.size()>0) {
                for (int i = 0; i< docList.size(); i++)
                {
                    imageList.add(createFileSmall(docList.get(i).getPath()).getPath());
                    setImageAdapter();
                }
            } else {
                Toast.makeText(context, getString(R.string.image_not_selected), Toast.LENGTH_SHORT).show();
            }
        }

    }

    private File createFileSmall(String filePath) {
        Bitmap bitmap = ImageUtils.getInstant().getCompressedBitmap(filePath);
        String realPath = CommonUtils.getRealPathFromUri(context, CommonUtils.getImageUri(context, bitmap));
        return new File(realPath);
    }

    private void setImageAdapter() {
        ImageAdapter imageAdapter = new ImageAdapter(context,imageList);
        binding.imageRecycler.setLayoutManager(new LinearLayoutManager(context, RecyclerView.HORIZONTAL,false));
        binding.imageRecycler.setAdapter(imageAdapter);
    }

    private void setSupplyType(){
        supplyList.clear();
        supplyList.add(getString(R.string.type_of_supply));
        supplyList.add(getString(R.string.ongoing));
        supplyList.add(getString(R.string.one_time));

        ArrayAdapter supAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,supplyList);
        supAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.supplyTypeSpinner.setAdapter(supAdapter);

        binding.supplyTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0) {
                    supplyType = binding.supplyTypeSpinner.getSelectedItem().toString();
                }else
                    supplyType="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void setCondition(){
        conditionList.clear();
        conditionList.add(getString(R.string.condition_of_scrap));
        conditionList.add(getString(R.string.baled));
        conditionList.add(getString(R.string.baled_from));
        conditionList.add(getString(R.string.grinding_from));
        conditionList.add(getString(R.string.granule));

        ArrayAdapter supAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item, conditionList);
        supAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.conditionSpinner.setAdapter(supAdapter);

        binding.conditionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0) {
                    condition = binding.conditionSpinner.getSelectedItem().toString();
                }else
                    condition="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
}