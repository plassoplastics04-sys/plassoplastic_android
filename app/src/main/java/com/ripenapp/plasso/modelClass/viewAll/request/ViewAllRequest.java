package com.ripenapp.plasso.modelClass.viewAll.request;

import com.google.gson.annotations.SerializedName;

public class ViewAllRequest {
    @SerializedName("latitude")
    private String latitude;
    @SerializedName("longitude")
    private String longitude;
    @SerializedName("scrap_type")
    private int scrap_type;
    @SerializedName("scrap_type_color")
    private int scrap_type_color;
    @SerializedName("page")
    private int page;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public int getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(int scrap_type) {
        this.scrap_type = scrap_type;
    }

    public int getScrap_type_color() {
        return scrap_type_color;
    }

    public void setScrap_type_color(int scrap_type_color) {
        this.scrap_type_color = scrap_type_color;
    }
}
