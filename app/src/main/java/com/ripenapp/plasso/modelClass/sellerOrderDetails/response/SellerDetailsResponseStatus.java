package com.ripenapp.plasso.modelClass.sellerOrderDetails.response;

import com.google.gson.annotations.SerializedName;

public class SellerDetailsResponseStatus {
    @SerializedName("requested_at")
    private String requested_at;
    @SerializedName("rejected_at")
    private String rejected_at;
    @SerializedName("process_at")
    private String process_at;
    @SerializedName("picked_on")
    private String picked_on;
    @SerializedName("completed_on")
    private String completed_on;

    public String getRequested_at() {
        return requested_at;
    }

    public void setRequested_at(String requested_at) {
        this.requested_at = requested_at;
    }

    public String getRejected_at() {
        return rejected_at;
    }

    public void setRejected_at(String rejected_at) {
        this.rejected_at = rejected_at;
    }

    public String getProcess_at() {
        return process_at;
    }

    public void setProcess_at(String process_at) {
        this.process_at = process_at;
    }

    public String getPicked_on() {
        return picked_on;
    }

    public void setPicked_on(String picked_on) {
        this.picked_on = picked_on;
    }

    public String getCompleted_on() {
        return completed_on;
    }

    public void setCompleted_on(String completed_on) {
        this.completed_on = completed_on;
    }
}
