package com.ripenapp.plasso.modelClass.onGoingOrder.request;

import com.google.gson.annotations.SerializedName;

public class OrderStatusDetailRequest {
    @SerializedName("order_status_type")
    private int order_status_type;
    @SerializedName("order_id")
    private String order_id;

    public int getOrder_status_type() {
        return order_status_type;
    }

    public void setOrder_status_type(int order_status_type) {
        this.order_status_type = order_status_type;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }
}
