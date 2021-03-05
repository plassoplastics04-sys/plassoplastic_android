package com.ripenapp.plasso.modelClass.onGoingOrder.response;

import com.google.gson.annotations.SerializedName;

public class OrderStatusDetailResponseStatus {
    @SerializedName("placed")
    private String placed;
    @SerializedName("progress")
    private String progress;
    @SerializedName("dispatched")
    private String dispatched;
    @SerializedName("completed")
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

    public String getDispatched() {
        return dispatched;
    }

    public void setDispatched(String dispatched) {
        this.dispatched = dispatched;
    }

    public String getCompleted() {
        return completed;
    }

    public void setCompleted(String completed) {
        this.completed = completed;
    }
}
