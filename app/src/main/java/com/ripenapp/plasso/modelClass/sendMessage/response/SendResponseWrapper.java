package com.ripenapp.plasso.modelClass.sendMessage.response;

import com.google.gson.annotations.SerializedName;

public class SendResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private SendResponseData data;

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

    public SendResponseData getData() {
        return data;
    }

    public void setData(SendResponseData data) {
        this.data = data;
    }
}
