package com.ripenapp.plasso.activity.buyerActivity;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.tabs.TabLayout;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.databinding.ActivityBuyerDashboardBinding;
import com.ripenapp.plasso.fragment.commonFragment.WelcomeDialogFragment;
import com.ripenapp.plasso.fragment.buyer.BuyerHistoryFragment;
import com.ripenapp.plasso.fragment.buyer.BuyerHomeFragment;
import com.ripenapp.plasso.fragment.commonFragment.BuyerProfileFragment;
import com.ripenapp.plasso.fragment.buyer.BuyerRequestFragment;
import com.ripenapp.plasso.fragment.buyer.BuyerStatusFragment;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;

public class BuyerDashboardActivity extends BaseActivity {
    ActivityBuyerDashboardBinding binding;
    public boolean isRequestClick;
    private BadgeDrawable badgeDrawable;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_buyer_dashboard);
        setDialog();
        setId();
        CommonUtils.replaceFragment(getSupportFragmentManager(), new BuyerHomeFragment());
//        replaceFragment(new BuyerHomeFragment());


    }

    private void setDialog() {
        if (Preferences.getIntegerPreference(this, PrefEntity.IS_SIGNUP) == 0) {
            binding.layoutBottom.setAlpha(0.2f);
            binding.requestImage.setAlpha(0.2f);
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.add(R.id.rootContainer, new WelcomeDialogFragment(null, binding));
            transaction.addToBackStack("example");
            transaction.commit();
        } else {
            binding.layoutBlank.setVisibility(View.GONE);
        }
        Preferences.setIntegerPreference(this, PrefEntity.IS_SIGNUP, 1);
    }

    private void setId() {
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.home).setIcon(R.drawable.ic_home_selected));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.status).setIcon(R.mipmap.status_unselect));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.history).setIcon(R.mipmap.history_unselect));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.profile).setIcon(R.mipmap.profile_unselect));
        binding.tabs.addTab(binding.tabs.newTab().setText(R.string.request).setIcon(R.mipmap.add));

        binding.tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (binding.tabs.getSelectedTabPosition()) {
                    case 0:
                        if (isRequestClick)
                            isShowPopup(new BuyerHomeFragment());
                        else
                            replaceFragment(new BuyerHomeFragment());
                        tab.setIcon(R.drawable.ic_home_selected);
                        break;
                    case 1:
                        if (isRequestClick)
                            isShowPopup(new BuyerStatusFragment());
                        else
                            replaceFragment(new BuyerStatusFragment());
                        tab.setIcon(R.drawable.ic_status_selected);
                        break;
                    case 2:
                        if (isRequestClick)
                            isShowPopup(new BuyerHistoryFragment());
                        else
                            replaceFragment(new BuyerHistoryFragment());
                        tab.setIcon(R.drawable.ic_history_selected);
                        break;
                    case 3:
                        if (isRequestClick)
                            isShowPopup(new BuyerProfileFragment());
                        else
                            replaceFragment(new BuyerProfileFragment());
                        tab.setIcon(R.drawable.ic_profile_selected);
                        break;
                    case 4:
                        isRequestClick = true;
                        replaceFragment(new BuyerRequestFragment());
                        binding.requestImage.setImageResource(R.mipmap.add_selected);
                        break;
                }
            }


            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    tab.setIcon(R.mipmap.home_unselect);
                } else if (tab.getPosition() == 1)
                    tab.setIcon(R.mipmap.status_unselect);
                else if (tab.getPosition() == 2) {
                    tab.setIcon(R.mipmap.history_unselect);
                } else if (tab.getPosition() == 3)
                    tab.setIcon(R.mipmap.profile_unselect);
                else if (tab.getPosition() == 4) {
                    binding.requestImage.setImageResource(R.mipmap.add);
                    tab.setIcon(R.mipmap.add);
                }
            }
            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private void isShowPopup(Fragment fragment) {
        if (isRequestClick) {
            Dialog dialog = new Dialog(this);
            ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in));
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            dialog.setContentView(R.layout.alert_dialog);
            dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

            TextView title = dialog.findViewById(R.id.title);
            title.setText(R.string.app_name);

            TextView message = dialog.findViewById(R.id.message);
            message.setText(R.string.do_you_want_cancle_request);

            TextView dialogButton = dialog.findViewById(R.id.okRight);
            dialogButton.setVisibility(View.VISIBLE);
            dialogButton.setOnClickListener(v -> {
                isRequestClick = false;
                replaceFragment(fragment);
                dialog.dismiss();
            });

            TextView cancel = dialog.findViewById(R.id.cancelDialog);
            cancel.setVisibility(View.VISIBLE);
            cancel.setOnClickListener(v -> {
                isRequestClick = true;
                binding.tabs.getTabAt(4).select();
                replaceFragment(new BuyerRequestFragment());
                binding.requestImage.setImageResource(R.mipmap.add_selected);
                dialog.dismiss();
            });
            dialog.show();
        }
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }

    @Override
    public void onBackPressed() {
        Dialog dialog = new Dialog(this);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(R.string.are_you_sure_want_exit);

        TextView dialogButton = dialog.findViewById(R.id.okRight);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setOnClickListener(v -> {
            finishAffinity();
            dialog.dismiss();
        });

        TextView cancel = dialog.findViewById(R.id.cancelDialog);
        cancel.setVisibility(View.VISIBLE);
        cancel.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}