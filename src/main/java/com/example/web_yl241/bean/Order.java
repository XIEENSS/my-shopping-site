package com.example.web_yl241.bean;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private String id;
    private Double money;
    private String receiverAddress;
    private String receiverName;
    private String receiverPhone;
    private Integer paystatus;
    private Integer paytype;
    private Date ordertime;
    private String username; // 订单所属用户
    private User user = new User();//一对一
    private List<OrderItem> orderItems = new ArrayList<OrderItem>();//一对多

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Double getMoney() {
        return money;
    }

    public void setMoney(Double money) {
        this.money = money;
    }

    public String getReceiverAddress() {
        return receiverAddress;
    }

    public void setReceiverAddress(String receiverAddress) {
        this.receiverAddress = receiverAddress;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public Integer getPaystatus() {
        return paystatus;
    }

    public void setPaystatus(Integer paystatus) {
        this.paystatus = paystatus;
    }

    public Integer getPaytype() {
        return paytype;
    }

    public void setPaytype(Integer paytype) {
        this.paytype = paytype;
    }

    public Date getOrdertime() {
        return ordertime;
    }

    public void setOrdertime(String ordertime) {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(ordertime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.ordertime = d;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public Order() {
    }

    public Order(String id, Double money, String receiverAddress, String receiverName, String receiverPhone, Integer paystatus, Integer paytype, String ordertime, String username, User user, List<OrderItem> orderItems) {
        this.id = id;
        this.money = money;
        this.receiverAddress = receiverAddress;
        this.receiverName = receiverName;
        this.receiverPhone = receiverPhone;
        this.paystatus = paystatus;
        this.paytype = paytype;
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(ordertime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.ordertime = d;
        this.username = username;
        this.user = user;
        this.orderItems = orderItems;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", money=" + money +
                ", receiverAddress='" + receiverAddress + '\'' +
                ", receiverName='" + receiverName + '\'' +
                ", receiverPhone='" + receiverPhone + '\'' +
                ", paystate=" + paystatus +
                ", paytype=" + paytype +
                ", ordertime=" + ordertime +
                ", username='" + username + '\'' +
                ", user=" + user +
                ", orderItems=" + orderItems +
                '}';
    }
}
