package com.ripenapp.plasso.modelClass.orderHistory.response;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestColor;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestProduct;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.OrderStatusRequestScrapType;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.QuantityUnitResponse;
import com.ripenapp.plasso.modelClass.productDetails.response.ProductDetailResponseImage;

import java.util.List;

public class HistoryResponseDataList {
    @SerializedName("id")
    private int id;
    @SerializedName("user_id")
    private int user_id;
    @SerializedName("product_id")
    private int product_id;
    @SerializedName("quantity")
    private String quantity;
    @SerializedName("quantity_unit_id")
    private int quantity_unit_id;
    @SerializedName("credit_option")
    private int credit_option;
    @SerializedName("price")
    private String price;
    @SerializedName("status")
    private int status;
    @SerializedName("order_status")
    private int order_status;
    @SerializedName("order_type")
    private int order_type;
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("scrap_type_color_id")
    private int scrap_type_color_id;
    @SerializedName("wash_type")
    private String wash_type;
    @SerializedName("moisture")
    private String moisture;
    @SerializedName("shortage")
    private String shortage;
    @SerializedName("additional_information")
    private String additional_information;
    @SerializedName("accepted_at")
    private String accepted_at;
    @SerializedName("dispatched_on")
    private String dispatched_on;
    @SerializedName("completed_on")
    private String completed_on;
    @SerializedName("rejected_at")
    private String rejected_at;
    @SerializedName("rejection_reason")
    private String rejection_reason;
    @SerializedName("payment_status")
    private int payment_status;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("updated_at")
    private String updated_at;
    @SerializedName("requested_on")
    private String requested_on;
    @SerializedName("validity")
    private String validity;
    @SerializedName("product")
    private OrderStatusRequestProduct product;
    @SerializedName("scrap_type")
    private OrderStatusRequestScrapType scrap_type;
    @SerializedName("scrap_color")
    private String scrap_type_color;
    @SerializedName("quantity_unit")
    private QuantityUnitResponse quantity_unit;
    @SerializedName("product_images")
    private List<ProductDetailResponseImage> product_images;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public int getCredit_option() {
        return credit_option;
    }

    public void setCredit_option(int credit_option) {
        this.credit_option = credit_option;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getOrder_status() {
        return order_status;
    }

    public void setOrder_status(int order_status) {
        this.order_status = order_status;
    }

    public int getOrder_type() {
        return order_type;
    }

    public void setOrder_type(int order_type) {
        this.order_type = order_type;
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

    public String getWash_type() {
        return wash_type;
    }

    public void setWash_type(String wash_type) {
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

    public String getAccepted_at() {
        return accepted_at;
    }

    public void setAccepted_at(String accepted_at) {
        this.accepted_at = accepted_at;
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

    public String getRejected_at() {
        return rejected_at;
    }

    public void setRejected_at(String rejected_at) {
        this.rejected_at = rejected_at;
    }

    public String getRejection_reason() {
        return rejection_reason;
    }

    public void setRejection_reason(String rejection_reason) {
        this.rejection_reason = rejection_reason;
    }

    public int getPayment_status() {
        return payment_status;
    }

    public void setPayment_status(int payment_status) {
        this.payment_status = payment_status;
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

    public String getRequested_on() {
        return requested_on;
    }

    public void setRequested_on(String requested_on) {
        this.requested_on = requested_on;
    }

    public OrderStatusRequestProduct getProduct() {
        return product;
    }

    public void setProduct(OrderStatusRequestProduct product) {
        this.product = product;
    }

    public OrderStatusRequestScrapType getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(OrderStatusRequestScrapType scrap_type) {
        this.scrap_type = scrap_type;
    }

    public String getScrap_type_color() {
        return scrap_type_color;
    }

    public void setScrap_type_color(String scrap_type_color) {
        this.scrap_type_color = scrap_type_color;
    }

    public int getQuantity_unit_id() {
        return quantity_unit_id;
    }

    public void setQuantity_unit_id(int quantity_unit_id) {
        this.quantity_unit_id = quantity_unit_id;
    }

    public QuantityUnitResponse getQuantity_unit() {
        return quantity_unit;
    }

    public void setQuantity_unit(QuantityUnitResponse quantity_unit) {
        this.quantity_unit = quantity_unit;
    }

    public String getValidity() {
        return validity;
    }

    public void setValidity(String validity) {
        this.validity = validity;
    }

    public List<ProductDetailResponseImage> getProduct_images() {
        return product_images;
    }

    public void setProduct_images(List<ProductDetailResponseImage> product_images) {
        this.product_images = product_images;
    }
}
