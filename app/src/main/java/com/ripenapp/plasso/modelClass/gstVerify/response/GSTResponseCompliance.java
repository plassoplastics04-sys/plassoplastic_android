package com.ripenapp.plasso.modelClass.gstVerify.response;

import com.google.gson.annotations.SerializedName;

public class GSTResponseCompliance {
    @SerializedName("filingFrequency")
    private String filingFrequency;

    public String getFilingFrequency() {
        return filingFrequency;
    }

    public void setFilingFrequency(String filingFrequency) {
        this.filingFrequency = filingFrequency;
    }
}
