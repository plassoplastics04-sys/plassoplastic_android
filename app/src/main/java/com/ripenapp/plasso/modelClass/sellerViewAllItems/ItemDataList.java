package com.ripenapp.plasso.modelClass.sellerViewAllItems;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapForm;
import com.ripenapp.plasso.modelClass.sellerHome.OrderImage;
import com.ripenapp.plasso.modelClass.sellerItemDetails.QuantityUnit;
import com.ripenapp.plasso.modelClass.sellerItemDetails.ScrapType;

import java.util.ArrayList;

public class ItemDataList {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("user_id")
    @Expose
    private Integer userId;
    @SerializedName("product_id")
    @Expose
    private Object productId;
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
    @SerializedName("paid_amount")
    @Expose
    private Object paidAmount;
    @SerializedName("remaining_amount")
    @Expose
    private String remainingAmount;
    @SerializedName("status")
    @Expose
    private Integer status;
    @SerializedName("order_status")
    @Expose
    private Integer orderStatus;
    @SerializedName("order_type")
    @Expose
    private Integer orderType;
    @SerializedName("scrap_type_id")
    @Expose
    private Integer scrapTypeId;
    @SerializedName("scrap_color")
    @Expose
    private String scrapColor;
    @SerializedName("condition_of_scrap")
    @Expose
    private String conditionOfScrap;
    @SerializedName("supply_type")
    @Expose
    private String supplyType;
    @SerializedName("wash_type")
    @Expose
    private Integer washType;
    @SerializedName("moisture")
    @Expose
    private String moisture;
    @SerializedName("shortage")
    @Expose
    private String shortage;
    @SerializedName("application")
    @Expose
    private String application;
    @SerializedName("additional_information")
    @Expose
    private String additionalInformation;
    @SerializedName("accepted_at")
    @Expose
    private String acceptedAt;
    @SerializedName("dispatched_on")
    @Expose
    private String dispatchedOn;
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
    @SerializedName("latitude")
    @Expose
    private String latitude;
    @SerializedName("longitude")
    @Expose
    private String longitude;
    @SerializedName("state")
    @Expose
    private String state;
    @SerializedName("city")
    @Expose
    private String city;
    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("pincode")
    @Expose
    private Integer pincode;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;
    @SerializedName("scrap_form_id")
    @Expose
    private Integer scrapFormId;
    @SerializedName("distance")
    @Expose
    private Double distance;
    @SerializedName("order_images")
    @Expose
    private ArrayList<OrderImage> orderImages = null;
    @SerializedName("scrap_type")
    @Expose
    private ScrapType scrapType;
    @SerializedName("scrap_form")
    @Expose
    private SellerScrapForm scrapForm;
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

    public Object getProductId() {
        return productId;
    }

    public void setProductId(Object productId) {
        this.productId = productId;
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

    public Object getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Object paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(String remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Integer orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Integer getOrderType() {
        return orderType;
    }

    public void setOrderType(Integer orderType) {
        this.orderType = orderType;
    }

    public Integer getScrapTypeId() {
        return scrapTypeId;
    }

    public void setScrapTypeId(Integer scrapTypeId) {
        this.scrapTypeId = scrapTypeId;
    }

    public String getScrapColor() {
        return scrapColor;
    }

    public void setScrapColor(String scrapColor) {
        this.scrapColor = scrapColor;
    }

    public String getConditionOfScrap() {
        return conditionOfScrap;
    }

    public void setConditionOfScrap(String conditionOfScrap) {
        this.conditionOfScrap = conditionOfScrap;
    }

    public String getSupplyType() {
        return supplyType;
    }

    public void setSupplyType(String supplyType) {
        this.supplyType = supplyType;
    }

    public Integer getWashType() {
        return washType;
    }

    public void setWashType(Integer washType) {
        this.washType = washType;
    }

    public String getMoisture() {
        return moisture;
    }

    public void setMoisture(String moisture) {
        this.moisture = moisture;
    }

    public String getShortage() {
        return shortage;
    }

    public void setShortage(String shortage) {
        this.shortage = shortage;
    }

    public String getApplication() {
        return application;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public String getAdditionalInformation() {
        return additionalInformation;
    }

    public void setAdditionalInformation(String additionalInformation) {
        this.additionalInformation = additionalInformation;
    }

    public String getAcceptedAt() {
        return acceptedAt;
    }

    public void setAcceptedAt(String acceptedAt) {
        this.acceptedAt = acceptedAt;
    }

    public String getDispatchedOn() {
        return dispatchedOn;
    }

    public void setDispatchedOn(String dispatchedOn) {
        this.dispatchedOn = dispatchedOn;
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

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getPincode() {
        return pincode;
    }

    public void setPincode(Integer pincode) {
        this.pincode = pincode;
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

    public Integer getScrapFormId() {
        return scrapFormId;
    }

    public void setScrapFormId(Integer scrapFormId) {
        this.scrapFormId = scrapFormId;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public ArrayList<OrderImage> getOrderImages() {
        return orderImages;
    }

    public void setOrderImages(ArrayList<OrderImage> orderImages) {
        this.orderImages = orderImages;
    }

    public ScrapType getScrapType() {
        return scrapType;
    }

    public void setScrapType(ScrapType scrapType) {
        this.scrapType = scrapType;
    }

    public QuantityUnit getQuantityUnit() {
        return quantityUnit;
    }

    public void setQuantityUnit(QuantityUnit quantityUnit) {
        this.quantityUnit = quantityUnit;
    }

    public SellerScrapForm getScrapForm() {
        return scrapForm;
    }

    public void setScrapForm(SellerScrapForm scrapForm) {
        this.scrapForm = scrapForm;
    }
}
