package com.ripenapp.plasso.modelClass.sellerHome;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseBanner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class SellerHomeResponseData {
    @SerializedName("banner")
    private List<BuyerHomeResponseBanner> banner;
    @SerializedName("advertisement")
    private List<BuyerHomeResponseBanner> advertisement;
    @SerializedName("rating")
    private List<SellerHomeRate> rating;
    @SerializedName("notification_count")
    private String notification_count;
    @SerializedName("buyerRequestData")
    private ArrayList<BuyerRequestData> buyerRequestDataList;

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

    public List<SellerHomeRate> getRating() {
        return rating;
    }

    public void setRating(List<SellerHomeRate> rating) {
        this.rating = rating;
    }

    public String getNotification_count() {
        return notification_count;
    }

    public void setNotification_count(String notification_count) {
        this.notification_count = notification_count;
    }

    public ArrayList<BuyerRequestData> getBuyerRequestDataList() {

        return buyerRequestDataList;
    }

    public void setBuyerRequestDataList(ArrayList<BuyerRequestData> buyerRequestDataList) {
        this.buyerRequestDataList = buyerRequestDataList;
    }
}
