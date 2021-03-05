package com.ripenapp.plasso.modelClass.viewAll.response;

import com.google.gson.annotations.SerializedName;

public class ViewAllResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private ViewAllResponseData data;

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

    public ViewAllResponseData getData() {
        return data;
    }

    public void setData(ViewAllResponseData data) {
        this.data = data;
    }
}
