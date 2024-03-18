package com.ripenapp.plasso.activity.sellerActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.adapter.sellerAdapter.AvailableScrapAdapterSeller;
import com.ripenapp.plasso.databinding.ActivitySellerViewAllBinding;
import com.ripenapp.plasso.modelClass.sellerHome.BuyerRequestData;
import com.ripenapp.plasso.modelClass.sellerViewAllItems.ViewAllItemsResponse;
import com.ripenapp.plasso.modelClass.viewAll.request.ViewAllRequest;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;

import java.util.ArrayList;

public class SellerViewAllActivity extends BaseActivity {
    private ActivitySellerViewAllBinding binding;
    private AvailableScrapAdapterSeller scrapAdapterSeller;
    private boolean loading;
    private int currentPage = 1, lastPage = 1;
    private ArrayList<BuyerRequestData> itemDataLists = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_seller_view_all);
        binding.backButton.setOnClickListener(view -> onBackPressed());
        getViewAllData();
        setPagination();
    }

    private void setPagination() {
        binding.idAvailableRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (scrapAdapterSeller.getItemCount() - 3)) {
                    getViewAllData();
                    if (loading) {
                        currentPage++;
                        getViewAllData();
                    }
                    //   loading = false;
                }
            }
        });

    }

    private void getViewAllData() {
        ViewAllRequest request = new ViewAllRequest();
        request.setPage(currentPage);
        request.setLatitude(Preferences.getStringPreference(this, PrefEntity.LAT));
        request.setLongitude(Preferences.getStringPreference(this, PrefEntity.LNG));

        new APIUtility().viewAllItemSeller(this, true, Preferences.getStringPreference(this, PrefEntity.TOKEN), request,
                new APIUtility.APIResponseListener<ViewAllItemsResponse>() {
                    @Override
                    public void onReceiveResponse(ViewAllItemsResponse response) {
//                        lastPage = response.getData().getLastPage();

                        if (currentPage == 1) {
                            itemDataLists = new ArrayList<>();
                        }
                        if (response.getData() != null && response.getData().size() > 0) {
                            loading = true;
                            if (currentPage <= lastPage) {
                                itemDataLists.addAll(response.getData());
                                scrapAdapterSeller = new AvailableScrapAdapterSeller(SellerViewAllActivity.this, itemDataLists, "viewAll");
                                binding.idAvailableRecycler.setLayoutManager(new GridLayoutManager(SellerViewAllActivity.this, 2));
                                binding.idAvailableRecycler.setAdapter(scrapAdapterSeller);
                                scrapAdapterSeller.notifyAdapter(itemDataLists);
                            }
                        } else {
                            loading = false;
                        }
                    }

                    @Override
                    public void onStatusFailed(ViewAllItemsResponse response) {
                    }

                    @Override
                    public void onFailure() {

                    }
                });
    }
}