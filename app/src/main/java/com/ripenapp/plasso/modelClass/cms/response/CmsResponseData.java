package com.ripenapp.plasso.modelClass.cms.response;

import com.google.gson.annotations.SerializedName;

public class CmsResponseData {
    @SerializedName("content")
    private String content;
    @SerializedName("updated_on")
    private String updated_on;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUpdated_on() {
        return updated_on;
    }

    public void setUpdated_on(String updated_on) {
        this.updated_on = updated_on;
    }
}
