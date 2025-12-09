package com.example.web_yl241.Dao;


import com.example.web_yl241.bean.Order;
import com.example.web_yl241.bean.OrderItem;
import com.example.web_yl241.bean.Product;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDao {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    // 根据订单查找订单明细项.并将订单项中商品查找到。
    public List<OrderItem> findOrderItemByOrder(Order order) throws SQLException {
//        System.out.println("order:"+order.toString());
        String sql = "select * from orderItem,Product where product.id=orderItem.product_id and order_id=?";
        List<OrderItem> items = new ArrayList<OrderItem>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, order.getId());
            rs = ps.executeQuery();
            while (rs.next()) {
                //封装订单明细
                OrderItem item = new OrderItem();
                item.setOrder_id(rs.getString("order_id"));
                item.setProduct_id(rs.getString("product_id"));
                item.setBuynum(rs.getInt("buynum"));
                item.setBuyprice(rs.getDouble("buyprice"));
                item.setUser_note(rs.getString("user_note"));
                item.setStaff_note(rs.getString("staff_note"));
                //封装产品信息
                Product p = new Product();
                p.setCategory_id(rs.getInt("category_id"));
                p.setId(rs.getString("id"));
                p.setDescription(rs.getString("description"));
                p.setCover(rs.getString("cover"));
                p.setName(rs.getString("name"));
                p.setStock(rs.getInt("stock"));
                p.setPrice(rs.getDouble("price"));
                item.setP(p);
                //设置订单信息
                item.setOrder(order);
                //订单明细加入订单明细列表
                items.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return items;
    }
}
