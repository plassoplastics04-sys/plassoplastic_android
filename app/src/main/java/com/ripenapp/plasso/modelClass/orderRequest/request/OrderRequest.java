package com.ripenapp.plasso.modelClass.orderRequest.request;

import com.google.gson.annotations.SerializedName;

public class OrderRequest {
    @SerializedName("product_id")
    private String product_id;
    @SerializedName("required_quantity")
    private int required_quantity;
    @SerializedName("expected_price")
    private String expected_price;
    @SerializedName("credit")
    private String credit;
    @SerializedName("latitude")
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

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public int getRequired_quantity() {
        return required_quantity;
    }

    public void setRequired_quantity(int required_quantity) {
        this.required_quantity = required_quantity;
    }

    public String getCredit() {
        return credit;
    }

    public void setCredit(String credit) {
        this.credit = credit;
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

    public String getExpected_price() {
        return expected_price;
    }

    public void setExpected_price(String expected_price) {
        this.expected_price = expected_price;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}