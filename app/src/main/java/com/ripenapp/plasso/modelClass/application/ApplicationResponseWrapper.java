package com.ripenapp.plasso.modelClass.application;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ApplicationResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<ApplicationResponseData> data;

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

    public List<ApplicationResponseData> getData() {
        return data;
    }

    public void setData(List<ApplicationResponseData> data) {
        this.data = data;
    }
}
