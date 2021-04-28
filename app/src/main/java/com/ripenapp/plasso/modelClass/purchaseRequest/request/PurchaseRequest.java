package com.ripenapp.plasso.modelClass.purchaseRequest.request;

import com.google.gson.annotations.SerializedName;

public class PurchaseRequest {
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("scrap_type_color_id")
    private String scrap_type_color_id;
    @SerializedName("quantity")
    private String quantity;
    @SerializedName("quantity_unit_id")
    private int quantity_unit_id;
    @SerializedName("application")
    private String application;
    @SerializedName("wash_type")
    private int wash_type;
    @SerializedName("moisture")
    private String moisture;
    @SerializedName("shortage")
    private String shortage;
    private String latitude;
    @SerializedName("longitude")
    private String longitude;
    @SerializedName("city")
    private String city;
    @SerializedName("state")
    private String state;
    @SerializedName("address")
    private String address;
    @SerializedName("pincode")
    private String pincode;
    @SerializedName("additional_information")
    private String additional_information;

    public int getScrap_type_id() {
        return scrap_type_id;
    }

    public void setScrap_type_id(int scrap_type_id) {
        this.scrap_type_id = scrap_type_id;
    }

    public String getScrap_type_color_id() {
        return scrap_type_color_id;
    }

    public void setScrap_type_color_id(String scrap_type_color_id) {
        this.scrap_type_color_id = scrap_type_color_id;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public int getQuantity_unit_id() {
        return quantity_unit_id;
    }

    public void setQuantity_unit_id(int quantity_unit_id) {
        this.quantity_unit_id = quantity_unit_id;
    }

    public String getApplication() {
        return application;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public int getWash_type() {
        return wash_type;
    }

    public void setWash_type(int wash_type) {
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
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
}
