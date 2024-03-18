package com.ripenapp.plasso.modelClass.sellerProductStatus.Request;

import com.google.gson.annotations.SerializedName;

public class SellerProductRequest {
    @SerializedName("order_status_type")
    private Integer order_status_type;
    @SerializedName("request_id")
    private String request_id;

    public String getRequest_id() {
        return request_id;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }

    public Integer getOrder_status_type() {
        return order_status_type;
    }

    public void setOrder_status_type(Integer order_status_type) {
        this.order_status_type = order_status_type;
    }
}
