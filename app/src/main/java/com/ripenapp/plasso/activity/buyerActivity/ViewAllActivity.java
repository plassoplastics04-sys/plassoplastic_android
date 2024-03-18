package com.ripenapp.plasso.activity.buyerActivity;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.adapter.buyerAdapter.AvailableScrapAdapter;
import com.ripenapp.plasso.databinding.ActivityViewAllBinding;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseProduct;
import com.ripenapp.plasso.modelClass.viewAll.request.ViewAllRequest;
import com.ripenapp.plasso.modelClass.viewAll.response.ViewAllResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class ViewAllActivity extends BaseActivity {
    ActivityViewAllBinding binding;
    private boolean loading ;
    private int currentPage=1,lastPage=1;
    private AvailableScrapAdapter adapter;
    private List<BuyerHomeResponseProduct> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_view_all);
        getViewAllData();
        setPagination();
        binding.backButton.setOnClickListener(view -> onBackPressed());
    }


    private void setPagination() {
        binding.availableRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (adapter.getItemCount() - 3)) {
                    if (loading) {
                        currentPage++;
                        getViewAllData();
                    }
                    loading = false;
                }
            }
        });

        adapter = new AvailableScrapAdapter(this, list,"home");
        binding.availableRecycler.setLayoutManager(new GridLayoutManager(this,2));
        binding.availableRecycler.setAdapter(adapter);
    }

    private void getViewAllData() {
        ViewAllRequest request = new ViewAllRequest();
        request.setLatitude(Preferences.getStringPreference(this, PrefEntity.LAT));
        request.setLongitude(Preferences.getStringPreference(this,PrefEntity.LNG));


        new APIUtility().viewAll(this, true, Preferences.getStringPreference(this, PrefEntity.TOKEN), request,currentPage, new APIUtility.APIResponseListener<ViewAllResponseWrapper>() {
            @Override
            public void onReceiveResponse(ViewAllResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    lastPage = response.getData().getLast_page();
                    if (currentPage==1){
                        list = new ArrayList<>();
                    }
                    if (response.getData().getData()!=null || response.getData().getData().size()>0) {
                        if (currentPage<=lastPage)
                            loading = true;
                        list.addAll(response.getData().getData());
                        adapter.update(list);
                    }
                }
            }

            @Override
            public void onStatusFailed(ViewAllResponseWrapper response) {
                CommonUtils.alert(ViewAllActivity.this,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(ViewAllActivity.this,getString(R.string.somethingwentwrong));
            }
        });
    }
}