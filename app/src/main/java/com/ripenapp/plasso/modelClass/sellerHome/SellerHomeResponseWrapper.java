package com.ripenapp.plasso.modelClass.sellerHome;

import com.google.gson.annotations.SerializedName;

public class SellerHomeResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private SellerHomeResponseData data;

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

    public SellerHomeResponseData getData() {
        return data;
    }

    public void setData(SellerHomeResponseData data) {
        this.data = data;
    }
}
