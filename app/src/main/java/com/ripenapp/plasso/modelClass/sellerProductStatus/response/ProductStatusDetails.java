package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.scrapForm.ScrapDataResponse;

public class ProductStatusDetails {
    @SerializedName("id")
    private Integer id;
    @SerializedName("request_id")
    private String requestId;
    @SerializedName("scrap_color")
    private String scrapColor;
    @SerializedName("scrap_type_id")
    private String scrapTypeId;
    @SerializedName("scrap_form_id")
    private String scrap_form_id;
    @SerializedName("supply_type")
    private String supply_type;
    @SerializedName("wash_type")
    private Integer wash_type;
    @SerializedName("moisture")
    private String moisture;
    @SerializedName("shortage")
    private String shortage;
    @SerializedName("application")
    private String application;
    @SerializedName("additional_information")
    private String additional_information;
    @SerializedName("latitude")
    private String latitude;
    @SerializedName("longitude")
    private String longitude;
    @SerializedName("state")
    private String state;
    @SerializedName("city")
    private String city;
    @SerializedName("address")
    private String address;
    @SerializedName("pincode")
    private String pincode;
    @SerializedName("created_at")
    private String created_at;


    public ScrapDataResponse getScrapForm() {
        return scrapForm;
    }

    public void setScrapForm(ScrapDataResponse scrapForm) {
        this.scrapForm = scrapForm;
    }

    @SerializedName("updated_at")
    private String updated_at;
    @SerializedName("scrap_type")
    private ProductStatusScrapType scrapType;
    @SerializedName("scrap_form")
    private ScrapDataResponse scrapForm;

    public ProductStatusScrapType getScrapType() {
        return scrapType;
    }

    public void setScrapType(ProductStatusScrapType scrapType) {
        this.scrapType = scrapType;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String      requestId) {
        this.requestId = requestId;
    }

    public String getScrapColor() {
        return scrapColor;
    }

    public void setScrapColor(String scrapColor) {
        this.scrapColor = scrapColor;
    }

    public String getScrapTypeId() {
        return scrapTypeId;
    }

    public void setScrapTypeId(String scrapTypeId) {
        this.scrapTypeId = scrapTypeId;
    }

    public String getScrap_form_id() {
        return scrap_form_id;
    }

    public void setScrap_form_id(String scrap_form_id) {
        this.scrap_form_id = scrap_form_id;
    }

    public String getSupply_type() {
        return supply_type;
    }

    public void setSupply_type(String supply_type) {
        this.supply_type = supply_type;
    }

    public Integer getWash_type() {
        return wash_type;
    }

    public void setWash_type(Integer wash_type) {
        this.wash_type = wash_type;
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

    public String getAdditional_information() {
        return additional_information;
    }

    public void setAdditional_information(String additional_information) {
        this.additional_information = additional_information;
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

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

}
