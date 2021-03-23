package com.ripenapp.plasso.activity;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityOngoingOrderDetailsBinding;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseData;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class OngoingOrderDetailsActivity extends BaseActivity implements View.OnClickListener {
    ActivityOngoingOrderDetailsBinding binding;
    private String productId ="",productType="",orderId ="";
    private Context context;
    private BottomSheetDialog bottomSheetDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_ongoing_order_details);
        context = OngoingOrderDetailsActivity.this;
        bottomSheetDialog = new BottomSheetDialog(context,R.style.SheetDialog);
        setListener();
    }

    private void setListener() {
        productId = getIntent().getStringExtra("id");
        getOrderDetails(productId);

        binding.backButton.setOnClickListener(this);
        binding.supportButton.setOnClickListener(this);
    }

    private void getOrderDetails(String productId) {
        OrderStatusDetailRequest request = new OrderStatusDetailRequest();
        request.setOrder_id(productId);
        request.setOrder_status_type(1);

        new APIUtility().orderStatusDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<OrderStatusDetailResponseWrapper>() {
            @Override
            public void onReceiveResponse(OrderStatusDetailResponseWrapper response) {
                if(response!=null && response.getStatus()==200){
                    if (response.getData()!=null && response.getData().getQuantity()!=null)
                        setData(response.getData());
                    else {
                        showDialog(getString(R.string.your_product_already_delivered));
                    }
                }
            }

            @Override
            public void onStatusFailed(OrderStatusDetailResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void showDialog(String string) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup)dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context,android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(string);

        View view = dialog.findViewById(R.id.viewCenter);
        view.setVisibility(View.GONE);

        TextView dialogButton = dialog.findViewById(R.id.okCenter);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setGravity(Gravity.CENTER_HORIZONTAL);
        dialogButton.setOnClickListener(v -> {
            dialog.dismiss();
            onBackPressed();
        });
        dialog.show();
    }

    private void setData(OrderStatusDetailResponseData data) {
        orderId = String.valueOf(data.getId());
        if (data.getProduct()!=null)
        {
            productType = data.getProduct().getScrap_type().getScrap_type_name();
            binding.scrapType.setText(data.getProduct().getScrap_type().getScrap_type_name());
            binding.validity.setText(data.getRequested_at());
            binding.colorName.setText(data.getProduct().getScrap_type_color().getColor_name());
            binding.quantity.setText(data.getQuantity()+" "+data.getQuantity_unit().getUnit_name());
            if (data.getProduct().getWash_type()==0) {
                binding.washType.setText(getString(R.string.unwashed));
                binding.shortageView.setText(getString(R.string.shortage));
                binding.shortagePercent.setText(data.getProduct().getShortage()+"%");
            }
            else {
                binding.washType.setText(getString(R.string.washed));
                binding.shortageView.setText(getString(R.string.moisture));
                binding.shortagePercent.setText(data.getProduct().getMoisture()+"%");
            }
            binding.application.setText(data.getProduct().getApplication());

        }else {
            productType = data.getScrap_type().getScrap_type_name();
            binding.scrapType.setText(data.getScrap_type().getScrap_type_name());
            binding.colorName.setText(data.getScrap_type_color().getColor_name());
            binding.quantity.setText(data.getQuantity()+" "+data.getQuantity_unit().getUnit_name());
            if (data.getWash_type().equals("0")) {
                binding.washType.setText(getString(R.string.unwashed));
                binding.shortageView.setText(getString(R.string.shortage));
                binding.shortagePercent.setText(data.getShortage()+"%");
            }
            else {
                binding.washType.setText(getString(R.string.washed));
                binding.shortageView.setText(getString(R.string.moisture));
                binding.shortagePercent.setText(data.getMoisture()+"%");
            }
            binding.validity.setText(data.getRequested_at());
            binding.application.setVisibility(View.GONE);
            binding.applicationView.setVisibility(View.GONE);
        }

        binding.orderId.setText(getString(R.string.order_id_uppercase)+" "+String.valueOf(data.getId()));
        binding.stausOrderId.setText(getString(R.string.order_id_lowercase)+" "+String.valueOf(data.getId()));

        if (!data.getOrderStatus().getPlaced().equals(""))
        {
            binding.sentTick.setImageResource(R.mipmap.green_tick);
            binding.sentLine.setImageResource(R.mipmap.status_line_green);
            binding.sentDetail.setText("Your order is placed by admin");
            binding.sentDate.setText(data.getOrderStatus().getPlaced());
            binding.processTick.setImageResource(R.drawable.circle_status);
            binding.processTick.setAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
        }

        if (!data.getOrderStatus().getProgress().equals(""))
        {
            binding.processTick.setImageResource(R.mipmap.green_tick);
            binding.processLine.setImageResource(R.mipmap.status_line_green);
            binding.processDetail.setText("Your order is under process");
            binding.processDate.setText(data.getOrderStatus().getProgress());
            binding.dispatchTick.setImageResource(R.drawable.circle_status);
            binding.processTick.setAnimation(null);
            binding.completedTick.setAnimation(null);
            binding.dispatchTick.setAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
        }

        if (!data.getOrderStatus().getDispatched().equals(""))
        {
            binding.dispatchTick.setImageResource(R.mipmap.green_tick);
            binding.dispatchLine.setImageResource(R.mipmap.status_line_green);
            binding.dispatchDetail.setText("Your order is dispatched from seller");
            binding.dispatchDate.setText(data.getOrderStatus().getDispatched());
            binding.dispatchTick.setAnimation(null);
            binding.completedTick.setImageResource(R.drawable.circle_status);
            binding.completedTick.setAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
        }
        if (!data.getOrderStatus().getCompleted().equals(""))
        {
            binding.completedTick.setImageResource(R.mipmap.green_tick);
            binding.completedDetail.setText("Your order is completed");
            binding.completedDate.setText(data.getOrderStatus().getCompleted());
            binding.completedTick.setAnimation(null);
        }
    }

    private void filterBottom() {
        View view = LayoutInflater.from(context).inflate(R.layout.support_bottom,null);
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.show();

        LinearLayout call = view.findViewById(R.id.callLayout);
        LinearLayout chat = view.findViewById(R.id.chatLayout);

        call.setOnClickListener(view1 -> setCalling());
        chat.setOnClickListener(view12 -> {
            Intent intent = new Intent(context,ChatActivity.class);
            intent.putExtra("id",orderId);
            intent.putExtra("type","0");
            intent.putExtra("productType",productType);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }

    private void setCalling() {
        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED)) {
            String[] permission = new String[]{Manifest.permission.CALL_PHONE};
            CommonUtils.requestMultiplePermissions(this, permission);
        }else {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            String temp = "tel:" +"+91"+Preferences.getStringPreference(context,PrefEntity.ADMIN_NUMBER);
            intent.setData(Uri.parse(temp));
            startActivity(intent);
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId())
        {
            case R.id.backButton:
                onBackPressed();
                break;
            case R.id.supportButton:
                filterBottom();
                break;
        }
    }
}