package com.ripenapp.plasso.modelClass.sellerHome;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class BuyerRequestScrapForm {
    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("scrap_form_name")
    @Expose
    private String scrap_form_name;
    @SerializedName("application")
    @Expose
    private String application;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("image")
    @Expose
    private String image;
    @SerializedName("status")
    @Expose
    private Integer status;
    @SerializedName("created_at")
    @Expose
    private String created_at;
    @SerializedName("updated_at")
    @Expose
    private String updated_at;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getScrap_form_name() {
        return scrap_form_name;
    }

    public void setScrap_form_name(String scrap_form_name) {
        this.scrap_form_name = scrap_form_name;
    }

    public String getApplication() {
        return application;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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
