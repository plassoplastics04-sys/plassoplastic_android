package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.FaqAdapter;
import com.ripenapp.plasso.databinding.ActivityFaqBinding;
import com.ripenapp.plasso.modelClass.faqs.request.FaqRequest;
import com.ripenapp.plasso.modelClass.faqs.response.FaqResponseDataList;
import com.ripenapp.plasso.modelClass.faqs.response.FaqResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class FaqActivity extends BaseActivity {
    ActivityFaqBinding binding;
    private Context context;
    private FaqAdapter adapter;
    private boolean loading;
    private int currentPage =1,lastPage=1;
    private List<FaqResponseDataList> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_faq);
        context = FaqActivity.this;
        setListener();
    }

    private void setListener() {
        getFaqData();
        setPagination();
        binding.backButton.setOnClickListener(view -> onBackPressed());

        binding.searchText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length()>=0){
                    getFaqData();
                }
                else {
                    adapter.update(list);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        binding.searchText.setOnEditorActionListener((v, actionId, event) -> {
            if ((event != null && (event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) || (actionId == EditorInfo.IME_ACTION_DONE)) {
                getFaqData();
            }
            return false;
        });
    }

    private void setPagination() {
        binding.faqRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (adapter.getItemCount() - 3)) {
                    if (loading) {
                        currentPage++;
                        getFaqData();
                    }
                    loading = false;
                }
            }
        });

        adapter = new FaqAdapter(this, list);
        binding.faqRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.faqRecycler.setAdapter(adapter);
    }

    private void getFaqData() {
        FaqRequest request = new FaqRequest();
        request.setUser_type(Integer.parseInt(Preferences.getStringPreference(context, PrefEntity.LOGIN_AS)));
        request.setSearch(binding.searchText.getText().toString().trim());

        new APIUtility().faqs(this, false, request,currentPage, new APIUtility.APIResponseListener<FaqResponseWrapper>() {
            @Override
            public void onReceiveResponse(FaqResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    lastPage = response.getData().getLast_page();
                    if (currentPage==1){
                        list = new ArrayList<>();
                    }
                    if (response.getData().getData()!=null || response.getData().getData().size()>0) {
                        if (currentPage<=lastPage)
                            loading = true;
                        if (response.getData().getData()!=null && response.getData().getData().size()>0)
                            binding.updatedOn.setText(getString(R.string.last_updated_on)+" "+response.getData().getData().get(0).getUpdated_at());
                        list.addAll(response.getData().getData());
                        adapter.update(list);
                    }
                }
            }

            @Override
            public void onStatusFailed(FaqResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
}