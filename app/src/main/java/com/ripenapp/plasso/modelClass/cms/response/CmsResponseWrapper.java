package com.ripenapp.plasso.modelClass.cms.response;

import com.google.gson.annotations.SerializedName;

public class CmsResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private CmsResponseData data;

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

    public CmsResponseData getData() {
        return data;
    }

    public void setData(CmsResponseData data) {
        this.data = data;
    }
}
