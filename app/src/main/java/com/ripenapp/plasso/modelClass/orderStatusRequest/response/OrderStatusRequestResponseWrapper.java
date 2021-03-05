package com.ripenapp.plasso.modelClass.orderStatusRequest.response;

import com.google.gson.annotations.SerializedName;

public class OrderStatusRequestResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private OrderStatusRequestResponseData data;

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

    public OrderStatusRequestResponseData getData() {
        return data;
    }

    public void setData(OrderStatusRequestResponseData data) {
        this.data = data;
    }
}
