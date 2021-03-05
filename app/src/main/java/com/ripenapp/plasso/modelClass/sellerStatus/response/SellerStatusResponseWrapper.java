package com.ripenapp.plasso.modelClass.sellerStatus.response;

import com.google.gson.annotations.SerializedName;

public class SellerStatusResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private SellerStatusResponseData data;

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

    public SellerStatusResponseData getData() {
        return data;
    }

    public void setData(SellerStatusResponseData data) {
        this.data = data;
    }
}
