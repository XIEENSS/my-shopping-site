package com.example.web_yl241.bean;

public class OrderItem {
    private String order_id;
    private String product_id;
    private Integer buynum;
    private Double buyprice;
    private String user_note;
    private String staff_note;
    private Order order;
    private Product p;

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public Integer getBuynum() {
        return buynum;
    }

    public void setBuynum(Integer buynum) {
        this.buynum = buynum;
    }

    public Double getBuyprice() {
        return buyprice;
    }

    public void setBuyprice(Double buyprice) {
        this.buyprice = buyprice;
    }

    public String getUser_note() {
        return user_note;
    }

    public void setUser_note(String user_note) {
        this.user_note = user_note;
    }

    public String getStaff_note() {
        return staff_note;
    }

    public void setStaff_note(String staff_note) {
        this.staff_note = staff_note;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getP() {
        return p;
    }

    public void setP(Product p) {
        this.p = p;
    }

    public OrderItem() {
    }

    public OrderItem(String order_id, String product_id, Integer buynum, Double buyprice, String user_note, String staff_note, Order order, Product p) {
        this.order_id = order_id;
        this.product_id = product_id;
        this.buynum = buynum;
        this.buyprice = buyprice;
        this.user_note = user_note;
        this.staff_note = staff_note;
        this.order = order;
        this.p = p;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "order_id='" + order_id + '\'' +
                ", product_id='" + product_id + '\'' +
                ", buynum=" + buynum +
                ", buyprice=" + buyprice +
                ", user_note='" + user_note + '\'' +
                ", staff_note='" + staff_note + '\'' +
                ", order=" + order +
                ", p=" + p +
                '}';
    }
}
