
package com.ripenapp.plasso.modelClass.sellerProductStatus.response;

import com.google.gson.annotations.SerializedName;

public class ScrapTypeColor {

    @SerializedName("color_name")
    private String colorName;
    @SerializedName("id")
    private Long id;

    public String getColorName() {
        return colorName;
    }

    public void setColorName(String colorName) {
        this.colorName = colorName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
