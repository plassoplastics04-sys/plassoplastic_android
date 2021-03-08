package com.ripenapp.plasso.modelClass.faqs.response;

import com.google.gson.annotations.SerializedName;

public class FaqResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private FaqResponseData data;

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

    public FaqResponseData getData() {
        return data;
    }

    public void setData(FaqResponseData data) {
        this.data = data;
    }
}
