package com.ripenapp.plasso.modelClass.sellerRequestList.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class SellerRequestType {
    @SerializedName("order_status_type")
    @Expose
    Integer request_type;
    @SerializedName("page")
    @Expose
    Integer page;
    @SerializedName("from_date")
    private String from_date;
    @SerializedName("to_date")
    private String to_date;
    @SerializedName("scrap_type")
    private ArrayList<String> scrap_type = new ArrayList<>();

    public Integer getRequest_type() {
        return request_type;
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

    public ArrayList<String> getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(ArrayList<String> scrap_type) {
        this.scrap_type = scrap_type;
    }

    public void setRequest_type(Integer request_type) {
        this.request_type = request_type;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }
}
