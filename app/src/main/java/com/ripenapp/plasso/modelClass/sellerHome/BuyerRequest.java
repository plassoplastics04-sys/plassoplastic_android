package com.ripenapp.plasso.modelClass.sellerHome;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class BuyerRequest {
    @SerializedName("current_page")
    int currentPage;
    @SerializedName("data")
    ArrayList<BuyerRequestData> buyerRequestDataList;
    @SerializedName("first_page_url")
    String first_page_url;
    @SerializedName("from")
    Integer from;
    @SerializedName("last_page")
    Integer last_page;
    @SerializedName("last_page_url")
    String last_page_url;
    @SerializedName("next_page_url")
    private Integer next_page_url;
    @SerializedName("path")
    String path;
    @SerializedName("per_page")
    Integer per_page;
    @SerializedName("prev_page_url")
    String prev_page_url;
    @SerializedName("to")
    private Integer to;
    @SerializedName("total")
    private Integer total;

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public ArrayList<BuyerRequestData> getBuyerRequestDataList() {
        return buyerRequestDataList;
    }

    public void setBuyerRequestDataList(ArrayList<BuyerRequestData> buyerRequestDataList) {
        this.buyerRequestDataList = buyerRequestDataList;
    }

    public String getFirst_page_url() {
        return first_page_url;
    }

    public void setFirst_page_url(String first_page_url) {
        this.first_page_url = first_page_url;
    }

    public Integer getFrom() {
        return from;
    }

    public void setFrom(Integer from) {
        this.from = from;
    }

    public Integer getLast_page() {
        return last_page;
    }

    public void setLast_page(Integer last_page) {
        this.last_page = last_page;
    }

    public String getLast_page_url() {
        return last_page_url;
    }

    public void setLast_page_url(String last_page_url) {
        this.last_page_url = last_page_url;
    }

    public Integer getNext_page_url() {
        return next_page_url;
    }

    public void setNext_page_url(Integer next_page_url) {
        this.next_page_url = next_page_url;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Integer getPer_page() {
        return per_page;
    }

    public void setPer_page(Integer per_page) {
        this.per_page = per_page;
    }

    public String getPrev_page_url() {
        return prev_page_url;
    }

    public void setPrev_page_url(String prev_page_url) {
        this.prev_page_url = prev_page_url;
    }

    public Integer getTo() {
        return to;
    }

    public void setTo(Integer to) {
        this.to = to;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }
}
