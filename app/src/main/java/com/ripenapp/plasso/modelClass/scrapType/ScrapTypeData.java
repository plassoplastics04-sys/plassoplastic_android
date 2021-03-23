package com.ripenapp.plasso.modelClass.scrapType;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ScrapTypeData {
    @SerializedName("id")
    private int id;
    @SerializedName("scrap_type_name")
    private String scrap_type_name;
    @SerializedName("description")
    private String description;
    private boolean isSelect;
    @SerializedName("scrap_type_image")
    private List<ScrapTypeImage> scrap_type_image;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getScrap_type_name() {
        return scrap_type_name;
    }

    public void setScrap_type_name(String scrap_type_name) {
        this.scrap_type_name = scrap_type_name;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ScrapTypeImage> getScrap_type_image() {
        return scrap_type_image;
    }

    public void setScrap_type_image(List<ScrapTypeImage> scrap_type_image) {
        this.scrap_type_image = scrap_type_image;
    }
}
