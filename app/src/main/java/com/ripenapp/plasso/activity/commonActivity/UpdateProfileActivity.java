package com.ripenapp.plasso.activity.commonActivity;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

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
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.jaiselrahman.filepicker.activity.FilePickerActivity;
import com.jaiselrahman.filepicker.config.Configurations;
import com.jaiselrahman.filepicker.model.MediaFile;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityUpdateProfileBinding;
import com.ripenapp.plasso.databinding.ImagePickerLayoutBinding;
import com.ripenapp.plasso.modelClass.editProfile.EditProfileResponseWrapper;
import com.ripenapp.plasso.modelClass.gstVerify.request.GSTRequest;
import com.ripenapp.plasso.modelClass.gstVerify.response.GSTResponseWrapper;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.AppController;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.Constant;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.ripenapp.plasso.utils.CommonUtils.getRealPathFromURI;

public class UpdateProfileActivity extends AppCompatActivity {
    private static final int CUSTOM_REQUEST_CODE = 2;
    ActivityUpdateProfileBinding binding;
    private Context context;
    private Dialog dialog;
    private String imgPath="";
    private Uri imageUri;
    private boolean isGSTUpdate, isPANUpdate,isTrue;
    private ArrayList<MediaFile> doclist = new ArrayList<>();
    private String path = "", verifiedCompany = "", verifiedPan = "";
    private LoginResponseData loginResponseData = new LoginResponseData();
    private static final String TAG = "UpdateProfileActivity";
    private JSONObject jsonObject;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_update_profile);
        setListener();
        verifyGST(binding.gstNumber.getText().toString());
    }

    private void setListener() {
        context = UpdateProfileActivity.this;
//        checkPermission();
        loginResponseData = (LoginResponseData) getIntent().getSerializableExtra("data");
        setData(loginResponseData);
        binding.backButton.setOnClickListener(view -> finish());
        binding.postButton.setOnClickListener(view -> validate());
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            binding.camera.setOnClickListener(view -> selectPicture());
        }
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            binding.camera.setOnClickListener(view -> selectPicture());
//        }

        binding.panNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence panSequence, int start, int before, int count) {
                if (panSequence.toString().trim().length() == 10) {
                    if (CommonUtils.verifyPAN(binding.panNumber.getText().toString())) {
                        isPANUpdate = true;
                        binding.panCheck.setImageResource(R.drawable.check);
                    } else {
                        isPANUpdate = false;
                        binding.panNumber.setError("Invalid PAN number. Ex: ABCDE1234F");
                    }
                } else {
                    isPANUpdate = false;
                    binding.panCheck.setImageResource(0);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


        binding.gstNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() == 15) {
                    if (CommonUtils.verifyGSTN(binding.gstNumber.getText().toString())) {
                        verifyGST(charSequence.toString());
                        binding.gstCheck.setImageResource(R.drawable.check);
                        binding.gstCheck.setImageResource(0);
                    } else {
                        binding.gstNumber.setError("Invalid GST number. Ex: 12ABCDE1234F6Z7");
                    }
                } else {
                    binding.gstCheck.setImageResource(0);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
    }

    private void verifyGST(String gst) {
        new APIUtility().showDialog(context, true);
        GSTRequest gstRequest = new GSTRequest();
        gstRequest.setGstNo(gst);
        gstRequest.setKey_secret(getString(R.string.gst_key));
        try {
            jsonObject = new JSONObject(new Gson().toJson(gstRequest));
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, Constant.GST_URL, jsonObject, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                new APIUtility().dismissDialog(true);
                Log.d(TAG, "onResponse: " + new Gson().toJson(response));
                GSTResponseWrapper gstWrapper = new Gson().fromJson(response.toString(), GSTResponseWrapper.class);
                if (gstWrapper.getError() != null) {
                    binding.gstNumber.setError("GST number not found");
                    binding.gstCheck.setImageResource(0);
                } else {
//                    Log.i("TAG", "onResponse: " + new Gson().toJson(gstWrapper));
                    verifiedCompany = gstWrapper.getTaxpayerInfo().getLgnm();
                    verifiedPan = gstWrapper.getTaxpayerInfo().getPanNo();
                    binding.gstCheck.setImageResource(R.drawable.check);

                }
            }
        }, error -> Log.i("TAG", "onErrorResponse: " + new Gson().toJson(error))) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> map = new HashMap<>();
                map.put("Content-Type", "application/json");
                return map;
            }
        };
        AppController.getInstance().addToRequestQueue(jsonObjectRequest);
    }

    private void setData(LoginResponseData data) {
        binding.name.setText(data.getName());
        binding.phoneNumber.setText("+91 " + data.getMobile_no());
        binding.companyName.setText(data.getCompany_name());
        binding.emailAddress.setText(data.getEmail());
        binding.gstNumber.setText(data.getGst_no());
        binding.panNumber.setText(data.getPan_no());

        if (data.getImage() != null && !data.getImage().equals(""))
            Glide.with(context).load(data.getImage()).placeholder(R.mipmap.bitmap).into(binding.profileImage);
    }

    private void validate() {
        String name = binding.name.getText().toString().trim();
        String namePattern = "[a-zA-Z ]+";

        if (binding.name.getText().toString().trim().isEmpty())
            CommonUtils.alert(context, getString(R.string.enter_your_name));
        else if (!name.matches(namePattern)) {
            CommonUtils.alert(context, getString(R.string.incorrect_name));
        } else if (binding.companyName.getText().toString().trim().isEmpty())
            CommonUtils.alert(context, getString(R.string.enter_company_name));
        else if (binding.emailAddress.getText().toString().trim().isEmpty())
            CommonUtils.alert(context, getString(R.string.enter_email_address));
        else if (!CommonUtils.isEmailValid(binding.emailAddress.getText().toString()))
            CommonUtils.alert(this, getString(R.string.enter_valid_email_address));
        else if (binding.gstNumber.getText().toString().length() != 15)
            CommonUtils.alert(this, getString(R.string.gst_digit));
        else if (!binding.companyName.getText().toString().trim().equalsIgnoreCase(verifiedCompany)) {
            Log.d(TAG, "validate: " + verifiedCompany);
            CommonUtils.alert(this, "This company name is not matching to your GST detail");
            binding.companyName.requestFocus();
        } /*else if (!binding.panNumber.getText().toString().trim().equals(verifiedPan)) {
            CommonUtils.alert(this, "This PAN number is not matching to your GST detail");
        }*/ else {
            Log.d(TAG, "validate: " + verifiedCompany);
            editProfileDetail();
        }
    }

    private void editProfileDetail() {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        builder.addFormDataPart("name", binding.name.getText().toString());
        builder.addFormDataPart("email", binding.emailAddress.getText().toString());
        builder.addFormDataPart("mobile_no", loginResponseData.getMobile_no());
        builder.addFormDataPart("company_name", binding.companyName.getText().toString());
//        if (loginResponseData.getPan_no() != null)
//            builder.addFormDataPart("pan_no", loginResponseData.getPan_no());
//        else
//            builder.addFormDataPart("pan_no", binding.panNumber.getText().toString());
        builder.addFormDataPart("gst_no", binding.gstNumber.getText().toString());

        if (path != null && !path.equals("")) {
            File fileCoverImage = new File(path);
            builder.addFormDataPart("image", fileCoverImage.getName() + System.currentTimeMillis(), RequestBody.create(MediaType.parse("multipart/form-data"), fileCoverImage));
        }
        final MultipartBody requestBody = builder.build();
        Log.e(TAG, "sellerRequest: " + new Gson().toJson(requestBody));


        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {            //for buyer
            new APIUtility().buyerEdit(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), requestBody, new APIUtility.APIResponseListener<EditProfileResponseWrapper>() {
                @Override
                public void onReceiveResponse(EditProfileResponseWrapper response) {
                    if (response != null && response.getStatus() == 200) {
                        if (response.getData().getStatus() != null && response.getData().getStatus().equals("1"))
                            CommonUtils.showToast(context, getString(R.string.already_requested));
                        else
                            CommonUtils.showToast(context, getString(R.string.profile_will_updated));
                        onBackPressed();
                    }
                }

                @Override
                public void onStatusFailed(EditProfileResponseWrapper response) {
                    CommonUtils.alert(context, response.getMessage());
                }

                @Override
                public void onFailure() {
                    CommonUtils.alert(context, getString(R.string.somethingwentwrong));
                }
            });
        } else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
            new APIUtility().sellerEdit(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), requestBody, new APIUtility.APIResponseListener<EditProfileResponseWrapper>() {
                @Override
                public void onReceiveResponse(EditProfileResponseWrapper response) {
                    if (response != null && response.getStatus() == 200) {
                        if (response.getData().getStatus() != null && response.getData().getStatus().equals("1"))
                            CommonUtils.showToast(context, getString(R.string.already_requested));
                        else
                            CommonUtils.showToast(context, getString(R.string.profile_will_updated));
                        onBackPressed();
                    }
                }

                @Override
                public void onStatusFailed(EditProfileResponseWrapper response) {
                    CommonUtils.alert(context, response.getMessage());
                }

                @Override
                public void onFailure() {
                    CommonUtils.alert(context, getString(R.string.somethingwentwrong));
                }
            });
        }
    }


//    private void checkPermission() {
//        String[] permission = new String[]{
//                Manifest.permission.CAMERA,
//                Manifest.permission.READ_EXTERNAL_STORAGE,
//                Manifest.permission.WRITE_EXTERNAL_STORAGE};
//        isTrue = CommonUtils.requestMultiplePermissions(context, permission);
//    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void selectPicture() {
//        Intent intent = new Intent(context, FilePickerActivity.class);
//        intent.putExtra(FilePickerActivity.CONFIGS, new Configurations.Builder()
//                .setCheckPermission(isTrue)
//                .setSelectedMediaFiles(doclist)
//                .setSuffixes("jpg,png")
//                .setSingleChoiceMode(false)
//                .setShowFiles(true)
//                .setShowImages(true)
//                .setShowAudios(false)
//                .setShowVideos(false)
//                .setIgnoreNoMedia(false)
//                .enableVideoCapture(false)
//                .enableImageCapture(true)
//                .setIgnoreHiddenFile(true)
//                .setMaxSelection(1)
//                .build());
//        startActivityForResult(intent, CUSTOM_REQUEST_CODE);

        String[] permission = new String[]{};
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permission = new String[]{Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.CAMERA};
        } else
            permission = new String[]{Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE};


        if (ContextCompat.checkSelfPermission(this,Manifest.permission.CAMERA)== PackageManager.PERMISSION_GRANTED
                && (ContextCompat.checkSelfPermission(this,Manifest.permission.READ_EXTERNAL_STORAGE)== PackageManager.PERMISSION_GRANTED) || ContextCompat.checkSelfPermission(this,Manifest.permission.READ_MEDIA_IMAGES)== PackageManager.PERMISSION_GRANTED) {
            openImagePicker();
        } else {
            requestPermissions(permission,100);
            Toast.makeText(UpdateProfileActivity.this, getString(R.string.allow_permission), Toast.LENGTH_SHORT).show();
        }
    }

    private void openImagePicker() {

        dialog = new Dialog(this, R.style.Theme_Design_BottomSheetDialog);
        LayoutInflater layoutInflater = LayoutInflater.from(this);
        ImagePickerLayoutBinding binding1 = DataBindingUtil.inflate(layoutInflater, R.layout.image_picker_layout, null, false);
        dialog.setContentView(binding1.getRoot());


        Window window = dialog.getWindow();
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        //File imageFile = null;

        binding1.camera.setOnClickListener(view -> {
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.TITLE, "New Picture");
            values.put(MediaStore.Images.Media.DESCRIPTION, "From your Camera");
            imageUri = getContentResolver().insert(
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CUSTOM_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            doclist = new ArrayList<>();
            doclist = data.getParcelableArrayListExtra(FilePickerActivity.MEDIA_FILES);
            if (doclist.size() > 0) {
                path = doclist.get(0).getPath();
                Glide.with(context).load(path).placeholder(R.mipmap.bitmap).into(binding.profileImage);
            } else {
                Toast.makeText(context, getString(R.string.image_not_selected), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private ActivityResultLauncher<Intent> startForCamera=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result ->{


        if (result.getResultCode() == Activity.RESULT_OK) {
            Intent data = result.getData();
            Bitmap bitmap = (Bitmap) data.getExtras().get("data");
            imgPath = getRealPathFromURI(this,getImageUri1(UpdateProfileActivity.this, bitmap));
//                        binding.secondImage.setImageBitmap(bitmap);
            Glide.with(UpdateProfileActivity.this).load(imgPath).into(binding.profileImage);
        }

    });

    private ActivityResultLauncher<Intent> startForImageGallery = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result ->{



        if (result.getResultCode() == Activity.RESULT_OK) {
            Intent data = result.getData();
            if (data.getClipData() != null) {
                for (int i = 0; i < data.getClipData().getItemCount(); i++) {
                    Uri imageUri = data.getClipData().getItemAt(i).getUri();
                    imgPath = String.valueOf(CommonUtils.createFileSmall(getRealPathFromURI(UpdateProfileActivity.this, imageUri), UpdateProfileActivity.this));
                    // Preferences.setPreference(TrackOrderActivity2.this,PrefEntity.IMAGEPATH,imgPath);
                    Glide.with(UpdateProfileActivity.this).load(/*Preferences.getPreference(TrackOrderActivity2.this,PrefEntity.IMAGEPATH)*/imgPath).into(binding.profileImage);
                    // Glide.with(TrackOrderActivity2.this).load(imgPath).into(binding.imgUploaded);
                }
            } else {
                Uri fileUri = data.getData();
                if (!fileUri.getPath().isEmpty()) {
                    imgPath = String.valueOf(CommonUtils.createFileSmall(getRealPathFromURI(UpdateProfileActivity.this, fileUri), UpdateProfileActivity.this));
                    // Preferences.setPreference(TrackOrderActivity2.this,PrefEntity.IMAGEPATH,imgPath);
                }
                Glide.with(UpdateProfileActivity.this).load(fileUri).into(binding.profileImage);

            }

//            Log.e("TAG", "imagePath: " + imgPath);

            //  Toast.makeText(TrackOrderActivity2.this,"sdfghgfsda"+SingletonClass.getInstance().sourceLocation,Toast.LENGTH_LONG).show();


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
}