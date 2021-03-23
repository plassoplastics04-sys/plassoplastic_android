package com.ripenapp.plasso.modelClass.quantity;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class UnitResponseWrapper {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<UnitResponseData> data;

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

    public List<UnitResponseData> getData() {
        return data;
    }

    public void setData(List<UnitResponseData> data) {
        this.data = data;
    }
}
