package com.ripenapp.plasso.activity.commonActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.SnapHelper;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.commonAdapter.FullImageAdapter;
import com.ripenapp.plasso.databinding.ActivityFullImageBinding;

import java.util.ArrayList;

public class FullImageActivity extends AppCompatActivity implements View.OnClickListener {
    private ArrayList<String> imageList = new ArrayList<>();
    private ActivityFullImageBinding binding;
    private FullImageAdapter fullImageAdapter;
    private int position;
    private final SnapHelper snapHelper = new PagerSnapHelper();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_full_image);
        setClickEvents();
        getDataFromIntent();
    }

    private void getDataFromIntent() {
        if (getIntent().getStringExtra("image") != null) {
            imageList.add(getIntent().getStringExtra("image"));
        } else {
            imageList = getIntent().getStringArrayListExtra("list");
        }
        position = getIntent().getIntExtra("position", 0);

        Log.e("TAG", "onCreate: " + position);
        setAdapter();

    }

    private void setAdapter() {
        fullImageAdapter = new FullImageAdapter(imageList, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        binding.idImageRecycler.setLayoutManager(linearLayoutManager);
        binding.idImageRecycler.setAdapter(fullImageAdapter);
        binding.idImageRecycler.scrollToPosition(position);
        snapHelper.attachToRecyclerView(binding.idImageRecycler);
    }

    private void setClickEvents() {
        binding.idBackPress.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.idBackPress:
                onBackPressed();
                finish();
                break;
        }
    }
}