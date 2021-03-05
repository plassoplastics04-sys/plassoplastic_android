package com.ripenapp.plasso.modelClass.sellerRatingReview;

import com.google.gson.annotations.SerializedName;

public class SellerRatingRequest {
    @SerializedName("seller_product_id")
    private int seller_product_id;
    @SerializedName("transaction")
    private String transaction;
    @SerializedName("quality_of_order")
    private String quality_of_order;
    @SerializedName("delivery")
    private String delivery;
    @SerializedName("others")
    private String others;
    @SerializedName("review")
    private String review;

    public int getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(int seller_product_id) {
        this.seller_product_id = seller_product_id;
    }

    public String getTransaction() {
        return transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }

    public String getQuality_of_order() {
        return quality_of_order;
    }

    public void setQuality_of_order(String quality_of_order) {
        this.quality_of_order = quality_of_order;
    }

    public String getDelivery() {
        return delivery;
    }

    public void setDelivery(String delivery) {
        this.delivery = delivery;
    }

    public String getOthers() {
        return others;
    }

    public void setOthers(String others) {
        this.others = others;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }
}
