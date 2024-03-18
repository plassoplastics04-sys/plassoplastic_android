package com.ripenapp.plasso.modelClass.buyerInbox;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.utils.CommonUtils;

public class BuyerInboxData {
    @SerializedName("id")
    private String id;
    @SerializedName("user_id")
    private String user_id;
    @SerializedName("request_id")
    private String request_id;
    @SerializedName("scrap_type")
    private String scrap_type;
    @SerializedName("request_image")
    private BuyerInboxImage request_image;
    @SerializedName("order_image")
    private BuyerInboxImage order_image;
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

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }


    public String getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(String scrap_type) {
        this.scrap_type = scrap_type;
    }

    public BuyerInboxImage getOrder_image() {
        return order_image;
    }

    public void setOrder_image(BuyerInboxImage order_image) {
        this.order_image = order_image;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage_date() {
        return CommonUtils.formatDateToTodayYesterday(message_date);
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

    public String getRequest_id() {
        return request_id;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }

    public BuyerInboxImage getRequest_image() {
        return request_image;
    }

    public void setRequest_image(BuyerInboxImage request_image) {
        this.request_image = request_image;
    }
}
