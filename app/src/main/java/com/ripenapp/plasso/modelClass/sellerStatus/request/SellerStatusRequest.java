package com.ripenapp.plasso.modelClass.sellerStatus.request;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SellerStatusRequest {
    @SerializedName("product_status_type")
    private int product_status_type;
    @SerializedName("scrap_type")
    private List<String> scrap_type;
    @SerializedName("from_date")
    private String from_date;
    @SerializedName("to_date")
    private String to_date;

    public int getProduct_status_type() {
        return product_status_type;
    }

    public void setProduct_status_type(int product_status_type) {
        this.product_status_type = product_status_type;
    }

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
