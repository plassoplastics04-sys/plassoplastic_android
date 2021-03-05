package com.ripenapp.plasso.modelClass.tryAgain;

import com.google.gson.annotations.SerializedName;

public class TryAgainResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private TryAgainResponseData data;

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

    public TryAgainResponseData getData() {
        return data;
    }

    public void setData(TryAgainResponseData data) {
        this.data = data;
    }
}
