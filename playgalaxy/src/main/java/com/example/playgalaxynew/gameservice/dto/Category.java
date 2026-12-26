package com.example.playgalaxynew.gameservice.dto;

public class Category {
    int cat_id;
    String cat_name;
    String desc;

    public Category(int cat_id, String cat_name, String desc) {
        this.cat_id = cat_id;
        this.cat_name = cat_name;
        this.desc = desc;
    }

    public int getCat_id() {
        return cat_id;
    }

    public void setCat_id(int cat_id) {
        this.cat_id = cat_id;
    }

    public String getCat_name() {
        return cat_name;
    }

    public void setCat_name(String cat_name) {
        this.cat_name = cat_name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

}
