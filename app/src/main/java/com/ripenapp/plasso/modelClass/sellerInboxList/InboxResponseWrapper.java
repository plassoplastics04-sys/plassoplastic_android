package com.ripenapp.plasso.modelClass.sellerInboxList;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class InboxResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<InboxResponseData> data;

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

    public List<InboxResponseData> getData() {
        return data;
    }

    public void setData(List<InboxResponseData> data) {
        this.data = data;
    }
}
