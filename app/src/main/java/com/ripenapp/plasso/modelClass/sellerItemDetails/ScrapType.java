package com.ripenapp.plasso.modelClass.sellerItemDetails;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ScrapType {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("scrap_type_name")
    @Expose
    private String scrapTypeName;
    @SerializedName("scrap_form_name")
    private String scrapFormName;
    @SerializedName("application")
    @Expose
    private Object application;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("image")
    @Expose
    private Object image;
    @SerializedName("status")
    @Expose
    private Integer status;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getScrapTypeName() {
        return scrapTypeName;
    }

    public void setScrapTypeName(String scrapTypeName) {
        this.scrapTypeName = scrapTypeName;
    }

    public Object getApplication() {
        return application;
    }

    public void setApplication(Object application) {
        this.application = application;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Object getImage() {
        return image;
    }

    public void setImage(Object image) {
        this.image = image;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getScrapFormName() {
        return scrapFormName;
    }

    public void setScrapFormName(String scrapFormName) {
        this.scrapFormName = scrapFormName;
    }
}
