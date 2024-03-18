package com.ripenapp.plasso.fragment.commonFragment;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.AboutUsActivity;
import com.ripenapp.plasso.activity.commonActivity.ContactUsActivity;
import com.ripenapp.plasso.activity.commonActivity.FaqActivity;
import com.ripenapp.plasso.activity.commonActivity.FullImageActivity;
import com.ripenapp.plasso.activity.commonActivity.InboxActivity;
import com.ripenapp.plasso.activity.commonActivity.SelectUserActivity;
import com.ripenapp.plasso.activity.commonActivity.UpdateProfileActivity;
import com.ripenapp.plasso.databinding.FragmentBuyerProfileBinding;
import com.ripenapp.plasso.modelClass.deleteAccount.response.DeleteAccountResponseModel;
import com.ripenapp.plasso.modelClass.deleteAccount.response.SellerDeleteAccountResponseModel;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseData;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class BuyerProfileFragment extends Fragment implements View.OnClickListener {
    FragmentBuyerProfileBinding binding;
    private Context context;
    private Intent intent;
    private LoginResponseData loginResponseData = new LoginResponseData();
    Dialog dialog;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_profile, container, false));
        context = getActivity();
        binding.setData(loginResponseData);
        return binding.getRoot();
    }

    @Override
    public void onStart() {
        super.onStart();
        setId();
    }

    private void setId() {
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {
            binding.credit.setText(R.string.buyer);
            getBuyerDetails();
        } else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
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
                if (response != null && response.getStatus() == 200) {
                    loginResponseData = response.getData();
                    setData(loginResponseData);
                }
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

    private void getBuyerDetails() {
        new APIUtility().buyerGet(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), new APIUtility.APIResponseListener<LoginResponseWrapper>() {
            @Override
            public void onReceiveResponse(LoginResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    loginResponseData = response.getData();
                    setData(loginResponseData);
                }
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

    private void setData(LoginResponseData loginResponseData) {
        binding.name.setText(loginResponseData.getName());
        binding.companyName.setText(loginResponseData.getCompany_name());
        binding.gstNumber.setText(loginResponseData.getGst_no());
        binding.idPanNumber.setText(loginResponseData.getPan_no());
        binding.mobileNumber.setText("+91 " + loginResponseData.getMobile_no());
        binding.delLayout.setOnClickListener(view -> delete(getActivity()));
        binding.logout.setOnClickListener(view -> CommonUtils.logout(getActivity()));
        if (loginResponseData.getImage() != null)
            Glide.with(context).load(loginResponseData.getImage()).placeholder(R.mipmap.bitmap).into(binding.profileImage);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.editButton:
                intent = new Intent(context, UpdateProfileActivity.class);
                intent.putExtra("data", loginResponseData);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.contactUs:
                intent = new Intent(context, ContactUsActivity.class);
                intent.putExtra("data", loginResponseData);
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
                intent.putExtra("type", "1");
                startActivity(intent);
                break;
            case R.id.privacyLayout:
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type", "2");
                startActivity(intent);
                break;
            case R.id.termLayout:
                intent = new Intent(context, AboutUsActivity.class);
                intent.putExtra("type", "3");
                startActivity(intent);
                break;
            case R.id.profileImage:
                intent = new Intent(context, FullImageActivity.class);
                intent.putExtra("image", loginResponseData.getImage());
                intent.putExtra("position", 0);
                context.startActivity(intent);
                break;

        }
    }

    public void delete(Context context) {
        dialog = new Dialog(context);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(R.string.are_you_delete);
        TextView dialogButton = dialog.findViewById(R.id.okRight);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setOnClickListener(v -> {
            if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {
                new APIUtility().showDialog(context, true);
                deleteAccount(Preferences.getStringPreference(context, PrefEntity.TOKEN));
            } else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
                new APIUtility().showDialog(context, true);
                deleteAccountSeller(Preferences.getStringPreference(context, PrefEntity.TOKEN));
            }

        });

        TextView cancel = dialog.findViewById(R.id.cancelDialog);
        cancel.setVisibility(View.VISIBLE);
        cancel.setOnClickListener(v -> {
            dialog.dismiss();
        });
        dialog.show();

    }

    private void deleteAccount(String token) {

        new APIUtility().deleteAccount(context, true, token, new APIUtility.APIResponseListener<DeleteAccountResponseModel>() {
            @Override
            public void onReceiveResponse(DeleteAccountResponseModel response) {
                if (response != null) {
                    new APIUtility().dismissDialog(true);

                    if (response.getStatus() == 200) {
                        String authToken = Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN);
                        Preferences.removeAllPreference(context);
                        Preferences.removePreference(context, PrefEntity.IS_LOGIN);
                        Intent a = new Intent(context, SelectUserActivity.class);
                        a.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        Preferences.setStringPreference(context, PrefEntity.DEVICE_TOKEN, authToken);
                        context.startActivity(a);
                        dialog.dismiss();

                    } else {
                        CommonUtils.alert(context, response.getMessage());
                        dialog.dismiss();
                    }
                } else {
                    new APIUtility().dismissDialog(true);
                    CommonUtils.alert(context, response.getMessage());
                    dialog.dismiss();
                }
            }

            @Override
            public void onStatusFailed(DeleteAccountResponseModel response) {
                new APIUtility().dismissDialog(true);
                dialog.dismiss();
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                new APIUtility().dismissDialog(true);
                dialog.dismiss();
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void deleteAccountSeller(String token) {

        new APIUtility().deleteAccountSeller(context, true, token, new APIUtility.APIResponseListener<SellerDeleteAccountResponseModel>() {
            @Override
            public void onReceiveResponse(SellerDeleteAccountResponseModel response) {
                if (response != null) {
                    new APIUtility().dismissDialog(true);

                    if (response.getStatus() == 200) {
                        String authToken = Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN);
                        Preferences.removeAllPreference(context);
                        Preferences.removePreference(context, PrefEntity.IS_LOGIN);
                        Intent a = new Intent(context, SelectUserActivity.class);
                        a.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        Preferences.setStringPreference(context, PrefEntity.DEVICE_TOKEN, authToken);
                        context.startActivity(a);
                        dialog.dismiss();

                    } else {
                        CommonUtils.alert(context, response.getMessage());
                        dialog.dismiss();
                    }
                } else {
                    new APIUtility().dismissDialog(true);
                    CommonUtils.alert(context, response.getMessage());
                    dialog.dismiss();
                }
            }

            @Override
            public void onStatusFailed(SellerDeleteAccountResponseModel response) {
                new APIUtility().dismissDialog(true);
                dialog.dismiss();
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                new APIUtility().dismissDialog(true);
                dialog.dismiss();
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }
}