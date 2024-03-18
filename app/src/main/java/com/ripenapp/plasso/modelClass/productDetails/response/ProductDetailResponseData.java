package com.ripenapp.plasso.modelClass.productDetails.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.QuantityUnitResponse;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapDataResponse;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapForm;
import com.ripenapp.plasso.modelClass.sellerItemDetails.QuantityUnit;
import com.ripenapp.plasso.modelClass.sellerRequestList.response.Detail;

import java.util.ArrayList;
import java.util.List;

import retrofit2.SkipCallbackExecutor;

public class ProductDetailResponseData {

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
    @SerializedName("price")
    @Expose
    private String price;
    @SerializedName("expected_price")
    @Expose
    private Object expectedPrice;
    @SerializedName("final_price_seller")
    @Expose
    private String finalPriceSeller;
    @SerializedName("final_price_buyer")
    @Expose
    private String finalPriceBuyer;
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
    @SerializedName("latitude")
    @Expose
    private String latitude;
    @SerializedName("longitude")
    @Expose
    private String longitude;
    @SerializedName("details")
    @Expose
    private Detail details;
    @SerializedName("request_images")
    @Expose
    private ArrayList<ProductDetailResponseImage> requestImages = null;
    @SerializedName("quantity_unit")
    @Expose
    private QuantityUnit quantityUnit;
    @SerializedName("product_code")
    private String product_code;
    @SerializedName("is_price_visible")
    private String is_price_visible;
    @SerializedName("remaining_quantity")
    private String remaining_quantity;
    @SerializedName("reserved_quantity")
    private String reserved_quantity;

    public String getIs_price_visible() {
        return is_price_visible;
    }

    public void setIs_price_visible(String is_price_visible) {
        this.is_price_visible = is_price_visible;
    }

    public String getRemaining_quantity() {
        if(remaining_quantity!=null)
        return remaining_quantity;
        return "";
    }

    public void setRemaining_quantity(String remaining_quantity) {

            this.remaining_quantity = remaining_quantity;

    }

    public String getReserved_quantity() {
        if(reserved_quantity!=null)
        return reserved_quantity;
        return "0.0";
    }

    public void setReserved_quantity(String reserved_quantity) {
        this.reserved_quantity = reserved_quantity;
    }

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

    public String getFinalPriceSeller() {
        return finalPriceSeller;
    }

    public void setFinalPriceSeller(String finalPriceSeller) {
        this.finalPriceSeller = finalPriceSeller;
    }

    public String getFinalPriceBuyer() {
        return finalPriceBuyer;
    }

    public void setFinalPriceBuyer(String finalPriceBuyer) {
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

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public Detail getDetails() {
        return details;
    }

    public void setDetails(Detail details) {
        this.details = details;
    }

    public ArrayList<ProductDetailResponseImage> getRequestImages() {
        return requestImages;
    }

    public void setRequestImages(ArrayList<ProductDetailResponseImage> requestImages) {
        this.requestImages = requestImages;
    }

    public QuantityUnit getQuantityUnit() {
        return quantityUnit;
    }

    public void setQuantityUnit(QuantityUnit quantityUnit) {
        this.quantityUnit = quantityUnit;
    }

    public String getProduct_code() {
        return product_code;
    }

    public void setProduct_code(String product_code) {
        this.product_code = product_code;
    }
}