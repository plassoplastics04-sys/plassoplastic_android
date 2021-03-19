package com.ripenapp.plasso.modelClass.notification.buyer;

import com.google.gson.annotations.SerializedName;

public class BuyerNotificationWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private BuyerNotificationData data;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BuyerNotificationData getData() {
        return data;
    }

    public void setData(BuyerNotificationData data) {
        this.data = data;
    }
}

