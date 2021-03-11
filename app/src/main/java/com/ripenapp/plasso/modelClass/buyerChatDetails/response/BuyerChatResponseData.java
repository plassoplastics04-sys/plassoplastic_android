package com.ripenapp.plasso.modelClass.buyerChatDetails.response;

import com.google.gson.annotations.SerializedName;

public class BuyerChatResponseData {
    @SerializedName("id")
    private String id;
    @SerializedName("order_id")
    private String order_id;
    @SerializedName("message")
    private String message;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("sender_id")
    private String sender_id;
    @SerializedName("isSender")
    private int isSender;
    @SerializedName("time")
    private String time;
    @SerializedName("message_date")
    private String message_date;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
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

    public String getSender_id() {
        return sender_id;
    }

    public void setSender_id(String sender_id) {
        this.sender_id = sender_id;
    }

    public int getIsSender() {
        return isSender;
    }

    public void setIsSender(int isSender) {
        this.isSender = isSender;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getMessage_date() {
        return message_date;
    }

    public void setMessage_date(String message_date) {
        this.message_date = message_date;
    }
}
