package com.example.web_yl241.Dao;


import com.example.web_yl241.bean.Cart;
import com.example.web_yl241.bean.Product;
import com.example.web_yl241.bean.User;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartDao {
    Connection conn = null; // 连接对象
    PreparedStatement ps = null; // 预编译，SQL执行对象
    ResultSet rs = null; // 结果集
    List<Cart> result = new ArrayList<>(); // 封装结果集的列表
    Cart cart = null;

    // 查找购物车中的物品:根据用户名与产品ID查找
    public Cart FineProductInCart(Cart c) {
        Cart rcart=new Cart();
        try {
            // 获得数据的连接
            conn = DBUtil.getConnection();
            // 发送SQL语句
            String sql = "select * from cart where username=? and pid=?";
            // 获得prepareStatement对象
            ps = conn.prepareStatement(sql);
            ps.setString(1, c.getUsername());
            ps.setString(2, c.getPid());
            rs=ps.executeQuery();
            while(rs.next()) {
                rcart.setCid(rs.getString("cid"));
                rcart.setUsername(rs.getString("username"));
                rcart.setPid(rs.getString("pid"));
                rcart.setAmount(rs.getInt("amount"));
                rcart.setUpdatetime(rs.getString("updatetime"));
                rcart.setIs_select(rs.getInt("is_select"));
            }
        }catch (Exception e) {
            e.printStackTrace();
            try {
                throw new SQLException("MySql访问异常 ");
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return rcart;
    }

    // 添加购物车：每一个用户的每种产品在购物车中只有一条记录
    public int AddCart(Cart c) {
        int num = 0;
        Cart cart=new Cart();
        cart=this.FineProductInCart(c);
        if(cart.getCid()==null) {
            try {
                // 获得数据的连接
                conn = DBUtil.getConnection();
                // 发送SQL语句
                String sql = "insert into cart(cid,username,pid,amount) values(?,?,?,?)";
                // 获得prepareStatement对象
                ps = conn.prepareStatement(sql);
                ps.setString(1, c.getCid());
                ps.setString(2, c.getUsername());
                ps.setString(3, c.getPid());
                ps.setInt(4, c.getAmount());
                num = ps.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    throw new SQLException("MySql访问异常 ");
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            } finally {
                DBUtil.close(rs, ps, conn);
            }
            return num;
        }else {
            try {
                // 获得数据的连接
                conn = DBUtil.getConnection();
                // 发送SQL语句
                String sql = "update cart set amount=amount+? where username=? and pid=?";
                // 获得prepareStatement对象
                ps = conn.prepareStatement(sql);
                ps.setInt(1, c.getAmount());
                ps.setString(2, c.getUsername());
                ps.setString(3, c.getPid());
                num = ps.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    throw new SQLException("MySql访问异常 ");
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            } finally {
                DBUtil.close(rs, ps, conn);
            }
            return num;
        }
    }

    // 查询用户购物车中的商品详情
    public List<Cart> FindCartByUser(User u) {
        List<Cart> rcart = new ArrayList<Cart>();
        try {
            // 获得数据的连接
            conn = DBUtil.getConnection();
            // 发送SQL语句
            String sql = "select * from v_cart_product where username=? order by updatetime desc";
            // 获得prepareStatement对象
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            rs = ps.executeQuery();
            rcart.clear();
            while (rs.next()) {
                Cart cart = new Cart();
                Product p = new Product();
                cart.setCid(rs.getString("cid"));
                cart.setUsername(rs.getString("username"));
                cart.setPid(rs.getString("pid"));
                cart.setAmount(rs.getInt("amount"));
                cart.setUpdatetime(rs.getString("updatetime"));
                cart.setIs_select(rs.getInt("is_select"));
                cart.setTprice(rs.getDouble("tprice"));
                p.setCover(rs.getString("cover"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                cart.setProduct(p);
                rcart.add(cart);
            }
        } catch (Exception e) {
            e.printStackTrace();
            try {
                throw new SQLException("MySql访问异常 ");
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return rcart;
    }

    // 移除用户购物车中的一种产品
    public int delCart(Cart c) {
        int num = 0;
        try {
            // 获得数据的连接
            conn = DBUtil.getConnection();
            // 发送SQL语句
            String sql = "delete from cart where cid=?";
            // 获得prepareStatement对象
            ps = conn.prepareStatement(sql);
            ps.setString(1, c.getCid());
            num = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                throw new SQLException("MySql访问异常 ");
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return num;
    }

    // 修改用户购物车中的一种产品的数量
    public int updateCart(Cart c) {
        int num = 0;
        try {
            // 获得数据的连接
            conn = DBUtil.getConnection();
            // 发送SQL语句
            String sql = "update cart set amount=? where cid=?";
            // 获得prepareStatement对象
            ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getAmount());
            ps.setString(2, c.getCid());
            num = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                throw new SQLException("MySql访问异常 ");
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return num;
    }
}
