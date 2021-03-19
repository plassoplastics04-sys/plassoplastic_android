package com.ripenapp.plasso.activity;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.InboxAdapter;
import com.ripenapp.plasso.databinding.ActivityInboxBinding;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxData;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxRequest;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxWrapper;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseData;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class InboxActivity extends BaseActivity {
    ActivityInboxBinding binding;
    private Context context;
    private InboxAdapter adapter;
    private List<BuyerInboxData> buyerList = new ArrayList<>();
    private List<InboxResponseData> sellerList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_inbox);
        binding.shimmerViewContainer.startShimmer();
        context = InboxActivity.this;
    }

    @Override
    protected void onStart() {
        super.onStart();
        setData();
    }

    private void setData() {
        binding.backButton.setOnClickListener(view -> onBackPressed());

        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
            getSellerInbox();
        else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
            getBuyerInbox();

        searchInbox();

        adapter = new InboxAdapter(context, buyerList, sellerList);
        binding.inboxRecycler.setLayoutManager(new LinearLayoutManager(context));
        binding.inboxRecycler.setAdapter(adapter);

        binding.swipeRefresh.setOnRefreshListener(() -> {
            binding.swipeRefresh.setColorSchemeColors(ContextCompat.getColor(context,R.color.colorPrimary));
            refreshContent();
        });
    }

    public void refreshContent() {
        new Handler().postDelayed(() -> {
            if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
                getSellerInbox();
            else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
                getBuyerInbox();            binding.swipeRefresh.setRefreshing(true);
        }, 400);

    }
    private void searchInbox() {
        binding.searchText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() >= 0) {
                    if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
                        getSellerInbox();
                    else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
                        getBuyerInbox();
                } else {
                    binding.noDataLayout.setVisibility(View.GONE);
                    adapter.update(sellerList, buyerList);
                }

                if(charSequence.length()==0){
                    binding.noDataLayout.setVisibility(View.GONE);
                    adapter.update(sellerList, buyerList);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });

        binding.searchText.setOnEditorActionListener((v, actionId, event) -> {
            if ((event != null && (event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) || (actionId == EditorInfo.IME_ACTION_DONE)) {
                if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
                    getSellerInbox();
                else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
                    getBuyerInbox();
            }
            return false;
        });
    }

    private void getBuyerInbox() {
        BuyerInboxRequest request = new BuyerInboxRequest();
        request.setSearch(binding.searchText.getText().toString().trim());

        new APIUtility().buyerInbox(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<BuyerInboxWrapper>() {
            @Override
            public void onReceiveResponse(BuyerInboxWrapper response) {
                binding.shimmerViewContainer.stopShimmer();
                binding.shimmerViewContainer.setVisibility(View.GONE);
                binding.swipeRefresh.setRefreshing(false);
                if (response != null && response.getStatus() == 200) {
                    buyerList.clear();
                    if (response.getData().size() > 0) {
                        buyerList.addAll(response.getData());
                        binding.inboxRecycler.setVisibility(View.VISIBLE);
                        adapter.update(sellerList, buyerList);
                    } else {
                        if (buyerList.size() == 0) {
                            binding.inboxRecycler.setVisibility(View.GONE);
                            binding.noDataLayout.setVisibility(View.VISIBLE);
                        } else {
                            binding.inboxRecycler.setVisibility(View.VISIBLE);
                            binding.noDataLayout.setVisibility(View.GONE);
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(BuyerInboxWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getSellerInbox() {
        BuyerInboxRequest request = new BuyerInboxRequest();
        request.setSearch(binding.searchText.getText().toString().trim());
        new APIUtility().sellerInbox(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<InboxResponseWrapper>() {
            @Override
            public void onReceiveResponse(InboxResponseWrapper response) {
                binding.shimmerViewContainer.stopShimmer();
                binding.shimmerViewContainer.setVisibility(View.GONE);
                binding.swipeRefresh.setRefreshing(false);
                if (response != null && response.getStatus() == 200) {
                    sellerList.clear();
                    if (response.getData().size() > 0) {
                        sellerList.addAll(response.getData());
                        binding.inboxRecycler.setVisibility(View.VISIBLE);
                        adapter.update(sellerList, buyerList);
                    } else {
                        binding.inboxRecycler.setVisibility(View.GONE);
                        binding.noDataLayout.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onStatusFailed(InboxResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }
}