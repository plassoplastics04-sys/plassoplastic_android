package com.ripenapp.plasso.modelClass.sellerRequestList.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapForm;
import com.ripenapp.plasso.modelClass.sellerItemDetails.ScrapType;

public class Detail {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("request_id")
    @Expose
    private Integer requestId;
    @SerializedName("scrap_color")
    @Expose
    private String scrapColor;
    @SerializedName("scrap_type_id")
    @Expose
    private Integer scrapTypeId;
    @SerializedName("scrap_form_id")
    @Expose
    private Integer scrapFormId;
    @SerializedName("supply_type")
    @Expose
    private String supplyType;
    @SerializedName("wash_type")
    @Expose
    private Integer washType;
    @SerializedName("moisture")
    @Expose
    private Object moisture;
    @SerializedName("shortage")
    @Expose
    private String shortage;
    @SerializedName("application")
    @Expose
    private String application;
    @SerializedName("additional_information")
    @Expose
    private String additionalInformation;
    @SerializedName("latitude")
    @Expose
    private String latitude;
    @SerializedName("longitude")
    @Expose
    private String longitude;
    @SerializedName("state")
    @Expose
    private Object state;
    @SerializedName("city")
    @Expose
    private Object city;
    @SerializedName("address")
    @Expose
    private Object address;
    @SerializedName("pincode")
    @Expose
    private Integer pincode;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;
    @SerializedName("scrap_type")
    @Expose
    private ScrapType scrapType;
    @SerializedName("scrap_form")
    @Expose
    private ScrapType scrap_form;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getRequestId() {
        return requestId;
    }

    public void setRequestId(Integer requestId) {
        this.requestId = requestId;
    }

    public String getScrapColor() {
        return scrapColor;
    }

    public void setScrapColor(String scrapColor) {
        this.scrapColor = scrapColor;
    }

    public Integer getScrapTypeId() {
        return scrapTypeId;
    }

    public void setScrapTypeId(Integer scrapTypeId) {
        this.scrapTypeId = scrapTypeId;
    }

    public Integer getScrapFormId() {
        return scrapFormId;
    }

    public void setScrapFormId(Integer scrapFormId) {
        this.scrapFormId = scrapFormId;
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

    public Object getMoisture() {
        return moisture;
    }

    public void setMoisture(Object moisture) {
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

    public Object getState() {
        return state;
    }

    public void setState(Object state) {
        this.state = state;
    }

    public Object getCity() {
        return city;
    }

    public void setCity(Object city) {
        this.city = city;
    }

    public Object getAddress() {
        return address;
    }

    public void setAddress(Object address) {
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

    public ScrapType getScrap_form() {
        return scrap_form;
    }

    public void setScrap_form(ScrapType scrap_form) {
        this.scrap_form = scrap_form;
    }

    public ScrapType getScrapType() {
        return scrapType;
    }

    public void setScrapType(ScrapType scrapType) {
        this.scrapType = scrapType;
    }
}
