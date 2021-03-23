package com.ripenapp.plasso.fragment.buyer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;

import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.AboutUsActivity;
import com.ripenapp.plasso.activity.ContactUsActivity;
import com.ripenapp.plasso.activity.FaqActivity;
import com.ripenapp.plasso.activity.ImagesActivity;
import com.ripenapp.plasso.activity.InboxActivity;
import com.ripenapp.plasso.activity.UpdateProfileActivity;
import com.ripenapp.plasso.databinding.FragmentBuyerProfileBinding;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.io.Serializable;

public class BuyerProfileFragment extends Fragment implements View.OnClickListener {
    FragmentBuyerProfileBinding binding;
    private Context context;
    private Intent intent;
    private LoginResponseData loginResponseData = new LoginResponseData();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_profile, container, false));
        context = getActivity();
        setId();
        return binding.getRoot();
    }

    private void setId() {
        if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2")) {
            binding.credit.setText(R.string.buyer);
            getBuyerDetails();
        }
        else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1")) {
            binding.credit.setText(getString(R.string.seller));
            getSellerDetails();
        }

        binding.editButton.setOnClickListener(this);
        binding.inboxLayout.setOnClickListener(this);
        binding.contactUs.setOnClickListener(this);
        binding.faqLaout.setOnClickListener(this);
        binding.aboutLayout.setOnClickListener(this);
        binding.privacyLayout.setOnClickListener(this);
        binding.termLayout.setOnClickListener(this);
        binding.profileImage.setOnClickListener(this);
    }

    private void getSellerDetails() {
        new APIUtility().sellerGet(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<LoginResponseWrapper>() {
            @Override
            public void onReceiveResponse(LoginResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {
                    loginResponseData = response.getData();
                    setData(loginResponseData);
                }
            }

            @Override
            public void onStatusFailed(LoginResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });

    }

    private void getBuyerDetails() {
        new APIUtility().buyerGet(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<LoginResponseWrapper>() {
            @Override
            public void onReceiveResponse(LoginResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {
                    loginResponseData = response.getData();
                    setData(loginResponseData);
                }
            }

            @Override
            public void onStatusFailed(LoginResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setData(LoginResponseData loginResponseData) {
        binding.name.setText(loginResponseData.getName());
        binding.companyName.setText(loginResponseData.getCompany_name());
        binding.gstNumber.setText(loginResponseData.getGst_no());
        binding.mobileNumber.setText("+91 "+loginResponseData.getMobile_no());
        binding.logout.setOnClickListener(view -> CommonUtils.logout(getActivity()));
        if (loginResponseData.getImage()!=null)
            Glide.with(context).load(loginResponseData.getImage()).placeholder(R.mipmap.bitmap).into(binding.profileImage);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.editButton:
                intent = new Intent(context, UpdateProfileActivity.class);
                intent.putExtra("data",  loginResponseData);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.contactUs:
                intent = new Intent(context, ContactUsActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.inboxLayout:
                intent = new Intent(context, InboxActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.faqLaout:
                intent = new Intent(context, FaqActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.aboutLayout:
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type","1");
                startActivity(intent);
                break;
            case R.id.privacyLayout:
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type","2");
                startActivity(intent);
                break;
            case R.id.termLayout:
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type","3");
                startActivity(intent);
                break;
            case R.id.profileImage:
                Intent intent = new Intent(context, ImagesActivity.class);
                intent.putExtra("image",loginResponseData.getImage());
                context.startActivity(intent);
                break;
        }
    }
}