package com.ripenapp.plasso.retrofit;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.SelectUserActivity;
import com.ripenapp.plasso.modelClass.accountStatus.StatusResponseWrapper;
import com.ripenapp.plasso.modelClass.adminNumber.NumberResponseWrapper;
import com.ripenapp.plasso.modelClass.appVersion.VersionResponseWrapper;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerChatDetails.request.BuyerChatRequest;
import com.ripenapp.plasso.modelClass.buyerChatDetails.response.BuyerChatResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerHome.request.BuyerHomeRequest;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxRequest;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxWrapper;
import com.ripenapp.plasso.modelClass.buyerRequestNow.Request;
import com.ripenapp.plasso.modelClass.buyerSendMessage.BuyerSendMsgRequest;
import com.ripenapp.plasso.modelClass.chatDetails.request.ChatDetailRequest;
import com.ripenapp.plasso.modelClass.chatDetails.response.ChatDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.cms.request.CmsRequest;
import com.ripenapp.plasso.modelClass.cms.response.CmsResponseWrapper;
import com.ripenapp.plasso.modelClass.contactBuyer.request.ContactBuyerRequest;
import com.ripenapp.plasso.modelClass.contactBuyer.response.ContactBuyerResponseWrapper;
import com.ripenapp.plasso.modelClass.deleteAccount.response.DeleteAccountResponseModel;
import com.ripenapp.plasso.modelClass.deleteAccount.response.SellerDeleteAccountResponseModel;
import com.ripenapp.plasso.modelClass.editProfile.EditProfileResponseWrapper;
import com.ripenapp.plasso.modelClass.faqs.request.FaqRequest;
import com.ripenapp.plasso.modelClass.faqs.response.FaqResponseWrapper;
import com.ripenapp.plasso.modelClass.login.request.LoginRequest;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseWrapper;
import com.ripenapp.plasso.modelClass.mobileNumberVerification.NumberRequest;
import com.ripenapp.plasso.modelClass.notification.buyer.BuyerNotificationWrapper;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.orderRating.request.OrderRatingRequest;
import com.ripenapp.plasso.modelClass.orderRating.response.OrderRatingResponseWrapper;
import com.ripenapp.plasso.modelClass.orderStatusRequest.request.OrderStatusRequest;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.otp.request.SendOtpRequestModel;
import com.ripenapp.plasso.modelClass.otp.response.SendOtpResponseModel;
import com.ripenapp.plasso.modelClass.otp.response.VerifyOtpResponseModel;
import com.ripenapp.plasso.modelClass.productDetails.request.ProductDetailRequest;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.purchaseRequest.response.PurchaseRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseWrapper;
import com.ripenapp.plasso.modelClass.saleProduct.SaleProductResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapForm;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.modelClass.sellerHome.SellerHomeResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerItemDetails.SellerItemDetailResponse;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.request.SellerDetailRequest;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.response.SellerDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerProductRequest.ProductRequest;
import com.ripenapp.plasso.modelClass.sellerProductRequest.RequestNowResponse;
import com.ripenapp.plasso.modelClass.sellerProductStatus.Request.SellerProductRequest;
import com.ripenapp.plasso.modelClass.sellerProductStatus.response.SellerProductResponse;
import com.ripenapp.plasso.modelClass.sellerRatingReview.SellerRatingRequest;
import com.ripenapp.plasso.modelClass.sellerRequestList.request.SellerRequestType;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.SellerRequestListWrapper;
import com.ripenapp.plasso.modelClass.sellerStatus.request.SellerStatusRequest;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerViewAllItems.ViewAllItemsResponse;
import com.ripenapp.plasso.modelClass.sendMessage.request.SendRequest;
import com.ripenapp.plasso.modelClass.sendMessage.response.SendResponseWrapper;
import com.ripenapp.plasso.modelClass.signUp.response.SignUpResponseWrapper;
import com.ripenapp.plasso.modelClass.tryAgain.TryAgainResponseWrapper;
import com.ripenapp.plasso.modelClass.updateToken.request.UpdateTokenRequest;
import com.ripenapp.plasso.modelClass.updateToken.response.UpdateTokenResponseWrapper;
import com.ripenapp.plasso.modelClass.viewAll.request.ViewAllRequest;
import com.ripenapp.plasso.modelClass.viewAll.response.ViewAllResponseWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.Constant;
import com.ripenapp.plasso.utils.ProcessDialog;

import java.io.File;
import java.util.ArrayList;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class APIUtility {

    //    public static final String BASE_URL = "http://15.207.35.97/plasso-plastic/"; //Development
    // public static final String BASE_URL = "https://plassobe.com/";
    //  public static final String BASE_URL = "https://plassobe.com/"; //LIVE

    public static final String BASE_URL = "http://15.207.35.97/plasso-plastic/"; //Development
    private APIservice apIservice = null;

    private static final String TAG = "APIUtility";


    public APIUtility() {
        APIServiceGenerator.setBaseUrl(BASE_URL);
        APIServiceGenerator.addHeader("Content-Type", "application/json");

        apIservice = APIServiceGenerator.createService(APIservice.class);
    }

    public void showDialog(Context context, boolean isDialog) {
        if (isDialog) {
            ProcessDialog.start(context);
        }
    }

    public void dismissDialog(boolean isDialog) {
        if (isDialog) {
            ProcessDialog.dismiss();
        }
    }

    public void login(Context context, final boolean isDialog, LoginRequest request, final APIResponseListener<LoginResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.login(request).enqueue(new Callback<LoginResponseWrapper>() {
                @Override
                public void onResponse(Call<LoginResponseWrapper> call, Response<LoginResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else if (response.body().getStatus() == 400) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else if (response.body().getStatus() == 401) {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<LoginResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();

                    CommonUtils.log("fail", new Gson().toJson(t.getMessage()));

                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sendOtp(Context context, final boolean isDialog, SendOtpRequestModel request, final APIResponseListener<SendOtpResponseModel> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sendOtp(request).enqueue(new Callback<SendOtpResponseModel>() {
                @Override
                public void onResponse(Call<SendOtpResponseModel> call, Response<SendOtpResponseModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else if (response.body().getStatus() == 400) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<SendOtpResponseModel> call, Throwable t) {
                    apiResponseListener.onFailure();

                    CommonUtils.log("fail", new Gson().toJson(t.getMessage()));

                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void verifyOtp(Context context, final boolean isDialog, String mobile_no, String otp, final APIResponseListener<VerifyOtpResponseModel> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.verifyOtp(mobile_no, otp).enqueue(new Callback<VerifyOtpResponseModel>() {
                @Override
                public void onResponse(Call<VerifyOtpResponseModel> call, Response<VerifyOtpResponseModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else if (response.body().getStatus() == 400) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<VerifyOtpResponseModel> call, Throwable t) {
                    apiResponseListener.onFailure();

                    CommonUtils.log("fail", new Gson().toJson(t.getMessage()));

                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void deleteAccount(Context context, final boolean isDialog, String token, final APIResponseListener<DeleteAccountResponseModel> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.deleteAccount(token).enqueue(new Callback<DeleteAccountResponseModel>() {
                @Override
                public void onResponse(Call<DeleteAccountResponseModel> call, Response<DeleteAccountResponseModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else if (response.body().getStatus() == 400) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<DeleteAccountResponseModel> call, Throwable t) {
                    apiResponseListener.onFailure();

                    CommonUtils.log("fail", new Gson().toJson(t.getMessage()));

                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void deleteAccountSeller(Context context, final boolean isDialog, String token, final APIResponseListener<SellerDeleteAccountResponseModel> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerDeleteAccount(token).enqueue(new Callback<SellerDeleteAccountResponseModel>() {
                @Override
                public void onResponse(Call<SellerDeleteAccountResponseModel> call, Response<SellerDeleteAccountResponseModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else if (response.body().getStatus() == 400) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<SellerDeleteAccountResponseModel> call, Throwable t) {
                    apiResponseListener.onFailure();

                    CommonUtils.log("fail", new Gson().toJson(t.getMessage()));

                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }


    public void signUp(Context context, final boolean isDialog, MultipartBody request, final APIResponseListener<SignUpResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            APIservice apIservice = new RetrofitInstance(context).getRetrofitInstance().create(APIservice.class);
            apIservice.signUp(request).enqueue(new Callback<SignUpResponseWrapper>() {
                @Override
                public void onResponse(Call<SignUpResponseWrapper> call, Response<SignUpResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<SignUpResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void accountStatus(Context context, final boolean isDialog, String token, final APIResponseListener<StatusResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.accountStatus(token).enqueue(new Callback<StatusResponseWrapper>() {
                @Override
                public void onResponse(Call<StatusResponseWrapper> call, Response<StatusResponseWrapper> response) {
                    String deviceToken = Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN);
                    if (response.raw().code() == Constant.TOKEN_EXPIRE) {                 // if token get expired
                        CommonUtils.showToast(context, response.raw().message());
                        Preferences.removeAllPreference(context);
                        Preferences.setStringPreference(context, PrefEntity.DEVICE_TOKEN, deviceToken);
                        Intent intent = new Intent(context, SelectUserActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        context.startActivity(intent);
                    }

                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<StatusResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerHome(Context context, final boolean isDialog, String token, BuyerHomeRequest request, final APIResponseListener<BuyerHomeResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerHome(token, request).enqueue(new Callback<BuyerHomeResponseWrapper>() {
                @Override
                public void onResponse(Call<BuyerHomeResponseWrapper> call, Response<BuyerHomeResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<BuyerHomeResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }


    public void scrapType(Context context, final boolean isDialog, final APIResponseListener<ScrapTypeWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.scrapType().enqueue(new Callback<ScrapTypeWrapper>() {
                @Override
                public void onResponse(Call<ScrapTypeWrapper> call, Response<ScrapTypeWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ScrapTypeWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void scrapColor(Context context, final boolean isDialog, final APIResponseListener<ScrapColorResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.scrapColor().enqueue(new Callback<ScrapColorResponseWrapper>() {
                @Override
                public void onResponse(Call<ScrapColorResponseWrapper> call, Response<ScrapColorResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ScrapColorResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void orderStatusRequest(Context context, final boolean isDialog, String token, OrderStatusRequest request, int page, final APIResponseListener<OrderStatusRequestResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.orderStatusRequest(token, request, page).enqueue(new Callback<OrderStatusRequestResponseWrapper>() {
                @Override
                public void onResponse(Call<OrderStatusRequestResponseWrapper> call, Response<OrderStatusRequestResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<OrderStatusRequestResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void orderStatusDetails(Context context, final boolean isDialog, String token, OrderStatusDetailRequest request, final APIResponseListener<SellerProductResponse> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.orderStatusDetail(token, request).enqueue(new Callback<SellerProductResponse>() {
                @Override
                public void onResponse(Call<SellerProductResponse> call, Response<SellerProductResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SellerProductResponse> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void productDetails(Context context, final boolean isDialog, String token, ProductDetailRequest request, final APIResponseListener<ProductDetailResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.productDetails(token, request).enqueue(new Callback<ProductDetailResponseWrapper>() {
                @Override
                public void onResponse(Call<ProductDetailResponseWrapper> call, Response<ProductDetailResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ProductDetailResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerItemDetails(Context context, final boolean isDialog, String token, OrderStatusDetailRequest sellerRequest, final APIResponseListener<SellerItemDetailResponse> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.sellerItemDetails(token, sellerRequest).enqueue(new Callback<SellerItemDetailResponse>() {
                @Override
                public void onResponse(Call<SellerItemDetailResponse> call, Response<SellerItemDetailResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<SellerItemDetailResponse> call, Throwable t) {
                    Log.d(TAG, "onFailure: " + t.getLocalizedMessage());
                    apiResponseListener.onFailure();

                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void purchaseRequest(Context context, final boolean isDialog, String token, MultipartBody request, final APIResponseListener<PurchaseRequestResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            APIservice apIservice = new RetrofitInstance(context).getRetrofitInstance().create(APIservice.class);
            apIservice.purchaseRequest(token, request).enqueue(new Callback<PurchaseRequestResponseWrapper>() {
                @Override
                public void onResponse(Call<PurchaseRequestResponseWrapper> call, Response<PurchaseRequestResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<PurchaseRequestResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void orderRating(Context context, final boolean isDialog, String token, OrderRatingRequest request, final APIResponseListener<OrderRatingResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.orderRating(token, request).enqueue(new Callback<OrderRatingResponseWrapper>() {
                @Override
                public void onResponse(Call<OrderRatingResponseWrapper> call, Response<OrderRatingResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<OrderRatingResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

//    public void orderHistory(Context context, final boolean isDialog, String token, HistoryRequest request, int page, final APIResponseListener<HistoryResponseWrapper> apiResponseListener) {
//        if (CommonUtils.isNetworkAvailable(context)) {
//            showDialog(context, isDialog);
//
//            apIservice.orderHistory(token, request, page).enqueue(new Callback<HistoryResponseWrapper>() {
//                @Override
//                public void onResponse(Call<HistoryResponseWrapper> call, Response<HistoryResponseWrapper> response) {
//                    if (response.body() != null) {
//                        if (response.body().getStatus() == 200) {
//                            apiResponseListener.onReceiveResponse(response.body());
//                        } else {
//                            apiResponseListener.onStatusFailed(response.body());
//                        }
//                    }
//                    dismissDialog(isDialog);
//                }
//
//                @Override
//                public void onFailure(Call<HistoryResponseWrapper> call, Throwable t) {
//                    apiResponseListener.onFailure();
//                    dismissDialog(isDialog);
//
//                }
//            });
//
//        } else {
//            dismissDialog(isDialog);
//            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
//        }
//    }

    public void sellerAccountStatus(Context context, final boolean isDialog, String token, final APIResponseListener<StatusResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerAccountStatus(token).enqueue(new Callback<StatusResponseWrapper>() {
                @Override
                public void onResponse(Call<StatusResponseWrapper> call, Response<StatusResponseWrapper> response) {
                    String deviceToken = Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN);
                    if (response.raw().code() == Constant.TOKEN_EXPIRE) {                 // if token get expired
                        CommonUtils.showToast(context, response.raw().message());
                        Preferences.removeAllPreference(context);
                        Preferences.setStringPreference(context, PrefEntity.DEVICE_TOKEN, deviceToken);
                        Intent intent = new Intent(context, SelectUserActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        context.startActivity(intent);
                    }

                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<StatusResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    private void logout(Context context, String message) {
        Toast.makeText(context, message + " user", Toast.LENGTH_SHORT).show();
        Preferences.removeAllPreference(context);
        Intent intent = new Intent(context, SelectUserActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(intent);
    }

    public void sellerHome(Context context, final boolean isDialog, String token, BuyerHomeRequest sellerHomeRequest, final APIResponseListener<SellerHomeResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerHome(token, sellerHomeRequest).enqueue(new Callback<SellerHomeResponseWrapper>() {
                @Override
                public void onResponse(Call<SellerHomeResponseWrapper> call, Response<SellerHomeResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }

                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<SellerHomeResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void saleProduct(Context context, final boolean isDialog, String token, MultipartBody request, final APIResponseListener<SaleProductResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            APIservice apIservice = new RetrofitInstance(context).getRetrofitInstance().create(APIservice.class);
            apIservice.saleProduct(token, request).enqueue(new Callback<SaleProductResponseWrapper>() {
                @Override
                public void onResponse(Call<SaleProductResponseWrapper> call, Response<SaleProductResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<SaleProductResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerOrderStatus(Context context, final boolean isDialog, String token, SellerStatusRequest request, int page, final APIResponseListener<SellerStatusResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerOrderStatus(token, request, page).enqueue(new Callback<SellerStatusResponseWrapper>() {
                @Override
                public void onResponse(Call<SellerStatusResponseWrapper> call, Response<SellerStatusResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SellerStatusResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerOrderDetails(Context context, final boolean isDialog, String token, SellerDetailRequest request, final APIResponseListener<SellerDetailResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerOrderDetails(token, request).enqueue(new Callback<SellerDetailResponseWrapper>() {
                @Override
                public void onResponse(Call<SellerDetailResponseWrapper> call, Response<SellerDetailResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SellerDetailResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerRating(Context context, final boolean isDialog, String token, SellerRatingRequest request, final APIResponseListener<OrderRatingResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerRating(token, request).enqueue(new Callback<OrderRatingResponseWrapper>() {
                @Override
                public void onResponse(Call<OrderRatingResponseWrapper> call, Response<OrderRatingResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<OrderRatingResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerTryAgain(Context context, final boolean isDialog, String token, final APIResponseListener<TryAgainResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerTryAgain(token).enqueue(new Callback<TryAgainResponseWrapper>() {
                @Override
                public void onResponse(Call<TryAgainResponseWrapper> call, Response<TryAgainResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<TryAgainResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerTryAgain(Context context, final boolean isDialog, String token, final APIResponseListener<TryAgainResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerTryAgain(token).enqueue(new Callback<TryAgainResponseWrapper>() {
                @Override
                public void onResponse(Call<TryAgainResponseWrapper> call, Response<TryAgainResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<TryAgainResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void cms(Context context, final boolean isDialog, CmsRequest request, final APIResponseListener<CmsResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.cmsData(request).enqueue(new Callback<CmsResponseWrapper>() {
                @Override
                public void onResponse(Call<CmsResponseWrapper> call, Response<CmsResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<CmsResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void faqs(Context context, final boolean isDialog, FaqRequest request, int page, final APIResponseListener<FaqResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.faqs(request, page).enqueue(new Callback<FaqResponseWrapper>() {
                @Override
                public void onResponse(Call<FaqResponseWrapper> call, Response<FaqResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<FaqResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void contactBuyer(Context context, final boolean isDialog, String token, ContactBuyerRequest request, final APIResponseListener<ContactBuyerResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.contactBuyer(token, request).enqueue(new Callback<ContactBuyerResponseWrapper>() {
                @Override
                public void onResponse(Call<ContactBuyerResponseWrapper> call, Response<ContactBuyerResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ContactBuyerResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void contactSeller(Context context, final boolean isDialog, String token, ContactBuyerRequest request, final APIResponseListener<ContactBuyerResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.contactSeller(token, request).enqueue(new Callback<ContactBuyerResponseWrapper>() {
                @Override
                public void onResponse(Call<ContactBuyerResponseWrapper> call, Response<ContactBuyerResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ContactBuyerResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerInbox(Context context, final boolean isDialog, String token, BuyerInboxRequest request, final APIResponseListener<InboxResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerInbox(token, request).enqueue(new Callback<InboxResponseWrapper>() {
                @Override
                public void onResponse(Call<InboxResponseWrapper> call, Response<InboxResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<InboxResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    Log.d(TAG, "onFailuree: " + t.getLocalizedMessage());
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerChatDetails(Context context, final boolean isDialog, String token, ChatDetailRequest request, final APIResponseListener<ChatDetailResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerChatDetails(token, request).enqueue(new Callback<ChatDetailResponseWrapper>() {
                @Override
                public void onResponse(Call<ChatDetailResponseWrapper> call, Response<ChatDetailResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ChatDetailResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sendMessage(Context context, final boolean isDialog, String token, SendRequest request, final APIResponseListener<SendResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sendMessage(token, request).enqueue(new Callback<SendResponseWrapper>() {
                @Override
                public void onResponse(Call<SendResponseWrapper> call, Response<SendResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SendResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerInbox(Context context, final boolean isDialog, String token, BuyerInboxRequest request, final APIResponseListener<BuyerInboxWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerInbox(token, request).enqueue(new Callback<BuyerInboxWrapper>() {
                @Override
                public void onResponse(Call<BuyerInboxWrapper> call, Response<BuyerInboxWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<BuyerInboxWrapper> call, Throwable t) {
                    Log.i(TAG, "onFailure: " + new Gson().toJson(t));
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerChatDetails(Context context, final boolean isDialog, String token, BuyerChatRequest request, final APIResponseListener<BuyerChatResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerChatDetails(token, request).enqueue(new Callback<BuyerChatResponseWrapper>() {
                @Override
                public void onResponse(Call<BuyerChatResponseWrapper> call, Response<BuyerChatResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<BuyerChatResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerSendMessage(Context context, final boolean isDialog, String token, BuyerSendMsgRequest request, final APIResponseListener<SendResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerSendMessage(token, request).enqueue(new Callback<SendResponseWrapper>() {
                @Override
                public void onResponse(Call<SendResponseWrapper> call, Response<SendResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SendResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerGet(Context context, final boolean isDialog, String token, final APIResponseListener<LoginResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerGet(token).enqueue(new Callback<LoginResponseWrapper>() {
                @Override
                public void onResponse(Call<LoginResponseWrapper> call, Response<LoginResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<LoginResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerGet(Context context, final boolean isDialog, String token, final APIResponseListener<LoginResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerGet(token).enqueue(new Callback<LoginResponseWrapper>() {
                @Override
                public void onResponse(Call<LoginResponseWrapper> call, Response<LoginResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<LoginResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerEdit(Context context, final boolean isDialog, String token, MultipartBody request, final APIResponseListener<EditProfileResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            APIservice apIservice = new RetrofitInstance(context).getRetrofitInstance().create(APIservice.class);
            apIservice.buyerEdit(token, request).enqueue(new Callback<EditProfileResponseWrapper>() {
                @Override
                public void onResponse(Call<EditProfileResponseWrapper> call, Response<EditProfileResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<EditProfileResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerEdit(Context context, final boolean isDialog, String token, MultipartBody request, final APIResponseListener<EditProfileResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            APIservice apIservice = new RetrofitInstance(context).getRetrofitInstance().create(APIservice.class);
            apIservice.sellerEdit(token, request).enqueue(new Callback<EditProfileResponseWrapper>() {
                @Override
                public void onResponse(Call<EditProfileResponseWrapper> call, Response<EditProfileResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);

                }

                @Override
                public void onFailure(Call<EditProfileResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerToken(Context context, final boolean isDialog, String token, UpdateTokenRequest request, final APIResponseListener<UpdateTokenResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerToken(token, request).enqueue(new Callback<UpdateTokenResponseWrapper>() {
                @Override
                public void onResponse(Call<UpdateTokenResponseWrapper> call, Response<UpdateTokenResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<UpdateTokenResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerToken(Context context, final boolean isDialog, String token, UpdateTokenRequest request, final APIResponseListener<UpdateTokenResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerToken(token, request).enqueue(new Callback<UpdateTokenResponseWrapper>() {
                @Override
                public void onResponse(Call<UpdateTokenResponseWrapper> call, Response<UpdateTokenResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<UpdateTokenResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerNotification(Context context, final boolean isDialog, String token, final APIResponseListener<BuyerNotificationWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.buyerNotification(token).enqueue(new Callback<BuyerNotificationWrapper>() {
                @Override
                public void onResponse(Call<BuyerNotificationWrapper> call, Response<BuyerNotificationWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<BuyerNotificationWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerNotification(Context context, final boolean isDialog, String token, final APIResponseListener<BuyerNotificationWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerNotification(token).enqueue(new Callback<BuyerNotificationWrapper>() {
                @Override
                public void onResponse(Call<BuyerNotificationWrapper> call, Response<BuyerNotificationWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<BuyerNotificationWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void adminNumber(Context context, final boolean isDialog, final APIResponseListener<NumberResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.adminNumber().enqueue(new Callback<NumberResponseWrapper>() {
                @Override
                public void onResponse(Call<NumberResponseWrapper> call, Response<NumberResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<NumberResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void quantityUnit(Context context, final boolean isDialog, final APIResponseListener<UnitResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.quantityUnit().enqueue(new Callback<UnitResponseWrapper>() {
                @Override
                public void onResponse(Call<UnitResponseWrapper> call, Response<UnitResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<UnitResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void appVersion(Context context, final boolean isDialog, final APIResponseListener<VersionResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.appVersion("android").enqueue(new Callback<VersionResponseWrapper>() {
                @Override
                public void onResponse(Call<VersionResponseWrapper> call, Response<VersionResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<VersionResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    t.printStackTrace();
                    Log.e(TAG, "onFailure: " + t.getMessage());
                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void applicationType(Context context, final boolean isDialog, final APIResponseListener<ApplicationResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.applicationType().enqueue(new Callback<ApplicationResponseWrapper>() {
                @Override
                public void onResponse(Call<ApplicationResponseWrapper> call, Response<ApplicationResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ApplicationResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void scrapForm(Context context, final boolean isDialog, final APIResponseListener<ScrapForm> scrapFormAPIResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.scrapForm().enqueue(new Callback<ScrapForm>() {
                @Override
                public void onResponse(Call<ScrapForm> call, Response<ScrapForm> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            scrapFormAPIResponseListener.onReceiveResponse(response.body());
                        } else {
                            scrapFormAPIResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ScrapForm> call, Throwable t) {
                    scrapFormAPIResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void viewAll(Context context, final boolean isDialog, String token, ViewAllRequest request, int page, final APIResponseListener<ViewAllResponseWrapper> apiResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.viewAllScrap(token, request, page).enqueue(new Callback<ViewAllResponseWrapper>() {
                @Override
                public void onResponse(Call<ViewAllResponseWrapper> call, Response<ViewAllResponseWrapper> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == 200) {
                            apiResponseListener.onReceiveResponse(response.body());
                        } else {
                            apiResponseListener.onStatusFailed(response.body());
                        }
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ViewAllResponseWrapper> call, Throwable t) {
                    apiResponseListener.onFailure();
                    dismissDialog(isDialog);

                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void viewAllItemSeller(Context context, final boolean isDialog, String token, ViewAllRequest request, final APIResponseListener<ViewAllItemsResponse> itemsResponseAPIResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.sellerViewAllItem(token, request).enqueue(new Callback<ViewAllItemsResponse>() {
                @Override
                public void onResponse(Call<ViewAllItemsResponse> call, Response<ViewAllItemsResponse> response) {
                    if (response.body() != null && response.body().getStatus() == 200) {
                        itemsResponseAPIResponseListener.onReceiveResponse(response.body());
                    } else {
                        itemsResponseAPIResponseListener.onStatusFailed(response.body());
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<ViewAllItemsResponse> call, Throwable t) {
                    itemsResponseAPIResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerRequestNow(Context context, final boolean isDialog, String token, ProductRequest request, ArrayList<String> imageList, final APIResponseListener<RequestNowResponse> responseAPIResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            MultipartBody.Builder builder = new MultipartBody.Builder();
            builder.setType(MultipartBody.FORM);

            Log.d(TAG, "sellerRequestNow: " + new Gson().toJson(request));
            builder.addFormDataPart("request_id", request.getOrder_id());
            builder.addFormDataPart("seller_id", request.getSeller_id());
            builder.addFormDataPart("quantity", request.getQuantity());
            builder.addFormDataPart("price", request.getPrice());
            builder.addFormDataPart("latitude", request.getLatitude());
            builder.addFormDataPart("longitude", request.getLongitude());
            builder.addFormDataPart("address", request.getAddress());
            if (imageList != null && imageList.size() > 0) {
                for (int i = 0; i < imageList.size(); i++) {
                    File file = new File(imageList.get(i));
                    builder.addFormDataPart("images[]", file.getName() + System.currentTimeMillis(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
                }
            }
            final MultipartBody multipartBody = builder.build();
            Log.e(TAG, "sellerRequestNow: " + new Gson().toJson(multipartBody));

            APIservice apIservice = new RetrofitInstance(context).getRetrofitInstance().create(APIservice.class);
            apIservice.sellerRequestNow(token, multipartBody).enqueue(new Callback<RequestNowResponse>() {
                @Override
                public void onResponse(Call<RequestNowResponse> call, Response<RequestNowResponse> response) {
                    Log.d(TAG, "onResponse: " + new Gson().toJson(response.body()));

                    if (response != null && response.body().getStatus() == 200) {
                        responseAPIResponseListener.onReceiveResponse(response.body());
                    } else {
                        responseAPIResponseListener.onStatusFailed(response.body());
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<RequestNowResponse> call, Throwable t) {
                    responseAPIResponseListener.onFailure();
                    Log.e(TAG, "onFailure: " + t.getLocalizedMessage());
                    dismissDialog(isDialog);
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void numberVerification(Context context, final boolean isDialog, String token, NumberRequest request, final APIResponseListener<RequestNowResponse> verificationResponseListner) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.mobileNumberVerification(token, request).enqueue(new Callback<RequestNowResponse>() {
                @Override
                public void onResponse(Call<RequestNowResponse> call, Response<RequestNowResponse> response) {
                    CommonUtils.log("TAG", new Gson().toJson(response.body()));
                    if (response.body() != null && response.body().getStatus() == 200) {
                        verificationResponseListner.onReceiveResponse(response.body());
                    } else if (response.body() != null && response.body().getStatus() == 403) {
                        verificationResponseListner.onReceiveResponse(response.body());
                    } else if (response.body() != null && response.body().getStatus() == 201) {
                        verificationResponseListner.onReceiveResponse(response.body());
                    }
                    dismissDialog(isDialog);
                }


                @Override
                public void onFailure(Call<RequestNowResponse> call, Throwable t) {
                    verificationResponseListner.onFailure();
                    dismissDialog(isDialog);
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerRequestListAPI(Context context, final boolean isDialog, String token, SellerRequestType requestType, final APIResponseListener<SellerRequestListWrapper> requestListWrapperAPIResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);

            apIservice.sellerRequestList(token, requestType).enqueue(new Callback<SellerRequestListWrapper>() {
                @Override
                public void onResponse(Call<SellerRequestListWrapper> call, Response<SellerRequestListWrapper> response) {
                    if (response.body() != null && response.body().getStatus() == 200) {
                        requestListWrapperAPIResponseListener.onReceiveResponse(response.body());
                    } else {
                        requestListWrapperAPIResponseListener.onStatusFailed(response.body());
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SellerRequestListWrapper> call, Throwable t) {
                    Log.e(TAG, "onFailure: " + t.getLocalizedMessage());
                    requestListWrapperAPIResponseListener.onFailure();
                    dismissDialog(isDialog);
                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void sellerProductStatusApi(Context context, final boolean isDialog, String token, SellerProductRequest productRequest, final APIResponseListener<SellerProductResponse> sellerProductResponseAPIResponseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.sellerProductStatus(token, productRequest).enqueue(new Callback<SellerProductResponse>() {
                @Override
                public void onResponse(Call<SellerProductResponse> call, Response<SellerProductResponse> response) {
                    if (response.body() != null && response.body().getStatus() == 200) {
                        Log.d(TAG, "onResponse: " + new Gson().toJson(response.body()));
                        sellerProductResponseAPIResponseListener.onReceiveResponse(response.body());
                    } else {
                        sellerProductResponseAPIResponseListener.onStatusFailed(response.body());
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<SellerProductResponse> call, Throwable t) {
                    sellerProductResponseAPIResponseListener.onFailure();
                    dismissDialog(isDialog);
                    CommonUtils.alert(context, t.getLocalizedMessage());
                }
            });

        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public void buyerRequestNowApi(Context context, final boolean isDialog, String token, Request request, APIResponseListener<RequestNowResponse> responseListener) {
        if (CommonUtils.isNetworkAvailable(context)) {
            showDialog(context, isDialog);
            apIservice.buyerRequestNow(token, request).enqueue(new Callback<RequestNowResponse>() {
                @Override
                public void onResponse(Call<RequestNowResponse> call, Response<RequestNowResponse> response) {
                    if (response != null && response.body().getStatus() == 200) {
                        responseListener.onReceiveResponse(response.body());
                    } else {
                        responseListener.onStatusFailed(response.body());
                    }
                    dismissDialog(isDialog);
                }

                @Override
                public void onFailure(Call<RequestNowResponse> call, Throwable t) {
                    responseListener.onFailure();
                    dismissDialog(isDialog);
                    CommonUtils.alert(context, t.getLocalizedMessage());

                }
            });
        } else {
            dismissDialog(isDialog);
            CommonUtils.alert(context, context.getResources().getString(R.string.no_internet));
        }
    }

    public interface APIResponseListener<T> {
        void onReceiveResponse(T response);

        void onStatusFailed(T response);

        void onFailure();
    }

}



