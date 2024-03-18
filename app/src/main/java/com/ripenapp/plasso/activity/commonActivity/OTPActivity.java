package com.ripenapp.plasso.activity.commonActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import com.google.gson.Gson;
import com.msg91.sendotpandroid.library.internal.SendOTP;
import com.msg91.sendotpandroid.library.listners.VerificationListener;
import com.msg91.sendotpandroid.library.roots.SendOTPResponseCode;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.sellerActivity.SellerDashboardActivity;
import com.ripenapp.plasso.databinding.ActivityOTPBinding;
import com.ripenapp.plasso.modelClass.login.request.LoginRequest;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseWrapper;
import com.ripenapp.plasso.modelClass.otp.request.SendOtpRequestModel;
import com.ripenapp.plasso.modelClass.otp.response.SendOtpResponseModel;
import com.ripenapp.plasso.modelClass.otp.response.VerifyOtpResponseModel;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class OTPActivity extends BaseActivity implements View.OnClickListener{
    ActivityOTPBinding binding;
    private String code = "", number = "";
    private Context context;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_o_t_p);
        context = OTPActivity.this;
        SendOTP.initializeApp(getApplication());
        setData();

    }

    private void setData() {
//        Toast.makeText(this, getString(R.string.otp_sent_to), Toast.LENGTH_SHORT).show();
        code = getIntent().getStringExtra("code");
        number = getIntent().getStringExtra("number");
//        sendOtpApi(number);

        timerResend();
        binding.mobNumber.setText("+" + code + " " + number);
        binding.backButton.setOnClickListener(this);
        binding.change.setOnClickListener(this);
        binding.verifyButton.setOnClickListener(this);
        binding.resend.setOnClickListener(this);
        binding.pinview.setAnimationEnable(true);
        binding.pinview.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length() == 4)
                    binding.verifyButton.setBackgroundResource(R.drawable.button_color);
                else
                    binding.verifyButton.setBackgroundResource(R.drawable.button_unselect);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
    }

//    private void sendOTPapi(String number) {
//        new SendOTPConfigBuilder()
//                .setCountryCode(Integer.parseInt("+91"))
//                .setMobileNumber(number)
//                .setVerifyWithoutOtp(false)
//                .setOtpExpireInMinute(1)
//                .setSenderId("PLASSO")
//                .setMessage("##OTP## is your new plasso verification code.")
//                .setOtpLength(4)
//                .setVerificationCallBack(this).build();
//    }



    private void sendOtpApi(String number) {
        SendOtpRequestModel request = new SendOtpRequestModel();
        Log.d("TAG", "sendOtpApi: " + Preferences.getStringPreference(context, PrefEntity.LOGIN_AS));
        request.setUser_type(Preferences.getStringPreference(context, PrefEntity.LOGIN_AS));
        request.setMobile_no(number);
        request.setCountry_code(code);

        new APIUtility().sendOtp(context, true, request, new APIUtility.APIResponseListener<SendOtpResponseModel>() {
            @Override
            public void onReceiveResponse(SendOtpResponseModel response) {
                if (response != null) {
                    if (response.getStatus() == 200) {
                        Toast.makeText(OTPActivity.this, getString(R.string.otp_sent_to), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onStatusFailed(SendOtpResponseModel response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void verifyOtpApi(String number1, String otp) {

        new APIUtility().verifyOtp(context, true, number1, otp, new APIUtility.APIResponseListener<VerifyOtpResponseModel>() {
            @Override
            public void onReceiveResponse(VerifyOtpResponseModel response) {
                if (response != null) {
                    new APIUtility().dismissDialog(true);

                    if (response.getStatus() == 200) {
                        getLoginAPI(number);

                    } else if (response.getStatus() == 400) {
                        CommonUtils.alert(context, response.getMessage());
                    }
                } else CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onStatusFailed(VerifyOtpResponseModel response) {
                new APIUtility().dismissDialog(true);

                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                new APIUtility().dismissDialog(true);

                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getLoginAPI(String number) {
        LoginRequest request = new LoginRequest();
        request.setUser_type(Preferences.getStringPreference(context, PrefEntity.LOGIN_AS));
        request.setMobile_no(number);

        new APIUtility().login(context, true, request, new APIUtility.APIResponseListener<LoginResponseWrapper>() {
            @Override
            public void onReceiveResponse(LoginResponseWrapper response) {
                if (response != null) {
                    if (response.getStatus() == 200) {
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
                    } else if (response.getStatus() == 400) {
                        Intent intent = new Intent(context, SetUpAccountActivity.class);
                        intent.putExtra("number", number);
                        startActivity(intent);
                        finish();
                    }
                } else CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onStatusFailed(LoginResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void timerResend() {
        countDownTimer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                binding.resend.setText(getString(R.string.second_remaining) + " " + millisUntilFinished / 1000);
                binding.resend.setTextColor(ContextCompat.getColor(context, R.color.buttonGrayColor));
                binding.resend.setClickable(false);
            }

            @Override
            public void onFinish() {
                binding.resend.setText(getString(R.string.resend_code));
                binding.resend.setTextColor(ContextCompat.getColor(context, R.color.colorPrimary));
                binding.resend.setClickable(true);
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        countDownTimer.cancel();
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.verifyButton:
                if (binding.pinview.getText().toString().equals("") || binding.pinview.getText() == null)
                    CommonUtils.alert(context, getString(R.string.enter_otp));
                else if (binding.pinview.getText().toString().trim().equals("1234"))
                    CommonUtils.alert(context, getString(R.string.enter_valid_otp)); // this code need to comment
                else {
                    new APIUtility().showDialog(context, true);
                    verifyOtpApi(code + number, binding.pinview.getText().toString());
                }
                break;
            case R.id.resend:
                sendOtpApi(number);
                // getLoginAPI(number);
                timerResend();
//                Toast.makeText(context, getString(R.string.otp_resend_success), Toast.LENGTH_SHORT).show();
                break;
            case R.id.change:
            case R.id.backButton:
                finish();
                break;
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}