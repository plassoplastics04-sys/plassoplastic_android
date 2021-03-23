package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.ScrapTypeAdapter;
import com.ripenapp.plasso.databinding.ActivityScrapTypeBinding;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.List;

public class ScrapTypeActivity extends BaseActivity implements ScrapTypeAdapter.SelectProduct {
    ActivityScrapTypeBinding binding;
    private ScrapTypeAdapter adapter;
    private Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_scrap_type);
        context = ScrapTypeActivity.this;
        binding.backButton.setOnClickListener(view -> onBackPressed());
        getScrapTypeAPI();
    }

    private void getScrapTypeAPI() {
        new APIUtility().scrapType(context, true, new APIUtility.APIResponseListener<ScrapTypeWrapper>() {
            @Override
            public void onReceiveResponse(ScrapTypeWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    adapter = new ScrapTypeAdapter(context,response.getData(),ScrapTypeActivity.this);
                    binding.scrapRecycler.setLayoutManager(new LinearLayoutManager(context));
                    binding.scrapRecycler.setAdapter(adapter);
                }
            }

            @Override
            public void onStatusFailed(ScrapTypeWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    public void onProductSelected(String id, String name) {
        Intent intent = new Intent();
        intent.putExtra("id",id);
        intent.putExtra("name",name);
        setResult(201,intent);
        finish();
    }
}