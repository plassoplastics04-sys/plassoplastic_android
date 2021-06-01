package com.ripenapp.plasso.modelClass.buyerInbox;

import com.google.gson.annotations.SerializedName;

public class BuyerInboxData {
    @SerializedName("id")
    private String id;
    @SerializedName("user_id")
    private String user_id;
    @SerializedName("order_id")
    private String order_id;
    @SerializedName("scrap_type")
    private String scrap_type;
    @SerializedName("product_image")
    private BuyerInboxImage product_image;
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

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(String scrap_type) {
        this.scrap_type = scrap_type;
    }

    public BuyerInboxImage getProduct_image() {
        return product_image;
    }

    public void setProduct_image(BuyerInboxImage product_image) {
        this.product_image = product_image;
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
        return message_date;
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
