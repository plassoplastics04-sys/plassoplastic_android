package com.ripenapp.plasso.modelClass.gstVerify.response;

import com.google.gson.annotations.SerializedName;

public class GSTResponseAddr {
    @SerializedName("lg")
    private String lg;
    @SerializedName("bnm")
    private String bnm;
    @SerializedName("stcd")
    private String stcd;
    @SerializedName("flno")
    private String flno;
    @SerializedName("pncd")
    private String pncd;
    @SerializedName("city")
    private String city;
    @SerializedName("lt")
    private String lt;
    @SerializedName("dst")
    private String dst;
    @SerializedName("st")
    private String st;
    @SerializedName("bno")
    private String bno;
    @SerializedName("loc")
    private String loc;

    public String getLg() {
        return lg;
    }

    public void setLg(String lg) {
        this.lg = lg;
    }

    public String getBnm() {
        return bnm;
    }

    public void setBnm(String bnm) {
        this.bnm = bnm;
    }

    public String getStcd() {
        return stcd;
    }

    public void setStcd(String stcd) {
        this.stcd = stcd;
    }

    public String getFlno() {
        return flno;
    }

    public void setFlno(String flno) {
        this.flno = flno;
    }

    public String getPncd() {
        return pncd;
    }

    public void setPncd(String pncd) {
        this.pncd = pncd;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getLt() {
        return lt;
    }

    public void setLt(String lt) {
        this.lt = lt;
    }

    public String getDst() {
        return dst;
    }

    public void setDst(String dst) {
        this.dst = dst;
    }

    public String getSt() {
        return st;
    }

    public void setSt(String st) {
        this.st = st;
    }

    public String getBno() {
        return bno;
    }

    public void setBno(String bno) {
        this.bno = bno;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }
}
