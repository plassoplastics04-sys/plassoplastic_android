package com.ripenapp.plasso.activity.sellerActivity;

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

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.activity.commonActivity.ChatActivity;
import com.ripenapp.plasso.databinding.ActivitySellerRequestDetailsBinding;
import com.ripenapp.plasso.modelClass.orderRating.response.OrderRatingResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerProductStatus.Request.SellerProductRequest;
import com.ripenapp.plasso.modelClass.sellerProductStatus.response.Data;
import com.ripenapp.plasso.modelClass.sellerProductStatus.response.SellerProductResponse;
import com.ripenapp.plasso.modelClass.sellerRatingReview.SellerRatingRequest;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

public class SellerStatusDetailsActivity extends BaseActivity implements View.OnClickListener {
    private ActivitySellerRequestDetailsBinding binding;
    private Data sellerProductResponse;

    private String productId = "", type = "", scrapType = "";
    private Context context;
    private int requestType;
    private BottomSheetDialog bottomSheetDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_seller_request_details);
        context = SellerStatusDetailsActivity.this;
        binding.setData(sellerProductResponse);
        bottomSheetDialog = new BottomSheetDialog(context, R.style.SheetDialog);
    }

    @Override
    protected void onResume() {
        super.onResume();
        setListener();
        checkOrderStatusType();
    }

    private void setListener() {
        productId = getIntent().getStringExtra("id");
        requestType = getIntent().getIntExtra("requestType", 0);
        type = getIntent().getStringExtra("type");
        getOrderDetails(productId);

//        if (type.equals("status"))
//            binding.ratingLayout.setVisibility(View.GONE);
//        else
//            binding.ratingLayout.setVisibility(View.VISIBLE);

        binding.idBackButton.setOnClickListener(this);
        binding.supportButton.setOnClickListener(this);
        binding.submitButton.setOnClickListener(this);
    }

    private void checkOrderStatusType() {
        if (requestType == 1)
            binding.idRequestDetailsText.setText(R.string.request_details);
        else if (requestType == 2)
            binding.idRequestDetailsText.setText(R.string.ongoing_request_details);
        else
            binding.idRequestDetailsText.setText(R.string.history_details);
    }


    private void getOrderDetails(String productId) {
        SellerProductRequest request = new SellerProductRequest();
        request.setRequest_id(productId);
        request.setOrder_status_type(requestType);
        new APIUtility().sellerProductStatusApi(this, true, Preferences.getStringPreference(this, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SellerProductResponse>() {
            @Override
            public void onReceiveResponse(SellerProductResponse response) {
                Log.d("TAG", "checkResponse: " + new Gson().toJson(response));
//                Log.d("TAG", "AmanAman: " + new Gson().toJson(response.getData().getSeller_rating()));
//                Log.d("TAG", "AmanAman: " + new Gson().toJson(response.getData().getBuyer_rating()));


                if (response.getData() != null && response.getStatus() == 200) {
                    Log.e("RESPONSE", "onReceiveResponse: " + new Gson().toJson(response.getData()));
                    if (response.getData().getDetails() != null) {
                        binding.setData(response.getData());
                        if (response.getData().getRejectedAt() == null) {
                            setData(response.getData());
                        }
                    } else {
                        binding.idParentLayout.setVisibility(View.GONE);
                        CommonUtils.onBackPressAlert(context, "Request under review");
                    }
                } else {
                    CommonUtils.alert(context, getString(R.string.your_product_already_accepted));
                }
            }

            @Override
            public void onStatusFailed(SellerProductResponse response) {
                CommonUtils.alert(context, response.getMessage());

            }

            @Override
            public void onFailure() {


            }
        });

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
            //  binding.idProcessLine3.setImageResource(R.drawable.ic__4green_dots);
            /*  set Time*/
            binding.idRequestAcceptTime.setText(data.getStatus_Request().getProgress());
//            binding.idProcessTick2.setImageResource(R.drawable.circle_status);
//            binding.idProcessTick2.startAnimation(AnimationUtils.loadAnimation(this, R.anim.circle_animation));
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
        if (data.getSeller_rating() != null && !data.getSeller_rating().equals("") && requestType == 3) {
            binding.ratingLayout.setVisibility(View.GONE);
            binding.ratedLayout.setVisibility(View.VISIBLE);
            if (data.getSeller_rating().getSeller() != null && data.getSeller_rating().getSeller().getName() != null) {
                binding.satisfiedName.setText(data.getSeller_rating().getSeller().getName());
            }
            binding.ratingbar.setRating(data.getSeller_rating().getRating());
            binding.feedback.setText(data.getSeller_rating().getReview());
            if (data.getSeller_rating().getSeller().getImage() != null) {
                Glide.with(context).load(data.getSeller_rating().getSeller().getImage()).error(R.drawable.bitmap).into(binding.satisfiedImage);
            }
        }
        if(!data.getStatus_Request().getCompleted().isEmpty() && data.getSeller_rating()==null)
        {
            binding.ratingLayout.setVisibility(View.VISIBLE);
        }
        else{
            binding.ratingLayout.setVisibility(View.GONE);

        }

//        imageList.clear();
//        for(int i=0;i<data.getSeller_product_images().size();i++)
//            imageList.add(data.getSeller_product_images().get(i).getImage());
//
//        if (imageList.size()>0)
//        {
//            binding.imageLayout.setVisibility(View.VISIBLE);
//            imageAdapter = new ImageAdapter(context,imageList,true);
//            binding.imageRecycler.setLayoutManager(new GridLayoutManager(context, 2));
//            binding.imageRecycler.setAdapter(imageAdapter);
//        }else {
//            binding.imageLayout.setVisibility(View.GONE);
//        }
//

//        if (data.getRejectedAt() == null) {
//            if (data.getRatingAndReview() != null) {
//                binding.ratedLayout.setVisibility(View.VISIBLE);
//                binding.ratingLayout.setVisibility(View.GONE);
//                binding.satisfiedName.setText(data.getRatingAndReview().getSeller().getName());
//                binding.ratingbar.setRating(Float.parseFloat(data.getRatingAndReview().getRating()));
//                binding.feedback.setText(data.getRatingAndReview().getReview());
//                if (data.getRatingAndReview().getSeller().getImage() != null)
//                    Glide.with(context).load(data.getRatingAndReview().getSeller().getImage()).placeholder(R.drawable.bitmap).into(binding.satisfiedImage);
//            } else {
//                binding.ratingLayout.setVisibility(View.VISIBLE);
//                binding.ratedLayout.setVisibility(View.GONE);
//            }
//        } else {
//            binding.ratingLayout.setVisibility(View.GONE);
//            binding.ratedLayout.setVisibility(View.GONE);
//            binding.idRequestTrackLayout.setVisibility(View.GONE);
//        }
    }


    private void filterBottom() {
        View view = LayoutInflater.from(context).inflate(R.layout.support_bottom, null);
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.show();

        LinearLayout call = view.findViewById(R.id.callLayout);
        LinearLayout chat = view.findViewById(R.id.chatLayout);

        call.setOnClickListener(view1 -> setCalling());
        chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view12) {
                bottomSheetDialog.dismiss();
                Intent intent = new Intent(context, ChatActivity.class);
                intent.putExtra("id", productId);
                if (type.equals("status"))
                    intent.putExtra("type", "0");
                else if (type.equals("history"))
                    intent.putExtra("type", "1");
                intent.putExtra("productType", scrapType);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                SellerStatusDetailsActivity.this.startActivity(intent);
            }
        });
    }

    private void setCalling() {
        bottomSheetDialog.dismiss();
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
                //  finish();
                break;
            case R.id.supportButton:
                filterBottom();
                break;
            case R.id.submitButton:
//                rateProduct();
                if (binding.transactionRating.getRating() != 0 || binding.qualityRating.getRating() != 0 || binding.deliveryRating.getRating() != 0 || binding.otherRating.getRating() != 0)
                    rateProduct();
                else
                    Toast.makeText(context, "Please give any rating", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void rateProduct() {
        SellerRatingRequest request = new SellerRatingRequest();
        request.setSeller_product_id(Integer.parseInt(productId));
        request.setTransaction(String.valueOf(binding.transactionRating.getRating()));
        request.setQuality_of_order(String.valueOf(binding.qualityRating.getRating()));
        request.setDelivery(String.valueOf(binding.deliveryRating.getRating()));
        request.setOthers(String.valueOf(binding.otherRating.getRating()));
        request.setReview(binding.reviews.getText().toString());

        new APIUtility().sellerRating(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<OrderRatingResponseWrapper>() {
            @Override
            public void onReceiveResponse(OrderRatingResponseWrapper response) {
                if (response != null && response.getStatus() == 200) {
                    Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                    getOrderDetails(productId);
                }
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