package com.ripenapp.plasso.fragment.seller;

import android.content.Context;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.SellerScrapAdapter;
import com.ripenapp.plasso.databinding.FragmentSellerStatusBinding;
import com.ripenapp.plasso.modelClass.sellerStatus.request.SellerStatusRequest;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseDataList;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class SellerStatusFragment extends Fragment {
    FragmentSellerStatusBinding binding;
    private SellerScrapAdapter adapter;
    private boolean loading;
    private int currentPage =1,lastPage =1;
    private Context context;
    private List<SellerStatusResponseDataList> list = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_status, container, false));
        context = getActivity();
        binding.shimmerViewContainer.startShimmer();
        return binding.getRoot();
    }

    @Override
    public void onStart() {
        super.onStart();
        getRequestData();
        setPagination();
        binding.swipeRefresh.setOnRefreshListener(() -> {
            binding.swipeRefresh.setColorSchemeColors(ContextCompat.getColor(context,R.color.colorPrimary));
            refreshContent();
        });
    }

    public void refreshContent() {
        new Handler().postDelayed(() -> {
            currentPage=1;
            getRequestData();
        }, 400);

    }

    private void setPagination() {
        binding.orderRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (adapter.getItemCount() - 3)) {
                    if (loading) {
                        currentPage++;
                        getRequestData();
                    }
                    loading = false;
                }
            }
        });

        adapter = new SellerScrapAdapter(getActivity(),"status", list);
        binding.orderRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.orderRecycler.setAdapter(adapter);
    }

    private void getRequestData() {
        SellerStatusRequest request = new SellerStatusRequest();
        request.setProduct_status_type(1);

        new APIUtility().sellerOrderStatus(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, currentPage, new APIUtility.APIResponseListener<SellerStatusResponseWrapper>() {
            @Override
            public void onReceiveResponse(SellerStatusResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
                    binding.swipeRefresh.setRefreshing(false);
                    lastPage = response.getData().getLast_page();
                    if (currentPage==1){
                        list = new ArrayList<>();
                    }
                    if (response.getData().getData().size()>0) {
                        if (currentPage<=lastPage) {
                            loading = true;
                            binding.noDataLayout.setVisibility(View.GONE);
                            binding.orderRecycler.setVisibility(View.VISIBLE);
                            list.addAll(response.getData().getData());
                            adapter.update(list);
                        }
                    }else {
                        if (currentPage<=1) {
                            binding.orderRecycler.setVisibility(View.GONE);
                            binding.noDataLayout.setVisibility(View.VISIBLE);
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(SellerStatusResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
}