package com.example.web_yl241.bean;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Product {
    private String id; // 商品编号
    private String name; // 名称
    private double price; // 价格
    private int stock; // 数量
    private String cover; // 封面图片路径
    private String image1; // 明细图片路径
    private String image2; // 明细图片路径
    private String description; // 描述
    private Date mfg; // 生产日期
    private int category_id; // 分类
    private String qrpicture; // 二维码图片路径
    private Category category=new Category();   //所属类型,要new创建product对象时才会实例化一个产品类别类

    private Boolean isscroll; //滚动条
    private Boolean ishot;  //热销
    private Boolean isnew;  //新品

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getImage1() {
        return image1;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getMfg() {
        return mfg;
    }

    public void setMfg(String mfg) {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(mfg);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.mfg = d;
    }

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }

    public String getQrpicture() {
        return qrpicture;
    }

    public void setQrpicture(String qrpicture) {
        this.qrpicture = qrpicture;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Boolean getIsscroll() {
        return isscroll;
    }

    public void setIsscroll(Boolean isscroll) {
        this.isscroll = isscroll;
    }

    public Boolean getIshot() {
        return ishot;
    }

    public void setIshot(Boolean ishot) {
        this.ishot = ishot;
    }

    public Boolean getIsnew() {
        return isnew;
    }

    public void setIsnew(Boolean isnew) {
        this.isnew = isnew;
    }

    public Product() {
    }

    public Product(String id, String name, double price, int stock, String cover, String image1, String image2, String description, String mfg, int category_id, String qrpicture) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.cover = cover;
        this.image1 = image1;
        this.image2 = image2;
        this.description = description;
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Date d = new Date();
        try {
            d = fmt.parse(mfg);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        this.mfg = d;
        this.category_id = category_id;
        this.qrpicture = qrpicture;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", cover='" + cover + '\'' +
                ", image1='" + image1 + '\'' +
                ", image2='" + image2 + '\'' +
                ", description='" + description + '\'' +
                ", mfg=" + mfg +
                ", category_id=" + category_id +
                ", qrpicture='" + qrpicture + '\'' +
                '}';
    }
}
