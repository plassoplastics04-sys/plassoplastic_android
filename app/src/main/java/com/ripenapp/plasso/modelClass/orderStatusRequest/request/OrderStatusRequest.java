package com.ripenapp.plasso.modelClass.orderStatusRequest.request;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerItemDetails.ScrapType;

import java.util.ArrayList;

public class OrderStatusRequest {
    @SerializedName("order_status_type")
    private int order_status_type;
    @SerializedName("scrap_type")
    private ArrayList<String>scrapTypes;
    @SerializedName("from_date")
    private String from_date;
    @SerializedName("to_date")
    private String to_date;
    @SerializedName("page")
    private Integer page;

    public int getOrder_status_type() {
        return order_status_type;
    }

    public void setOrder_status_type(int order_status_type) {
        this.order_status_type = order_status_type;
    }

    public ArrayList<String> getScrapTypes() {
        return scrapTypes;
    }

    public void setScrapTypes(ArrayList<String> scrapTypes) {
        this.scrapTypes = scrapTypes;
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

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }
}
