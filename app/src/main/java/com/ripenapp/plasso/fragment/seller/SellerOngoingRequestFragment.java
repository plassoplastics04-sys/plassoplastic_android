package com.ripenapp.plasso.fragment.seller;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.sellerAdapter.SellerRequestAdapter;
import com.ripenapp.plasso.databinding.FragmentSellerOngoingRequestBinding;
import com.ripenapp.plasso.modelClass.sellerRequestList.request.SellerRequestType;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListData;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;

public class SellerOngoingRequestFragment extends Fragment implements SwipeRefreshLayout.OnRefreshListener {

    private FragmentSellerOngoingRequestBinding binding;
    private SellerRequestAdapter sellerRequestAdapter;
    private Context context;
    private int currentPage = 1, requestType = 2;
    private MutableLiveData<Boolean> liveData = new MutableLiveData<>(false);
    private boolean loading;
    private ArrayList<String> listData = new ArrayList<>();
    private String fromDateValue = "", toDateValue = "";
    private LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
    private ArrayList<SellerRequestListData> list = new ArrayList<>();



    public SellerOngoingRequestFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_ongoing_request, container, false));
        context = requireActivity();
        setClickListeners();
        getRequestedData();
        setPagination();
        isHasData();
        return binding.getRoot();
    }

    private void setClickListeners() {
        binding.swipeRefresh.setOnRefreshListener(this);
    }

    @Override
    public void onRefresh() {
        binding.swipeRefresh.setColorSchemeColors(ContextCompat.getColor(context, R.color.colorPrimary));
        refreshContent();
    }

    public LiveData<Boolean> isHasData() {
        return liveData;
    }

    private void refreshContent() {
        new Handler().postDelayed(() -> {
            currentPage = 1;
            getRequestedData();
        }, 400);
    }

    private void setPagination() {
        binding.idOngoingRequestRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager.findLastVisibleItemPosition() == (sellerRequestAdapter.getItemCount() - 3)) {
                    if (loading) {
                        currentPage++;
                        getRequestedData();
                    }
                    loading = false;
                }
            }
        });
    }

    private void getRequestedData() {
        SellerRequestType sellerRequestType = new SellerRequestType();
        sellerRequestType.setRequest_type(requestType);
        sellerRequestType.setPage(currentPage);
        sellerRequestType.setScrap_type(listData);
        sellerRequestType.setFrom_date(fromDateValue);
        sellerRequestType.setTo_date(toDateValue);
        new APIUtility().sellerRequestListAPI(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), sellerRequestType, new APIUtility.APIResponseListener<SellerRequestListWrapper>() {
            @Override
            public void onReceiveResponse(SellerRequestListWrapper response) {

                if (response != null && response.getStatus() == 200) {
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
                    binding.swipeRefresh.setRefreshing(false);

                    if (currentPage == 1) {
                        list = new ArrayList<>();
                    }
                    if (response.getData() != null && response.getData().getData().size() > 0) {
                        liveData.postValue(true);
                        loading = true;
                        binding.noDataLayout.setVisibility(View.GONE);
                        binding.idOngoingRequestRecycler.setVisibility(View.VISIBLE);
                        // Collections.reverse(response.getData().getData());
                        list.addAll(response.getData().getData());

                        sellerRequestAdapter = new SellerRequestAdapter(getActivity(), list, requestType);
                        binding.idOngoingRequestRecycler.setLayoutManager(new LinearLayoutManager(context));
                        binding.idOngoingRequestRecycler.setAdapter(sellerRequestAdapter);
                        sellerRequestAdapter.update(list);

                    } else {
                        if (list.size() < 1) {
                            binding.noDataLayout.setVisibility(View.VISIBLE);
                            binding.idOngoingRequestRecycler.setVisibility(View.GONE);
                        }
                    }

                }
            }

            @Override
            public void onStatusFailed(SellerRequestListWrapper response) {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));

            }

            @Override
            public void onFailure() {
            }
        });
    }

    public void getFilter(ArrayList<String> listId, String fromDateValue, String toDateValue) {
        this.listData = listId;
        this.fromDateValue = fromDateValue;
        this.toDateValue = toDateValue;
        currentPage = 1;
        getRequestedData();
    }


}