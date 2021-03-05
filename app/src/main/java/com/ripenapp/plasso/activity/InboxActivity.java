package com.ripenapp.plasso.activity;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.InboxAdapter;
import com.ripenapp.plasso.databinding.ActivityInboxBinding;

public class InboxActivity extends BaseActivity {
    ActivityInboxBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_inbox);
        setData();
    }

    private void setData() {
        InboxAdapter adapter = new InboxAdapter(this);
        binding.inboxRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.inboxRecycler.setAdapter(adapter);

        binding.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }
}