package com.ripenapp.plasso.modelClass.appVersion;

import com.google.gson.annotations.SerializedName;

public class VersionResponseData {
    @SerializedName("id")
    private int id;
    @SerializedName("app_version")
    private String app_version;
    @SerializedName("force_update")
    private int force_update;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getApp_version() {
        return app_version;
    }

    public void setApp_version(String app_version) {
        this.app_version = app_version;
    }

    public int getForce_update() {
        return force_update;
    }

    public void setForce_update(int force_update) {
        this.force_update = force_update;
    }
}
