package com.ripenapp.plasso.activity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Bundle;
import android.view.View;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.ChatAdapter;
import com.ripenapp.plasso.databinding.ActivityChatBinding;

public class ChatActivity extends BaseActivity {
    ActivityChatBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setVisibility(View.GONE);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_chat);
        setData();
    }

    private void setData() {
        ChatAdapter adapter = new ChatAdapter(this);
        binding.chatRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.chatRecycler.setAdapter(adapter);

        binding.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }
}