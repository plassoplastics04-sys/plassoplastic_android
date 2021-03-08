package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.FaqAdapter;
import com.ripenapp.plasso.databinding.ActivityFaqBinding;

public class FaqActivity extends AppCompatActivity {
    ActivityFaqBinding binding;
    private Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_faq);
        context = FaqActivity.this;
        binding.backButton.setOnClickListener(view -> finish());
        setData();
    }

    private void setData() {
        FaqAdapter adapter = new FaqAdapter(context);
        binding.faqRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.faqRecycler.setAdapter(adapter);
    }
}