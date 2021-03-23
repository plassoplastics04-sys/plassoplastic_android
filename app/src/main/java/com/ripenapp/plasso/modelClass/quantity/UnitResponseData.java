package com.ripenapp.plasso.modelClass.quantity;

import com.google.gson.annotations.SerializedName;

public class UnitResponseData {
    @SerializedName("id")
    private int id;
    @SerializedName("unit_name")
    private String unit_name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUnit_name() {
        return unit_name;
    }

    public void setUnit_name(String unit_name) {
        this.unit_name = unit_name;
    }
}
