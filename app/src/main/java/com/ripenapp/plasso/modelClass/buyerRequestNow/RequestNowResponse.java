package com.ripenapp.plasso.modelClass.buyerRequestNow;

import com.google.gson.annotations.SerializedName;

public class RequestNowResponse {
    @SerializedName("status")
    private Integer status;
    @SerializedName("message")
    private Integer message;
    @SerializedName("data")
    private Integer data;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getMessage() {
        return message;
    }

    public void setMessage(Integer message) {
        this.message = message;
    }

    public Integer getData() {
        return data;
    }

    public void setData(Integer data) {
        this.data = data;
    }
}
