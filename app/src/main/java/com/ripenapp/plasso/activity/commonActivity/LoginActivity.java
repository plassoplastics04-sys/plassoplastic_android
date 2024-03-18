package com.ripenapp.plasso.activity.commonActivity;

import androidx.databinding.DataBindingUtil;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.databinding.ActivityLoginBinding;
import com.ripenapp.plasso.modelClass.mobileNumberVerification.NumberRequest;
import com.ripenapp.plasso.modelClass.otp.request.SendOtpRequestModel;
import com.ripenapp.plasso.modelClass.otp.response.SendOtpResponseModel;
import com.ripenapp.plasso.modelClass.sellerProductRequest.RequestNowResponse;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class LoginActivity extends BaseActivity {
    ActivityLoginBinding binding;
    private String code, number;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login);

        binding.sendCode.setOnClickListener(view -> validateLogin());
        binding.backButton.setOnClickListener(view -> finish());
        binding.mobNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() == 10)
                    binding.sendCode.setBackgroundResource(R.drawable.button_color);
                else
                    binding.sendCode.setBackgroundResource(R.drawable.button_unselect);
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
    }

    private void validateLogin() {
        code = binding.countryCode.getSelectedCountryCode();
        number = binding.mobNumber.getText().toString();
        if (code.equals("") || code == null)
            CommonUtils.alert(this, getString(R.string.select_country_code));
        else if (number.equals("") || number == null)
            CommonUtils.alert(this, getString(R.string.select_mob_number));
        else if (number.length() != 10)
            CommonUtils.alert(this, getString(R.string.enter_valid_mob_number));
        else if (!CommonUtils.isMobileValid(binding.mobNumber.getText().toString()))
            CommonUtils.alert(this, getString(R.string.enter_valid_mob_number));
        else {
//            verifyMobileNumber();
            sendOtpApi(number);
        }
    }

//    private void verifyMobileNumber() {
//        NumberRequest request = new NumberRequest();
//        request.setMobileNumber(number);
//        request.setUser_type(Preferences.getStringPreference(mContext, PrefEntity.LOGIN_AS));
//        Log.e("TAG", "verifyMobileNumber: " + new Gson().toJson(request));
//        new APIUtility().numberVerification(mContext, true, Preferences.getStringPreference(mContext, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<RequestNowResponse>() {
//            @Override
//            public void onReceiveResponse(RequestNowResponse response) {
//                if (Preferences.getStringPreference(mContext, PrefEntity.LOGIN_AS).equals("2") && response.getStatus() == 200) {
//                    getOTP();
//                } else if (Preferences.getStringPreference(mContext, PrefEntity.LOGIN_AS).equals("1") && response.getStatus() == 200) {
//                    getOTP();
//                } else if (response.getStatus() == 201) {
//                    getOTP();
//                } else if (response.getStatus() == 403) {
//                    CommonUtils.alert(mContext, response.getMessage());
//                }
//            }
//
//            @Override
//            public void onStatusFailed(RequestNowResponse response) {
//                CommonUtils.alert(mContext, response.getMessage());
//            }
//
//            @Override
//            public void onFailure() {
//
//            }
//        });
//    }

//    private void getOTP() {
//        Intent intent = new Intent(this, OTPActivity.class);
//        intent.putExtra("code", code);
//        intent.putExtra("number", number);
//        startActivity(intent);
//    }

    private void sendOtpApi(String number) {
        SendOtpRequestModel request = new SendOtpRequestModel();
        Log.d("TAG", "sendOtpApi: "+Preferences.getStringPreference(LoginActivity.this, PrefEntity.LOGIN_AS));
        request.setUser_type(Preferences.getStringPreference(LoginActivity.this, PrefEntity.LOGIN_AS));
        request.setMobile_no(number);
        request.setCountry_code(code);

        new APIUtility().sendOtp(LoginActivity.this, true, request, new APIUtility.APIResponseListener<SendOtpResponseModel>() {
            @Override
            public void onReceiveResponse(SendOtpResponseModel response) {
                if (response != null) {
                    if (response.getStatus() == 200) {
                        Toast.makeText(LoginActivity.this, getString(R.string.otp_sent_to), Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(LoginActivity.this,OTPActivity.class);
                        intent.putExtra("code",code);
                        intent.putExtra("number",number);
                        startActivity(intent);
                    }
                }
            }

            @Override
            public void onStatusFailed(SendOtpResponseModel response) {
                CommonUtils.alert(LoginActivity.this, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(LoginActivity.this, getString(R.string.somethingwentwrong));
            }
        });
    }

}