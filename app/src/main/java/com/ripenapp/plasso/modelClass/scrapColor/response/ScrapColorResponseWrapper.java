package com.ripenapp.plasso.modelClass.scrapColor.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ScrapColorResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<ScrapColorResponseData> data;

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

    public List<ScrapColorResponseData> getData() {
        return data;
    }

    public void setData(List<ScrapColorResponseData> data) {
        this.data = data;
    }
}
