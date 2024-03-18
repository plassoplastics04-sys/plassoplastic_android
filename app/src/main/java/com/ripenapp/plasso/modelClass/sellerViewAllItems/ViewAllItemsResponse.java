package com.ripenapp.plasso.modelClass.sellerViewAllItems;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerHome.BuyerRequestData;

import java.util.ArrayList;

public class ViewAllItemsResponse{

    @SerializedName("status")
    @Expose
    private Integer status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("data")
    @Expose
    private ArrayList<BuyerRequestData> data;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ArrayList<BuyerRequestData> getData() {
        return data;
    }

    public void setData(ArrayList<BuyerRequestData> data) {
        this.data = data;
    }
}