package com.ripenapp.plasso.modelClass.faqs.request;

import com.google.gson.annotations.SerializedName;

public class FaqRequest {
    @SerializedName("user_type")
    private int user_type;
    @SerializedName("search")
    private String search;

    public int getUser_type() {
        return user_type;
    }

    public void setUser_type(int user_type) {
        this.user_type = user_type;
    }

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }
}
