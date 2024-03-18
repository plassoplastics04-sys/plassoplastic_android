package com.ripenapp.plasso.modelClass.onGoingOrder.response;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseImage;

import java.util.List;

public class OrderStatusDetailResponseProduct {
    @SerializedName("id")
    private int id;
    @SerializedName("seller_id")
    private String seller_id;
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("scrap_type_color_id")
    private int scrap_type_color_id;
    @SerializedName("application")
    private String application;
    @SerializedName("quantity")
    private String quantity;
    @SerializedName("remaining_quantity")
    private String remaining_quantity;
    @SerializedName("wash_type")
    private int wash_type;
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
    @SerializedName("payment_status")
    private int payment_status;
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
    private OrderStatusDetailResponseScrapType scrap_type;
    @SerializedName("scrap_color")
    private String scrap_type_color;
    @SerializedName("product_images")
    private List<ProductDetailResponseImage> product_images;
    @SerializedName("condition_of_scrap")
    private String condition_of_scrap;
    @SerializedName("supply_type")
    private String supply_type;
    @SerializedName("expected_price")
    private String expected_price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(String seller_id) {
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

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getRemaining_quantity() {
        return remaining_quantity;
    }

    public void setRemaining_quantity(String remaining_quantity) {
        this.remaining_quantity = remaining_quantity;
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

    public int getPayment_status() {
        return payment_status;
    }

    public void setPayment_status(int payment_status) {
        this.payment_status = payment_status;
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

    public OrderStatusDetailResponseScrapType getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(OrderStatusDetailResponseScrapType scrap_type) {
        this.scrap_type = scrap_type;
    }

    public String getScrap_type_color() {
        return scrap_type_color;
    }

    public void setScrap_type_color(String scrap_type_color) {
        this.scrap_type_color = scrap_type_color;
    }

    public List<ProductDetailResponseImage> getProduct_images() {
        return product_images;
    }

    public void setProduct_images(List<ProductDetailResponseImage> product_images) {
        this.product_images = product_images;
    }

    public String getCondition_of_scrap() {
        return condition_of_scrap;
    }

    public void setCondition_of_scrap(String condition_of_scrap) {
        this.condition_of_scrap = condition_of_scrap;
    }

    public String getSupply_type() {
        return supply_type;
    }

    public void setSupply_type(String supply_type) {
        this.supply_type = supply_type;
    }

    public String getExpected_price() {
        return expected_price;
    }

    public void setExpected_price(String expected_price) {
        this.expected_price = expected_price;
    }
}
