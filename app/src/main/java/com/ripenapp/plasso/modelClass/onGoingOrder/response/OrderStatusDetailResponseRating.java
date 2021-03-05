package com.ripenapp.plasso.modelClass.onGoingOrder.response;

import com.google.gson.annotations.SerializedName;

public class OrderStatusDetailResponseRating {
    @SerializedName("user_id")
    private int user_id;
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
    @SerializedName("rating")
    private String rating;
    @SerializedName("user")
    private RatingUserResponse user;

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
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

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public RatingUserResponse getUser() {
        return user;
    }

    public void setUser(RatingUserResponse user) {
        this.user = user;
    }
}
