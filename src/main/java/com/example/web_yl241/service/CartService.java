package com.example.web_yl241.service;


import com.example.web_yl241.Dao.CartDao;
import com.example.web_yl241.bean.Cart;
import com.example.web_yl241.bean.User;

import java.util.List;

public class CartService {
    CartDao cartDao;
    public CartService() {
        super();
        cartDao=new CartDao();
    }

    //    向购物车添加产品
    public int AddCart(Cart c) {
        return cartDao.AddCart(c);
    }

    // 查询用户购物车中的商品详情
    public List<Cart> FindCartByUser(User u){
        return cartDao.FindCartByUser(u);
    }

    // 移除用户购物车中的一种产品
    public int delCart(Cart c) {
        return cartDao.delCart(c);
    }

    // 修改用户购物车中的一种产品的数量
    public int updateCart(Cart c) {
        return cartDao.updateCart(c);
    }
}
