package com.ripenapp.plasso.fragment.buyer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.AboutUsActivity;
import com.ripenapp.plasso.activity.ContactUsActivity;
import com.ripenapp.plasso.activity.FaqActivity;
import com.ripenapp.plasso.activity.InboxActivity;
import com.ripenapp.plasso.activity.UpdateProfileActivity;
import com.ripenapp.plasso.databinding.FragmentBuyerProfileBinding;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;

public class BuyerProfileFragment extends Fragment implements View.OnClickListener {
    FragmentBuyerProfileBinding binding;
    private LoginResponseData data = new LoginResponseData();
    private Context context;
    private Intent intent;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_profile, container, false));
        context = getActivity();
        setData();
        return binding.getRoot();
    }

    private void setData() {
        data = new Gson().fromJson(Preferences.getStringPreference(context, PrefEntity.RESPONSE),LoginResponseData.class);
        binding.name.setText(data.getName());
        binding.companyName.setText(data.getCompany_name());
        binding.gstNumber.setText(data.getGst_no());
        binding.mobileNumber.setText("+91 "+data.getMobile_no());
        binding.logout.setOnClickListener(view -> CommonUtils.logout(getActivity()));
        if (data.getImage()!=null)
            Glide.with(context).load(data.getImage()).placeholder(R.mipmap.bitmap).into(binding.profileImage);
        if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2"))
            binding.credit.setText(R.string.buyer);
        else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1"))
            binding.credit.setText(getString(R.string.seller));

        binding.editButton.setOnClickListener(this);
        binding.inboxLayout.setOnClickListener(this);
        binding.contactUs.setOnClickListener(this);
        binding.faqLaout.setOnClickListener(this);
        binding.aboutLayout.setOnClickListener(this);
        binding.privacyLayout.setOnClickListener(this);
        binding.termLayout.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.editButton:
                CommonUtils.alert(context,"Under Development");
                /*intent = new Intent(context, UpdateProfileActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);*/
                break;
            case R.id.contactUs:
                intent = new Intent(context, ContactUsActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.inboxLayout:
                CommonUtils.alert(context,"Under Development");
                /*intent = new Intent(context, InboxActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);*/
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
        }
    }
}