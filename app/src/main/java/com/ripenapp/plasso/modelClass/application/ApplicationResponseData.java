package com.ripenapp.plasso.modelClass.application;

import com.google.gson.annotations.SerializedName;

public class ApplicationResponseData {
    @SerializedName("id")
    private int id;
    @SerializedName("application_name")
    private String application_name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getApplication_name() {
        return application_name;
    }

    public void setApplication_name(String application_name) {
        this.application_name = application_name;
    }
}
