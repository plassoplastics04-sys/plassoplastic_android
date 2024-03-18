package com.ripenapp.plasso.modelClass.chatDetails.request;

import com.google.gson.annotations.SerializedName;

public class ChatDetailRequest {
    @SerializedName("request_id")
    private String seller_request_id;

    public String getSeller_request_id() {
        return seller_request_id;
    }

    public void setSeller_request_id(String seller_request_id) {
        this.seller_request_id = seller_request_id;
    }
}
