package com.ripenapp.plasso.modelClass.contactBuyer.request;

import com.google.gson.annotations.SerializedName;

public class ContactBuyerRequest {
    @SerializedName("query")
    private String query;
    @SerializedName("call_opted")
    private int call_opted;
    @SerializedName("call_opted_time")
    private String call_opted_time;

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

    public String getCall_opted_time() {
        return call_opted_time;
    }

    public void setCall_opted_time(String call_opted_time) {
        this.call_opted_time = call_opted_time;
    }
}
