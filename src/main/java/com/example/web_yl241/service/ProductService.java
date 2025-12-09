package com.example.web_yl241.service;


import com.example.web_yl241.Dao.ProductDao;
import com.example.web_yl241.bean.Page;
import com.example.web_yl241.bean.Product;

import java.util.List;

public class ProductService {
    ProductDao pd;
    public ProductService() {
        pd=new ProductDao();
    }

    //1查找全部产品
    public List<Product> AllProduct(){
        return pd.AllProduct();
    }

    //2根据名称查找产品
    public List<Product> FindProductByName(Product p) {
        return pd.FindProductByName(p);
    }

    //3按类别名称查询商品
    public List<Product> FindProductByCategory(Product p) {
        return pd.FindProductByCategory(p);
    }

    //4根据生产日期查找产品
    public List<Product> FindProductByPubDate(Product p) {
        return pd.FindProductByPubDate(p);
    }

    //5根据id查找产品
    public List<Product> FindProductByID(Product p){
        return pd.FindProductByID(p);
    }

    //6根据价格查找产品
    public List<Product> FindProductByPrice(Product p) {return pd.FindProductByPrice(p);}

    //添加产品
    public int AddProduct(Product p){
        return pd.AddProduct(p);
    }

    //删除产品
    public int DeleteProductById(Product p) {
        return pd.DeleteProductById(p);
    }

    //修改产品信息
    public int UpdateProductByID(Product p) {
        return pd.UpdateProductByID(p);
    }

    // 分页查询所有产品
    public Page findProductWithPage(int curNum, int pageSize) throws Exception {
        // 1 创建page对象 目的：计算分页参数
        // 统计订单数 select count(*) from orders
        int totalRecords = pd.findtotalRecords();
        Page page = new Page(curNum, pageSize, totalRecords);
        // 2.关联集合select orders.*,user.* from orders,user where user.id=orders.user_id
        // order by orders.user_id limit ?,?
        List<Product> list = pd.AllProduct(page.getStartIndex(), page.getPageSize());
        page.setList(list);
        return page;
    }

    // 按产品名称分页查询产品
    public Page FindProductByNameWithPage(int curNum,int pageSize,Product p)  {
        int totalRecords = pd.findtotalRecordsByName(p);
        Page page = new Page(curNum, pageSize, totalRecords);
        List<Product> list = pd.FindProductByName(p, page.getStartIndex(), page.getPageSize());
        page.setList(list);
        return page;
    }

    // 按类别名称分页查询产品
    public Page FindProductByCategoryWithPage(int curNum,int pageSize,Product p)  {
        int totalRecords = pd.findtotalRecordsByCategory(p);
        Page page = new Page(curNum, pageSize, totalRecords);
        List<Product> list = pd.FindProductByCategory(p, page.getStartIndex(), page.getPageSize());
        page.setList(list);
        return page;
    }

    // 按价格分页查询产品
    public Page FindProductByPriceWithPage(int curNum,int pageSize,Product p)  {
        int totalRecords = pd.findtotalRecordsByPrice(p);
        Page page = new Page(curNum, pageSize, totalRecords);
        List<Product> list = pd.FindProductByPrice(p, page.getStartIndex(), page.getPageSize());
        page.setList(list);
        return page;
    }

    // 按价生产日期页查询产品
    public Page FindProductByMfgWithPage(int curNum,int pageSize,Product p)  {
        int totalRecords = pd.findtotalRecordsByMfg(p);
        Page page = new Page(curNum, pageSize, totalRecords);
        List<Product> list = pd.FindProductByMfg(p, page.getStartIndex(), page.getPageSize());
        page.setList(list);
        return page;
    }


}
