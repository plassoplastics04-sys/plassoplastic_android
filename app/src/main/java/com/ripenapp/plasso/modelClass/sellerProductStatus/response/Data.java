
package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import java.util.ArrayList;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerHome.OrderImage;
import com.ripenapp.plasso.modelClass.sellerItemDetails.QuantityUnit;

public class Data {

    @SerializedName("id")
    @Expose
    private String id;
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
    private String requestId;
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
    private Object finalPriceSeller;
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
    private Object status;
    @SerializedName("request_status")
    @Expose
    private String request;
    @SerializedName("accepted_at")
    @Expose
    private String acceptedAt;
    @SerializedName("in_process")
    @Expose
    private String inProcess;
    @SerializedName("under_plasso")
    @Expose
    private String underPlasso;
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

    @SerializedName("requestStatus")
    private RequestStatus status_Request;
    @SerializedName("requested_at")
    @Expose
    private String requestedAt;
    @SerializedName("details")
    @Expose
    private ProductStatusDetails details;

    @SerializedName("request_images")
    @Expose
    private ArrayList<OrderImage> requestImages = null;
    @SerializedName("quantity_unit")
    @Expose
    private QuantityUnit quantityUnit;

    @SerializedName("buyer_rating")
    private RatingAndReviewBoth buyer_rating;
    @SerializedName("seller_rating")
    private RatingAndReviewBoth seller_rating;
    @SerializedName("product_code")
    private String product_code;

    @SerializedName("is_price_visible")
    @Expose
    private String is_price_visible;
    @SerializedName("remaining_quantity")
    @Expose
    private String remaining_quantity;
    @SerializedName("reserved_quantity")
    @Expose
    private String reserved_quantity;

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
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

    public Object getStatus() {
        return status;
    }

    public void setStatus(Object status) {
        this.status = status;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }


    public String getAcceptedAt() {
        return acceptedAt;
    }

    public void setAcceptedAt(String acceptedAt) {
        this.acceptedAt = acceptedAt;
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

    public RequestStatus getStatus_Request() {
        return status_Request;
    }

    public void setStatus_Request(RequestStatus status_Request) {
        this.status_Request = status_Request;
    }

    public String getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(String requestedAt) {
        this.requestedAt = requestedAt;
    }

    public ProductStatusDetails getDetails() {
        return details;
    }

    public void setDetails(ProductStatusDetails details) {
        this.details = details;
    }

    public ArrayList<OrderImage> getRequestImages() {
        return requestImages;
    }

    public void setRequestImages(ArrayList<OrderImage> requestImages) {
        this.requestImages = requestImages;
    }

    public QuantityUnit getQuantityUnit() {
        return quantityUnit;
    }

    public void setQuantityUnit(QuantityUnit quantityUnit) {
        this.quantityUnit = quantityUnit;
    }

    public RatingAndReviewBoth getBuyer_rating() {

        return buyer_rating;
    }

    public RatingAndReviewBoth getSeller_rating() {
        return seller_rating;
    }

    public void setSeller_rating(RatingAndReviewBoth seller_rating) {
        this.seller_rating = seller_rating;
    }

    public void setBuyer_rating(RatingAndReviewBoth buyer_rating) {
        this.buyer_rating = buyer_rating;

    }

    public String getProduct_code() {
        return product_code;
    }

    public void setProduct_code(String product_code) {
        this.product_code = product_code;
    }

    public String getIs_price_visible() {
        return is_price_visible;
    }

    public void setIs_price_visible(String is_price_visible) {
        this.is_price_visible = is_price_visible;
    }

    public String getRemaining_quantity() {
        return remaining_quantity;
    }

    public void setRemaining_quantity(String remaining_quantity) {
        this.remaining_quantity = remaining_quantity;
    }

    public String getReserved_quantity() {
        return reserved_quantity;
    }

    public void setReserved_quantity(String reserved_quantity) {
        this.reserved_quantity = reserved_quantity;
    }
}

