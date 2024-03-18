package com.ripenapp.plasso.fragment.seller;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.sellerAdapter.SellerRequestAdapter;
import com.ripenapp.plasso.databinding.FragmentSellerRequestStatusBinding;
import com.ripenapp.plasso.fragment.commonFragment.BottomFragment;
import com.ripenapp.plasso.interface_.CommonInterface;
import com.ripenapp.plasso.modelClass.sellerRequestList.request.SellerRequestType;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.ProductStatusData;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListData;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;


public class SellerRequestStatusFragment extends Fragment {

    private FragmentSellerRequestStatusBinding binding;
    private SellerRequestAdapter adapter;
    private Context context;
    private boolean loading;
    private String fromDateValue = "", toDateValue = "";
    private ArrayList<String> listData = new ArrayList<>();
    private MutableLiveData<Boolean> liveData = new MutableLiveData<>(false);
    private int currentPage = 1, lastPage = 1, requestType = 1;
    private ArrayList<SellerRequestListData> list = new ArrayList<>();

    public SellerRequestStatusFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_request_status, container, false));
        context = requireActivity();
        binding.shimmerViewContainer.startShimmer();
        setPagination();
        isHasData();
//        setRequestRecycle();
        Log.d("TAG", "onCreateView1;" + Preferences.getStringPreference(context, PrefEntity.TOKEN));
        return binding.getRoot();
    }

    public LiveData<Boolean> isHasData() {
        return liveData;
    }


    @Override
    public void onStart() {
        super.onStart();
        getRequestData();
        setPagination();
        binding.swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                binding.swipeRefresh.setColorSchemeColors(ContextCompat.getColor(context, R.color.colorPrimary));
                SellerRequestStatusFragment.this.refreshContent();
            }
        });
    }


    public void refreshContent() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                currentPage = 1;
                getRequestData();
            }
        }, 400);
    }

    private void setPagination() {
        binding.idRequestRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

        adapter = new SellerRequestAdapter(getActivity(), list, requestType);
        binding.idRequestRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.idRequestRecycler.setAdapter(adapter);
    }

    private void getRequestData() {
        SellerRequestType sellerRequestType = new SellerRequestType();
        sellerRequestType.setRequest_type(requestType);
        sellerRequestType.setPage(currentPage);
        sellerRequestType.setScrap_type(listData);
        sellerRequestType.setFrom_date(fromDateValue);
        sellerRequestType.setTo_date(toDateValue);
        Log.e("TAG", "getRequestedData: " + new Gson().toJson(sellerRequestType));

        if (isAdded()) {
            new APIUtility().sellerRequestListAPI(requireActivity(), true, Preferences.getStringPreference(context, PrefEntity.TOKEN), sellerRequestType, new APIUtility.APIResponseListener<SellerRequestListWrapper>() {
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
                            Log.d("TAG", "response: " + new Gson().toJson(response.getData()));
                            liveData.postValue(true);
                            loading = true;
                            binding.noDataLayout.setVisibility(View.GONE);
                            binding.idRequestRecycler.setVisibility(View.VISIBLE);
                            // Collections.reverse(response.getData().getData());
                            list.addAll(response.getData().getData());
                            adapter.update(list);
                        } else {
                            if (list.size() < 1) {
                                binding.idRequestRecycler.setVisibility(View.GONE);
                                binding.noDataLayout.setVisibility(View.VISIBLE);
                            }
                        }

                    }
                }

                @Override
                public void onStatusFailed(SellerRequestListWrapper response) {
                    Log.e("TAG", "onStatusFailed: " + new Gson().toJson(response));
                }

                @Override
                public void onFailure() {
                }
            });
        }
    }

    public void getFilter(ArrayList<String> listId, String fromDateValue, String toDateValue) {
        this.listData = listId;
        this.fromDateValue = fromDateValue;
        this.toDateValue = toDateValue;
        currentPage = 1;
        getRequestData();
    }
}


