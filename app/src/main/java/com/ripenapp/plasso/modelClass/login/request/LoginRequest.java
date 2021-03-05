package com.ripenapp.plasso.modelClass.login.request;

import com.google.gson.annotations.SerializedName;

public class LoginRequest {
    @SerializedName("user_type")
    private String user_type;
    @SerializedName("mobile_no")
    private String mobile_no;

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }

    public String getMobile_no() {
        return mobile_no;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }
}
