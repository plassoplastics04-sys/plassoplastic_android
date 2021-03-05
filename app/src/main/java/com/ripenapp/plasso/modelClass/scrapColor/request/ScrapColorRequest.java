package com.ripenapp.plasso.modelClass.scrapColor.request;

import com.google.gson.annotations.SerializedName;

public class ScrapColorRequest {
    @SerializedName("scrap_type")
    private int scrap_type;

    public int getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(int scrap_type) {
        this.scrap_type = scrap_type;
    }
}
