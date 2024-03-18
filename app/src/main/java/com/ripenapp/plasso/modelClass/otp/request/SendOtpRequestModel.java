package com.ripenapp.plasso.modelClass.otp.request;

import com.google.gson.annotations.SerializedName;

public class SendOtpRequestModel {
    @SerializedName("mobile_no")
    private String mobile_no;
    @SerializedName("user_type")
    private String user_type;

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    @SerializedName("country_code")
    private String country_code;

    public String getMobile_no() {
        return mobile_no;
    }

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }
}

