package com.ripenapp.plasso.modelClass.sellerViewAllItems;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerHome.BuyerRequestData;

import java.util.ArrayList;

public class ViewAllItemData {


    @SerializedName("data")
    @Expose
    private ArrayList<BuyerRequestData> data = null;

}
