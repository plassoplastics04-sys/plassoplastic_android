package com.ripenapp.plasso.modelClass.productDetails.request;

import com.google.gson.annotations.SerializedName;

public class ProductDetailRequest {
    @SerializedName("request_id")
    private String request_id;

    public String getRequest_id() {
        return request_id;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }
}
