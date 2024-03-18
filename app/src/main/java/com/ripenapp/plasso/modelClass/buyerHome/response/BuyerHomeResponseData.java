package com.ripenapp.plasso.modelClass.buyerHome.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BuyerHomeResponseData {
    @SerializedName("banner")
    private List<BuyerHomeResponseBanner> banner;
    @SerializedName("advertisement")
    private List<BuyerHomeResponseBanner> advertisement;
    @SerializedName("products")
    private List<BuyerHomeResponseProduct> products;
    @SerializedName("rating")
    private List<BuyerHomeResponseRate> rating;
    @SerializedName("notification_count")
    private String notification_count;
    @SerializedName("product_code")
    private String product_code;

    public List<BuyerHomeResponseBanner> getBanner() {
        return banner;
    }

    public void setBanner(List<BuyerHomeResponseBanner> banner) {
        this.banner = banner;
    }

    public List<BuyerHomeResponseBanner> getAdvertisement() {
        return advertisement;
    }

    public void setAdvertisement(List<BuyerHomeResponseBanner> advertisement) {
        this.advertisement = advertisement;
    }

    public List<BuyerHomeResponseProduct> getProducts() {
        return products;
    }

    public void setProducts(List<BuyerHomeResponseProduct> products) {
        this.products = products;
    }

    public List<BuyerHomeResponseRate> getRating() {
        return rating;
    }

    public void setRating(List<BuyerHomeResponseRate> rating) {
        this.rating = rating;
    }

    public String getNotification_count() {
        return notification_count;
    }

    public void setNotification_count(String notification_count) {
        this.notification_count = notification_count;
    }

    public String getProduct_code() {
        return product_code;
    }

    public void setProduct_code(String product_code) {
        this.product_code = product_code;
    }
}
