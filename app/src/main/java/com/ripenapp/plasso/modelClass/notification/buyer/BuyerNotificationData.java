package com.ripenapp.plasso.modelClass.notification.buyer;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BuyerNotificationData {
    @SerializedName("notification")
    private List<BuyerNotificationNotification> notification;

    public List<BuyerNotificationNotification> getNotification() {
        return notification;
    }

    public void setNotification(List<BuyerNotificationNotification> notification) {
        this.notification = notification;
    }
}
