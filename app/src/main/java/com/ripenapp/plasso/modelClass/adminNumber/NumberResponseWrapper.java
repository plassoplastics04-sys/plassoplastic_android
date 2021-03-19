package com.ripenapp.plasso.modelClass.adminNumber;

import com.google.gson.annotations.SerializedName;

public class NumberResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private NumberResponseData data;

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

    public NumberResponseData getData() {
        return data;
    }

    public void setData(NumberResponseData data) {
        this.data = data;
    }
}
