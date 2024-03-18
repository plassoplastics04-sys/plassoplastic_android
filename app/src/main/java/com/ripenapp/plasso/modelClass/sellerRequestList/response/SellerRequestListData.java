package com.ripenapp.plasso.modelClass.sellerRequestList.response;

import android.telecom.Call;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.sellerHome.OrderImage;
import com.ripenapp.plasso.modelClass.sellerItemDetails.QuantityUnit;
import com.ripenapp.plasso.modelClass.sellerItemDetails.ScrapType;

import java.util.ArrayList;

public class SellerRequestListData {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("order_id")
    @Expose
    private Integer orderId;
    @SerializedName("seller_id")
    @Expose
    private Integer sellerId;
    @SerializedName("seller_type")
    @Expose
    private Integer sellerType;
    @SerializedName("latitude")
    @Expose
    private String latitude;
    @SerializedName("longitude")
    @Expose
    private String longitude;
    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("quantity")
    @Expose
    private String quantity;
    @SerializedName("price")
    @Expose
    private String price;
    @SerializedName("response_status")
    @Expose
    private Integer responseStatus;
    @SerializedName("negotiated_price")
    @Expose
    private Object negotiatedPrice;
    @SerializedName("accepted_at")
    @Expose
    private Object acceptedAt;
    @SerializedName("request_in_process")
    @Expose
    private Object requestInProcess;
    @SerializedName("in_processing")
    @Expose
    private Object inProcessing;
    @SerializedName("delivery_in_process")
    @Expose
    private Object deliveryInProcess;
    @SerializedName("delivery_initiated")
    @Expose
    private Object deliveryInitiated;
    @SerializedName("delivery_completed")
    @Expose
    private Object deliveryCompleted;
    @SerializedName("request_completed")
    @Expose
    private Object requestCompleted;
    @SerializedName("is_seller_assigned")
    @Expose
    private Integer isSellerAssigned;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;
    @SerializedName("response_order")
    @Expose
    private ResponseOrder responseOrder;
    @SerializedName("request_images")
    @Expose
    private ArrayList<OrderImage> sellerProductImages;
    @SerializedName("quantity_unit_id")
    @Expose
    private String quantity_unit_id;
    @SerializedName("product_type")
    @Expose
    private Integer product_type;
    @SerializedName("quantity_unit")
    @Expose
    private QuantityUnit quantityUnit;
    @SerializedName("details")
    private Detail details;

    @SerializedName("requested_on")
    private String requested_on;

    public String getRequested_on() {
        return requested_on;
    }

    public void setRequested_on(String requested_on) {
        this.requested_on = requested_on;
    }

    public Detail getDetails() {
        return details;
    }

    public void setDetails(Detail details) {
        this.details = details;
    }

    public QuantityUnit getQuantityUnit() {
        return quantityUnit;
    }

    public void setQuantityUnit(QuantityUnit quantityUnit) {
        this.quantityUnit = quantityUnit;
    }

    public ArrayList<OrderImage> getSellerProductImages() {
        if (sellerProductImages == null) {
            return new ArrayList<>();
        } else {
            return sellerProductImages;
        }
    }



    public String getQuantity_unit_id() {
        return quantity_unit_id;
    }

    public void setQuantity_unit_id(String quantity_unit_id) {
        this.quantity_unit_id = quantity_unit_id;
    }

    public void setSellerProductImages(ArrayList<OrderImage> sellerProductImages) {
        this.sellerProductImages = sellerProductImages;
    }

    @SerializedName("scrap_type")
    @Expose
    private ScrapType scrapType;

    public ScrapType getScrapType() {
        return scrapType;
    }

    public void setScrapType(ScrapType scrapType) {
        this.scrapType = scrapType;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public void setSellerId(Integer sellerId) {
        this.sellerId = sellerId;
    }

    public Integer getSellerType() {
        return sellerType;
    }

    public void setSellerType(Integer sellerType) {
        this.sellerType = sellerType;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public Integer getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(Integer responseStatus) {
        this.responseStatus = responseStatus;
    }

    public Object getNegotiatedPrice() {
        return negotiatedPrice;
    }

    public void setNegotiatedPrice(Object negotiatedPrice) {
        this.negotiatedPrice = negotiatedPrice;
    }

    public Object getAcceptedAt() {
        return acceptedAt;
    }

    public void setAcceptedAt(Object acceptedAt) {
        this.acceptedAt = acceptedAt;
    }

    public Object getRequestInProcess() {
        return requestInProcess;
    }

    public void setRequestInProcess(Object requestInProcess) {
        this.requestInProcess = requestInProcess;
    }

    public Object getInProcessing() {
        return inProcessing;
    }

    public void setInProcessing(Object inProcessing) {
        this.inProcessing = inProcessing;
    }

    public Object getDeliveryInProcess() {
        return deliveryInProcess;
    }

    public void setDeliveryInProcess(Object deliveryInProcess) {
        this.deliveryInProcess = deliveryInProcess;
    }

    public Integer getProduct_type() {
        return product_type;
    }

    public void setProduct_type(Integer product_type) {
        this.product_type = product_type;
    }

    public Object getDeliveryInitiated() {
        return deliveryInitiated;
    }

    public void setDeliveryInitiated(Object deliveryInitiated) {
        this.deliveryInitiated = deliveryInitiated;
    }

    public Object getDeliveryCompleted() {
        return deliveryCompleted;
    }

    public void setDeliveryCompleted(Object deliveryCompleted) {
        this.deliveryCompleted = deliveryCompleted;
    }

    public Object getRequestCompleted() {
        return requestCompleted;
    }

    public void setRequestCompleted(Object requestCompleted) {
        this.requestCompleted = requestCompleted;
    }

    public Integer getIsSellerAssigned() {
        return isSellerAssigned;
    }

    public void setIsSellerAssigned(Integer isSellerAssigned) {
        this.isSellerAssigned = isSellerAssigned;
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

    public ResponseOrder getResponseOrder() {
        return responseOrder;
    }

    public void setResponseOrder(ResponseOrder responseOrder) {
        this.responseOrder = responseOrder;
    }

}