package com.ripenapp.plasso.modelClass.orderRating.response;

import com.google.gson.annotations.SerializedName;

public class OrderRatingResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private OrderRatingResponseData data;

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

    public OrderRatingResponseData getData() {
        return data;
    }

    public void setData(OrderRatingResponseData data) {
        this.data = data;
    }
}
