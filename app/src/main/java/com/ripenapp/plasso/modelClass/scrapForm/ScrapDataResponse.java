package com.ripenapp.plasso.modelClass.scrapForm;

import com.google.gson.annotations.SerializedName;

public class ScrapDataResponse {
    @SerializedName("id")
    private int id;
    @SerializedName("scrap_form_name")
    private String scrap_form_name;
    @SerializedName("description")
    private String description;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getScrap_form_name() {
        return scrap_form_name;
    }

    public void setScrap_form_name(String scrap_form_name) {
        this.scrap_form_name = scrap_form_name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
