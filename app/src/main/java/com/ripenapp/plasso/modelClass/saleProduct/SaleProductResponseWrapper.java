package com.ripenapp.plasso.modelClass.saleProduct;

import com.google.gson.annotations.SerializedName;

public class SaleProductResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private SaleProductResponseData data;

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

    public SaleProductResponseData getData() {
        return data;
    }

    public void setData(SaleProductResponseData data) {
        this.data = data;
    }
}
