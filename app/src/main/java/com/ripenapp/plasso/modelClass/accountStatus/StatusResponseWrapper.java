package com.ripenapp.plasso.modelClass.accountStatus;

import com.google.gson.annotations.SerializedName;

public class StatusResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private StatusResponseData data;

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

    public StatusResponseData getData() {
        return data;
    }

    public void setData(StatusResponseData data) {
        this.data = data;
    }
}
