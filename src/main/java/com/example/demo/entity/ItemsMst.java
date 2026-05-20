package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name = "itemMst_target")
public class ItemsMst {
    @Id
    @Column(name = "itemCd")
    private String itemCd;

     @Column(name = "itemName")
    private String itemName;

      @Column(name = "ShortName")
    private String ShortName;

      @Column(name = "PharmacpNm")
    private String PharmacpNm;

     @Column(name = "ItemTpCd")
    private String ItemTpCd;

     @Column(name = "ItSubTpCd")
    private String ItSubTpCd;

     @Column(name = "UomCd")
    private String UomCd;

    


    public String getItemCd() {
        return itemCd;
    }


    public void setItemCd(String itemCd) {
        this.itemCd = itemCd;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemname){
        this.itemName = itemname;
    }

    public String getShortName() {
        return ShortName;
    }

    public void setShortName(String shortName) {
        this.ShortName = shortName;
    }

    public String getPharmacpNm() {
        return PharmacpNm;
    }

    public void setPharmacpNm(String pharmacpNm) {
        this.PharmacpNm = pharmacpNm;
    }

    public String getItemTpCd() {
        return ItemTpCd;
    }

    public void setItemTpCd(String itemTpCd) {
        this.ItemTpCd = itemTpCd;
    }


    public String getItSubTpCd() {
        return ItSubTpCd;
    }

    public void setItSubTpCd(String itSubTpCd) {
        this.ItSubTpCd = itSubTpCd;
    }

    public String getUomCd() {
        return UomCd;
    }

    public void setUomCd(String uomCd) {
        this.UomCd = uomCd;
    }

    


}
