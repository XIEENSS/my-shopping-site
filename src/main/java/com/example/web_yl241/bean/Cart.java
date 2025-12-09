package com.example.web_yl241.bean;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Cart {
    private String cid; // id
    private String username; //会员id
    private String pid; // 商品id
    private int amount; // 数量
    private Date updatetime; // 最近更新时间
    private int is_select;//状态，用于表示在购物车中是否要结算,0不结算、1结算
    private double tprice; // 单个产品购物价格小计
    private Product product;//该条购物记录对应的商品详情

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(String updatetime) {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(updatetime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.updatetime = d;
    }

    public int getIs_select() {
        return is_select;
    }

    public void setIs_select(int is_select) {
        this.is_select = is_select;
    }

    public double getTprice() {
        return tprice;
    }

    public void setTprice(double tprice) {
        this.tprice = tprice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Cart() {
    }

    public Cart(String cid, String username, String pid, int amount, String updatetime, int is_select, double tprice, Product product) {
        this.cid = cid;
        this.username = username;
        this.pid = pid;
        this.amount = amount;
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(updatetime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.updatetime = d;
        this.is_select = is_select;
        this.tprice = tprice;
        this.product = product;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cid='" + cid + '\'' +
                ", username='" + username + '\'' +
                ", pid='" + pid + '\'' +
                ", amount=" + amount +
                ", updatetime=" + updatetime +
                ", is_select=" + is_select +
                ", tprice=" + tprice +
                ", product=" + product +
                '}';
    }
}
