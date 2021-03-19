package com.ripenapp.plasso.modelClass.adminNumber;

import com.google.gson.annotations.SerializedName;

public class NumberResponseData {
    @SerializedName("mobile_no")
    private String mobile_no;
    @SerializedName("email")
    private String email;

    public String getMobile_no() {
        return mobile_no;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
