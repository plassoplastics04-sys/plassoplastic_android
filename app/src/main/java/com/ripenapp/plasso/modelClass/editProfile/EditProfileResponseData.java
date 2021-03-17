package com.ripenapp.plasso.modelClass.editProfile;

import com.google.gson.annotations.SerializedName;

public class EditProfileResponseData {
    @SerializedName("status")
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
