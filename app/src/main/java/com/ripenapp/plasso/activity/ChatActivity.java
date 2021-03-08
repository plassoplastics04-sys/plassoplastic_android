package com.ripenapp.plasso.activity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.ChatAdapter;
import com.ripenapp.plasso.databinding.ActivityChatBinding;
import com.ripenapp.plasso.utils.CommonUtils;

public class ChatActivity extends BaseActivity {
    ActivityChatBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().setStatusBarColor(ContextCompat.getColor(this,R.color.userTypeColor));
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_chat);
        setData();
    }

    private void setData() {
        ChatAdapter adapter = new ChatAdapter(this);
        binding.chatRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.chatRecycler.setAdapter(adapter);

        binding.backButton.setOnClickListener(view -> onBackPressed());

    }
}