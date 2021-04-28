package com.ripenapp.plasso.retrofit;

import com.ripenapp.plasso.modelClass.appVersion.VersionResponseWrapper;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseWrapper;
import com.ripenapp.plasso.modelClass.updateToken.request.UpdateTokenRequest;
import com.ripenapp.plasso.modelClass.updateToken.response.UpdateTokenResponseWrapper;
import com.ripenapp.plasso.modelClass.accountStatus.StatusResponseWrapper;
import com.ripenapp.plasso.modelClass.adminNumber.NumberResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerChatDetails.request.BuyerChatRequest;
import com.ripenapp.plasso.modelClass.buyerChatDetails.response.BuyerChatResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerHome.request.BuyerHomeRequest;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseWrapper;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxRequest;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxWrapper;
import com.ripenapp.plasso.modelClass.buyerSendMessage.BuyerSendMsgRequest;
import com.ripenapp.plasso.modelClass.editProfile.EditProfileResponseWrapper;
import com.ripenapp.plasso.modelClass.notification.buyer.BuyerNotificationWrapper;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseWrapper;
import com.ripenapp.plasso.modelClass.chatDetails.request.ChatDetailRequest;
import com.ripenapp.plasso.modelClass.chatDetails.response.ChatDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.cms.request.CmsRequest;
import com.ripenapp.plasso.modelClass.cms.response.CmsResponseWrapper;
import com.ripenapp.plasso.modelClass.contactBuyer.request.ContactBuyerRequest;
import com.ripenapp.plasso.modelClass.contactBuyer.response.ContactBuyerResponseWrapper;
import com.ripenapp.plasso.modelClass.faqs.request.FaqRequest;
import com.ripenapp.plasso.modelClass.faqs.response.FaqResponseWrapper;
import com.ripenapp.plasso.modelClass.login.request.LoginRequest;
import com.ripenapp.plasso.modelClass.login.response.LoginResponseWrapper;
import com.ripenapp.plasso.modelClass.onGoingOrder.request.OrderStatusDetailRequest;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.OrderStatusDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.orderHistory.request.HistoryRequest;
import com.ripenapp.plasso.modelClass.orderHistory.response.HistoryResponseWrapper;
import com.ripenapp.plasso.modelClass.orderRating.request.OrderRatingRequest;
import com.ripenapp.plasso.modelClass.orderRating.response.OrderRatingResponseWrapper;
import com.ripenapp.plasso.modelClass.orderRequest.request.OrderRequest;
import com.ripenapp.plasso.modelClass.orderRequest.response.OrderRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.orderStatusRequest.request.OrderStatusRequest;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.productDetails.request.ProductDetailRequest;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.purchaseRequest.request.PurchaseRequest;
import com.ripenapp.plasso.modelClass.purchaseRequest.response.PurchaseRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.saleProduct.SaleProductResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapColor.request.ScrapColorRequest;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.modelClass.sellerHome.SellerHomeResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.request.SellerDetailRequest;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.response.SellerDetailResponseWrapper;
import com.ripenapp.plasso.modelClass.sellerRatingReview.SellerRatingRequest;
import com.ripenapp.plasso.modelClass.sellerStatus.request.SellerStatusRequest;
import com.ripenapp.plasso.modelClass.sellerStatus.response.SellerStatusResponseWrapper;
import com.ripenapp.plasso.modelClass.sendMessage.request.SendRequest;
import com.ripenapp.plasso.modelClass.sendMessage.response.SendResponseWrapper;
import com.ripenapp.plasso.modelClass.signUp.response.SignUpResponseWrapper;
import com.ripenapp.plasso.modelClass.tryAgain.TryAgainResponseWrapper;
import com.ripenapp.plasso.modelClass.viewAll.request.ViewAllRequest;
import com.ripenapp.plasso.modelClass.viewAll.response.ViewAllResponseWrapper;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface APIservice {
    @POST("api/login")
    Call<LoginResponseWrapper> login(@Body LoginRequest request);

    @POST("api/signup")
    Call<SignUpResponseWrapper> signUp(@Body MultipartBody requestBody);

    @GET("api/user/check-status")
    Call<StatusResponseWrapper> accountStatus(@Header("Authorization") String token);

    @POST("api/user/home")
    Call<BuyerHomeResponseWrapper> buyerHome(@Header("Authorization") String token, @Body BuyerHomeRequest request);

    @POST("api/user/product-details")
    Call<ProductDetailResponseWrapper> productDetails(@Header("Authorization") String token, @Body ProductDetailRequest request);

    @GET("api/scrap-type")
    Call<ScrapTypeWrapper> scrapType();

    @GET("api/scrap-type-color")
    Call<ScrapColorResponseWrapper> scrapColor();

    @POST("api/user/view-all-product")
    Call<ViewAllResponseWrapper> viewAllScrap(@Header("Authorization") String token, @Body ViewAllRequest request,@Query("page") int page);

    @POST("api/user/order-request")
    Call<OrderRequestResponseWrapper> orderRequest(@Header("Authorization") String token, @Body OrderRequest request);

    @POST("api/user/order-status")
    Call<OrderStatusRequestResponseWrapper> orderStatusRequest(@Header("Authorization") String token, @Body OrderStatusRequest request, @Query("page") int page);

    @POST("api/user/order-details")
    Call<OrderStatusDetailResponseWrapper> orderStatusDetail(@Header("Authorization") String token, @Body OrderStatusDetailRequest request);

    @POST("api/user/custom-order-request")
    Call<PurchaseRequestResponseWrapper> purchaseRequest(@Header("Authorization") String token, @Body MultipartBody requestBody);

    @POST("api/user/rating-review")
    Call<OrderRatingResponseWrapper> orderRating(@Header("Authorization") String token, @Body OrderRatingRequest request);

    @POST("api/user/order-history")
    Call<HistoryResponseWrapper> orderHistory(@Header("Authorization") String token, @Body HistoryRequest request, @Query("page") int page);

    @GET("api/seller/check-status")
    Call<StatusResponseWrapper> sellerAccountStatus(@Header("Authorization") String token);

    @GET("api/seller/home")
    Call<SellerHomeResponseWrapper> sellerHome(@Header("Authorization") String token);

    @POST("api/seller/add-product")
    Call<SaleProductResponseWrapper> saleProduct(@Header("Authorization") String token,@Body MultipartBody requestBody);

    @POST("api/seller/product/status")
    Call<SellerStatusResponseWrapper> sellerOrderStatus(@Header("Authorization") String token, @Body SellerStatusRequest request, @Query("page") int page);

    @POST("api/seller/product/status-details")
    Call<SellerDetailResponseWrapper> sellerOrderDetails(@Header("Authorization") String token, @Body SellerDetailRequest request);

    @POST("api/seller/rating-review")
    Call<OrderRatingResponseWrapper> sellerRating(@Header("Authorization") String token, @Body SellerRatingRequest request);

    @GET("api/seller/try-again")
    Call<TryAgainResponseWrapper> sellerTryAgain(@Header("Authorization") String token);

    @GET("api/user/try-again")
    Call<TryAgainResponseWrapper> buyerTryAgain(@Header("Authorization") String token);

    @POST("api/cms")
    Call<CmsResponseWrapper> cmsData(@Body CmsRequest request);

    @POST("api/faq")
    Call<FaqResponseWrapper> faqs(@Body FaqRequest request, @Query("page") int page);

    @POST("api/user/contact-us")
    Call<ContactBuyerResponseWrapper> contactBuyer(@Header("Authorization") String token, @Body ContactBuyerRequest request);

    @POST("api/seller/contact-us")
    Call<ContactBuyerResponseWrapper> contactSeller(@Header("Authorization") String token, @Body ContactBuyerRequest request);

    @POST("api/seller/chat/list")
    Call<InboxResponseWrapper> sellerInbox(@Header("Authorization") String token, @Body BuyerInboxRequest request);

    @POST("api/seller/chat/details")
    Call<ChatDetailResponseWrapper> sellerChatDetails(@Header("Authorization") String token, @Body ChatDetailRequest request);

    @POST("api/seller/chat/send-message")
    Call<SendResponseWrapper> sendMessage(@Header("Authorization") String token, @Body SendRequest request);

    @POST("api/user/chat/list")
    Call<BuyerInboxWrapper> buyerInbox(@Header("Authorization") String token, @Body BuyerInboxRequest request);

    @POST("api/user/chat/details")
    Call<BuyerChatResponseWrapper> buyerChatDetails(@Header("Authorization") String token, @Body BuyerChatRequest request);

    @POST("api/user/chat/send-message")
    Call<SendResponseWrapper> buyerSendMessage(@Header("Authorization") String token, @Body BuyerSendMsgRequest request);

    @GET("api/seller/get-profile")
    Call<LoginResponseWrapper> sellerGet(@Header("Authorization") String token);

    @GET("api/user/get-profile")
    Call<LoginResponseWrapper> buyerGet(@Header("Authorization") String token);

    @POST("api/user/edit-profile")
    Call<EditProfileResponseWrapper> buyerEdit(@Header("Authorization") String token, @Body MultipartBody requestBody);

    @POST("api/seller/edit-profile")
    Call<EditProfileResponseWrapper> sellerEdit(@Header("Authorization") String token, @Body MultipartBody requestBody);

    @POST("api/user/device-token")
    Call<UpdateTokenResponseWrapper> buyerToken(@Header("Authorization") String token, @Body UpdateTokenRequest request);

    @POST("api/seller/device-token")
    Call<UpdateTokenResponseWrapper> sellerToken(@Header("Authorization") String token, @Body UpdateTokenRequest request);

    @GET("api/user/notification")
    Call<BuyerNotificationWrapper> buyerNotification(@Header("Authorization") String token);

    @GET("api/seller/notification")
    Call<BuyerNotificationWrapper> sellerNotification(@Header("Authorization") String token);

    @GET("api/help-support")
    Call<NumberResponseWrapper> adminNumber();

    @GET("api/quantity-unit")
    Call<UnitResponseWrapper> quantityUnit();

    @GET("api/app-version")
    Call<VersionResponseWrapper> appVersion();

    @GET("api/application")
    Call<ApplicationResponseWrapper> applicationType();
}