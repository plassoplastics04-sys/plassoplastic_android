package com.ripenapp.plasso.modelClass.sellerOrderDetails.response;

import com.google.gson.annotations.SerializedName;

public class SellerDetailsResponseRating {
    @SerializedName("seller_id")
    private int seller_id;
    @SerializedName("rating")
    private String rating;
    @SerializedName("review")
    private String review;
    @SerializedName("seller")
    private SellerDetailsResponseSeller seller;

    public int getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(int seller_id) {
        this.seller_id = seller_id;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public SellerDetailsResponseSeller getSeller() {
        return seller;
    }

    public void setSeller(SellerDetailsResponseSeller seller) {
        this.seller = seller;
    }
}