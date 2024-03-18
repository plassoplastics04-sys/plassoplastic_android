package com.ripenapp.plasso.modelClass.mobileNumberVerification;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class NumberRequest {
    @SerializedName("mobile_no")
    @Expose
    String mobileNumber;
    @SerializedName("user_type")
    @Expose
    String user_type;

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }
}
