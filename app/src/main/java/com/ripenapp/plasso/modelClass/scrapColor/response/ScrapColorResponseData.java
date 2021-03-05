package com.ripenapp.plasso.modelClass.scrapColor.response;

import com.google.gson.annotations.SerializedName;

public class ScrapColorResponseData {
    @SerializedName("id")
    private int id;
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("color_name")
    private String color_name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getScrap_type_id() {
        return scrap_type_id;
    }

    public void setScrap_type_id(int scrap_type_id) {
        this.scrap_type_id = scrap_type_id;
    }

    public String getColor_name() {
        return color_name;
    }

    public void setColor_name(String color_name) {
        this.color_name = color_name;
    }
}
