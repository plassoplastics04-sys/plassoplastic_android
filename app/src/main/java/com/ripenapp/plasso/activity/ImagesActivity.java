package com.ripenapp.plasso.activity;

import android.os.Bundle;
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
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_images);
        getId();
    }

    private void getId() {
        if (getIntent().getStringExtra("image") != null) {
            list.add(getIntent().getStringExtra("image"));
        } else {
            list = getIntent().getStringArrayListExtra("list");
        }
        setAdapter();
        binding.imageback.setOnClickListener(view -> onBackPressed());
    }

    private void setAdapter() {
        ViewPagerImage imageAdapter = new ViewPagerImage(list,this);
        binding.viewPager.setAdapter(imageAdapter);
    }
}