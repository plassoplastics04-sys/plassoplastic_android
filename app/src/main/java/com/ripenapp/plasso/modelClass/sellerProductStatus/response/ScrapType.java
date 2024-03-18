
package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import com.google.gson.annotations.SerializedName;
public class ScrapType {

    @SerializedName("id")
    private Long id;
    @SerializedName("scrap_type_name")
    private String scrapTypeName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScrapTypeName() {
        return scrapTypeName;
    }

    public void setScrapTypeName(String scrapTypeName) {
        this.scrapTypeName = scrapTypeName;
    }

}
