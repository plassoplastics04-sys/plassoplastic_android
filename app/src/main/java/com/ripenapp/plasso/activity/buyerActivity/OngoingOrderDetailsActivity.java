package com.ripenapp.plasso.activity.buyerActivity;

import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.ChatActivity;
import com.ripenapp.plasso.databinding.ActivityOngoingOrderDetailsBinding;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseData;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.orderRating.request.OrderRatingRequest;
import com.ripenapp.plasso.modelClass.orderRating.response.OrderRatingResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerProductStatus.response.Data;
import com.ripenapp.plasso.modelClass.sellerProductStatus.response.SellerProductResponse;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class OngoingOrderDetailsActivity extends BaseActivity implements View.OnClickListener {
    ActivityOngoingOrderDetailsBinding binding;
    private String productId = "", productType = "", orderId = "", scrapType = "", order_status_type = "";
    private Context context;
    private BottomSheetDialog bottomSheetDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_ongoing_order_details);
        context = OngoingOrderDetailsActivity.this;
        bottomSheetDialog = new BottomSheetDialog(context, R.style.SheetDialog);
        setListener();
        checkOrderStatusType();
    }



    private void setListener() {
        orderId = getIntent().getStringExtra("id");
        order_status_type = getIntent().getStringExtra("type");
        Log.d("TAG", "setListener: "+orderId+"dsd"+order_status_type);
        getOrderDetails(orderId, order_status_type);
        binding.idBackButton.setOnClickListener(this);
        binding.supportButton.setOnClickListener(this);
        binding.submitButton.setOnClickListener(this);
    }
    private void checkOrderStatusType() {
        if(order_status_type.equals("1"))
            binding.idRequestDetailsText.setText(R.string.request_details);
        else if(order_status_type.equals("2"))
            binding.idRequestDetailsText.setText(R.string.ongoing_request_details);
        else
            binding.idRequestDetailsText.setText(R.string.history_details);
    }


    private void getOrderDetails(String productId, String order_status_type) {
        Log.d("TAG", "setListenerrrrr: "+productId+"dsd"+order_status_type);

        OrderStatusDetailRequest request = new OrderStatusDetailRequest();
        request.setRequest_id(productId);
        request.setOrder_status_type(order_status_type);

        new APIUtility().orderStatusDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SellerProductResponse>() {
            @Override
            public void onReceiveResponse(SellerProductResponse response) {
                if (response != null && response.getStatus() == 200) {
                    if (response.getData() != null && response.getData().getDetails() != null) {
//                        if (order_status_type.equals("3") && response.getData().getBuyer_rating() == null) {
//                            binding.ratingLayout.setVisibility(View.VISIBLE);
//                        }
                        binding.setData(response.getData());
                        if (response.getData().getRejectedAt() == null) {
                            setData(response.getData());
                        }
                    }
                    //setData(response.getData());
                    else {
                        showDialog(getString(R.string.your_product_already_delivered));
                    }
                }
            }

            @Override
            public void onStatusFailed(SellerProductResponse response) {
                CommonUtils.alert(context, response.getMessage());

            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context, getString(R.string.somethingwentwrong));
            }
        });
    }

    private void showDialog(String string) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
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

    private void setData(Data data) {
        scrapType = data.getDetails().getScrapType().getScrapTypeName();
        if (!data.getStatus_Request().getPlaced().equals("") && data.getStatus_Request().getPlaced() != null) {
            Log.d("TAG", "setData: " + "1");
            binding.idRequestReceivedTick.setImageResource(R.mipmap.green_tick);
            binding.idProcessLine1.setImageResource(R.mipmap.status_line_green);
            binding.idRequestReceivedTime.setText(data.getStatus_Request().getPlaced());
            binding.idProcessTick.setImageResource(R.drawable.circle_status);
            binding.idProcessTick.startAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            binding.idProcessTick.setAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
        }

        if (!data.getStatus_Request().getProgress().equals("") && data.getStatus_Request().getProgress() != null) {
            Log.d("TAG", "setData: " + "2");
            binding.idProcessTick.setImageResource(R.mipmap.green_tick);
            binding.idProcessTick.setAnimation(null);
            binding.idProcessLine2.setImageResource(R.mipmap.status_line_green);
            binding.idRequestInProcessTick.setImageResource(R.drawable.circle_status);
            binding.idRequestInProcessTick.startAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            /*  set Time*/
            binding.idRequestAcceptTime.setText(data.getStatus_Request().getProgress());
        }

        if (!data.getStatus_Request().getInProcess().equals("") && data.getStatus_Request().getInProcess() != null) {
            Log.d("TAG", "setData: " + "3");
            binding.idRequestInProcessTick.setImageResource(R.mipmap.green_tick);
            binding.idRequestInProcessTick.setAnimation(null);
            binding.idProcessLine3.setImageResource(R.drawable.ic__4green_dots);
            binding.idProcessTick2.setImageResource(R.drawable.circle_status);
            binding.idProcessTick2.setAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            /*  set Time*/
            binding.idRequestInProcessTime.setText(data.getStatus_Request().getInProcess());

        }
        if (!data.getStatus_Request().getUnderPlasso().equals("") && data.getStatus_Request().getUnderPlasso() != null) {
            Log.d("TAG", "setData: " + "4");
            binding.idProcessTick2.setImageResource(R.mipmap.green_tick);
            binding.idProcessTick2.setAnimation(null);
            binding.idProcessLine4.setImageResource(R.drawable.ic__4green_dots);
            binding.idDeliveryProcessTick.setImageResource(R.drawable.circle_status);
            binding.idDeliveryProcessTick.setAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            /*setTime*/
            binding.idRequestUnderTime.setText(data.getStatus_Request().getUnderPlasso());
        }
        if (!data.getStatus_Request().getDeliveryInProcess().equals("") && data.getStatus_Request().getDeliveryInProcess() != null) {
            Log.d("TAG", "setData: " + "5");
            binding.idDeliveryProcessTick.setImageResource(R.mipmap.green_tick);
            binding.idDeliveryProcessTick.setAnimation(null);
            binding.idProcessLine5.setImageResource(R.drawable.ic__4green_dots);
            binding.idDeliveryInitiatedTick.setImageResource(R.drawable.circle_status);
            binding.idDeliveryInitiatedTick.setAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            /*setTime*/
            binding.idDeliveryInProcessTime.setText(data.getStatus_Request().getDeliveryInProcess());
        }
        if (data.getStatus_Request().getDeliveryInitiated() != null && !data.getStatus_Request().getDeliveryInitiated().equals("")) {
            Log.d("TAG", "setData: " + "5");
            binding.idDeliveryInitiatedTick.setImageResource(R.mipmap.green_tick);
            binding.idDeliveryInitiatedTick.setAnimation(null);
            binding.idProcessLine6.setImageResource(R.drawable.ic__4green_dots);
            binding.idDeliveryCompletedTick.setAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            binding.idDeliveryCompletedTick.setImageResource(R.drawable.circle_status);
            /*setTime*/
            binding.idDeliveryInitiatedTime.setText(data.getStatus_Request().getDeliveryInitiated());

        }
        if (data.getStatus_Request().getDeliveryCompleted() != null && !data.getStatus_Request().getDeliveryCompleted().equals("")) {
            Log.d("TAG", "setData: " + "6");
            binding.idDeliveryCompletedTick.setImageResource(R.mipmap.green_tick);
            binding.idProcessLine7.setImageResource(R.drawable.ic_5_green_dots);
            binding.idCompletedTick.setImageResource(R.drawable.circle_status);
            binding.idDeliveryCompletedTick.setAnimation(null);
            binding.idCompletedTick.setAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
            binding.idDeliveryCompletedTime.setText(data.getStatus_Request().getDeliveryCompleted());

        }
        if (data.getStatus_Request().getCompleted() != null && !data.getStatus_Request().getCompleted().equals("")) {
            Log.d("TAG", "setData: " + "7");
            binding.idCompletedTick.setAnimation(null);
            binding.idCompletedTick.setImageResource(R.mipmap.green_tick);
            binding.idRequestCompletedTime.setText(data.getStatus_Request().getCompleted());
        }
      if(!data.getStatus_Request().getCompleted().isEmpty() && data.getBuyer_rating()==null)
        {
            binding.ratingLayout.setVisibility(View.VISIBLE);
            binding.ratedLayout.setVisibility(View.GONE);
        }
      else{
          binding.ratingLayout.setVisibility(View.GONE);
          binding.ratedLayout.setVisibility(View.VISIBLE);

      }
    }

    private void filterBottom() {
        View view = LayoutInflater.from(context).inflate(R.layout.support_bottom, null);
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.show();

        LinearLayout call = view.findViewById(R.id.callLayout);
        LinearLayout chat = view.findViewById(R.id.chatLayout);

        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view1) {
                bottomSheetDialog.dismiss();
                OngoingOrderDetailsActivity.this.setCalling();
            }
        });
        chat.setOnClickListener(view12 -> {
            bottomSheetDialog.dismiss();
            Intent intent = new Intent(context, ChatActivity.class);
            intent.putExtra("id", orderId);
            intent.putExtra("type", "0");
            intent.putExtra("productType", scrapType);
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
            case R.id.idBackButton:
                onBackPressed();
                break;
            case R.id.supportButton:
                filterBottom();
                break;
            case R.id.submitButton:
                if (binding.transactionRating.getRating() != 0 || binding.qualityRating.getRating() != 0 || binding.deliveryRating.getRating() != 0 || binding.otherRating.getRating() != 0)
                    submitOrder();
                else
                    Toast.makeText(context, "Please give any rating", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void submitOrder() {
        OrderRatingRequest request = new OrderRatingRequest();
        request.setOrder_id(Integer.parseInt(orderId));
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
                   // getOrderDetails(orderId,order_status_type);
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