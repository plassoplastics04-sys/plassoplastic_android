
package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import com.google.gson.annotations.SerializedName;

public class ProductStatus {

    @SerializedName("completed_on")
    private String completedOn;
    @SerializedName("delivery_completed")
    private String deliveryCompleted;
    @SerializedName("delivery_in_process")
    private String deliveryInProcess;
    @SerializedName("delivery_initiated")
    private String deliveryInitiated;
    @SerializedName("process_under_plasso")
    private String processUnderPlasso;
    @SerializedName("request_accepted")
    private String requestAccepted;
    @SerializedName("request_in_process")
    private String requestInProcess;
    @SerializedName("request_received")
    private String requestReceived;

    public String getCompletedOn() {
        return completedOn;
    }

    public void setCompletedOn(String completedOn) {
        this.completedOn = completedOn;
    }

    public String getDeliveryCompleted() {
        return deliveryCompleted;
    }

    public void setDeliveryCompleted(String deliveryCompleted) {
        this.deliveryCompleted = deliveryCompleted;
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

    public String getProcessUnderPlasso() {
        return processUnderPlasso;
    }

    public void setProcessUnderPlasso(String processUnderPlasso) {
        this.processUnderPlasso = processUnderPlasso;
    }

    public String getRequestAccepted() {
        return requestAccepted;
    }

    public void setRequestAccepted(String requestAccepted) {
        this.requestAccepted = requestAccepted;
    }

    public String getRequestInProcess() {
        return requestInProcess;
    }

    public void setRequestInProcess(String requestInProcess) {
        this.requestInProcess = requestInProcess;
    }

    public String getRequestReceived() {
        return requestReceived;
    }

    public void setRequestReceived(String requestReceived) {
        this.requestReceived = requestReceived;
    }

}
