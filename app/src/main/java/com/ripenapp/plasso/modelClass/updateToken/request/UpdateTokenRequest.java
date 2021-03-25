package com.ripenapp.plasso.modelClass.updateToken.request;

import com.google.gson.annotations.SerializedName;

public class UpdateTokenRequest {
    @SerializedName("device_token")
    private String device_token;

    public String getDevice_token() {
        return device_token;
    }

    public void setDevice_token(String device_token) {
        this.device_token = device_token;
    }
}
