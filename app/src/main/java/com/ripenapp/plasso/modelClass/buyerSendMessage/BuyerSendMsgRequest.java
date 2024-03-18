package com.ripenapp.plasso.modelClass.buyerSendMessage;

import com.google.gson.annotations.SerializedName;

public class BuyerSendMsgRequest {
    @SerializedName("request_id")
    private String request_id;
    @SerializedName("message")
    private String message;

    public String getRequest_id() {
        return request_id;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
