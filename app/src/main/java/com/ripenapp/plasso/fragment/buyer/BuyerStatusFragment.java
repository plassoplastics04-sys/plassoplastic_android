package com.ripenapp.plasso.fragment.buyer;

import android.os.Bundle;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.tabs.TabLayout;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.FragmentBuyerStatusBinding;

public class BuyerStatusFragment extends Fragment {
    FragmentBuyerStatusBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_status, container, false));
        tabSelect();
        replaceFragment(new OnGoingFragment());
        return binding.getRoot();
    }

    private void tabSelect() {
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.ongoin_order));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.order_request));

        binding.tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition()==0){
                    replaceFragment(new OnGoingFragment());
                }else if (tab.getPosition()==1) {
                    replaceFragment(new OrderRequestFragment());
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
}