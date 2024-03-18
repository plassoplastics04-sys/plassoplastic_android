package com.ripenapp.plasso.modelClass.appVersion;

import com.google.gson.annotations.SerializedName;

public class VersionRequest {
    @SerializedName("app_type")
    String app_type;

    public String getApp_type() {
        return app_type;
    }

    public void setApp_type(String app_type) {
        this.app_type = app_type;
    }
}
