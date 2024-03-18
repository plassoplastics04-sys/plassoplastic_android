package com.ripenapp.plasso.fragment.seller;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.sellerAdapter.SellerRequestAdapter;
import com.ripenapp.plasso.adapter.sellerAdapter.SellerScrapAdapter;
import com.ripenapp.plasso.databinding.FilterBottomBinding;
import com.ripenapp.plasso.databinding.FragmentSellerHistoryBinding;
import com.ripenapp.plasso.fragment.commonFragment.BottomFragment;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.modelClass.sellerRequestList.request.SellerRequestType;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListData;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListWrapper;
import com.ripenapp.plasso.modelClass.sellerStatus.request.SellerStatusRequest;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseDataList;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.FilterDate;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class SellerHistoryFragment extends Fragment implements View.OnClickListener, BottomFragment.ClickInterface {
    FragmentSellerHistoryBinding binding;
    private Context context;
    private int currentPage = 1, lastPage = 1, requestType = 3;
    private SellerRequestAdapter adapter;
    private boolean loading;
    private ArrayList<SellerRequestListData> list = new ArrayList<>();
    private ArrayList<String> idList = new ArrayList<>();
    private String fromDateValue = "", toDateValue = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_history, container, false));
        context = getActivity();
        setPagination();
        binding.shimmerViewContainer.startShimmer();
        return binding.getRoot();
    }

    @Override
    public void onStart() {
        super.onStart();
        getOrderDetails();
        setPagination();
        clickEvents();
        binding.idSwipeToRefersh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                binding.idSwipeToRefersh.setColorSchemeColors(ContextCompat.getColor(context, R.color.colorPrimary));
                refreshContent();
            }
        });
    }

    private void refreshContent() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                binding.idSwipeToRefersh.setRefreshing(false);
                currentPage = 1;
                getOrderDetails();
            }
        }, 400);
    }

    private void setPagination() {
        binding.historyRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (adapter.getItemCount() - 3)) {
                    if (loading) {
                        currentPage++;
                        getOrderDetails();
                    }
                    loading = false;
                }
            }
        });

        adapter = new SellerRequestAdapter(getActivity(), list,requestType);
        binding.historyRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.historyRecycler.setAdapter(adapter);
    }

    private void getOrderDetails() {
        SellerRequestType request = new SellerRequestType();
        request.setRequest_type(requestType);
        request.setFrom_date(fromDateValue);
        request.setTo_date(toDateValue);
        request.setScrap_type(idList);

        new APIUtility().sellerRequestListAPI(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SellerRequestListWrapper>() {
            @Override
            public void onReceiveResponse(SellerRequestListWrapper response) {

                if (response != null && response.getStatus() == 200) {
                    binding.setData(new SellerRequestListData());
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
                    binding.idSwipeToRefersh.setRefreshing(false);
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
            public void onStatusFailed(SellerRequestListWrapper response) {
                CommonUtils.alert(context, response.getMessage());

            }
            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));

            }
        });
    }

    private void clickEvents() {
        binding.filterButton.setOnClickListener(this);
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
        idList = array;
        fromDateValue = fromDate;
        toDateValue = toDate;
        currentPage = 1;
        getOrderDetails();
    }
}