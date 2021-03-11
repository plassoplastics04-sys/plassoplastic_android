package com.ripenapp.plasso.modelClass.sellerInboxList;

import com.google.gson.annotations.SerializedName;

public class InboxResponseData {
    @SerializedName("id")
    private String  id;
    @SerializedName("seller_id")
    private String seller_id;
    @SerializedName("seller_product_id")
    private String seller_product_id;
    @SerializedName("scrap_type")
    private String scrap_type;
    @SerializedName("product_image")
    private InboxResponseImage product_image;
    @SerializedName("message")
    private String message;
    @SerializedName("message_date")
    private String message_date;
    @SerializedName("isCompleted")
    private String isCompleted;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(String seller_id) {
        this.seller_id = seller_id;
    }

    public String getSeller_product_id() {
        return seller_product_id;
    }

    public void setSeller_product_id(String seller_product_id) {
        this.seller_product_id = seller_product_id;
    }

    public String getScrap_type() {
        return scrap_type;
    }

    public void setScrap_type(String scrap_type) {
        this.scrap_type = scrap_type;
    }

    public InboxResponseImage getProduct_image() {
        return product_image;
    }

    public void setProduct_image(InboxResponseImage product_image) {
        this.product_image = product_image;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage_date() {
        return message_date;
    }

    public void setMessage_date(String message_date) {
        this.message_date = message_date;
    }

    public String getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(String isCompleted) {
        this.isCompleted = isCompleted;
    }
}
