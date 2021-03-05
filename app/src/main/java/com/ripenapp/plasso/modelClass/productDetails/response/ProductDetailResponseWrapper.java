package com.ripenapp.plasso.modelClass.productDetails.response;

import com.google.gson.annotations.SerializedName;

public class ProductDetailResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private ProductDetailResponseData data;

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

    public ProductDetailResponseData getData() {
        return data;
    }

    public void setData(ProductDetailResponseData data) {
        this.data = data;
    }
}
