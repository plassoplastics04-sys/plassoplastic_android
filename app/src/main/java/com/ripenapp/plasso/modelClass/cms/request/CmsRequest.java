package com.ripenapp.plasso.modelClass.cms.request;

import com.google.gson.annotations.SerializedName;

public class CmsRequest {
    @SerializedName("user_type")
    private int user_type;
    @SerializedName("content_type")
    private int content_type;

    public int getUser_type() {
        return user_type;
    }

    public void setUser_type(int user_type) {
        this.user_type = user_type;
    }

    public int getContent_type() {
        return content_type;
    }

    public void setContent_type(int content_type) {
        this.content_type = content_type;
    }
}
