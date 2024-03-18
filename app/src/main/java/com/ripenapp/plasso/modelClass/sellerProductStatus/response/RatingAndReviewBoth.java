package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.onGoingOrder.response.RatingUserResponse;

public class RatingAndReviewBoth {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("user_id")
    @Expose
    private Integer userId;
    @SerializedName("request_id")
    @Expose
    private Integer requestId;
    @SerializedName("transaction")
    @Expose
    private String transaction;
    @SerializedName("quality_of_order")
    @Expose
    private String qualityOfOrder;
    @SerializedName("delivery")
    @Expose
    private String delivery;
    @SerializedName("others")
    @Expose
    private String others;
    @SerializedName("review")
    @Expose
    private String review;
    @SerializedName("rating")
    @Expose
    private Float rating;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;
    @SerializedName("user")
    @Expose
    private RatingUserResponse user;
    @SerializedName("seller")
    @Expose
    private RatingUserResponse seller;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getRequestId() {
        return requestId;
    }

    public void setRequestId(Integer requestId) {
        this.requestId = requestId;
    }

    public String getTransaction() {
        return transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }

    public String getQualityOfOrder() {
        return qualityOfOrder;
    }

    public void setQualityOfOrder(String qualityOfOrder) {
        this.qualityOfOrder = qualityOfOrder;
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

    public Float getRating() {
        return rating;
    }

    public void setRating(Float rating) {
        this.rating = rating;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public RatingUserResponse getUser() {
        return user;
    }

    public RatingUserResponse getSeller() {
        return seller;
    }

    public void setSeller(RatingUserResponse seller) {
        this.seller = seller;
    }

    public void setUser(RatingUserResponse user) {
        this.user = user;
    }
}
