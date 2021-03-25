package com.ripenapp.plasso.modelClass.updateToken.response;

import com.google.gson.annotations.SerializedName;

public class UpdateTokenResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private UpdateTokenResponseData data;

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

    public UpdateTokenResponseData getData() {
        return data;
    }

    public void setData(UpdateTokenResponseData data) {
        this.data = data;
    }
}
