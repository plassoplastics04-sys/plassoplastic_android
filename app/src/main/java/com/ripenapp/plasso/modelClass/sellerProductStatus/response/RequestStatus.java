package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import android.util.Log;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RequestStatus {

    @SerializedName("placed")
    @Expose
    private String placed;
    @SerializedName("progress")
    @Expose
    private String progress;
    @SerializedName("in_process")
    @Expose
    private String inProcess;
    @SerializedName("under_plasso")
    @Expose
    private String underPlasso;
    @SerializedName("delivery_in_process")
    @Expose
    private String deliveryInProcess;
    @SerializedName("delivery_initiated")
    @Expose
    private String deliveryInitiated;
    @SerializedName("delivery_completed")
    @Expose
    private String deliveryCompleted;
    @SerializedName("completed")
    @Expose
    private String completed;

    public String getPlaced() {
        return placed;
    }

    public void setPlaced(String placed) {
        this.placed = placed;
    }

    public String getProgress() {
        return progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    public String getInProcess() {
        return inProcess;
    }

    public void setInProcess(String inProcess) {
        this.inProcess = inProcess;
    }

    public String getUnderPlasso() {
        return underPlasso;
    }

    public void setUnderPlasso(String underPlasso) {
        this.underPlasso = underPlasso;
    }

    public String getDeliveryInProcess() {
        return deliveryInProcess;
    }

    public void setDeliveryInProcess(String deliveryInProcess) {
        this.deliveryInProcess = deliveryInProcess;
    }

    public String getDeliveryInitiated() {
        return deliveryInitiated;
    }

    public void setDeliveryInitiated(String deliveryInitiated) {
        this.deliveryInitiated = deliveryInitiated;
    }

    public String getDeliveryCompleted() {
        return deliveryCompleted;
    }

    public void setDeliveryCompleted(String deliveryCompleted) {
        this.deliveryCompleted = deliveryCompleted;
    }

    public String getCompleted() {
        if (completed == null)
            return "";
        else

            return completed;
    }

    public void setCompleted(String completed) {
        this.completed = completed;
    }
}