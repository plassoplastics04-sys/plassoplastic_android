package com.ripenapp.plasso.modelClass.onGoingOrder.response;

import com.google.gson.annotations.SerializedName;

public class OrderStatusRequestScrapColor {
    @SerializedName("id")
    private int id;
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("color_name")
    private String color_name;
    @SerializedName("color_code")
    private String color_code;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("updated_at")
    private String updated_at;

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

    public String getColor_code() {
        return color_code;
    }

    public void setColor_code(String color_code) {
        this.color_code = color_code;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }
}
