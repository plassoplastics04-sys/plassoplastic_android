package com.ripenapp.plasso.activity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.ChatAdapter;
import com.ripenapp.plasso.databinding.ActivityChatBinding;
import com.ripenapp.plasso.modelClass.buyerChatDetails.request.BuyerChatRequest;
import com.ripenapp.plasso.modelClass.buyerChatDetails.response.BuyerChatResponseData;
import com.ripenapp.plasso.modelClass.buyerChatDetails.response.BuyerChatResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerSendMessage.BuyerSendMsgRequest;
import com.ripenapp.plasso.modelClass.chatDetails.request.ChatDetailRequest;
import com.ripenapp.plasso.modelClass.chatDetails.response.ChatDetailResponseData;
import com.ripenapp.plasso.modelClass.chatDetails.response.ChatDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.sendMessage.request.SendRequest;
import com.ripenapp.plasso.modelClass.sendMessage.response.SendResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends BaseActivity {
    ActivityChatBinding binding;
    private String orderId="",scrapType="",type="";
    private Context context;
    private ChatAdapter adapter;
    private Handler handler;
    private List<BuyerChatResponseData> buyerChat = new ArrayList<>();
    private List<ChatDetailResponseData> sellerChat = new ArrayList<>();
    private Runnable runnable=new Runnable() {
        @Override
        public void run() {
            if(Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1"))
                getChatDetails(orderId);
            else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2"))
                getBuyerChatDetail(orderId);
            handler.postDelayed(this, 3000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().setStatusBarColor(ContextCompat.getColor(this,R.color.userTypeColor));
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_chat);
        context = ChatActivity.this;
        setListener();
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(runnable);
    }

    private void setListener() {
        orderId = getIntent().getStringExtra("id");
        scrapType = getIntent().getStringExtra("productType");
        type = getIntent().getStringExtra("type");
        if (type.equals("1")) {
            binding.sendLayout.setVisibility(View.GONE);
            binding.view.setVisibility(View.GONE);
        }
        else {
            binding.sendLayout.setVisibility(View.VISIBLE);
            binding.view.setVisibility(View.VISIBLE);
        }
        binding.orderId.setText(getString(R.string.order_id_lowercase)+" "+orderId);
        binding.scrapType.setText(scrapType);
        if(Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1"))
            getChatDetails(orderId);
        else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2"))
            getBuyerChatDetail(orderId);
        binding.backButton.setOnClickListener(view -> onBackPressed());
        binding.sendButton.setOnClickListener(view -> {
            if (!binding.message.getText().toString().trim().isEmpty()){
                if(Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1"))
                    sendMessage();
                else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2"))
                    sendMessageBuyer();
            }
        });
        setTimer();
    }

    private void setTimer() {
        handler = new Handler();
        handler.post(runnable);
    }

    private void sendMessageBuyer() {
        BuyerSendMsgRequest request = new BuyerSendMsgRequest();
        request.setOrder_id(orderId);
        request.setMessage(binding.message.getText().toString().trim());

        new APIUtility().buyerSendMessage(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SendResponseWrapper>() {
            @Override
            public void onReceiveResponse(SendResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    getBuyerChatDetail(orderId);
                    binding.message.setText("");
                }
            }

            @Override
            public void onStatusFailed(SendResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getBuyerChatDetail(String orderId) {
        BuyerChatRequest request = new BuyerChatRequest();
        request.setOrder_id(orderId);

        new APIUtility().buyerChatDetails(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<BuyerChatResponseWrapper>() {
            @Override
            public void onReceiveResponse(BuyerChatResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    buyerChat.clear();
                    if (response.getData().size()>0) {
                        buyerChat.addAll(response.getData());
                        binding.chatRecycler.setVisibility(View.VISIBLE);
                        adapter = new ChatAdapter(context,buyerChat,sellerChat);
                        binding.chatRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.chatRecycler.setAdapter(adapter);
                        binding.chatRecycler.scrollToPosition(response.getData().size()-1);
                    }else {
                        binding.chatRecycler.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onStatusFailed(BuyerChatResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getChatDetails(String orderId) {
        ChatDetailRequest request = new ChatDetailRequest();
        request.setSeller_product_id(orderId);

        new APIUtility().sellerChatDetails(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<ChatDetailResponseWrapper>() {
            @Override
            public void onReceiveResponse(ChatDetailResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    sellerChat.clear();
                    if (response.getData().size()>0) {
                        sellerChat.addAll(response.getData());
                        binding.chatRecycler.setVisibility(View.VISIBLE);
                        adapter = new ChatAdapter(context,buyerChat,sellerChat);
                        binding.chatRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.chatRecycler.setAdapter(adapter);
                        binding.chatRecycler.scrollToPosition(response.getData().size()-1);
                    }else {
                        binding.chatRecycler.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onStatusFailed(ChatDetailResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void sendMessage() {
        SendRequest request = new SendRequest();
        request.setSeller_product_id(orderId);
        request.setMessage(binding.message.getText().toString().trim());

        new APIUtility().sendMessage(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SendResponseWrapper>() {
            @Override
            public void onReceiveResponse(SendResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {
                    getChatDetails(orderId);
                    binding.message.setText("");
                }
            }

            @Override
            public void onStatusFailed(SendResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

}