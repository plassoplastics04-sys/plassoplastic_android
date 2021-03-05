package com.ripenapp.plasso.fragment.buyer;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.FilterHistoryAdapter;
import com.ripenapp.plasso.adapter.HistoryAdapter;
import com.ripenapp.plasso.databinding.FragmentBuyerHistoryBinding;
import com.ripenapp.plasso.modelClass.orderHistory.request.HistoryRequest;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseDataList;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class BuyerHistoryFragment extends Fragment {
    FragmentBuyerHistoryBinding binding;
    private List<String> filterList = new ArrayList<>();
    private BottomSheetDialog bottomSheetDialog;
    private Context context;
    private int currentPage = 1,lastPage =1;
    private boolean loading;
    private HistoryAdapter adapter;
    private List<HistoryResponseDataList> list = new ArrayList<>();
    private List<String> idList = new ArrayList<>();
    private List<ScrapTypeData> scrapData = new ArrayList<>();
    private TextView fromDateView,toDateView;
    private DatePickerDialog pickerFrom,pickerTo;
    private String fromDateValue="",toDateValue="";
    private Calendar fromDateCalendar;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_history, container, false));
        context = getActivity();
        binding.shimmerViewContainer.startShimmer();
        getRequestData();
        setPagination();
        getScrapTypeAPI();
        binding.filterButton.setOnClickListener(view -> BuyerHistoryFragment.this.filterBottom());
//        binding.filterButton.setOnClickListener(view -> CommonUtils.alert(context,"Under Development"));
        return binding.getRoot();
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

        adapter = new HistoryAdapter(getActivity(),list);
        binding.historyRecycler.setLayoutManager(new LinearLayoutManager(getActivity()));
        binding.historyRecycler.setAdapter(adapter);
    }

    private void getRequestData() {
        HistoryRequest request = new HistoryRequest();
        request.setFrom_date(fromDateValue);
        request.setTo_date(toDateValue);
        request.setScrap_type(idList);
        new APIUtility().orderHistory(context, false, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, currentPage, new APIUtility.APIResponseListener<HistoryResponseWrapper>() {
            @Override
            public void onReceiveResponse(HistoryResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    binding.shimmerViewContainer.stopShimmer();
                    binding.shimmerViewContainer.setVisibility(View.GONE);
                    lastPage = response.getData().getLast_page();
                    if (currentPage==1){
                        list = new ArrayList<>();
                    }
                    if (response.getData().getData().size()>0) {
                        if (currentPage<=lastPage) {
                            loading = true;
                            binding.noDataLayout.setVisibility(View.GONE);
                            binding.historyRecycler.setVisibility(View.VISIBLE);
                            list.addAll(response.getData().getData());
                            adapter.update(list);
                        }
                    }else {
                        if (currentPage<=1) {
                            binding.historyRecycler.setVisibility(View.GONE);
                            binding.noDataLayout.setVisibility(View.VISIBLE);
                        }
                    }
                }
            }

            @Override
            public void onStatusFailed(HistoryResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void getScrapTypeAPI() {
        new APIUtility().scrapType(getActivity(), false, new APIUtility.APIResponseListener<ScrapTypeWrapper>() {
            @Override
            public void onReceiveResponse(ScrapTypeWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (response.getData().size()>0)
                        scrapData.addAll(response.getData());
                }
            }

            @Override
            public void onStatusFailed(ScrapTypeWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
    private void filterBottom() {
        bottomSheetDialog = new BottomSheetDialog(getActivity(),R.style.SheetDialog);
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.filter_bottom,null);
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.show();
        RecyclerView filterRecycler = view.findViewById(R.id.filterRecycler);
        RelativeLayout fromDate = view.findViewById(R.id.fromDateLayout);
        RelativeLayout toDate = view.findViewById(R.id.toDateLayout);
        fromDateView = view.findViewById(R.id.fromDate);
        toDateView = view.findViewById(R.id.toDate);
        Button apply = view.findViewById(R.id.applyButton);

        if (!fromDateValue.equals("")) fromDateView.setText(fromDateValue);
        else fromDateView.setText(getString(R.string.from_date));

        if (!toDateValue.equals("")) toDateView.setText(toDateValue);
        else toDateView.setText(R.string.to_date);
        fromDate.setOnClickListener(view12 -> selectFromDate());
        toDate.setOnClickListener(view13 -> selectToDate());

        FilterHistoryAdapter filterAdapter = new FilterHistoryAdapter(getActivity(), scrapData, new FilterHistoryAdapter.onItemClickListener() {
            @Override
            public void onItemCLickListener(String id) {
                if (idList.contains(id)){
                    idList.remove(id);
                }else {
                    idList.add(id);
                }
            }
        });
        filterRecycler.setLayoutManager(new FlexboxLayoutManager(context));
        filterRecycler.setAdapter(filterAdapter);
        apply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view1) {
                currentPage =1;
                getRequestData();
                bottomSheetDialog.dismiss();
            }
        });
    }

    private void selectFromDate() {
        final Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        int month = calendar.get(Calendar.MONTH);
        int year = calendar.get(Calendar.YEAR);

        pickerFrom = new DatePickerDialog(context,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    int month1 = monthOfYear + 1;
                    String formattedMonth = "" + month1;
                    String formattedDayOfMonth = "" + dayOfMonth;
                    if (month1 < 10) {
                        formattedMonth = "0" + month1;
                    }
                    if (dayOfMonth < 10) {
                        formattedDayOfMonth = "0" + dayOfMonth;
                    }
                    fromDateValue = formattedDayOfMonth + "-" +formattedMonth + "-" +year1;
                    fromDateView.setText(fromDateValue);
                }, year, month, day);
        pickerFrom.getDatePicker().setMaxDate(calendar.getTimeInMillis());
        pickerFrom.show();
    }

    private void selectToDate() {
        final Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        int month = calendar.get(Calendar.MONTH);
        int year = calendar.get(Calendar.YEAR);

        pickerTo = new DatePickerDialog(context,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    int month1 = monthOfYear + 1;
                    String formattedMonth = "" + month1;
                    String formattedDayOfMonth = "" + dayOfMonth;
                    if (month1 < 10) {
                        formattedMonth = "0" + month1;
                    }
                    if (dayOfMonth < 10) {
                        formattedDayOfMonth = "0" + dayOfMonth;
                    }
                    toDateValue = formattedDayOfMonth + "-" +formattedMonth + "-" +year1;
                    toDateView.setText(toDateValue);
                }, year, month, day);
        pickerTo.getDatePicker().setMaxDate(calendar.getTimeInMillis());
        pickerTo.show();
    }
}