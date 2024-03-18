package com.ripenapp.plasso.fragment.seller;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.tabs.TabLayout;
import com.ripenapp.plasso.fragment.commonFragment.BottomFragment;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.FilterDate;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.FilterBottomBinding;
import com.ripenapp.plasso.databinding.FragmentSellerStatusBinding;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseDataList;
import com.ripenapp.plasso.retrofit.APIUtility;

import java.util.ArrayList;
import java.util.List;

public class SellerStatusFragment extends Fragment implements View.OnClickListener, BottomFragment.ClickInterface {
    FragmentSellerStatusBinding binding;
    private Context context;
    private FilterBottomBinding bindingFilter;
    private SellerRequestStatusFragment statusFragment = new SellerRequestStatusFragment();
    private SellerOngoingRequestFragment ongoingRequestFragment = new SellerOngoingRequestFragment();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_seller_status, container, false));
        CommonUtils.replaceFragment(getChildFragmentManager(), statusFragment);
        context = getActivity();
        tabSelect();
        setObserver();
        clickListeners();
        return binding.getRoot();
    }

    private void setObserver() {
        ongoingRequestFragment.isHasData().observe(getViewLifecycleOwner(), aBoolean -> {
            binding.setDataList(aBoolean);
        });
        statusFragment.isHasData().observe(getViewLifecycleOwner(), aBoolean -> {
            binding.setDataList(aBoolean);
        });
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    private void clickListeners() {
        binding.filterButton.setOnClickListener(this);
    }


    private void tabSelect() {
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.requests));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.ongoing_requests));
        binding.tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    statusFragment.isHasData().observe(getViewLifecycleOwner(), aBoolean -> {
                        binding.setDataList(aBoolean);
                    });
                    binding.idRequestStatusText.setText(R.string.request_status);
                    CommonUtils.replaceFragment(getChildFragmentManager(), statusFragment);

                } else if (tab.getPosition() == 1) {
                    statusFragment.isHasData().observe(getViewLifecycleOwner(), aBoolean -> {
                        binding.setDataList(aBoolean);
                    });
                    binding.idRequestStatusText.setText(R.string.ongoing_requests);
                    CommonUtils.replaceFragment(getChildFragmentManager(), ongoingRequestFragment);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getChildFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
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
        if (binding.tabs.getSelectedTabPosition() == 0)
            statusFragment.getFilter(array, fromDate, toDate);
        else ongoingRequestFragment.getFilter(array, fromDate, toDate);
    }
}