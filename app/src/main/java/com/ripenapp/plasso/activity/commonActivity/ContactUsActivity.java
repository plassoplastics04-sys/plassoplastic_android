package com.ripenapp.plasso.activity.commonActivity;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityContactUsBinding;
import com.ripenapp.plasso.modelClass.contactBuyer.request.ContactBuyerRequest;
import com.ripenapp.plasso.modelClass.contactBuyer.response.ContactBuyerResponseWrapper;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class ContactUsActivity extends BaseActivity implements View.OnClickListener {
    ActivityContactUsBinding binding;
    private int callStatus = 0;
    private String callTime = "";
    private LoginResponseData loginResponseData = new LoginResponseData();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_contact_us);
        loginResponseData = (LoginResponseData) getIntent().getSerializableExtra("data");
        setData(loginResponseData);
        setListener();
    }

    private void setData(LoginResponseData loginResponseData) {
        binding.idName.setText(loginResponseData.getName());
        binding.idContactNumber.setText(loginResponseData.getMobile_no());
        binding.idEmailAddress.setText(loginResponseData.getEmail());
    }

    private void setListener() {
        binding.backButton.setOnClickListener(this);
        binding.callLayout.setOnClickListener(this);
        binding.submit.setOnClickListener(this);
    }

    private void setCalling() {
        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED)) {
            String[] permission = new String[]{Manifest.permission.CALL_PHONE};
            CommonUtils.requestMultiplePermissions(this, permission);
        } else {
            callStatus = 1;
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat df = new SimpleDateFormat("dd MMM yyyy, hh:mm:ss a");
            callTime = df.format(calendar.getTime());
            Intent intent = new Intent(Intent.ACTION_DIAL);
            String temp = "tel:" + "+91" + Preferences.getStringPreference(this, PrefEntity.ADMIN_NUMBER);
            intent.setData(Uri.parse(temp));
            startActivity(intent);
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.callLayout:
                setCalling();
                break;
            case R.id.backButton:
                finish();
                break;
            case R.id.submit:
                validation();

                break;
        }
    }

    private void validation() {
//        String name = binding.idName.getText().toString().trim();
//        String namePattern = "[a-zA-Z ]+";
//        String email = binding.idEmailAddress.getText().toString().trim();
//        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
//
//        if (TextUtils.isEmpty(name)) {
//            CommonUtils.alert(this, getString(R.string.enter_name));
//        } else if (!name.matches(namePattern)) {
//            CommonUtils.alert(this, getString(R.string.incorrect_name));
//        } else if (binding.idContactNumber.getText().toString().trim().isEmpty()) {
//            CommonUtils.alert(this, getString(R.string.enter_mobile_number));
//        }else if (binding.idContactNumber.getText().toString().length() != 10) {
//            CommonUtils.alert(this, getString(R.string.enter_valid_mob_number));
//        }  else if (binding.information.getText().toString().trim().isEmpty()) {
//            CommonUtils.alert(this, getString(R.string.enter_your_query));
//        } else {
            if (Preferences.getStringPreference(this, PrefEntity.LOGIN_AS).equals("1"))
                contactUsSeller();
            else if (Preferences.getStringPreference(this, PrefEntity.LOGIN_AS).equals("2"))
                contactUsBuyer();
        }
//    }

    private void contactUsBuyer() {
        ContactBuyerRequest request = new ContactBuyerRequest();
        request.setCall_opted(callStatus);
        request.setQuery(binding.information.getText().toString().trim());
        request.setCall_opted_time(callTime);

        new APIUtility().contactBuyer(this, true, Preferences.getStringPreference(this, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<ContactBuyerResponseWrapper>() {
            @Override
            public void onReceiveResponse(ContactBuyerResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    Toast.makeText(ContactUsActivity.this, response.getMessage(), Toast.LENGTH_SHORT).show();
                    finish();
                }
            }

            @Override
            public void onStatusFailed(ContactBuyerResponseWrapper response) {
                CommonUtils.alert(ContactUsActivity.this, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(ContactUsActivity.this, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void contactUsSeller() {
        ContactBuyerRequest request = new ContactBuyerRequest();
        request.setCall_opted(callStatus);
        request.setQuery(binding.information.getText().toString().trim());
        request.setCall_opted_time(callTime);

        new APIUtility().contactSeller(this, true, Preferences.getStringPreference(this, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<ContactBuyerResponseWrapper>() {
            @Override
            public void onReceiveResponse(ContactBuyerResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    Toast.makeText(ContactUsActivity.this, response.getMessage(), Toast.LENGTH_SHORT).show();
                    finish();
                }
            }

            @Override
            public void onStatusFailed(ContactBuyerResponseWrapper response) {
                CommonUtils.alert(ContactUsActivity.this, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(ContactUsActivity.this, getString(R.string.somethingwentwrong));
            }
        });
    }
}