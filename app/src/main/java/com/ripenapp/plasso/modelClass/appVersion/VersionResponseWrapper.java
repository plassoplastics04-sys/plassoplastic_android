package com.ripenapp.plasso.modelClass.appVersion;

import com.google.gson.annotations.SerializedName;

public class VersionResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private VersionResponseData data;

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

    public VersionResponseData getData() {
        return data;
    }

    public void setData(VersionResponseData data) {
        this.data = data;
    }
}
