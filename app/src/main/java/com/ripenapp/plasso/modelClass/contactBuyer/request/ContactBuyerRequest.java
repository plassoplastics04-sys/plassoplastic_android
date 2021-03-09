package com.ripenapp.plasso.modelClass.contactBuyer.request;

import com.google.gson.annotations.SerializedName;

public class ContactBuyerRequest {
    @SerializedName("query")
    private String query;
    @SerializedName("call_opted")
    private int call_opted;

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public int getCall_opted() {
        return call_opted;
    }

    public void setCall_opted(int call_opted) {
        this.call_opted = call_opted;
    }
}
