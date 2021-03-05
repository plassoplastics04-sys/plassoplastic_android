package com.ripenapp.plasso.modelClass.gstVerify.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GSTResponseInfo {
    @SerializedName("ctj")
    private String ctj;
    @SerializedName("pradr")
    private GSTResponsePradr pradr;
    @SerializedName("tradeNam")
    private String tradeNam;
    @SerializedName("lgnm")
    private String lgnm;
    @SerializedName("cxdt")
    private String cxdt;
    @SerializedName("ctb")
    private String ctb;
    @SerializedName("rgdt")
    private String rgdt;
    @SerializedName("adadr")
    private List<GSTResponseAdadr> adadr;
    @SerializedName("dty")
    private String dty;
    @SerializedName("lstupdt")
    private String lstupdt;
    @SerializedName("nba")
    private List<String> nba;
    @SerializedName("stjCd")
    private String stjCd;
    @SerializedName("stj")
    private String stj;
    @SerializedName("gstin")
    private String gstin;
    @SerializedName("ctjCd")
    private String ctjCd;
    @SerializedName("sts")
    private String sts;
    @SerializedName("panNo")
    private String panNo;

    public String getCtj() {
        return ctj;
    }

    public void setCtj(String ctj) {
        this.ctj = ctj;
    }

    public GSTResponsePradr getPradr() {
        return pradr;
    }

    public void setPradr(GSTResponsePradr pradr) {
        this.pradr = pradr;
    }

    public String getTradeNam() {
        return tradeNam;
    }

    public void setTradeNam(String tradeNam) {
        this.tradeNam = tradeNam;
    }

    public String getLgnm() {
        return lgnm;
    }

    public void setLgnm(String lgnm) {
        this.lgnm = lgnm;
    }

    public String getCxdt() {
        return cxdt;
    }

    public void setCxdt(String cxdt) {
        this.cxdt = cxdt;
    }

    public String getCtb() {
        return ctb;
    }

    public void setCtb(String ctb) {
        this.ctb = ctb;
    }

    public String getRgdt() {
        return rgdt;
    }

    public void setRgdt(String rgdt) {
        this.rgdt = rgdt;
    }

    public List<GSTResponseAdadr> getAdadr() {
        return adadr;
    }

    public void setAdadr(List<GSTResponseAdadr> adadr) {
        this.adadr = adadr;
    }

    public String getDty() {
        return dty;
    }

    public void setDty(String dty) {
        this.dty = dty;
    }

    public String getLstupdt() {
        return lstupdt;
    }

    public void setLstupdt(String lstupdt) {
        this.lstupdt = lstupdt;
    }

    public List<String> getNba() {
        return nba;
    }

    public void setNba(List<String> nba) {
        this.nba = nba;
    }

    public String getStjCd() {
        return stjCd;
    }

    public void setStjCd(String stjCd) {
        this.stjCd = stjCd;
    }

    public String getStj() {
        return stj;
    }

    public void setStj(String stj) {
        this.stj = stj;
    }

    public String getGstin() {
        return gstin;
    }

    public void setGstin(String gstin) {
        this.gstin = gstin;
    }

    public String getCtjCd() {
        return ctjCd;
    }

    public void setCtjCd(String ctjCd) {
        this.ctjCd = ctjCd;
    }

    public String getSts() {
        return sts;
    }

    public void setSts(String sts) {
        this.sts = sts;
    }

    public String getPanNo() {
        return panNo;
    }

    public void setPanNo(String panNo) {
        this.panNo = panNo;
    }
}
