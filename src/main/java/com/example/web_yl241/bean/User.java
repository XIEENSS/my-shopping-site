package com.example.web_yl241.bean;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class User {
    private int id; // 用户编号
    private String username; // 用户名
    private String password; // 用户密码
    private String name; // 用户姓名
    private String gender; // 用户性别
    private String email; // 用户邮箱
    private String telephone; // 用户联系电话
    private String address; // 地址
    private String photo; // 头像
    private int role_id; // 用户角色id
    private int isvalidate; // 是否有效
    private String activeCode; // 激活码
    private Date registTime;// 注册时间
    private Role role=new Role(); // 用户角色，声明时要实例化

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public int getRole_id() {
        return role_id;
    }

    public void setRole_id(int role_id) {
        this.role_id = role_id;
    }

    public int getIsvalidate() {
        return isvalidate;
    }

    public void setIsvalidate(int isvalidate) {
        this.isvalidate = isvalidate;
    }

    public String getActiveCode() {
        return activeCode;
    }

    public void setActiveCode(String activeCode) {
        this.activeCode = activeCode;
    }

    public Date getRegistTime() {
        return registTime;
    }

    public void setRegistTime(String registTime) {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(registTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.registTime = d;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public User() {
    }

    public User(int id, String username, String password, String name, String gender, String email, String telephone, String address, String photo, int role_id, int isvalidate, String activeCode, String registTime, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.telephone = telephone;
        this.address = address;
        this.photo = photo;
        this.role_id = role_id;
        this.isvalidate = isvalidate;
        this.activeCode = activeCode;
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(registTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.registTime = d;
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", address='" + address + '\'' +
                ", photo='" + photo + '\'' +
                ", role_id=" + role_id +
                ", isvalidate=" + isvalidate +
                ", activeCode='" + activeCode + '\'' +
                ", registTime=" + registTime +
                '}';
    }
}
