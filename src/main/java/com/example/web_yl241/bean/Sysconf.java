package com.example.web_yl241.bean;

public class Sysconf {
    private int id; // id
    private String itemname; // 项目名称
    private String itemvalue; // 项目取值
    private String notes; // 备注

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemname() {
        return itemname;
    }

    public void setItemname(String itemname) {
        this.itemname = itemname;
    }

    public String getItemvalue() {
        return itemvalue;
    }

    public void setItemvalue(String itemvalue) {
        this.itemvalue = itemvalue;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Sysconf() {
    }

    public Sysconf(int id, String itemname, String itemvalue, String notes) {
        this.id = id;
        this.itemname = itemname;
        this.itemvalue = itemvalue;
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Sysconf{" +
                "id=" + id +
                ", itemname='" + itemname + '\'' +
                ", itemvalue='" + itemvalue + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
