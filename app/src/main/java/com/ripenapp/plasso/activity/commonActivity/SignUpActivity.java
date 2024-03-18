package com.ripenapp.plasso.activity.commonActivity;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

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
import com.ripenapp.plasso.activity.buyerActivity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.MapActivity;
import com.ripenapp.plasso.activity.sellerActivity.SellerDashboardActivity;
import com.ripenapp.plasso.databinding.ActivitySignUpBinding;
import com.ripenapp.plasso.modelClass.gstVerify.request.GSTRequest;
import com.ripenapp.plasso.modelClass.gstVerify.response.GSTResponseWrapper;
import com.ripenapp.plasso.modelClass.signUp.response.SignUpResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.AppController;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.Constant;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;

public class SignUpActivity extends BaseActivity implements View.OnClickListener {
    private static final int CUSTOM_REQUEST_CODE = 2;
    private static int is_signup = 0;
    ActivitySignUpBinding binding;
    private Intent intent;
    private List<String> businessList = new ArrayList<>();
    private Context context;
    private String businessType = "", name = "", companyName = "", panNumber = "", gstNumber = "", email = "", location = "", lat = "", lon = "",
            city = "", state = "", pincode = "", number = "";
    private JSONObject jsonObject;
    private boolean isPanValid = false;
    private boolean isGSTValid = false,isChecked = false;
    private ArrayList<MediaFile> doclist = new ArrayList<>();
    public static String CLIENT_SECRET_KEY_FOR_GST_VERIFICATION = "Wyw3af2fKHUtbfFBziOyv4XZIVR2";
    private String path = "", verifiedPan = "", verifiedCompany = "",verifiedTradeName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_sign_up);
        context = SignUpActivity.this;
        setListener();
        setTermAndCondition();
    }

    private void setListener() {
//        checkPermission();
        number = getIntent().getStringExtra("number");
        name = getIntent().getStringExtra("Name");
        email = getIntent().getStringExtra("Email");

        binding.backButton.setOnClickListener(this);
        binding.continueButton.setOnClickListener(this);
        binding.locationView.setOnClickListener(this);
        binding.camera.setOnClickListener(this);
        binding.idPanHoverImage.setOnClickListener(this);
        binding.idGstHoverImage.setOnClickListener(this);

        businessList.add(getString(R.string.select_type_of_business));
        businessList.add(getString(R.string.trader));
        businessList.add(getString(R.string.manufacturer));
        businessList.add(getString(R.string.recycler));


//        ArrayAdapter typeAdapter = new ArrayAdapter(this, R.layout.spinner_item, businessList);
//        typeAdapter.setDropDownViewResource(R.layout.spinner_item);
//        binding.businessType.setAdapter(typeAdapter);

//        binding.businessType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
//                if (binding.businessType.getSelectedItemPosition() != 0) {
//                    if (binding.businessType.getSelectedItem().equals(getString(R.string.trader)))
//                        businessType = "1";
//                    else if (binding.businessType.getSelectedItem().equals(getString(R.string.manufacturer)))
//                        businessType = "2";
//                    else if (binding.businessType.getSelectedItem().equals(getString(R.string.recycler)))
//                        businessType = "3";
//                } else
//                    businessType = "";
//            }

//            @Override
//            public void onNothingSelected(AdapterView<?> adapterView) {
//
//            }
//        });

       /* binding.panNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() == 10) {
                    if (CommonUtils.verifyPAN(binding.panNumber.getText().toString())) {
                        isPanValid = true;
                        binding.idPanHoverImage.setVisibility(View.GONE);
                        binding.panCheck.setImageResource(R.drawable.check);
                    } else {
                        isPanValid = false;
                        binding.panNumber.setError("Invalid PAN number. Ex: ABCDE1234F");
                    }
                } else {
                    isPanValid = false;
                    binding.panCheck.setImageResource(0);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });*/
        binding.idCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    isChecked = b;
                    changeButtonColor();
                Log.e("TAG", "onCheckedChanged: "+isChecked);


            }
        });

        binding.gstNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                try {
                    if (charSequence.toString().trim().length() == 15) {
                        if (CommonUtils.verifyGSTN(binding.gstNumber.getText().toString())) {
                            verifyGST(charSequence.toString());
                            binding.idPanHoverImage.setVisibility(View.GONE);
                            binding.gstCheck.setImageResource(R.drawable.check);
                            binding.gstCheck.setImageResource(0);
                            new APIUtility().showDialog(context, true);
                        } else {
                            isGSTValid = false;
                            binding.gstNumber.setError("Invalid GST number. Ex: 12ABCDE1234F6Z7");
                        }
                    } else {
                        binding.gstCheck.setImageResource(0);
                    }
                    if (charSequence.toString().trim().length() <= 15) {
                        changeButtonColor();
                    }

                } catch (Exception e) {
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
        binding.companyName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() >= 0) {
                    changeButtonColor();
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        binding.locationView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() > 0) {
                    changeButtonColor();
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


    }

    private void setTermAndCondition() {
        String text = getString(R.string.by_proceeding_plasso_app);
        SpannableString spannableString = new SpannableString(text);
        ClickableSpan privacy_policy = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type","2");
                startActivity(intent);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);
                ds.setColor(getResources().getColor(R.color.black));
            }
        };
        ClickableSpan term_condition = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type","3");
                startActivity(intent);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);
                ds.setColor(getResources().getColor(R.color.black));
            }
        };

        spannableString.setSpan(privacy_policy, 60, 74, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(term_condition, 79, 99, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        binding.idTermConditionText.setText(spannableString);
        binding.idTermConditionText.setMovementMethod(LinkMovementMethod.getInstance());
    }


    private void changeButtonColor() {
        if (isChecked && binding.companyName.getText().toString().trim().length() > 0 && binding.gstNumber.getText().toString().trim().length() == 15 && binding.locationView.getText().length() > 0)
            binding.continueButton.setBackgroundResource(R.drawable.button_color);
        else {
            binding.continueButton.setBackgroundResource(R.drawable.button_unselect);
        }

    }


    private void verifyGST(String gst) {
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
                GSTResponseWrapper gstWrapper = new Gson().fromJson(response.toString(), GSTResponseWrapper.class);
                if (gstWrapper.getError() != null) {
                    isGSTValid = false;
                    binding.gstNumber.setError("GST number not found");
                    binding.gstCheck.setImageResource(0);
                } else {
                    isGSTValid = true;
                    verifiedCompany = gstWrapper.getTaxpayerInfo().getLgnm();
                    verifiedTradeName = gstWrapper.getTaxpayerInfo().getTradeNam();
                    binding.companyName.setText(verifiedTradeName);
                    Log.i("TAG", "onErrorResponse123: " + new Gson().toJson(verifiedCompany));
                    Log.i("TAG", "onErrorResponse1234: " + new Gson().toJson(verifiedTradeName));
                    verifiedPan = gstWrapper.getTaxpayerInfo().getPanNo();
                    binding.idGstHoverImage.setVisibility(View.GONE);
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

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.backButton:
                finish();
                break;
            case R.id.continueButton:
                validate();
                break;
            case R.id.locationView:
                requestPermission();
                break;
            case R.id.camera:
                selectPicture();
                break;
            case R.id.idPanHoverImage:
                CommonUtils.alert(context, "This is not mandatory at the time of enrollment but with in one month you have to supplied this information otherwise you can not trade on this app.");
                break;

            case R.id.idGstHoverImage:
                CommonUtils.alert(context, "This is not mandatory at the time of enrollment but with in one month you have to supplied this information otherwise you can not trade on this app.");
                break;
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

    public void requestPermission() {
        Dexter.withContext(this)
                .withPermissions(ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent intent = new Intent(SignUpActivity.this, MapActivity.class);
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
                }).withErrorListener(error -> CommonUtils.alert(this, getString(R.string.somethingwentwrong)))
                .onSameThread()
                .check();
    }

    private void
    validate() {
        companyName = binding.companyName.getText().toString().trim();
        panNumber = binding.panNumber.getText().toString().trim();
        gstNumber = binding.gstNumber.getText().toString().trim();
        location = binding.locationView.getText().toString().trim();

        if (binding.companyName.getText().toString().trim().isEmpty())
            CommonUtils.alert(this, getString(R.string.enter_company_name));
       /* else if (businessType.equals("") || businessType.equals(getString(R.string.select_type_of_business)))
            CommonUtils.alert(this, getString(R.string.select_your_business_type));*/
        else if (binding.gstNumber.getText().toString().trim().isEmpty()) {
            CommonUtils.alert(this, getString(R.string.gst_number_required));
        } /*else if (!binding.gstNumber.getText().toString().trim().isEmpty() && binding.panNumber.getText().toString().trim().isEmpty()) {
            CommonUtils.alert(this,getString(R.string.pan_number_required));

        }*/ else if (!binding.gstNumber.getText().toString().trim().isEmpty()) {
            if (binding.gstNumber.getText().toString().length() != 15)
                CommonUtils.alert(this, getString(R.string.gst_digit));
            else if (!companyName.equalsIgnoreCase(verifiedCompany) && !companyName.equalsIgnoreCase(verifiedTradeName)) {
                CommonUtils.alert(this, "This company name is not matching to your GSTN detail");
                binding.companyName.requestFocus();
            } /*else if (!panNumber.equals(verifiedPan)) {
                CommonUtils.alert(this, "This PAN number is not matching to your GSTN detail");
                binding.panNumber.requestFocus();
            }*/ else if (location.equals(""))
                CommonUtils.alert(this, getString(R.string.select_address));
            else if (!isChecked) {
                CommonUtils.alert(this, getString(R.string.term_condition));
            } else
                getSignUpAPI();
        } else if (location.equals(""))
            CommonUtils.alert(this, getString(R.string.select_address));
        else
            getSignUpAPI();
    }

    private void getSignUpAPI() {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);

        builder.addFormDataPart("user_type", Preferences.getStringPreference(context, PrefEntity.LOGIN_AS));
        builder.addFormDataPart("mobile_no", number);
        builder.addFormDataPart("email", email);
        builder.addFormDataPart("name", name);
        builder.addFormDataPart("city", city);
        builder.addFormDataPart("state", state);
        builder.addFormDataPart("company_name", companyName);
        builder.addFormDataPart("business_type", String.valueOf(Preferences.getIntegerPreference(context, PrefEntity.Business_Type)));
        builder.addFormDataPart("pan_no", panNumber);
        builder.addFormDataPart("gst_no", gstNumber);
        builder.addFormDataPart("latitude", lat);
        builder.addFormDataPart("longitude", lon);
        builder.addFormDataPart("address", location);
        builder.addFormDataPart("pincode", pincode);

        if (path != null && !path.equals("")) {
            File fileCoverImage = new File(path);
            builder.addFormDataPart("image", fileCoverImage.getName() + System.currentTimeMillis(), RequestBody.create(MediaType.parse("multipart/form-data"), fileCoverImage));
        }
        final MultipartBody requestBody = builder.build();
        new APIUtility().signUp(context, true, requestBody, new APIUtility.APIResponseListener<SignUpResponseWrapper>() {
            @Override
            public void onReceiveResponse(SignUpResponseWrapper response) {
                Log.i("TAG", "onReceiveResponse: " + new Gson().toJson(response));
                if (response != null && response.getStatus() == 200 ) {
                    Preferences.setIntegerPreference(context, PrefEntity.IS_SIGNUP, is_signup);
                    Preferences.setStringPreference(context, PrefEntity.TOKEN, "Bearer " + response.getData().getAccess_token());
                    Preferences.setStringPreference(context, PrefEntity.IS_LOGIN, "true");
                    Preferences.setStringPreference(context, PrefEntity.RESPONSE, new Gson().toJson(response.getData()));
                    Preferences.setStringPreference(context, PrefEntity.LAT, response.getData().getLatitude());
                    Preferences.setStringPreference(context, PrefEntity.LNG, response.getData().getLongitude());
                    Preferences.setStringPreference(context, PrefEntity.ADDRESS, response.getData().getAddress());
                    Preferences.setStringPreference(context, PrefEntity.CREDIT_OPTTION, String.valueOf(response.getData().getCredit_option()));

                    if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
                        Intent intent = new Intent(context, SellerDashboardActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                    } else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {
                        Intent intent = new Intent(context, BuyerDashboardActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                    }
                } else {
                    CommonUtils.alert(context, response.getMessage());
                }
            }

            @Override
            public void onStatusFailed(SignUpResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200) {
            if (resultCode == RESULT_OK) {
                if (data != null || data.getStringExtra("address") != null || data.getStringExtra("address").length() > 0) {
                    binding.locationView.setText(data.getStringExtra("address"));
                    lat = String.valueOf(data.getDoubleExtra("lat", 0));
                    lon = String.valueOf(data.getDoubleExtra("lon", 0));
                    city = data.getStringExtra("city");
                    state = data.getStringExtra("state");
                    pincode = data.getStringExtra("pincode");
                }
            }
        }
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