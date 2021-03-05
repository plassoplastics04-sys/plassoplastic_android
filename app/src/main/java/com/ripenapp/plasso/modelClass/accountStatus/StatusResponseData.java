package com.ripenapp.plasso.modelClass.accountStatus;

import com.google.gson.annotations.SerializedName;

public class StatusResponseData {
    @SerializedName("is_verified")
    private int is_verified;
    @SerializedName("message")
    private String message;

    public int getIs_verified() {
        return is_verified;
    }

    public void setIs_verified(int is_verified) {
        this.is_verified = is_verified;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
