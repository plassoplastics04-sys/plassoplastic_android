package com.ripenapp.plasso.fragment.buyer;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.buyerAdapter.OngoingOrderAdapter;
import com.ripenapp.plasso.adapter.buyerAdapter.OrderRequestAdapter;
import com.ripenapp.plasso.databinding.FragmentBuyerHistoryBinding;
import com.ripenapp.plasso.fragment.commonFragment.BottomFragment;
import com.ripenapp.plasso.modelClass.orderHistory.request.HistoryRequest;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseDataList;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseWrapper;
import com.ripenapp.plasso.modelClass.orderStatusRequest.request.OrderStatusRequest;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class BuyerHistoryFragment extends Fragment implements BottomFragment.ClickInterface, View.OnClickListener {
    FragmentBuyerHistoryBinding binding;
    private ArrayList<String> filterList = new ArrayList<>();
    private BottomSheetDialog bottomSheetDialog;
    private Context context;
    private int currentPage = 1, lastPage = 1;
    private boolean loading;
    private OngoingOrderAdapter adapter;
    private ArrayList<OrderStatusRequestDataList> list = new ArrayList<>();
    private List<ScrapTypeData> scrapData = new ArrayList<>();
    private String fromDateValue = "", toDateValue = "", order_Status_Request = "3";


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_history, container, false));
        context = getActivity();
        binding.shimmerViewContainer.startShimmer();
        getRequestData();
        setPagination();
        clickEvents();

        return binding.getRoot();
    }

    private void clickEvents() {
        binding.filterButton.setOnClickListener(this);
    }

    private void setPagination() {
        binding.historyRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

        adapter = new OngoingOrderAdapter(getActivity(), list, order_Status_Request);
        binding.historyRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.historyRecycler.setAdapter(adapter);
    }

    private void getRequestData() {
        OrderStatusRequest request = new OrderStatusRequest();
        request.setOrder_status_type(3);
        request.setScrapTypes(filterList);
        request.setTo_date(toDateValue);
        request.setFrom_date(fromDateValue);
        request.setPage(currentPage);
        new APIUtility().orderStatusRequest(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, currentPage, new APIUtility.APIResponseListener<OrderStatusRequestResponseWrapper>() {
            @Override
            public void onReceiveResponse(OrderStatusRequestResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    binding.setData(new OrderStatusRequestDataList());
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
//                    binding.swipeRefresh.setRefreshing(false);
                    lastPage = response.getData().getLast_page();
                    if (currentPage == 1) {
                        list = new ArrayList<>();
                    }
                    if(response.getData().getData().size()<=0){
                        binding.filterButton.setVisibility(View.GONE);
                    }
                    else{
                        binding.filterButton.setVisibility(View.VISIBLE);

                    }
                    if (response.getData().getData().size() > 0) {
                        if (currentPage <= lastPage) {
                            loading = true;
                            binding.noDataLayout.setVisibility(View.GONE);
                            binding.historyRecycler.setVisibility(View.VISIBLE);
                            list.addAll(response.getData().getData());
                            adapter.update(list);
                        }
                    } else {
                        if (currentPage <= 1) {
                            binding.historyRecycler.setVisibility(View.GONE);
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
                CommonUtils.alert(getActivity(), getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.filterButton:
                BottomFragment bottomFragment = new BottomFragment(this);
                bottomFragment.show(getActivity().getSupportFragmentManager(), "s");
                break;
        }
    }

    @Override
    public void onClick(@NonNull ArrayList<String> array, @NonNull String fromDate, @NonNull String toDate) {
        filterList = array;
        fromDateValue = fromDate;
        toDateValue = toDate;
        currentPage = 1;
        getRequestData();
    }


}