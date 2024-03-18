package com.ripenapp.plasso.modelClass.sellerStatus.response;

import com.google.gson.annotations.SerializedName;
import com.ripenapp.plasso.modelClass.orderStatusRequest.response.QuantityUnitResponse;
import com.ripenapp.plasso.modelClass.sellerHome.OrderImage;
import com.ripenapp.plasso.modelClass.sellerOrderDetails.response.SellerDetailsResponseScrapType;

import java.util.ArrayList;

public class SellerStatusResponseDataList {
    @SerializedName("id")
    private int id;
    @SerializedName("seller_id")
    private int seller_id;
    @SerializedName("scrap_type_id")
    private int scrap_type_id;
    @SerializedName("scrap_type_color_id")
    private int scrap_type_color_id;
    @SerializedName("quantity")
    private String quantity;
    @SerializedName("quantity_unit_id")
    private int quantity_unit_id;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("requested_at")
    private String requested_at;
    @SerializedName("scrap_type")
    private SellerDetailsResponseScrapType scrap_type;
    @SerializedName("scrap_color")
    private String scrap_type_color;
    @SerializedName("quantity_unit")
    private QuantityUnitResponse quantity_unit;
    @SerializedName("price")
    private String price;
    @SerializedName("seller_product_images")
    private ArrayList<OrderImage> sellerProductImage;

    public ArrayList<OrderImage> getSellerProductImage() {
        if(sellerProductImage == null) return new ArrayList<>();
        else return sellerProductImage;
    }

    public void setSellerProductImage(ArrayList<OrderImage> sellerProductImage) {
        this.sellerProductImage = sellerProductImage;
    }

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

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getRequested_at() {
        return requested_at;
    }

    public void setRequested_at(String requested_at) {
        this.requested_at = requested_at;
    }

    public SellerDetailsResponseScrapType getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(SellerDetailsResponseScrapType scrap_type) {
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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}