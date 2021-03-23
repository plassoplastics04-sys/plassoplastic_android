package com.ripenapp.plasso.modelClass.orderStatusRequest.response;

import com.google.gson.annotations.SerializedName;

public class QuantityUnitResponse {
    @SerializedName("id")
    private String id;
    @SerializedName("unit_name")
    private String unit_name;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUnit_name() {
        return unit_name;
    }

    public void setUnit_name(String unit_name) {
        this.unit_name = unit_name;
    }
}
