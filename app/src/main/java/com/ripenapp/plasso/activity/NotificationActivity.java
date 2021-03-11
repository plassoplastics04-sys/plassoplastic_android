package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Bundle;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.NotificationDateAdapter;
import com.ripenapp.plasso.databinding.ActivityNotificationBinding;

public class NotificationActivity extends AppCompatActivity {
    ActivityNotificationBinding binding;
    NotificationDateAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_notification);
        setData();
    }

    private void setData() {
        adapter = new NotificationDateAdapter(this);
        binding.notificationDateRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.notificationDateRecycler.setAdapter(adapter);

    }
}