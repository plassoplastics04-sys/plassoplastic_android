package com.ripenapp.plasso.modelClass.orderStatusRequest.request;

import com.google.gson.annotations.SerializedName;

public class OrderStatusRequest {
    @SerializedName("order_status_type")
    private int order_status_type;

    public int getOrder_status_type() {
        return order_status_type;
    }

    public void setOrder_status_type(int order_status_type) {
        this.order_status_type = order_status_type;
    }
}
