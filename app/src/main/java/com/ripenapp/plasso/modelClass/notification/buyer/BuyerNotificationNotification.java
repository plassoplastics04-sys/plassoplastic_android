package com.ripenapp.plasso.modelClass.notification.buyer;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BuyerNotificationNotification {
    @SerializedName("date")
    private String date;
    @SerializedName("list")
    private List<BuyerNotificationList> list;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<BuyerNotificationList> getList() {
        return list;
    }

    public void setList(List<BuyerNotificationList> list) {
        this.list = list;
    }
}
