package com.ripenapp.plasso.modelClass.chatDetails.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ChatDetailResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<ChatDetailResponseData> data;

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

    public List<ChatDetailResponseData> getData() {
        return data;
    }

    public void setData(List<ChatDetailResponseData> data) {
        this.data = data;
    }
}
