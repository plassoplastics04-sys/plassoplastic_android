package com.ripenapp.plasso.modelClass.sellerOrderDetails.request;

import com.google.gson.annotations.SerializedName;

public class SellerDetailRequest {
    @SerializedName("seller_product_id")
    private String seller_product_id;

    public String getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(String seller_product_id) {
        this.seller_product_id = seller_product_id;
    }
}
