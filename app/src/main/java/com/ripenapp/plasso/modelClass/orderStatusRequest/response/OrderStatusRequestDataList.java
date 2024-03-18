package com.ripenapp.plasso.modelClass.orderStatusRequest.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerHome.OrderImage;
import com.ripenapp.plasso.modelClass.sellerItemDetails.QuantityUnit;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.Detail;

import java.util.ArrayList;
import java.util.List;

public class OrderStatusRequestDataList {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("user_id")
    @Expose
    private Integer userId;
    @SerializedName("user_type")
    @Expose
    private Integer userType;
    @SerializedName("request_type")
    @Expose
    private Integer requestType;
    @SerializedName("requested_to")
    @Expose
    private Object requestedTo;
    @SerializedName("request_id")
    @Expose
    private Object requestId;
    @SerializedName("quantity")
    @Expose
    private String quantity;
    @SerializedName("quantity_unit_id")
    @Expose
    private Integer quantityUnitId;
    @SerializedName("credit_option")
    @Expose
    private Integer creditOption;
    @SerializedName("product_type")
    @Expose
    private Integer product_type;
    @SerializedName("price")
    @Expose
    private String price;
    @SerializedName("expected_price")
    @Expose
    private Object expectedPrice;
    @SerializedName("final_price_seller")
    @Expose
    private Object finalPriceSeller;
    @SerializedName("final_price_buyer")
    @Expose
    private Object finalPriceBuyer;
    @SerializedName("paid_amount")
    @Expose
    private Object paidAmount;
    @SerializedName("remaining_amount")
    @Expose
    private Object remainingAmount;
    @SerializedName("status")
    @Expose
    private Integer status;
    @SerializedName("request_status")
    @Expose
    private Integer requestStatus;
    @SerializedName("accepted_at")
    @Expose
    private Object acceptedAt;
    @SerializedName("in_process")
    @Expose
    private Object inProcess;
    @SerializedName("under_plasso")
    @Expose
    private Object underPlasso;
    @SerializedName("delivery_initiated")
    @Expose
    private Object deliveryInitiated;
    @SerializedName("completed_on")
    @Expose
    private Object completedOn;
    @SerializedName("rejected_at")
    @Expose
    private Object rejectedAt;
    @SerializedName("rejection_reason")
    @Expose
    private Object rejectionReason;
    @SerializedName("payment_status")
    @Expose
    private Integer paymentStatus;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;
    @SerializedName("validity")
    @Expose
    private String validity;
    @SerializedName("requested_on")
    @Expose
    private String requestedOn;
    @SerializedName("details")
    @Expose
    private Detail details;
    @SerializedName("request_images")
    @Expose
    private List<OrderImage> requestImages = null;
    @SerializedName("quantity_unit")
    @Expose
    private QuantityUnit quantityUnit;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getUserType() {
        return userType;
    }

    public void setUserType(Integer userType) {
        this.userType = userType;
    }

    public Integer getRequestType() {
        return requestType;
    }

    public void setRequestType(Integer requestType) {
        this.requestType = requestType;
    }

    public Object getRequestedTo() {
        return requestedTo;
    }

    public void setRequestedTo(Object requestedTo) {
        this.requestedTo = requestedTo;
    }

    public Object getRequestId() {
        return requestId;
    }

    public void setRequestId(Object requestId) {
        this.requestId = requestId;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public Integer getQuantityUnitId() {
        return quantityUnitId;
    }

    public void setQuantityUnitId(Integer quantityUnitId) {
        this.quantityUnitId = quantityUnitId;
    }

    public Integer getCreditOption() {
        return creditOption;
    }

    public void setCreditOption(Integer creditOption) {
        this.creditOption = creditOption;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public Object getExpectedPrice() {
        return expectedPrice;
    }

    public void setExpectedPrice(Object expectedPrice) {
        this.expectedPrice = expectedPrice;
    }

    public Object getFinalPriceSeller() {
        return finalPriceSeller;
    }

    public void setFinalPriceSeller(Object finalPriceSeller) {
        this.finalPriceSeller = finalPriceSeller;
    }

    public Object getFinalPriceBuyer() {
        return finalPriceBuyer;
    }

    public void setFinalPriceBuyer(Object finalPriceBuyer) {
        this.finalPriceBuyer = finalPriceBuyer;
    }

    public Object getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Object paidAmount) {
        this.paidAmount = paidAmount;
    }

    public Object getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(Object remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(Integer requestStatus) {
        this.requestStatus = requestStatus;
    }

    public Object getAcceptedAt() {
        return acceptedAt;
    }

    public void setAcceptedAt(Object acceptedAt) {
        this.acceptedAt = acceptedAt;
    }

    public Object getInProcess() {
        return inProcess;
    }

    public void setInProcess(Object inProcess) {
        this.inProcess = inProcess;
    }

    public Object getUnderPlasso() {
        return underPlasso;
    }

    public void setUnderPlasso(Object underPlasso) {
        this.underPlasso = underPlasso;
    }

    public Object getDeliveryInitiated() {
        return deliveryInitiated;
    }

    public void setDeliveryInitiated(Object deliveryInitiated) {
        this.deliveryInitiated = deliveryInitiated;
    }

    public Object getCompletedOn() {
        return completedOn;
    }

    public void setCompletedOn(Object completedOn) {
        this.completedOn = completedOn;
    }

    public Object getRejectedAt() {
        return rejectedAt;
    }

    public void setRejectedAt(Object rejectedAt) {
        this.rejectedAt = rejectedAt;
    }

    public Object getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(Object rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public Integer getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(Integer paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getValidity() {

        return validity;
    }

    public void setValidity(String validity) {
        this.validity = validity;
    }

    public String getRequestedOn() {
        return requestedOn;
    }

    public void setRequestedOn(String requestedOn) {
        this.requestedOn = requestedOn;
    }

    public Detail getDetails() {
        return details;
    }

    public void setDetails(Detail details) {
        this.details = details;
    }

    public List<OrderImage> getRequestImages() {
        if(requestImages == null)
            return new ArrayList<>();
        else
        return requestImages;
    }

    public void setRequestImages(List<OrderImage> requestImages) {
        this.requestImages = requestImages;
    }

    public Integer getProduct_type() {
        return product_type;
    }

    public void setProduct_type(Integer product_type) {
        this.product_type = product_type;
    }

    public QuantityUnit getQuantityUnit() {
        return quantityUnit;
    }

    public void setQuantityUnit(QuantityUnit quantityUnit) {
        this.quantityUnit = quantityUnit;
    }
}




