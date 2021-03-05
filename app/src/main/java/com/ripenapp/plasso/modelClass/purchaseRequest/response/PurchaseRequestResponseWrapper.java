package com.ripenapp.plasso.modelClass.purchaseRequest.response;

import com.google.gson.annotations.SerializedName;

public class PurchaseRequestResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private PurchaseRequestResponseData data;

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

    public PurchaseRequestResponseData getData() {
        return data;
    }

    public void setData(PurchaseRequestResponseData data) {
        this.data = data;
    }
}
