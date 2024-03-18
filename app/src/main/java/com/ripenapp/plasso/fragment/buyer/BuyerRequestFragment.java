package com.ripenapp.plasso.fragment.buyer;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.app.Activity.RESULT_OK;
import static com.ripenapp.plasso.utils.AppController.TAG;
import static com.ripenapp.plasso.utils.CommonUtils.getRealPathFromURI;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.InputFilter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.ripenapp.plasso.activity.buyerActivity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.commonActivity.MapActivity;
import com.ripenapp.plasso.activity.commonActivity.ScrapTypeActivity;
import com.ripenapp.plasso.adapter.commonAdapter.ImageAdapter;
import com.ripenapp.plasso.databinding.FragmentBuyerRequestBinding;
import com.ripenapp.plasso.databinding.ImagePickerLayoutBinding;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseData;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseWrapper;
import com.ripenapp.plasso.modelClass.purchaseRequest.request.PurchaseRequest;
import com.ripenapp.plasso.modelClass.purchaseRequest.response.PurchaseRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseData;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseData;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapDataResponse;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapForm;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.DecimalDigitsInputFilter;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class BuyerRequestFragment extends Fragment implements View.OnClickListener {
    private static final int CUSTOM_REQUEST_CODE = 1;
    FragmentBuyerRequestBinding binding;
    private List<String> colorList = new ArrayList<>();
    private List<String> washedList = new ArrayList<>();
    private Context context;
    private float priceLimit;
    private boolean istrue;
    private Dialog dialog;
    private String imgPath="";
    private Integer scrap_id = 1;
    private String scrapTypeId = "", colorId = "", washedId = "", scrapTypeName = "", applicationId = "", unitId = "", supplyType = "", condition = "";
    private String location = "", lat = "", lon = "", city = "", state = "", pinCode = "";
    private List<ScrapColorResponseData> colorData = new ArrayList<>();
    BuyerDashboardActivity activity;
    private List<String> application = new ArrayList<>();
    private List<ApplicationResponseData> applicationList = new ArrayList<>();
    private ArrayList<ScrapDataResponse> scrapDataResponsesList = new ArrayList<>();
    private List<UnitResponseData> unitData = new ArrayList<>();
    private List<String> unitList = new ArrayList<>();
    private List<ScrapTypeData> scrapTypeList = new ArrayList<>();
    private List<String> scrapList = new ArrayList<>();
    private ImageAdapter imageAdapter;
    private ArrayList<MediaFile> docList = new ArrayList<>();
    private List<String> imageList = new ArrayList<>();
    private List<String> supplyList = new ArrayList<>();
    private List<String> conditionList = new ArrayList<>();
    private int checkCount = 1;
    private int maxLength = 3;
    private Uri imageUri;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_request, container, false));
        setListener();
        return binding.getRoot();
    }

    private void setListener() {
        context = getActivity();
        activity = (BuyerDashboardActivity) getActivity();
//        checkPermission();
        getScrapType();
//      getScrapColorAPI();
        getUnitAPI();
        setScrapColor();
        setWashedData();
        getApplication();
        setApplicationType();
        setUnit();
        setSupplyType();
        setCondition();
        scrapFormAPI();
        setClickEvente();

        binding.shortage.setVisibility(View.GONE);
        binding.postButton.setOnClickListener(this);
        binding.scrapType.setOnClickListener(this);
        binding.locationView.setOnClickListener(this);
        binding.addImageButton.setOnClickListener(this);
    }

    private void setClickEvente() {
        binding.Price.setFilters(new InputFilter[]{new DecimalDigitsInputFilter(2)});

/*
        binding.Price.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
              */
/*  if (charSequence.toString().contains(".") && count == checkCount) {
                    setEditTextMaxLength(binding.Price, start + maxLength);
                    if (count == 0) {
                        checkCount = 1;
                    }
                    else {
                        checkCount = 0;
                    }

                }*//*

            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
*/
    }

    public void setEditTextMaxLength(final EditText editText, int length) {
        Log.e(TAG, "setEditTextMaxLength: " + length);
        InputFilter[] FilterArray = new InputFilter[1];
        FilterArray[0] = new InputFilter.LengthFilter(length);
        editText.setFilters(FilterArray);
    }


    private void getScrapType() {
        new APIUtility().scrapType(context, true, new APIUtility.APIResponseListener<ScrapTypeWrapper>() {
            @Override
            public void onReceiveResponse(ScrapTypeWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    if (isAdded()) {
                        scrapTypeList.clear();
                        scrapTypeList.addAll(response.getData());
                        setScrapSpinner();
                    }
                }
            }

            @Override
            public void onStatusFailed(ScrapTypeWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setScrapSpinner() {
        scrapList.clear();
        scrapList.add(getString(R.string.type_of_scrap));
        for (int i = 0; i < scrapTypeList.size(); i++)
            scrapList.add(scrapTypeList.get(i).getScrap_type_name());

        ArrayAdapter scrapAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, scrapList);
        scrapAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.scrapTypeSpinner.setAdapter(scrapAdapter);

        binding.scrapTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0)
                    scrapTypeId = String.valueOf(scrapTypeList.get(i - 1).getId());
                else
                    scrapTypeId = "";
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
                if (response != null && response.getStatus() == 200) {
                    if (isAdded()) {
                        unitData.clear();
                        unitData.addAll(response.getData());
                        setUnit();
                    }
                }
            }

            @Override
            public void onStatusFailed(UnitResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setUnit() {
        unitList.clear();
        unitList.add(getString(R.string.select_unit));
        for (int i = 0; i < unitData.size(); i++)
            unitList.add(unitData.get(i).getUnit_name());

        ArrayAdapter unitAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, unitList);
        unitAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.unitSpinner.setAdapter(unitAdapter);

        binding.unitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0)
                    unitId = String.valueOf(unitData.get(i - 1).getId());
                else
                    unitId = "";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void getScrapColorAPI() {
        new APIUtility().scrapColor(context, false, new APIUtility.APIResponseListener<ScrapColorResponseWrapper>() {
            @Override
            public void onReceiveResponse(ScrapColorResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    colorData.clear();
                    colorData.addAll(response.getData());
                    setScrapColor();
                }
            }

            @Override
            public void onStatusFailed(ScrapColorResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setScrapColor() {
        colorList.clear();
        colorList.add(getString(R.string.color_of_scrap));
        for (int i = 0; i < colorData.size(); i++)
            colorList.add(colorData.get(i).getColor_name());

        ArrayAdapter colorAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, colorList);
        colorAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.colorSpinner.setAdapter(colorAdapter);

        binding.colorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0)
                    colorId = String.valueOf(colorData.get(i - 1).getId());
                else
                    colorId = "";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void getApplication() {
        new APIUtility().applicationType(context, false, new APIUtility.APIResponseListener<ApplicationResponseWrapper>() {
            @Override
            public void onReceiveResponse(ApplicationResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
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

    private void scrapFormAPI() {
        new APIUtility().scrapForm(context, false, new APIUtility.APIResponseListener<ScrapForm>() {
            @Override
            public void onReceiveResponse(ScrapForm response) {
                if (response != null & response.getStatus() == 200) {
                    if (isAdded()) {
                        scrapDataResponsesList.clear();
                        scrapDataResponsesList.addAll(response.getData());
                        setCondition();
                    }


                }
            }

            @Override
            public void onStatusFailed(ScrapForm response) {

            }

            @Override
            public void onFailure() {

            }
        });

    }

    private void setApplicationType() {
        application.clear();
        application.add(getString(R.string.select_application));
        for (int i = 0; i < applicationList.size(); i++)
            application.add(applicationList.get(i).getApplication_name());

        ArrayAdapter appAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, application);
        appAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.applicationSpinner.setAdapter(appAdapter);

        binding.applicationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0) {
                    applicationId = binding.applicationSpinner.getSelectedItem().toString();
                } else
                    applicationId = "";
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

        ArrayAdapter washedAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, washedList);
        washedAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.washedSpinner.setAdapter(washedAdapter);

        binding.washedSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0) {
                    if (binding.washedSpinner.getSelectedItem().equals(getString(R.string.washed))) {
                        washedId = "1";
                        binding.shortage.setVisibility(View.VISIBLE);
                        binding.shortage.setHint(getString(R.string.please_enter_moisture));
                    } else if (binding.washedSpinner.getSelectedItem().equals(getString(R.string.unwashed))) {
                        washedId = "0";
                        binding.shortage.setVisibility(View.VISIBLE);
                        binding.shortage.setHint(getString(R.string.please_enter_shortage));
                    } else {
                        binding.shortage.setVisibility(View.GONE);
                    }
                } else {
                    binding.shortage.setVisibility(View.GONE);
                    washedId = "";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.postButton:
                validate();
                break;
            case R.id.scrapType:
                Intent intent = new Intent(context, ScrapTypeActivity.class);
                startActivityForResult(intent, 201);
                break;
            case R.id.locationView:
                binding.locationView.setEnabled(false);
                requestPermission();
                break;
            case R.id.addImageButton:
                if (!istrue) {
//                    checkPermission();
                    selectImage();
                }

//                selectImage();
                break;
        }
    }
    public static String getReadMediaPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return Manifest.permission.READ_MEDIA_IMAGES;
        } else {
            return Manifest.permission.READ_EXTERNAL_STORAGE;
        }
    }

//    private void checkPermission() {
//        String[] permission =
//                new String[]{
//                        Manifest.permission.CAMERA,
//                        getReadMediaPermission(),
//                        Manifest.permission.WRITE_EXTERNAL_STORAGE};
//        istrue = CommonUtils.requestMultiplePermissions(context, permission);
//       /* if (!istrue) {
//            new AlertDialog.Builder(context)
//                    .setMessage("Please allow permission")
//                    .setTitle("Alert")
//                    .setCancelable(false)
//                    .setNegativeButton("Cancel", (dialog, btn) -> {
//                        activity.onBackPressed();
//                    })
//                    .setNeutralButton(android.R.string.ok,
//                            (dialog, whichButton) -> {
//                                Intent intent = new Intent();
//                                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
//                                Uri uri = Uri.fromParts("package", activity.getPackageName(), null);
//                                intent.setData(uri);
//                                context.startActivity(intent);
//                            }).show();
//        }*/
//
//
//    }

    private void selectImage() {
//        Intent intent = new Intent(getActivity(), FilePickerActivity.class);
//        intent.putExtra(FilePickerActivity.CONFIGS, new Configurations.Builder()
//                .setCheckPermission(istrue)
//                .setSuffixes("jpg,png")
//                .setSingleChoiceMode(false)
//                .setShowImages(true)
//                .setShowFiles(true)
//                .setShowAudios(false)
//                .setSelectedMediaFiles(docList)
//                .setShowVideos(false)
//                .setIgnoreNoMedia(false)
//                .enableVideoCapture(false)
//                .enableImageCapture(true)
//                .setIgnoreHiddenFile(true)
//                .setMaxSelection(5)
//                .build());
//        startActivityForResult(intent, CUSTOM_REQUEST_CODE);

        String[] permission = new String[]{};
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permission = new String[]{Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.CAMERA};
        } else
            permission = new String[]{Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE};


        if (ContextCompat.checkSelfPermission(context,Manifest.permission.CAMERA)== PackageManager.PERMISSION_GRANTED
                && (ContextCompat.checkSelfPermission(context,Manifest.permission.READ_EXTERNAL_STORAGE)== PackageManager.PERMISSION_GRANTED) || ContextCompat.checkSelfPermission(context,Manifest.permission.READ_MEDIA_IMAGES)== PackageManager.PERMISSION_GRANTED) {
            openImagePicker();
        } else {
            requestPermissions(permission,100);
            Toast.makeText(context,getString(R.string.allow_permission), Toast.LENGTH_SHORT).show();
        }
    }

    private void openImagePicker() {

        dialog = new Dialog(context, R.style.Theme_Design_BottomSheetDialog);
        LayoutInflater layoutInflater = LayoutInflater.from(context);
        ImagePickerLayoutBinding binding1 = DataBindingUtil.inflate(layoutInflater, R.layout.image_picker_layout, null, false);
        dialog.setContentView(binding1.getRoot());

        Window window = dialog.getWindow();
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        //File imageFile = null;

        binding1.camera.setOnClickListener(view -> {
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.TITLE, "New Picture");
            values.put(MediaStore.Images.Media.DESCRIPTION, "From your Camera");
            imageUri = context.getContentResolver().insert(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startForCamera.launch(takePictureIntent);
            dialog.dismiss();
        });
        binding1.gallery.setOnClickListener(view -> {


            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startForImageGallery.launch(intent);
            dialog.dismiss();

        });
        dialog.show();
    }

    private ActivityResultLauncher<Intent> startForImageGallery = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result ->{



        if (result.getResultCode() == Activity.RESULT_OK) {
            Intent data = result.getData();
            if (data.getClipData() != null) {
                for (int i = 0; i < data.getClipData().getItemCount(); i++) {
                    Uri imageUri = data.getClipData().getItemAt(i).getUri();
                    imgPath = String.valueOf(CommonUtils.createFileSmall(getRealPathFromURI(context, imageUri), context));
                    // Preferences.setPreference(TrackOrderActivity2.this,PrefEntity.IMAGEPATH,imgPath);
                    imageList.add(imgPath);
                    setImageAdapter();                    // Glide.with(TrackOrderActivity2.this).load(imgPath).into(binding.imgUploaded);
                }
            } else {
                Uri fileUri = data.getData();
                if (!fileUri.getPath().isEmpty()) {
                    imgPath = String.valueOf(CommonUtils.createFileSmall(getRealPathFromURI(context, fileUri), context));
                    // Preferences.setPreference(TrackOrderActivity2.this,PrefEntity.IMAGEPATH,imgPath);
                }
                imageList.add(imgPath);
                setImageAdapter();
            }

//            Log.e("TAG", "imagePath: " + imgPath);

            //  Toast.makeText(TrackOrderActivity2.this,"sdfghgfsda"+SingletonClass.getInstance().sourceLocation,Toast.LENGTH_LONG).show();


        }
    });

    private ActivityResultLauncher<Intent> startForCamera=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result ->{


        if (result.getResultCode() == Activity.RESULT_OK) {
            Intent data = result.getData();
            Bitmap bitmap = (Bitmap) data.getExtras().get("data");
            imgPath = getRealPathFromURI(context,getImageUri1(context, bitmap));
//                        binding.secondImage.setImageBitmap(bitmap);
            imageList.add(imgPath);
            setImageAdapter();
        }

    });

    public Uri getImageUri1(Context inContext, Bitmap inImage) {
       /*ByteArrayOutputStream bytes = new ByteArrayOutputStream();

        inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes);

        String path = MediaStore.Images.Media.insertImage(inContext.getContentResolver(), inImage, "Title" + System.currentTimeMillis(), null);
        return Uri.parse(path);
   */
        String path = "";
        try {
            path = MediaStore.Images.Media.insertImage(context.getContentResolver(), inImage, "Cargome" + System.currentTimeMillis(), null);
        } catch (Exception e) {

        }

        return Uri.parse(path);
    }

    private void validate() {
        if (!binding.Price.getText().toString().trim().isEmpty()) {
            priceLimit = Float.parseFloat(binding.Price.getText().toString());
        }
        if (scrapTypeId.equals("") || scrapTypeId == null)
            CommonUtils.alertForTitle(context, getString(R.string.select_type_of_scrap), getString(R.string.custom_buyer_request));
//        else if (colorId.equals("") || colorId==null)
//            CommonUtils.alertForTitle(context,getString(R.string.select_type_of_color));
        else if (binding.scrapTypeColor.getText().toString().trim().isEmpty())
            CommonUtils.alertForTitle(context, getString(R.string.please_enter_color_of_scrap), getString(R.string.custom_buyer_request));
        else if (applicationId.equals("") || applicationId == null)
            CommonUtils.alertForTitle(context, getString(R.string.please_choose_the_application), getString(R.string.custom_buyer_request));
        else if (unitId.equals("") || unitId == null)
            CommonUtils.alertForTitle(context, getString(R.string.please_select_unit_type), getString(R.string.custom_buyer_request));
        else if (binding.requireQuantity.getText().toString().trim().isEmpty())
            CommonUtils.alertForTitle(context, getString(R.string.please_enter_required_quantity), getString(R.string.custom_buyer_request));
        else if (binding.requireQuantity.getText().toString().trim().equals("0"))
            CommonUtils.alertForTitle(context, getString(R.string.quantity_geater_than_zero), getString(R.string.custom_buyer_request));
        else if (washedId.equals("") || washedId == null)
            CommonUtils.alertForTitle(context, getString(R.string.please_select_washed_status), getString(R.string.custom_buyer_request));
        else if (binding.shortage.getText().toString().trim().isEmpty()) {
            if (washedId.equals("1"))
                CommonUtils.alertForTitle(context, getString(R.string.please_enter_moisture), getString(R.string.custom_buyer_request));
            else if (washedId.equals("0"))
                CommonUtils.alertForTitle(context, getString(R.string.please_enter_shortage), getString(R.string.custom_buyer_request));
        } else if (washedId.equals("0") && Float.parseFloat(binding.shortage.getText().toString()) > 50) {
            binding.shortage.setError("Value Must be less then or equal to 50");
            binding.shortage.requestFocus();
        } else if (washedId.equals("1") && Float.parseFloat(binding.shortage.getText().toString()) > 50) {
            binding.shortage.setError("Value Must be less then or equal to 50");
            binding.shortage.requestFocus();
        } else if (supplyType.equals("") || supplyType == null)
            CommonUtils.alertForTitle(context, getString(R.string.select_supply_type), getString(R.string.custom_buyer_request));
        else if (binding.locationView.getText().toString().trim().equals(""))
            CommonUtils.alertForTitle(context, getString(R.string.please_select_location), getString(R.string.custom_buyer_request));
        else if (binding.Price.getText().toString().trim().isEmpty())
            CommonUtils.alertForTitle(context, getString(R.string.please_enter_price_unit), getString(R.string.custom_buyer_request));
        else if (priceLimit <= 0.0)
            CommonUtils.alertForTitle(context, getString(R.string.price_geater_than_zero), getString(R.string.custom_buyer_request));
        else if (condition.equals("") || condition == null)
            CommonUtils.alertForTitle(context, getString(R.string.please_choose_scrap_form), getString(R.string.custom_buyer_request));
       /* else if (imageList.size() <= 0)
            CommonUtils.alertForTitle(context, getString(R.string.please_add_scrap_photos),getString(R.string.custom_buyer_request));*/
        else
            postRequestAPI(binding.requireQuantity.getText().toString().trim());
    }

    private void postRequestAPI(String quantity) {
        PurchaseRequest request = new PurchaseRequest();
        request.setScrap_type_id(Integer.parseInt(scrapTypeId));
//        request.setScrap_type_color_id(Integer.parseInt(colorId));
//        request.setScrap_type_color_id(binding.scrapTypeColor.getText().toString().trim());
//        request.setQuantity(quantity);
//        request.setWash_type(Integer.parseInt(washedId));
//        request.setAdditional_information(binding.information.getText().toString().trim());
//        request.setQuantity_unit_id(Integer.parseInt(unitId));
//        request.setApplication(applicationId);
//        request.setLatitude(lat);
//        request.setLongitude(lon);
//        request.setAddress(location);
//        request.setCity(city);
//        request.setState(state);
//        request.setPincode(pinCode);
//        if (washedId.equals("0"))
//            request.setShortage(binding.shortage.getText().toString().trim());
//        else if (washedId.equals("1"))
//            request.setMoisture(binding.shortage.getText().toString().trim());

        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        builder.addFormDataPart("scrap_type_id", scrapTypeId);
//      builder.addFormDataPart("scrap_type_color_id",colorId);
        builder.addFormDataPart("scrap_form_id", String.valueOf(condition));
        builder.addFormDataPart("scrap_color", binding.scrapTypeColor.getText().toString().trim());
        builder.addFormDataPart("application", applicationId);
        builder.addFormDataPart("quantity", quantity);
        builder.addFormDataPart("quantity_unit_id", unitId);
        builder.addFormDataPart("price", binding.Price.getText().toString().trim());
        builder.addFormDataPart("wash_type", washedId);
        if (washedId.equals("0"))
            builder.addFormDataPart("shortage", binding.shortage.getText().toString().trim());
        else if (washedId.equals("1"))
            builder.addFormDataPart("moisture", binding.shortage.getText().toString().trim());
        builder.addFormDataPart("additional_information", binding.information.getText().toString().trim());
        builder.addFormDataPart("latitude", lat);
        builder.addFormDataPart("longitude", lon);
//        builder.addFormDataPart("city", city);
//        builder.addFormDataPart("state", state);
//        builder.addFormDataPart("address", location);
//        builder.addFormDataPart("pincode", pinCode);
        // builder.addFormDataPart("condition_of_scrap", condition);
        builder.addFormDataPart("supply_type", supplyType);

        for (int i = 0; i < imageList.size(); i++) {
            File file = new File(imageList.get(i));
            builder.addFormDataPart("images[]", file.getName() + System.currentTimeMillis(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        }

        final MultipartBody requestBody = builder.build();
        new APIUtility().purchaseRequest(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), requestBody, new APIUtility.APIResponseListener<PurchaseRequestResponseWrapper>() {
            @Override
            public void onReceiveResponse(PurchaseRequestResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    CommonUtils.alert(context, response.getMessage());
                    activity.isRequestClick = false;
                    TabLayout tabLayout = getActivity().findViewById(R.id.tabs);
                    tabLayout.getTabAt(0).select();
                }
            }

            @Override
            public void onStatusFailed(PurchaseRequestResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 201) {
            if (data != null) {
                scrapTypeName = data.getStringExtra("name");
                scrapTypeId = data.getStringExtra("id");
                binding.scrapType.setText(scrapTypeName);
//                getScrapColorAPI(scrapTypeId);
            }
        }

        if (requestCode == 200) {
            if (resultCode == RESULT_OK) {
                if (data != null || data.getStringExtra("address") != null || data.getStringExtra("address").length() > 0) {
                    binding.locationView.setText(data.getStringExtra("address"));
                    binding.locationView.setText(data.getStringExtra("address"));
                    lat = String.valueOf(data.getDoubleExtra("lat", 0));
                    lon = String.valueOf(data.getDoubleExtra("lon", 0));
                    city = data.getStringExtra("city");
                    state = data.getStringExtra("state");
                    pinCode = data.getStringExtra("pincode");
                    location = data.getStringExtra("address");
                }
            }
        }
        if (requestCode == CUSTOM_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            imageList.clear();
            docList = new ArrayList<>();
            docList = data.getParcelableArrayListExtra(FilePickerActivity.MEDIA_FILES);
            if (docList.size() > 0) {
                for (int i = 0; i < docList.size(); i++) {
                    Log.d(TAG, "onActivityResult: " + docList.get(i).getPath());
                    imageList.add(CommonUtils.createFileSmall(docList.get(i).getPath(), context).getPath());
                    setImageAdapter();
                }
            } else {
                Toast.makeText(context, getString(R.string.image_not_selected), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        binding.locationView.setEnabled(true);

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

    private void setImageAdapter() {
        imageAdapter = new ImageAdapter(context, imageList, docList, false);
        binding.imageRecycler.setLayoutManager(new LinearLayoutManager(context, RecyclerView.HORIZONTAL, false));
        binding.imageRecycler.setAdapter(imageAdapter);
    }

    private void setSupplyType() {
        supplyList.clear();
        supplyList.add(getString(R.string.type_of_supply));
        supplyList.add(getString(R.string.ongoing));
        supplyList.add(getString(R.string.one_time));

        ArrayAdapter supAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, supplyList);
        supAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.supplyTypeSpinner.setAdapter(supAdapter);

        binding.supplyTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0) {
                    supplyType = binding.supplyTypeSpinner.getSelectedItem().toString();
                } else
                    supplyType = "";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void setCondition() {
        ArrayList<String> scrapFormList = new ArrayList<>();
        scrapFormList.add("Scrap Form");
        for (int i = 0; i < scrapDataResponsesList.size(); i++) {
            scrapFormList.add(scrapDataResponsesList.get(i).getScrap_form_name());
        }

        ArrayAdapter supAdapter = new ArrayAdapter(getActivity(), R.layout.spinner_item, scrapFormList);
        supAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.idScrapFormSpinner.setAdapter(supAdapter);

        binding.idScrapFormSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != 0) {
                    condition = String.valueOf(scrapDataResponsesList.get(i - 1).getId());
                    Log.d(TAG, "onItemSelected: " + condition + " " + binding.idScrapFormSpinner.getSelectedItem().toString());
                } else
                    condition = "";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
}