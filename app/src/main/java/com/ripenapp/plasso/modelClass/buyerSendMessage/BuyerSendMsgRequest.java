package com.ripenapp.plasso.modelClass.buyerSendMessage;

import com.google.gson.annotations.SerializedName;

public class BuyerSendMsgRequest {
    @SerializedName("order_id")
    private String order_id;
    @SerializedName("message")
    private String message;

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
