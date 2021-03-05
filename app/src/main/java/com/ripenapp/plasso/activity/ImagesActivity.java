package com.ripenapp.plasso.activity;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;

import androidx.databinding.DataBindingUtil;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.ViewPagerImage;
import com.ripenapp.plasso.databinding.ActivityImagesBinding;

import java.util.ArrayList;

public class ImagesActivity extends BaseActivity {
    private ArrayList<String> list = new ArrayList<>();
    private ActivityImagesBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
        getWindow().getDecorView().setSystemUiVisibility(View.GONE);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_images);
        getid();
    }

    private void getid() {
        if (getIntent().getStringExtra("image") != null) {
            list.add(getIntent().getStringExtra("image"));
        } else {
            list = getIntent().getStringArrayListExtra("list");
        }
        setAdapter();
        binding.imageback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }

    private void setAdapter() {
        ViewPagerImage imageAdapter = new ViewPagerImage(list,this);
        binding.viewPager.setAdapter(imageAdapter);
    }
}