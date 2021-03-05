package com.ripenapp.plasso.modelClass.gstVerify.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GSTResponseWrapper {
    @SerializedName("taxpayerInfo")
    private GSTResponseInfo taxpayerInfo;
    @SerializedName("filing")
    private List<GSTResponseFilling> filing;
    @SerializedName("compliance")
    private GSTResponseCompliance compliance;

    @SerializedName("error")
    private Boolean error;
    @SerializedName("message")
    private String message;

    public GSTResponseInfo getTaxpayerInfo() {
        return taxpayerInfo;
    }

    public void setTaxpayerInfo(GSTResponseInfo taxpayerInfo) {
        this.taxpayerInfo = taxpayerInfo;
    }

    public List<GSTResponseFilling> getFiling() {
        return filing;
    }

    public void setFiling(List<GSTResponseFilling> filing) {
        this.filing = filing;
    }

    public GSTResponseCompliance getCompliance() {
        return compliance;
    }

    public void setCompliance(GSTResponseCompliance compliance) {
        this.compliance = compliance;
    }

    public Boolean getError() {
        return error;
    }

    public void setError(Boolean error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
