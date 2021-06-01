package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.View;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityAboutUsBinding;
import com.ripenapp.plasso.modelClass.cms.request.CmsRequest;
import com.ripenapp.plasso.modelClass.cms.response.CmsResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class AboutUsActivity extends AppCompatActivity {
    ActivityAboutUsBinding binding;
    private String type="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_about_us);
        setData();
    }

    private void setData() {
        if (!getIntent().getStringExtra("type").equals(""))
            type = getIntent().getStringExtra("type");

        if (type.equals("1")){
            binding.aboutUs.setText(getString(R.string.about_us));
            binding.logo.setVisibility(View.VISIBLE);
        }else if (type.equals("2"))
        {
            binding.aboutUs.setText(getString(R.string.privacy_policy));
            binding.logo.setVisibility(View.GONE);
        }else if (type.equals("3"))
        {
            binding.aboutUs.setText(getString(R.string.terms_conditions));
            binding.logo.setVisibility(View.GONE);
        }

        binding.backButton.setOnClickListener(view -> finish());
        getCmsData();
    }

    private void getCmsData() {
        CmsRequest request = new CmsRequest();
        request.setUser_type(Integer.parseInt(Preferences.getStringPreference(this, PrefEntity.LOGIN_AS)));
        request.setContent_type(Integer.parseInt(type));

        new APIUtility().cms(this, true, request, new APIUtility.APIResponseListener<CmsResponseWrapper>() {
            @Override
            public void onReceiveResponse(CmsResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (response.getData().getContent()!=null) {
                        binding.updatedOn.setText(getString(R.string.last_updated_on) + " " + response.getData().getUpdated_on());
//                        binding.cmsText.setText(Html.fromHtml(Html.fromHtml(response.getData().getContent()).toString()));
                        binding.webview.loadData(response.getData().getContent(),"text/html","UTF-8");

                    }
                }
            }

            @Override
            public void onStatusFailed(CmsResponseWrapper response) {
                CommonUtils.alert(AboutUsActivity.this,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(AboutUsActivity.this,getString(R.string.somethingwentwrong));
            }
        });
    }
}