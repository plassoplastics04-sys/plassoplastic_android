package com.ripenapp.plasso.modelClass.sellerProductRequest;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.response.SellerDetailResponseData;

public class RequestNowResponse {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private SellerDetailResponseData data;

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

    public SellerDetailResponseData getData() {
        return data;
    }

    public void setData(SellerDetailResponseData data) {
        this.data = data;
    }
}
