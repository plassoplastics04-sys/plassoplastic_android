package com.ripenapp.plasso.modelClass.scrapForm;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.application.ApplicationResponseData;

import java.util.ArrayList;
import java.util.List;

public class ScrapForm {
    @SerializedName("status")
    private int status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private ArrayList<ScrapDataResponse> data;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ArrayList<ScrapDataResponse> getData() {
        return data;
    }

    public void setData(ArrayList<ScrapDataResponse> data) {
        this.data = data;
    }
}
