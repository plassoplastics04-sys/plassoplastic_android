package com.ripenapp.plasso.modelClass.buyerInbox;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BuyerInboxWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<BuyerInboxData> data;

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

    public List<BuyerInboxData> getData() {
        return data;
    }

    public void setData(List<BuyerInboxData> data) {
        this.data = data;
    }
}
