package com.ripenapp.plasso.modelClass.buyerHome.response;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.QuantityUnitResponse;

public class BuyerHomeResponseProduct {
    @SerializedName("id")
    private int id;
    @SerializedName("seller_id")
    private int seller_id;
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("scrap_type_color_id")
    private int scrap_type_color_id;
    @SerializedName("application")
    private String application;
    @SerializedName("quantity")
    private int quantity;
    @SerializedName("remaining_quantity")
    private String remaining_quantity;
    @SerializedName("wash_status")
    private String wash_status;
    @SerializedName("moisture")
    private String moisture;
    @SerializedName("shortage")
    private String shortage;
    @SerializedName("price")
    private String price;
    @SerializedName("additional_information")
    private String additional_information;
    @SerializedName("status")
    private int status;
    @SerializedName("product_status")
    private int product_status;
    @SerializedName("validity")
    private String validity;
    @SerializedName("accepted_at")
    private String accepted_at;
    @SerializedName("rejected_at")
    private String rejected_at;
    @SerializedName("dispatched_on")
    private String dispatched_on;
    @SerializedName("completed_on")
    private String completed_on;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("updated_at")
    private String updated_at;
    @SerializedName("scrap_type")
    private BuyerHomeResponseScrab scrap_type;
    @SerializedName("scrap_type_color")
    private BuyerHomeResponseColor scrap_type_color;
    @SerializedName("quantity_unit")
    private QuantityUnitResponse quantity_unit;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(int seller_id) {
        this.seller_id = seller_id;
    }

    public int getScrap_type_id() {
        return scrap_type_id;
    }

    public void setScrap_type_id(int scrap_type_id) {
        this.scrap_type_id = scrap_type_id;
    }

    public int getScrap_type_color_id() {
        return scrap_type_color_id;
    }

    public void setScrap_type_color_id(int scrap_type_color_id) {
        this.scrap_type_color_id = scrap_type_color_id;
    }

    public String getApplication() {
        return application;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getRemaining_quantity() {
        return remaining_quantity;
    }

    public void setRemaining_quantity(String remaining_quantity) {
        this.remaining_quantity = remaining_quantity;
    }

    public String getWash_status() {
        return wash_status;
    }

    public void setWash_status(String wash_status) {
        this.wash_status = wash_status;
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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getAdditional_information() {
        return additional_information;
    }

    public void setAdditional_information(String additional_information) {
        this.additional_information = additional_information;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getProduct_status() {
        return product_status;
    }

    public void setProduct_status(int product_status) {
        this.product_status = product_status;
    }

    public String getValidity() {
        return validity;
    }

    public void setValidity(String validity) {
        this.validity = validity;
    }

    public String getAccepted_at() {
        return accepted_at;
    }

    public void setAccepted_at(String accepted_at) {
        this.accepted_at = accepted_at;
    }

    public String getRejected_at() {
        return rejected_at;
    }

    public void setRejected_at(String rejected_at) {
        this.rejected_at = rejected_at;
    }

    public String getDispatched_on() {
        return dispatched_on;
    }

    public void setDispatched_on(String dispatched_on) {
        this.dispatched_on = dispatched_on;
    }

    public String getCompleted_on() {
        return completed_on;
    }

    public void setCompleted_on(String completed_on) {
        this.completed_on = completed_on;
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

    public BuyerHomeResponseScrab getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(BuyerHomeResponseScrab scrap_type) {
        this.scrap_type = scrap_type;
    }

    public BuyerHomeResponseColor getScrap_type_color() {
        return scrap_type_color;
    }

    public void setScrap_type_color(BuyerHomeResponseColor scrap_type_color) {
        this.scrap_type_color = scrap_type_color;
    }

    public QuantityUnitResponse getQuantity_unit() {
        return quantity_unit;
    }

    public void setQuantity_unit(QuantityUnitResponse quantity_unit) {
        this.quantity_unit = quantity_unit;
    }
}
