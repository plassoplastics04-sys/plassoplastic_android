package com.ripenapp.plasso.fragment.commonFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityBuyerDashboardBinding;
import com.ripenapp.plasso.databinding.ActivitySellerDashboardBinding;
import com.ripenapp.plasso.databinding.FragmentWelcomeDialogBinding;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;


public class WelcomeDialogFragment extends Fragment implements View.OnClickListener {


    private final ActivitySellerDashboardBinding binding;
    private final ActivityBuyerDashboardBinding buyerBinding;
    private FragmentWelcomeDialogBinding welcomeDialogBinding;

    public WelcomeDialogFragment(ActivitySellerDashboardBinding binding, ActivityBuyerDashboardBinding buyerBinding) {
        this.binding = binding;
        this.buyerBinding = buyerBinding;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        welcomeDialogBinding = FragmentWelcomeDialogBinding.inflate(inflater, container, false);
        clickEvents();
        checkTextVisibility();
        return welcomeDialogBinding.getRoot();
    }


    private void clickEvents() {
        welcomeDialogBinding.idStartButton.setOnClickListener(this);
    }

    private void checkTextVisibility() {
        if (Preferences.getIntegerPreference(getContext(), PrefEntity.Business_Type) == 1) {
            welcomeDialogBinding.idBuyerText.setVisibility(View.VISIBLE);
            welcomeDialogBinding.idBuyerMessage.setVisibility(View.VISIBLE);
        } else {
            welcomeDialogBinding.idSellerText.setVisibility(View.VISIBLE);
            welcomeDialogBinding.idSellerMessage.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.idStartButton:
                if (Preferences.getIntegerPreference(getContext(), PrefEntity.Business_Type) == 2) {
                    getFragmentManager().popBackStack();
                    binding.layoutBottom.setAlpha(1);
                    binding.requestImage.setAlpha(1f);
                    binding.layoutBlank.setVisibility(View.GONE);
                } else {
                    getFragmentManager().popBackStack();
                    buyerBinding.layoutBottom.setAlpha(1);
                    buyerBinding.layoutBlank.setVisibility(View.GONE);
                }
                break;
        }

    }
}