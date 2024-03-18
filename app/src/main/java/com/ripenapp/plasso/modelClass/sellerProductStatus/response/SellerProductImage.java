
package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import com.google.gson.annotations.SerializedName;

public class SellerProductImage {

    @SerializedName("id")
    private Long id;
    @SerializedName("image")
    private String image;
    @SerializedName("seller_product_id")
    private Long sellerProductId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Long getSellerProductId() {
        return sellerProductId;
    }

    public void setSellerProductId(Long sellerProductId) {
        this.sellerProductId = sellerProductId;
    }

}
