package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityContactUsBinding;

public class ContactUsActivity extends BaseActivity {
    ActivityContactUsBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_contact_us);
    }
}