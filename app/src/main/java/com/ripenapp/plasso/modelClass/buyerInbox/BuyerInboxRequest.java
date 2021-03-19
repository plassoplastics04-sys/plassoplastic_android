package com.ripenapp.plasso.modelClass.buyerInbox;

import com.google.gson.annotations.SerializedName;

public class BuyerInboxRequest {
    @SerializedName("search")
    private String search;

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }
}
