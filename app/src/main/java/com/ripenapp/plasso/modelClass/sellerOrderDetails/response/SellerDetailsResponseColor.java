package com.ripenapp.plasso.modelClass.sellerOrderDetails.response;

import com.google.gson.annotations.SerializedName;

public class SellerDetailsResponseColor {
    @SerializedName("id")
    private int id;
    @SerializedName("color_name")
    private String color_name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getColor_name() {
        return color_name;
    }

    public void setColor_name(String color_name) {
        this.color_name = color_name;
    }
}
