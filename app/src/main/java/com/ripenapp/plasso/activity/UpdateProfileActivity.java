package com.ripenapp.plasso.activity;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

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
import com.ripenapp.plasso.modelClass.editProfile.EditProfileResponseWrapper;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;

public class UpdateProfileActivity extends BaseActivity {
    private static final int CUSTOM_REQUEST_CODE = 2;
    ActivityUpdateProfileBinding binding;
    private Context context;
    private boolean isGSTValid;
    private ArrayList<MediaFile> doclist = new ArrayList<>();
    private String path="";
    private LoginResponseData loginResponseData = new LoginResponseData();
    private static final String TAG = "UpdateProfileActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);

        binding = DataBindingUtil.setContentView(this,R.layout.activity_update_profile);
        setListener();
    }

    private void setListener() {
        context = UpdateProfileActivity.this;
        checkPermission();
        loginResponseData =(LoginResponseData) getIntent().getSerializableExtra("data");
        setData(loginResponseData);
        binding.backButton.setOnClickListener(view -> finish());
        binding.postButton.setOnClickListener(view -> validate());
        binding.camera.setOnClickListener(view -> selectPicture());
        binding.gstNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() == 15) {
                    if (CommonUtils.verifyGSTN(binding.gstNumber.getText().toString()))
                    {
//                        verifyGST(charSequence.toString());
                        binding.gstCheck.setImageResource(R.drawable.check);
//                        binding.gstCheck.setImageResource(0);
                    } else
                    {
                        isGSTValid = false;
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

    private void setData(LoginResponseData data) {
        binding.name.setText(data.getName());
        binding.phoneNumber.setText("+91 "+data.getMobile_no());
        binding.companyName.setText(data.getCompany_name());
        binding.emailAddress.setText(data.getEmail());
        binding.gstNumber.setText(data.getGst_no());

        if (data.getImage()!=null && !data.getImage().equals(""))
            Glide.with(context).load(data.getImage()).placeholder(R.mipmap.bitmap).into(binding.profileImage);
    }

    private void validate() {
        if (binding.name.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_your_name));
        else if (binding.companyName.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_company_name));
        else if (binding.emailAddress.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_email_address));
        else if (!CommonUtils.isEmailValid(binding.emailAddress.getText().toString()))
            CommonUtils.alert(this, getString(R.string.enter_valid_email_address));
        else if (binding.gstNumber.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_gst_no));
        else if (binding.gstNumber.getText().toString().length() != 15)
            CommonUtils.alert(this, getString(R.string.gst_digit));
        else
        {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            builder.setType(MultipartBody.FORM);

            builder.addFormDataPart("name",binding.name.getText().toString());
            builder.addFormDataPart("email",binding.emailAddress.getText().toString());
            builder.addFormDataPart("mobile_no",loginResponseData.getMobile_no());
            builder.addFormDataPart("company_name",binding.companyName.getText().toString());
            builder.addFormDataPart("pan_no",loginResponseData.getPan_no());
            builder.addFormDataPart("gst_no",binding.gstNumber.getText().toString());

            if (path != null && !path.equals("")) {
                File fileCoverImage = new File(path);
                builder.addFormDataPart("image", fileCoverImage.getName() + System.currentTimeMillis(), RequestBody.create(MediaType.parse("multipart/form-data"), fileCoverImage));
            }
            final MultipartBody requestBody = builder.build();

            editProfileDetail(requestBody);
        }
    }

    private void editProfileDetail(MultipartBody requestBody) {
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {            //for buyer
            new APIUtility().buyerEdit(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), requestBody, new APIUtility.APIResponseListener<EditProfileResponseWrapper>() {
                @Override
                public void onReceiveResponse(EditProfileResponseWrapper response) {
                    if (response!=null && response.getStatus()==200)
                    {
                        if (response.getData().getStatus()!=null && response.getData().getStatus().equals("1"))
                            CommonUtils.showToast(context,getString(R.string.already_requested));
                        else
                            CommonUtils.showToast(context,getString(R.string.profile_will_updated));
                        onBackPressed();
                    }
                }

                @Override
                public void onStatusFailed(EditProfileResponseWrapper response) {
                    CommonUtils.alert(context,response.getMessage());
                }

                @Override
                public void onFailure() {
                    CommonUtils.alert(context,getString(R.string.somethingwentwrong));
                }
            });
        }


        else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1")) {
            new APIUtility().sellerEdit(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), requestBody, new APIUtility.APIResponseListener<EditProfileResponseWrapper>() {
                @Override
                public void onReceiveResponse(EditProfileResponseWrapper response) {
                    if (response!=null && response.getStatus()==200)
                    {
                        if (response.getData().getStatus()!=null && response.getData().getStatus().equals("1"))
                            CommonUtils.showToast(context,getString(R.string.already_requested));
                        else
                            CommonUtils.showToast(context,getString(R.string.profile_will_updated));
                        onBackPressed();
                    }
                }

                @Override
                public void onStatusFailed(EditProfileResponseWrapper response) {
                    CommonUtils.alert(context,response.getMessage());
                }

                @Override
                public void onFailure() {
                    CommonUtils.alert(context,getString(R.string.somethingwentwrong));
                }
            });
        }
    }


    private void checkPermission() {
        String[] permission = new String[]{
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};
        CommonUtils.requestMultiplePermissions(context, permission);
    }

    private void selectPicture() {
        Intent intent = new Intent(context, FilePickerActivity.class);
        intent.putExtra(FilePickerActivity.CONFIGS, new Configurations.Builder()
                .setCheckPermission(true)
                .setSelectedMediaFiles(doclist)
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
                .setMaxSelection(1)
                .build());
        startActivityForResult(intent, CUSTOM_REQUEST_CODE);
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
}