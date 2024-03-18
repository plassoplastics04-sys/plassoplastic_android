package com.ripenapp.plasso.modelClass.sellerInboxList;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxImage;
import com.ripenapp.plasso.utils.CommonUtils;

public class InboxResponseData {
    @SerializedName("id")
    private String  id;
    @SerializedName("user_id")
    private String user_id;
    @SerializedName("seller_id")
    private String seller_id;
    @SerializedName("order_id")
    private String order_id;
    @SerializedName("request_id")
    private String seller_product_id;
    @SerializedName("scrap_type")
    private String scrap_type;
    @SerializedName("request_image")
    private InboxResponseImage requestImage;
    @SerializedName("product_image")
    private InboxResponseImage productImage;
    @SerializedName("message")
    private String message;
    @SerializedName("message_date")
    private String message_date;
    @SerializedName("isCompleted")
    private String isCompleted;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(String seller_id) {
        this.seller_id = seller_id;
    }

    public String getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(String seller_product_id) {
        this.seller_product_id = seller_product_id;
    }

    public String getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(String scrap_type) {
        this.scrap_type = scrap_type;
    }


    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public InboxResponseImage getRequestImage() {
        return requestImage;
    }

    public void setRequestImage(InboxResponseImage requestImage) {
        this.requestImage = requestImage;
    }

    public InboxResponseImage getProductImage() {
        return productImage;
    }

    public void setProductImage(InboxResponseImage productImage) {
        this.productImage = productImage;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage_date() {
        return CommonUtils.formatDateToTodayYesterday(message_date);

//        return message_date;
    }

    public void setMessage_date(String message_date) {
        this.message_date = message_date;
    }

    public String getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(String isCompleted) {
        this.isCompleted = isCompleted;
    }
}
