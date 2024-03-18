package com.ripenapp.plasso.fragment.buyer;

import android.content.Context;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.buyerAdapter.OngoingOrderAdapter;
import com.ripenapp.plasso.adapter.buyerAdapter.OrderRequestAdapter;
import com.ripenapp.plasso.databinding.FragmentOrderRequestBinding;
import com.ripenapp.plasso.modelClass.orderStatusRequest.request.OrderStatusRequest;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.Collections;

public class OrderRequestFragment extends Fragment {
    FragmentOrderRequestBinding binding;
    private Context context;
    private int currentPage = 1, lastPage = 1;
    private boolean loading;
    private String fromDateValue="",toDateValue="",order_status_type="1";
    private OngoingOrderAdapter ongoingOrderAdapter;
    private MutableLiveData<Boolean>liveData = new MutableLiveData<>(false);
    private ArrayList<String>filterList = new ArrayList<>();
    private ArrayList<OrderStatusRequestDataList> list = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_order_request, container, false));
        context = getActivity();
        binding.shimmerViewContainer.startShimmer();
        setPagination();
        isHasData();
        return binding.getRoot();
    }

    public LiveData<Boolean> isHasData() {
        return liveData;
    }

    @Override
    public void onStart() {
        super.onStart();
        getRequestData();
        binding.swipeRefresh.setOnRefreshListener(() -> {
            binding.swipeRefresh.setColorSchemeColors(ContextCompat.getColor(context, R.color.colorPrimary));
            refreshContent();
        });
    }

    public void refreshContent() {
        new Handler().postDelayed(() -> {
            currentPage = 1;
            getRequestData();
        }, 400);
    }

    private void setPagination() {
        binding.requestRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (ongoingOrderAdapter.getItemCount() - 3)) {
                    if (loading) {
                        currentPage++;
                        getRequestData();
                    }
                    loading = false;
                }
            }
        });

        ongoingOrderAdapter = new OngoingOrderAdapter(getActivity(), list,order_status_type);
        binding.requestRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.requestRecycler.setAdapter(ongoingOrderAdapter);
    }

    private void getRequestData() {
        OrderStatusRequest request = new OrderStatusRequest();
        request.setOrder_status_type(1);
        request.setFrom_date(fromDateValue);
        request.setTo_date(toDateValue);
        request.setPage(currentPage);
        request.setScrapTypes(filterList);

        new APIUtility().orderStatusRequest(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, currentPage, new APIUtility.APIResponseListener<OrderStatusRequestResponseWrapper>() {
            @Override
            public void onReceiveResponse(OrderStatusRequestResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
                    binding.swipeRefresh.setRefreshing(false);
                    lastPage = response.getData().getLast_page();
                    if (currentPage == 1) {
                        list = new ArrayList<>();
                    }
                    if (response.getData().getData().size() > 0) {
                        if (currentPage <= lastPage) {
                            loading = true;
                            liveData.postValue(true);
                            binding.noDataLayout.setVisibility(View.GONE);
                            binding.requestRecycler.setVisibility(View.VISIBLE);
                           // Collections.reverse(response.getData().getData());
                            list.addAll(response.getData().getData());
                            ongoingOrderAdapter.update(list);
                        }
                    } else {
                        if (list.size()<1) {
                            binding.requestRecycler.setVisibility(View.GONE);
                            binding.noDataLayout.setVisibility(View.VISIBLE);
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(OrderStatusRequestResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    public void getFilter(ArrayList<String> array, String fromDate, String toDate) {
        filterList = array;
        fromDateValue = fromDate;
        toDateValue = toDate;
        currentPage = 1;
        getRequestData();
    }

    public int getListSize() {
        return list.size();
    }
}