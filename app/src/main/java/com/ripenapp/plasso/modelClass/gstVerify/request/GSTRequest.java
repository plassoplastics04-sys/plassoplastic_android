package com.ripenapp.plasso.modelClass.gstVerify.request;

import com.google.gson.annotations.SerializedName;

public class GSTRequest {
    @SerializedName("gstNo")
    private String gstNo;
    @SerializedName("key_secret")
    private String key_secret;

    public String getGstNo() {
        return gstNo;
    }

    public void setGstNo(String gstNo) {
        this.gstNo = gstNo;
    }

    public String getKey_secret() {
        return key_secret;
    }

    public void setKey_secret(String key_secret) {
        this.key_secret = key_secret;
    }
}
