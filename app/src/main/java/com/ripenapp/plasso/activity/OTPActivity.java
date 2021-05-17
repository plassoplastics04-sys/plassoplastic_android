package com.ripenapp.plasso.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import com.google.gson.Gson;
import com.msg91.sendotpandroid.library.internal.SendOTP;
import com.msg91.sendotpandroid.library.listners.VerificationListener;
import com.msg91.sendotpandroid.library.roots.SendOTPConfigBuilder;
import com.msg91.sendotpandroid.library.roots.SendOTPResponseCode;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityOTPBinding;
import com.ripenapp.plasso.modelClass.login.request.LoginRequest;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class OTPActivity extends BaseActivity implements View.OnClickListener, VerificationListener {
    ActivityOTPBinding binding;
    private String code = "", number = "";
    private Context context;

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
        Toast.makeText(this,getString(R.string.otp_sent_to), Toast.LENGTH_SHORT).show();
        code = getIntent().getStringExtra("code");
        number = getIntent().getStringExtra("number");
        sendOTPapi(number);
        SendOTP.getInstance().getTrigger().initiate();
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

    private void sendOTPapi(String number) {
        new SendOTPConfigBuilder()
                .setCountryCode(Integer.parseInt("+91"))
                .setMobileNumber(number)
                .setAutoVerification(this)
                .setVerifyWithoutOtp(false)
                .setOtpExpireInMinute(1)
                .setSenderId("PLASSO")
                .setMessage("##OTP## is your new plasso verification code.")
                .setOtpLength(4)
                .setVerificationCallBack(this).build();
    }

    @Override
    public void onSendOtpResponse(SendOTPResponseCode sendOTPResponseCode, String s) {
        runOnUiThread(() -> {
            if (sendOTPResponseCode == SendOTPResponseCode.DIRECT_VERIFICATION_SUCCESSFUL_FOR_NUMBER || sendOTPResponseCode == SendOTPResponseCode.OTP_VERIFIED) {
                new APIUtility().dismissDialog(true);
                getLoginAPI(number);

            } else if (sendOTPResponseCode == SendOTPResponseCode.SMS_SUCCESSFUL_SEND_TO_NUMBER || sendOTPResponseCode == SendOTPResponseCode.DIRECT_VERIFICATION_FAILED_SMS_SUCCESSFUL_SEND_TO_NUMBER) {
                // Otp send to number successfully
            } else {
                new APIUtility().dismissDialog(true);
                binding.pinview.setText("");
                CommonUtils.alert(context,getString(R.string.invalid_otp));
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
                        Intent intent = new Intent(context, SignUpActivity.class);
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
        new CountDownTimer(30000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                binding.resend.setText(getString(R.string.second_remaining)+" "+millisUntilFinished / 1000);
                binding.resend.setTextColor(ContextCompat.getColor(context,R.color.buttonGrayColor));
                binding.resend.setClickable(false);
            }

            @Override
            public void onFinish() {
                binding.resend.setText(getString(R.string.resend_code));
                binding.resend.setTextColor(ContextCompat.getColor(context,R.color.colorPrimary));
                binding.resend.setClickable(true);
            }
        }.start();
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.verifyButton:
                if (binding.pinview.getText().toString().equals("") || binding.pinview.getText() == null)
                    CommonUtils.alert(context, getString(R.string.enter_otp));
//                else if (!binding.pinview.getText().toString().trim().equals("1234"))
//                    CommonUtils.alert(context,getString(R.string.enter_valid_otp));
                else {
                    SendOTP.getInstance().getTrigger().verify(binding.pinview.getText().toString());
                    new APIUtility().showDialog(context,true);
//                    getLoginAPI(number);
                }
                break;
            case R.id.resend:
                SendOTP.getInstance().getTrigger().initiate();
//                getLoginAPI(number);
                timerResend();
                Toast.makeText(context, getString(R.string.otp_resend_success), Toast.LENGTH_SHORT).show();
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