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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.buyerAdapter.OngoingOrderAdapter;
import com.ripenapp.plasso.databinding.FragmentOnGoingBinding;
import com.ripenapp.plasso.modelClass.orderStatusRequest.request.OrderStatusRequest;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestDataList;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class OnGoingFragment extends Fragment {
    FragmentOnGoingBinding binding;
    private Context context;
    private int currentPage = 1,lastPage=1;
    private boolean loading;
    private String fromDateValue="",toDateValue="",order_status_type="2";
    private ArrayList<String>filterList = new ArrayList<>();
    private OngoingOrderAdapter adapter;
    private MutableLiveData<Boolean>liveData = new MutableLiveData<>(false);
    private List<OrderStatusRequestDataList> list = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_on_going, container, false));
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
    public LiveData<Boolean> isHasData() {
        return liveData;
    }
    private void setPagination() {
        binding.ongoingRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

        adapter = new OngoingOrderAdapter(getActivity(),list,order_status_type);
        binding.ongoingRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.ongoingRecycler.setAdapter(adapter);
    }

    private void getRequestData() {
        OrderStatusRequest request = new OrderStatusRequest();
        request.setOrder_status_type(2);
        request.setScrapTypes(filterList);
        request.setTo_date(toDateValue);
        request.setFrom_date(fromDateValue);
        request.setPage(currentPage);

        new APIUtility().orderStatusRequest(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, currentPage, new APIUtility.APIResponseListener<OrderStatusRequestResponseWrapper>() {
            @Override
            public void onReceiveResponse(OrderStatusRequestResponseWrapper response) {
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
                            liveData.postValue(true);
                            loading = true;
                            binding.noDataLayout.setVisibility(View.GONE);
                            binding.ongoingRecycler.setVisibility(View.VISIBLE);
                            list.addAll(response.getData().getData());
                            adapter.update(list);
                        }
                    }else {
                        if (list.size()<1) {
                            binding.ongoingRecycler.setVisibility(View.GONE);
                            binding.noDataLayout.setVisibility(View.VISIBLE);
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(OrderStatusRequestResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(getActivity(),getString(R.string.somethingwentwrong));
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