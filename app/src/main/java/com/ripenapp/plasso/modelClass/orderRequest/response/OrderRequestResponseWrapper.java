package com.ripenapp.plasso.modelClass.orderRequest.response;

import com.google.gson.annotations.SerializedName;

public class OrderRequestResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private OrderRequestResponseData data;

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

    public OrderRequestResponseData getData() {
        return data;
    }

    public void setData(OrderRequestResponseData data) {
        this.data = data;
    }
}
