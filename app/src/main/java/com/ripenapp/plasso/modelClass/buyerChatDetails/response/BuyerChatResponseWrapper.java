package com.ripenapp.plasso.modelClass.buyerChatDetails.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BuyerChatResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<BuyerChatResponseData> data;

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

    public List<BuyerChatResponseData> getData() {
        return data;
    }

    public void setData(List<BuyerChatResponseData> data) {
        this.data = data;
    }
}
