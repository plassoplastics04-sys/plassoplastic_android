package com.ripenapp.plasso.modelClass.orderRequest.request;

import com.google.gson.annotations.SerializedName;

public class OrderRequest {
    @SerializedName("product_id")
    private String product_id;
    @SerializedName("required_quantity")
    private int required_quantity;
    @SerializedName("credit")
    private String credit;

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public int getRequired_quantity() {
        return required_quantity;
    }

    public void setRequired_quantity(int required_quantity) {
        this.required_quantity = required_quantity;
    }

    public String getCredit() {
        return credit;
    }

    public void setCredit(String credit) {
        this.credit = credit;
    }
}