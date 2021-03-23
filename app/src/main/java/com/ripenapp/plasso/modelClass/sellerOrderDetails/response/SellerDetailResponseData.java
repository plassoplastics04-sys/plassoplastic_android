package com.ripenapp.plasso.modelClass.sellerOrderDetails.response;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.QuantityUnitResponse;

import java.util.List;

public class SellerDetailResponseData {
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
    private String quantity;
    @SerializedName("quantity_unit_id")
    private int quantity_unit_id;
    @SerializedName("edited_quantity")
    private String edited_quantity;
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
    @SerializedName("picked_on")
    private String picked_on;
    @SerializedName("completed_on")
    private String completed_on;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("updated_at")
    private String updated_at;
    @SerializedName("productStatus")
    private SellerDetailsResponseStatus productStatus;
    @SerializedName("requested_at")
    private String requested_at;
    @SerializedName("seller_product_images")
    private List<SellerDetailsResponseImage> seller_product_images;
    @SerializedName("scrap_type")
    private SellerDetailsResponseScrapType scrap_type;
    @SerializedName("scrap_type_color")
    private SellerDetailsResponseColor scrap_type_color;
    @SerializedName("ratingAndReview")
    private SellerDetailsResponseRating ratingAndReview;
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

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getEdited_quantity() {
        return edited_quantity;
    }

    public void setEdited_quantity(String edited_quantity) {
        this.edited_quantity = edited_quantity;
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

    public String getPicked_on() {
        return picked_on;
    }

    public void setPicked_on(String picked_on) {
        this.picked_on = picked_on;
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

    public SellerDetailsResponseStatus getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(SellerDetailsResponseStatus productStatus) {
        this.productStatus = productStatus;
    }

    public String getRequested_at() {
        return requested_at;
    }

    public void setRequested_at(String requested_at) {
        this.requested_at = requested_at;
    }

    public List<SellerDetailsResponseImage> getSeller_product_images() {
        return seller_product_images;
    }

    public void setSeller_product_images(List<SellerDetailsResponseImage> seller_product_images) {
        this.seller_product_images = seller_product_images;
    }

    public SellerDetailsResponseScrapType getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(SellerDetailsResponseScrapType scrap_type) {
        this.scrap_type = scrap_type;
    }

    public SellerDetailsResponseColor getScrap_type_color() {
        return scrap_type_color;
    }

    public void setScrap_type_color(SellerDetailsResponseColor scrap_type_color) {
        this.scrap_type_color = scrap_type_color;
    }

    public SellerDetailsResponseRating getRatingAndReview() {
        return ratingAndReview;
    }

    public void setRatingAndReview(SellerDetailsResponseRating ratingAndReview) {
        this.ratingAndReview = ratingAndReview;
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
}