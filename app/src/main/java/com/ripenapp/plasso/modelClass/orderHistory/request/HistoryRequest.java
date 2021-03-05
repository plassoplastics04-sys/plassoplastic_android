package com.ripenapp.plasso.modelClass.orderHistory.request;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class HistoryRequest {
    @SerializedName("scrap_type")
    private List<String> scrap_type;
    @SerializedName("from_date")
    private String from_date;
    @SerializedName("to_date")
    private String to_date;

    public List<String> getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(List<String> scrap_type) {
        this.scrap_type = scrap_type;
    }

    public String getFrom_date() {
        return from_date;
    }

    public void setFrom_date(String from_date) {
        this.from_date = from_date;
    }

    public String getTo_date() {
        return to_date;
    }

    public void setTo_date(String to_date) {
        this.to_date = to_date;
    }
}
