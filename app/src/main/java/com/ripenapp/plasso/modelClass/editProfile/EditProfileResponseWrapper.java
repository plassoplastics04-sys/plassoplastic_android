package com.ripenapp.plasso.modelClass.editProfile;

import com.google.gson.annotations.SerializedName;

public class EditProfileResponseWrapper{
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private EditProfileResponseData data;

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

    public EditProfileResponseData getData() {
        return data;
    }

    public void setData(EditProfileResponseData data) {
        this.data = data;
    }
}
