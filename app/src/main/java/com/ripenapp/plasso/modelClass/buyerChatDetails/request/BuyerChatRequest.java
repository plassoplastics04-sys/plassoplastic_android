package com.ripenapp.plasso.modelClass.buyerChatDetails.request;

import com.google.gson.annotations.SerializedName;

public class BuyerChatRequest {
    @SerializedName("request_id")
    private String order_id;

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }
}
