package com.ripenapp.plasso.modelClass.buyerHome.response;

import com.google.gson.annotations.SerializedName;

public class BuyerHomeResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private BuyerHomeResponseData data;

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

    public BuyerHomeResponseData getData() {
        return data;
    }

    public void setData(BuyerHomeResponseData data) {
        this.data = data;
    }
}
