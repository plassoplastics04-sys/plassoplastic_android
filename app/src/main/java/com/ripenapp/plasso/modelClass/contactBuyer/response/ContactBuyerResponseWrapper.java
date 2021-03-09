package com.ripenapp.plasso.modelClass.contactBuyer.response;

import com.google.gson.annotations.SerializedName;

public class ContactBuyerResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private ContactBuyerResponseData data;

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

    public ContactBuyerResponseData getData() {
        return data;
    }

    public void setData(ContactBuyerResponseData data) {
        this.data = data;
    }
}
