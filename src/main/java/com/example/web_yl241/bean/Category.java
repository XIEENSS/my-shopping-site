package com.example.web_yl241.bean;

public class Category {
    private int id; // 编号
    private String name; // 名称

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Category() {
        super();
        // TODO Auto-generated constructor stub
    }
    public Category(int id, String name) {
        super();
        this.id = id;
        this.name = name;
    }
    @Override
    public String toString() {
        return "Category [id=" + id + ", name=" + name + "]";
    }
}
