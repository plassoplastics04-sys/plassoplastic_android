package com.ripenapp.plasso.modelClass.deleteAccount.response;

import com.google.gson.annotations.SerializedName;

public class SellerDeleteAccountResponseModel {
    @SerializedName("data")
    private SellerDeleteAccountResponseModel.Data data;
    @SerializedName("message")
    private String message;
    @SerializedName("status")
    private Integer status;

    public SellerDeleteAccountResponseModel.Data getData() {
        return data;
    }

    public void setData(SellerDeleteAccountResponseModel.Data data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public static class Data {
        // You can add fields specific to the inner Data class if needed
    }
}

