package com.ripenapp.plasso.modelClass.sendMessage.request;

import com.google.gson.annotations.SerializedName;

public class SendRequest {
    @SerializedName("seller_product_id")
    private String seller_product_id;
    @SerializedName("message")
    private String message;

    public String getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(String seller_product_id) {
        this.seller_product_id = seller_product_id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
