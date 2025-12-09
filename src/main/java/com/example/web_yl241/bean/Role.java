package com.example.web_yl241.bean;

public class Role {
    private int id; // 角色编号
    private String rolename; // 角色名
    private String desc; // 描述

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRolename() {
        return rolename;
    }

    public void setRolename(String rolename) {
        this.rolename = rolename;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Role() {
    }

    public Role(int id, String rolename, String desc) {
        this.id = id;
        this.rolename = rolename;
        this.desc = desc;
    }

    @Override
    public String toString() {
        return "Role{" +
                "id=" + id +
                ", rolename='" + rolename + '\'' +
                ", desc='" + desc + '\'' +
                '}';
    }
}
