package com.ripenapp.plasso.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;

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
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.ImageAdapter;
import com.ripenapp.plasso.databinding.ActivitySellerStatusDetailsBinding;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseData;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.orderRating.response.OrderRatingResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.request.SellerDetailRequest;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.response.SellerDetailResponseData;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.response.SellerDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerRatingReview.SellerRatingRequest;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class SellerStatusDetailsActivity extends BaseActivity implements View.OnClickListener {
    ActivitySellerStatusDetailsBinding binding;
    private String productId ="",type="",scrapType="";
    private Context context;
    private BottomSheetDialog bottomSheetDialog;
    private ImageAdapter imageAdapter;
    private List<String> imageList= new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_seller_status_details);
        context = SellerStatusDetailsActivity.this;
        bottomSheetDialog = new BottomSheetDialog(context,R.style.SheetDialog);
    }

    @Override
    protected void onResume() {
        super.onResume();
        setListener();
    }

    private void setListener() {
        productId = getIntent().getStringExtra("id");
        type = getIntent().getStringExtra("type");
        getOrderDetails(productId);

        if (type.equals("status"))
            binding.rating.setVisibility(View.GONE);
        else
            binding.rating.setVisibility(View.VISIBLE);

        binding.backButton.setOnClickListener(this);
        binding.supportButton.setOnClickListener(this);
        binding.submitButton.setOnClickListener(this);
    }

    private void getOrderDetails(String productId) {
        SellerDetailRequest request = new SellerDetailRequest();
        request.setSeller_product_id(productId);

        new APIUtility().sellerOrderDetails(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<SellerDetailResponseWrapper>() {
            @Override
            public void onReceiveResponse(SellerDetailResponseWrapper response) {
                if(response!=null && response.getStatus()==200){
                    if (response.getData()!=null && response.getData().getQuantity()!=null)
                        setData(response.getData());
                    else {
                        showDialog(getString(R.string.your_product_already_delivered));
                    }
                }
            }

            @Override
            public void onStatusFailed(SellerDetailResponseWrapper response) {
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

    private void setData(SellerDetailResponseData data) {
        scrapType = data.getScrap_type().getScrap_type_name();
        binding.scrapType.setText(data.getScrap_type().getScrap_type_name());
        binding.colorName.setText(data.getScrap_type_color());
        binding.quantity.setText(data.getQuantity()+" "+data.getQuantity_unit().getUnit_name());
        if (data.getWash_type()==0) {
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
        binding.application.setText(data.getApplication());
        binding.price.setText(getString(R.string.rs)+" "+data.getPrice());
        binding.orderId.setText(getString(R.string.order_id_uppercase)+" "+String.valueOf(data.getId()));
        binding.stausOrderId.setText(getString(R.string.order_id_lowercase)+" "+String.valueOf(data.getId()));

        if (!data.getProductStatus().getRequested_at().equals("") && data.getProductStatus().getRequested_at()!=null)
        {
            binding.sentTick.setImageResource(R.mipmap.green_tick);
            binding.sentLine.setImageResource(R.mipmap.status_line_green);
            binding.sentDetail.setText("Your order is placed by admin");
            binding.sentDate.setText(data.getProductStatus().getRequested_at());
            binding.processTick.setImageResource(R.drawable.circle_status);
            binding.processTick.startAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
            binding.processTick.setAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
        }

        if (data.getProductStatus().getProcess_at()!=null && !data.getProductStatus().getProcess_at().equals(""))
        {
            binding.processTick.setImageResource(R.mipmap.green_tick);
            binding.processLine.setImageResource(R.mipmap.status_line_green);
            binding.processDetail.setText("Your order is under process");
            binding.processDate.setText(data.getProductStatus().getProcess_at());
            binding.dispatchTick.setImageResource(R.drawable.circle_status);
            binding.processTick.setAnimation(null);
            binding.completedTick.setAnimation(null);
            binding.dispatchTick.setAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
        }

        if (data.getProductStatus().getPicked_on()!=null && !data.getProductStatus().getPicked_on().equals(""))
        {
            binding.dispatchTick.setImageResource(R.mipmap.green_tick);
            binding.dispatchLine.setImageResource(R.mipmap.status_line_green);
            binding.dispatchDetail.setText("Your order is dispatched from seller");
            binding.dispatchDate.setText(data.getProductStatus().getPicked_on());
            binding.dispatchTick.setAnimation(null);
            binding.completedTick.setImageResource(R.drawable.circle_status);
            binding.completedTick.setAnimation(AnimationUtils.loadAnimation(context,R.anim.circle_animation));
        }
        if (data.getProductStatus().getCompleted_on()!=null && !data.getProductStatus().getCompleted_on().equals(""))
        {
            binding.completedTick.setImageResource(R.mipmap.green_tick);
            binding.completedDetail.setText("Your order is completed");
            binding.completedDate.setText(data.getProductStatus().getCompleted_on());
            binding.completedTick.setAnimation(null);
        }

        imageList.clear();
        for(int i=0;i<data.getSeller_product_images().size();i++)
            imageList.add(data.getSeller_product_images().get(i).getImage());

        if (imageList.size()>0)
        {
            binding.imageLayout.setVisibility(View.VISIBLE);
            imageAdapter = new ImageAdapter(context,imageList);
            binding.imageRecycler.setLayoutManager(new GridLayoutManager(context, 2));
            binding.imageRecycler.setAdapter(imageAdapter);
        }else {
            binding.imageLayout.setVisibility(View.GONE);
        }

        if (type.equals("history")){
            if (data.getRejected_at()==null){
                if (data.getRatingAndReview()!=null) {
                    binding.ratedLayout.setVisibility(View.VISIBLE);
                    binding.ratingLayout.setVisibility(View.GONE);
                    binding.satisfiedName.setText(data.getRatingAndReview().getSeller().getName());
                    binding.ratingbar.setRating(Float.parseFloat(data.getRatingAndReview().getRating()));
                    binding.feedback.setText(data.getRatingAndReview().getReview());
                    if (data.getRatingAndReview().getSeller().getImage()!=null)
                        Glide.with(context).load(data.getRatingAndReview().getSeller().getImage()).placeholder(R.drawable.bitmap).into(binding.satisfiedImage);
                }else {
                    binding.ratingLayout.setVisibility(View.VISIBLE);
                    binding.ratedLayout.setVisibility(View.GONE);
                }
            }else {
                binding.ratingLayout.setVisibility(View.GONE);
                binding.ratedLayout.setVisibility(View.GONE);
                binding.process.setText(getString(R.string.order_rejected));
                binding.processTick.setAnimation(null);
                binding.processDate.setText(data.getProductStatus().getRejected_at());
                binding.processTick.setImageResource(R.mipmap.green_tick);
                binding.processDetail.setText(getString(R.string.order_rejected_by_admin));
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
            intent.putExtra("id",productId);
            if (type.equals("status"))
                intent.putExtra("type","0");
            else if (type.equals("history"))
                intent.putExtra("type","1");
            intent.putExtra("productType",scrapType);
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
            case R.id.submitButton:
//                rateProduct();
                if (binding.transactionRating.getRating()!=0||binding.qualityRating.getRating()!=0||binding.deliveryRating.getRating()!=0||binding.otherRating.getRating()!=0)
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
                if (response!=null && response.getStatus()==200) {
                    Toast.makeText(context, response.getMessage(), Toast.LENGTH_SHORT).show();
                    getOrderDetails(productId);
                }
            }

            @Override
            public void onStatusFailed(OrderRatingResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }
}