package com.ripenapp.plasso.modelClass.gstVerify.response;

import com.google.gson.annotations.SerializedName;

public class GSTResponsePradr {
    @SerializedName("ntr")
    private String ntr;
    @SerializedName("addr")
    private GSTResponseAddr addr;

    public String getNtr() {
        return ntr;
    }

    public void setNtr(String ntr) {
        this.ntr = ntr;
    }

    public GSTResponseAddr getAddr() {
        return addr;
    }

    public void setAddr(GSTResponseAddr addr) {
        this.addr = addr;
    }
}
