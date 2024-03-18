package com.ripenapp.plasso.activity.buyerActivity;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.ChatActivity;
import com.ripenapp.plasso.databinding.ActivityOrderHistoryBinding;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseData;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.orderRating.request.OrderRatingRequest;
import com.ripenapp.plasso.modelClass.orderRating.response.OrderRatingResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class OrderHistoryActivity extends BaseActivity implements View.OnClickListener {
    ActivityOrderHistoryBinding binding;
    private String productId = "", productType = "", orderId = "";
    private Context context;
    private BottomSheetDialog bottomSheetDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_order_history);
        context = OrderHistoryActivity.this;
        bottomSheetDialog = new BottomSheetDialog(context, R.style.SheetDialog);
        setListener();
    }

    private void setListener() {
        productId = getIntent().getStringExtra("id");
        binding.ratedLayout.setVisibility(View.GONE);
        binding.ratingLayout.setVisibility(View.GONE);
        binding.supportButton.setVisibility(View.VISIBLE);
        //getOrderDetails(productId);

        binding.backButton.setOnClickListener(this);
        binding.supportButton.setOnClickListener(this);
        binding.submitButton.setOnClickListener(this);
    }

//    private void getOrderDetails(String productId) {
//        OrderStatusDetailRequest request = new OrderStatusDetailRequest();
//        request.setOrder_id(productId);
//        request.setOrder_status_type(3);
//
//        new APIUtility().orderStatusDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<OrderStatusDetailResponseWrapper>() {
//            @Override
//            public void onReceiveResponse(OrderStatusDetailResponseWrapper response) {
//                if (response != null && response.getStatus() == 200) {
//                    setData(response.getData());
//                }
//            }
//
//            @Override
//            public void onStatusFailed(OrderStatusDetailResponseWrapper response) {
//                CommonUtils.alert(context, response.getMessage());
//            }
//
//            @Override
//            public void onFailure() {
//                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
//            }
//        });
//    }

    private void setData(OrderStatusDetailResponseData data) {
        orderId = String.valueOf(data.getId());
        if (data.getProduct() != null) {
            productType = data.getProduct().getScrap_type().getScrap_type_name();
            binding.scrapType.setText(data.getProduct().getScrap_type().getScrap_type_name());
            binding.validity.setText(data.getRequested_at());
            binding.colorName.setText(data.getProduct().getScrap_type_color());
            binding.quantity.setText(data.getQuantity() + " " + data.getQuantity_unit().getUnit_name());
            if (data.getProduct().getWash_type() == 0) {
                binding.washType.setText(getString(R.string.unwashed));
                binding.shortageView.setText(getString(R.string.shortage));
                binding.shortagePercent.setText(data.getProduct().getShortage() + "%");
            } else {
                binding.washType.setText(getString(R.string.washed));
                binding.shortageView.setText(getString(R.string.moisture));
                binding.shortagePercent.setText(data.getProduct().getMoisture() + "%");
            }
            binding.application.setText(data.getProduct().getApplication());

        } else {
            productType = data.getScrap_type().getScrap_type_name();
            binding.scrapType.setText(data.getScrap_type().getScrap_type_name());
            binding.colorName.setText(data.getScrap_type_color());
            binding.quantity.setText(data.getQuantity() + " " + data.getQuantity_unit().getUnit_name());
            if (data.getWash_type().equals("0")) {
                binding.washType.setText(getString(R.string.unwashed));
                binding.shortageView.setText(getString(R.string.shortage));
                binding.shortagePercent.setText(data.getShortage() + "%");
            } else {
                binding.washType.setText(getString(R.string.washed));
                binding.shortageView.setText(getString(R.string.moisture));
                binding.shortagePercent.setText(data.getMoisture() + "%");
            }
            binding.validity.setText(data.getRequested_at());
            binding.application.setVisibility(View.GONE);
            binding.applicationView.setVisibility(View.GONE);
        }

        binding.orderId.setText(getString(R.string.order_id_uppercase) + " " + String.valueOf(data.getId()));
        binding.stausOrderId.setText(getString(R.string.order_id_lowercase) + " " + String.valueOf(data.getId()));

        if (data.getOrderStatus().getPlaced() != null && !data.getOrderStatus().getPlaced().equals("")) {
            binding.sentTick.setImageResource(R.mipmap.green_tick);
            binding.sentLine.setImageResource(R.mipmap.status_line_green);
            binding.sentDetail.setText("Your order is placed by admin");
            binding.sentDate.setText(data.getOrderStatus().getPlaced());
        }

        if (data.getOrderStatus().getProgress() != null && !data.getOrderStatus().getProgress().equals("")) {
            binding.processTick.setImageResource(R.mipmap.green_tick);
            binding.processLine.setImageResource(R.mipmap.status_line_green);
            binding.processDetail.setText("Your order is under process");
            binding.processDate.setText(data.getOrderStatus().getProgress());
        }

        if (data.getOrderStatus().getDispatched() != null && !data.getOrderStatus().getDispatched().equals("")) {
            binding.dispatchTick.setImageResource(R.mipmap.green_tick);
            binding.dispatchLine.setImageResource(R.mipmap.status_line_green);
            binding.dispatchDetail.setText("Your order is dispatched from seller");
            binding.dispatchDate.setText(data.getOrderStatus().getDispatched());
        }
        if (data.getOrderStatus().getCompleted() != null && !data.getOrderStatus().getCompleted().equals("")) {
            binding.completedTick.setImageResource(R.mipmap.green_tick);
            binding.completedDetail.setText("Your order is completed");
            binding.completedDate.setText(data.getOrderStatus().getCompleted());
        }

        if (data.getRejected_at() == null) {
            if (data.getRatingAndReview() != null) {
                binding.ratedLayout.setVisibility(View.VISIBLE);
                binding.ratingLayout.setVisibility(View.GONE);
                binding.satisfiedName.setText(data.getRatingAndReview().getUser().getName());
                binding.ratingbar.setRating(Float.parseFloat(data.getRatingAndReview().getRating()));
                binding.feedback.setText(data.getRatingAndReview().getReview());
                if (data.getRatingAndReview().getUser().getImage() != null)
                    Glide.with(context).load(data.getRatingAndReview().getUser().getImage()).error(R.drawable.bitmap).into(binding.satisfiedImage);
            } else {
                binding.ratingLayout.setVisibility(View.VISIBLE);
                binding.ratedLayout.setVisibility(View.GONE);
            }
        } else {
            binding.ratingLayout.setVisibility(View.GONE);
            binding.ratedLayout.setVisibility(View.GONE);
            binding.process.setText(R.string.order_rejected);
            binding.processDate.setText(data.getRequested_at());
            binding.processTick.setImageResource(R.mipmap.green_tick);
            binding.processDetail.setText(R.string.order_rejected_by_admin);
            binding.processLine.setVisibility(View.GONE);
            binding.dispatchLine.setVisibility(View.GONE);
            binding.dispatchView.setVisibility(View.GONE);
            binding.dispatchTick.setVisibility(View.GONE);
            binding.dispatchLayout.setVisibility(View.GONE);
            binding.completdLayout.setVisibility(View.GONE);
            binding.completdView.setVisibility(View.GONE);
            binding.completedTick.setVisibility(View.GONE);
        }
    }

    private void filterBottom() {
        View view = LayoutInflater.from(context).inflate(R.layout.support_bottom, null);
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.show();

        LinearLayout call = view.findViewById(R.id.callLayout);
        LinearLayout chat = view.findViewById(R.id.chatLayout);

        call.setOnClickListener(view1 -> setCalling());
        chat.setOnClickListener(view12 -> {
            Intent intent = new Intent(context, ChatActivity.class);
            intent.putExtra("id", orderId);
            intent.putExtra("type", "1");
            intent.putExtra("productType", productType);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }

    private void setCalling() {
        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED)) {
            String[] permission = new String[]{Manifest.permission.CALL_PHONE};
            CommonUtils.requestMultiplePermissions(this, permission);
        } else {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            String temp = "tel:" + "+91" + Preferences.getStringPreference(context, PrefEntity.ADMIN_NUMBER);
            intent.setData(Uri.parse(temp));
            startActivity(intent);
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.submitButton:
                if (binding.transactionRating.getRating() != 0 || binding.qualityRating.getRating() != 0 || binding.deliveryRating.getRating() != 0 || binding.otherRating.getRating() != 0)
                    submitOrder();
                else
                    Toast.makeText(context, "Please give any rating", Toast.LENGTH_SHORT).show();
                break;
            case R.id.supportButton:
                filterBottom();
                break;
            case R.id.backButton:
                onBackPressed();
                break;
        }
    }

    private void submitOrder() {
        OrderRatingRequest request = new OrderRatingRequest();
        request.setOrder_id(Integer.parseInt(productId));
        request.setTransaction(String.valueOf(binding.transactionRating.getRating()));
        request.setQuality_of_order(String.valueOf(binding.qualityRating.getRating()));
        request.setDelivery(String.valueOf(binding.deliveryRating.getRating()));
        request.setOthers(String.valueOf(binding.otherRating.getRating()));
        request.setReview(binding.reviews.getText().toString());

        new APIUtility().orderRating(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<OrderRatingResponseWrapper>() {
            @Override
            public void onReceiveResponse(OrderRatingResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                    //getOrderDetails(productId);
                } else
                    CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onStatusFailed(OrderRatingResponseWrapper response) {
                CommonUtils.alert(context, response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

}