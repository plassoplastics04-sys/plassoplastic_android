package com.ripenapp.plasso.modelClass.chatDetails.response;

import com.google.gson.annotations.SerializedName;

public class ChatDetailResponseData {
    @SerializedName("id")
    private String id;
    @SerializedName("seller_product_id")
    private String seller_product_id;
    @SerializedName("message")
    private String message;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("isSender")
    private int isSender;
    @SerializedName("message_date")
    private String message_date;
    @SerializedName("time")
    private String time;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(String seller_product_id) {
        this.seller_product_id = seller_product_id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public int getIsSender() {
        return isSender;
    }

    public void setIsSender(int isSender) {
        this.isSender = isSender;
    }

    public String getMessage_date() {
        return message_date;
    }

    public void setMessage_date(String message_date) {
        this.message_date = message_date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
