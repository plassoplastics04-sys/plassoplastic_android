package com.ripenapp.plasso.modelClass.sellerRequestList.response;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class ProductStatusData {

    @SerializedName("current_page")
    private int  current_page;
    @SerializedName("data")
    private ArrayList<SellerRequestListData> data = null;

    public int getCurrent_page() {
        return current_page;
    }

    public void setCurrent_page(int current_page) {
        this.current_page = current_page;
    }

    public ArrayList<SellerRequestListData> getData() {
        return data;
    }

    public void setData(ArrayList<SellerRequestListData> data) {
        this.data = data;
    }
}
