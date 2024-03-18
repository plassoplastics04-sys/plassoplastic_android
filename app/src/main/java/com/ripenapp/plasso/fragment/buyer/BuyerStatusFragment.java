package com.ripenapp.plasso.fragment.buyer;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.Switch;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.tabs.TabLayout;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.FilterBottomBinding;
import com.ripenapp.plasso.databinding.FragmentBuyerStatusBinding;
import com.ripenapp.plasso.fragment.commonFragment.BottomFragment;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.Calendar;

public class BuyerStatusFragment extends Fragment implements View.OnClickListener, BottomFragment.ClickInterface {
    FragmentBuyerStatusBinding binding;
    private OrderRequestFragment orderRequestFragment = new OrderRequestFragment();
    private OnGoingFragment onGoingFragment = new OnGoingFragment();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_status, container, false));
        tabSelect();
        CommonUtils.replaceFragment(getChildFragmentManager(), orderRequestFragment);
        setClickEvents();
        setObserver();
        return binding.getRoot();
    }

    @Override
    public void onStart() {
        super.onStart();

    }

    private void setObserver() {
        orderRequestFragment.isHasData().observe(getViewLifecycleOwner(),aBoolean -> {
            binding.setData(aBoolean);
            Log.e("TAG", "setObserverrrr: "+aBoolean);
        });
        onGoingFragment.isHasData().observe(getViewLifecycleOwner(),aBoolean -> {
            binding.setData(aBoolean);
            Log.e("TAG", "setObserver: "+aBoolean);
        });
    }

    private void setClickEvents() {
        binding.idFilter.setOnClickListener(this);
    }


    private void tabSelect() {
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.requests));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.ongoing_requests));

        binding.tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    binding.heading.setText(R.string.request_status);
                    orderRequestFragment.isHasData().observe(getViewLifecycleOwner(),aBoolean -> {
                        binding.setData(aBoolean);
                        Log.e("TAG", "setObserverrrr: "+aBoolean);
                    });

                    CommonUtils.replaceFragment(getChildFragmentManager(), orderRequestFragment);
//                    binding.setData(orderRequestFragment.getListSize());

                }
                if (tab.getPosition() == 1) {
                    binding.heading.setText(R.string.ongoing_requests);
                    onGoingFragment.isHasData().observe(getViewLifecycleOwner(),aBoolean -> {
                        binding.setData(aBoolean);
                        Log.e("TAG", "setObserver: "+aBoolean);
                    });
                    CommonUtils.replaceFragment(getChildFragmentManager(), onGoingFragment);
//                    if (onGoingFragment.getListSize() > 0) {
//                        binding.setData(onGoingFragment.getListSize());
//                    }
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

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.idFilter:
                BottomFragment bottomFragment = new BottomFragment(this);
                bottomFragment.show(getActivity().getSupportFragmentManager(), "s");
                break;
        }
    }

    @Override
    public void onClick(@NonNull ArrayList<String> array, @NonNull String fromDate, @NonNull String toDate) {
        if (binding.tabs.getSelectedTabPosition() == 0)
            orderRequestFragment.getFilter(array, fromDate, toDate);
        else onGoingFragment.getFilter(array, fromDate, toDate);
    }


}