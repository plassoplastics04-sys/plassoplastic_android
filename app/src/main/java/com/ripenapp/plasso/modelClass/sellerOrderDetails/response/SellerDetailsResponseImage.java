package com.ripenapp.plasso.modelClass.sellerOrderDetails.response;

import com.google.gson.annotations.SerializedName;

public class SellerDetailsResponseImage {
    @SerializedName("id")
    private int id;
    @SerializedName("seller_product_id")
    private int seller_product_id;
    @SerializedName("image")
    private String image;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(int seller_product_id) {
        this.seller_product_id = seller_product_id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
