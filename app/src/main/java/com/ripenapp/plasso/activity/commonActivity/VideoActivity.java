package com.ripenapp.plasso.activity.commonActivity;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;

import com.potyvideo.library.AndExoPlayerView;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.databinding.ActivityVideoBinding;

public class VideoActivity extends BaseActivity {
    ActivityVideoBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
        getWindow().getDecorView().setSystemUiVisibility(View.GONE);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_video);
        setVideoPlayer();
        binding.backButton.setOnClickListener(view -> onBackPressed());
    }

    private void setVideoPlayer() {
        AndExoPlayerView andExoPlayerView = findViewById(R.id.andExoPlayerView);
        andExoPlayerView.setSource(getIntent().getStringExtra("video"));

        andExoPlayerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                andExoPlayerView.pausePlayer();
            }
        });
    }
}