package com.ripenapp.plasso.modelClass.orderHistory.response;

import com.google.gson.annotations.SerializedName;

public class HistoryResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private HistoryResponseData data;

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

    public HistoryResponseData getData() {
        return data;
    }

    public void setData(HistoryResponseData data) {
        this.data = data;
    }
}
