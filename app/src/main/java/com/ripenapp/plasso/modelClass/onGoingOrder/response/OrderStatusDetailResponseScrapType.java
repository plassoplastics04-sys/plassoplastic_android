package com.ripenapp.plasso.modelClass.onGoingOrder.response;

import com.google.gson.annotations.SerializedName;

public class OrderStatusDetailResponseScrapType {
    @SerializedName("id")
    private int id;
    @SerializedName("scrap_type_name")
    private String scrap_type_name;
    @SerializedName("application")
    private String application;
    @SerializedName("status")
    private int status;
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

    public String getScrap_type_name() {
        return scrap_type_name;
    }

    public void setScrap_type_name(String scrap_type_name) {
        this.scrap_type_name = scrap_type_name;
    }

    public String getApplication() {
        return application;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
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
