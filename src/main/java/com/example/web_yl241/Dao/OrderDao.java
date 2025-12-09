package com.example.web_yl241.Dao;

import com.example.web_yl241.bean.Order;
import com.example.web_yl241.bean.OrderItem;
import com.example.web_yl241.bean.Product;
import com.example.web_yl241.bean.User;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    // 添加订单
    public int AddOrders(Order o) {
        conn = DBUtil.getConnection();
        int n = 0;
        try {
            // 启动事务
            conn.setAutoCommit(false);
            //1、插入订单数据
            String sql1 = "insert into `order`(id,username,receiverAddress,receiverName,receiverPhone,money) values(?,?,?,?,?,? )";
            ps = conn.prepareStatement(sql1);
            ps.setString(1, o.getId());
            ps.setString(2, o.getUsername());
            ps.setString(3, o.getReceiverAddress());
            ps.setString(4, o.getReceiverName());
            ps.setString(5, o.getReceiverPhone());
            ps.setDouble(6, o.getMoney());
            n = ps.executeUpdate();
            if (n < 1) {
                // 回滚事务
                conn.rollback();
            } else {
                //2、插入订单详情数据(考虑让用户选择结账产品的操作)
                for(OrderItem oItem : o.getOrderItems()) {
                    String sql2 = "insert into orderitem(order_id,product_id,buynum,buyPrice,user_note,staff_note) values(?,?,?,?,?,?)";
                    n = 0;
                    ps = conn.prepareStatement(sql2);
                    ps.setString(1, oItem.getOrder_id());
                    ps.setString(2, oItem.getProduct_id());
                    ps.setInt(3, oItem.getBuynum());
                    ps.setDouble(4, oItem.getBuyprice());
                    ps.setString(5, oItem.getUser_note());
                    ps.setString(6, oItem.getStaff_note());
                    n = ps.executeUpdate();
                    if (n < 1) {
                        conn.rollback();
                        break;
                    }
                    // 若考虑库存，还要对产品的库存量进行修改（或在数据库中通过触发器来实现）
                }
                //3、删除用户购物车的数据(考虑让用户选择结账产品的操作)
                if(n>=1) {
                    String sql = "delete from cart where username=?";
                    // 获得prepareStatement对象
                    ps = conn.prepareStatement(sql);
                    ps.setString(1, o.getUsername());
                    n = ps.executeUpdate();
                    if (n < 1) {
                        conn.rollback();
                    }
                }
            }
            if (n >= 1) {
                // 提交事务
                conn.commit();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 处理支付(paystatus=0未支付,paystatus=1已支付,paystatus=2已发货)
    public int payOrderById(String id) {
        conn = DBUtil.getConnection();
        int n = 0;
        // 1.创建sql
        String sql = "update `order` set paystatus=1 where id=?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 查询订单数
    public int findtotalRecords() {
        conn = DBUtil.getConnection();
        // 1.创建sql
        String sql = "select count(*) as onum from `order`";
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();

            // 循环遍历订单和用户信息
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 查询多条件订单数
    public int findtotalRecordsByManyCondition(Order order) {
        conn = DBUtil.getConnection();
        String id, receiverName, paystatus;
        id=order.getId();
        receiverName=order.getReceiverName();
        paystatus=order.getPaystatus().toString();
        int flag = 0;// 1表示where后面有条件了
        // 1.创建sql
        String sql = "select count(*) as onum from `order` ";

        if (!id.isEmpty()) {
            if (flag == 1) {
                sql = sql + " and `order`.id like '%" + id + "%'";
            } else {
                sql = sql + " where `order`.id like '%" + id + "%'";
                flag = 1;
            }
        }

        if (!receiverName.isEmpty()) {
            if (flag == 1) {
                sql = sql + " and `order`.receiverName like '%" + receiverName + "%'";
            } else {
                sql = sql + " where `order`.receiverName like '%" + receiverName + "%'";
                flag = 1;
            }
        }

        if (!paystatus.isEmpty()) {
            if (!paystatus.equals("3")) {
                if (flag == 1) {
                    sql = sql + " and `order`.paystatus='" + paystatus + "'";
                } else {
                    sql = sql + " where `order`.paystatus='" + paystatus + "'";
                    flag = 1;
                }
            }
        }
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();
            // 循环遍历订单和用户信息
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 分页查询所有订单
    public List<Order> findOrderByWithPage(int startIndex, int pageSize) throws Exception {
        conn = DBUtil.getConnection();
        // 创建订单集合
        List<Order> orders = new ArrayList<Order>();
        // 1.创建sql
        String sql = "select `order`.*,user.* from `order`,user where user.username=`order`.username order by `order`.username  limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, startIndex);
            ps.setInt(2, pageSize);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();
            // 循环遍历订单和用户信息
            while (rs.next()) {
                // 设置订单信息
                Order order = new Order();
                order.setId(rs.getString("order.id"));
                order.setUsername(rs.getString("order.username"));
                order.setMoney(rs.getDouble("order.money"));
                order.setOrdertime(rs.getDate("order.ordertime").toString());
                order.setPaystatus(rs.getInt("order.paystatus"));
                order.setPaytype(rs.getInt("order.paytype"));
                order.setReceiverAddress(rs.getString("order.receiverAddress"));
                order.setReceiverName(rs.getString("order.receiverName"));
                order.setReceiverPhone(rs.getString("order.receiverPhone"));

                User user = new User();
                user.setId(rs.getInt("user.id"));
                user.setUsername(rs.getString("user.username"));
                user.setPassword(rs.getString("user.password"));
                user.setName(rs.getString("user.name"));
                user.setGender(rs.getString("user.gender"));
                user.setEmail(rs.getString("user.email"));
                user.setTelephone(rs.getString("user.telephone"));
                user.setAddress(rs.getString("user.address"));
                user.setPhoto(rs.getString("user.photo"));
                user.setRole_id(rs.getInt("user.role_id"));
                user.setIsvalidate(rs.getInt("user.isvalidate"));
                user.setActiveCode(rs.getString("user.activecode"));
                user.setRegistTime(rs.getString("user.registtime"));
                order.setUser(user);

                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return orders;
    }

    // 多条件分页查询订单
    public List<Order> findOrderWithPageByManyCondition(int startIndex, int pageSize, Order o) {
        conn = DBUtil.getConnection();
        String id, receiverName, paystatus;
        id=o.getId();
        receiverName=o.getReceiverName();
        paystatus=o.getPaystatus().toString();
        // 创建订单集合
        List<Order> orders = new ArrayList<Order>();
        // 1.创建sql
        String sql = "select `order`.*,user.* from `order`,user where user.username=`order`.username";
        if (!id.isEmpty()) {
            sql = sql + " and `order`.id like '%" + id + "%'";
        }
        if (!receiverName.isEmpty()) {
            sql = sql + " and `order`.receiverName like '%" + receiverName + "%'";
        }
        if (!paystatus.isEmpty()) {
            if (!paystatus.equals("3")) {
                sql = sql + " and `order`.paystatus='" + paystatus + "'";
            }
        }
        sql = sql + " order by `order`.username  limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, startIndex);
            ps.setInt(2, pageSize);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();
            // 循环遍历订单和用户信息
            while (rs.next()) {
                // 封装订单信息
                Order order = new Order();
                order.setId(rs.getString("order.id"));
                order.setUsername(rs.getString("order.username"));
                order.setMoney(rs.getDouble("order.money"));
                order.setOrdertime(rs.getDate("order.ordertime").toString());
                order.setPaystatus(rs.getInt("order.paystatus"));
                order.setPaytype(rs.getInt("order.paytype"));
                order.setReceiverAddress(rs.getString("order.receiverAddress"));
                order.setReceiverName(rs.getString("order.receiverName"));
                order.setReceiverPhone(rs.getString("order.receiverPhone"));
                // 封装用户信息
                User user = new User();
                user.setId(rs.getInt("user.id"));
                user.setUsername(rs.getString("user.username"));
                user.setPassword(rs.getString("user.password"));
                user.setName(rs.getString("user.name"));
                user.setGender(rs.getString("user.gender"));
                user.setEmail(rs.getString("user.email"));
                user.setTelephone(rs.getString("user.telephone"));
                user.setAddress(rs.getString("user.address"));
                user.setPhoto(rs.getString("user.photo"));
                user.setRole_id(rs.getInt("user.role_id"));
                user.setIsvalidate(rs.getInt("user.isvalidate"));
                user.setActiveCode(rs.getString("user.activecode"));
                user.setRegistTime(rs.getString("user.registtime"));
                order.setUser(user);
                // 订单信息加入订单列表
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return orders;
    }

    // 根据订单ID查询订单
    public Order findOrderById(String id) {
        conn = DBUtil.getConnection();
        // 创建订单
        Order order = new Order();
        // 1.创建sql
        String sql = "select `order`.*,user.* from `order`,user where user.username=`order`.username and `order`.id=?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();

            // 循环遍历订单和用户信息
            while (rs.next()) {
                order.setId(rs.getString("order.id"));
                order.setUsername(rs.getString("order.username"));
                order.setMoney(rs.getDouble("order.money"));
                order.setOrdertime(rs.getDate("order.ordertime").toString());
                order.setPaystatus(rs.getInt("order.paystatus"));
                order.setPaytype(rs.getInt("order.paytype"));
                order.setReceiverAddress(rs.getString("order.receiverAddress"));
                order.setReceiverName(rs.getString("order.receiverName"));
                order.setReceiverPhone(rs.getString("order.receiverPhone"));

                User user = new User();
                user.setId(rs.getInt("user.id"));
                user.setUsername(rs.getString("user.username"));
                user.setPassword(rs.getString("user.password"));
                user.setName(rs.getString("user.name"));
                user.setGender(rs.getString("user.gender"));
                user.setEmail(rs.getString("user.email"));
                user.setTelephone(rs.getString("user.telephone"));
                user.setAddress(rs.getString("user.address"));
                user.setPhoto(rs.getString("user.photo"));
                user.setRole_id(rs.getInt("user.role_id"));
                user.setIsvalidate(rs.getInt("user.isvalidate"));
                user.setActiveCode(rs.getString("user.activecode"));
                user.setRegistTime(rs.getString("user.registtime"));
                order.setUser(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return order;
    }


    // 处理发货(paystatus=0未支付,paystatus=1已支付,paystatus=2已发货)
    public int shipOrderById(String id) {
        conn = DBUtil.getConnection();
        int n = 0;
        // 1.创建sql
        String sql = "update `order` set paystatus=2 where id=?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 删除订单
    public int delOrderById(String id) {
        conn = DBUtil.getConnection();
        int n = 0;
        try {
            // 开启事务，关闭事务自动提交
            conn.setAutoCommit(false);
            // 根据订单ID删除订单明细
            String sql = "delete from orderitem where order_id=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            n = ps.executeUpdate();
            if (n > 0) {
                // 根据订单ID删除订单记录
                sql = "delete from `order` where id=?";
                ps = conn.prepareStatement(sql);
                ps.setString(1, id);
                n = ps.executeUpdate();
            }
            if (n > 0) {
                conn.commit();// 提交
            }else {
                conn.rollback();;// 回滚
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 查询消费总额前10名的会员消费额
    public List<Order> findUserTotalPay() throws Exception {
        conn = DBUtil.getConnection();
        // 创建订单集合
        List<Order> orders = new ArrayList<Order>();
        // 1.创建sql
        String sql = "select username,sum(money) t_money from `order` where paystatus>0 group by username order by t_money desc limit 10";
        try {
            ps = conn.prepareStatement(sql);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();
            // 循环遍历订单和用户信息
            while (rs.next()) {
                // 设置订单信息
                Order order = new Order();
                order.setUsername(rs.getString("username"));
                order.setMoney(rs.getDouble("t_money"));
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return orders;
    }

    // 查询各产品类别的销售额
    public List<Product> findCategoryTotalSell() throws Exception {
        conn = DBUtil.getConnection();
        // 创建订单集合
        List<Product> products = new ArrayList<Product>();
        // 1.创建sql
        String sql = "select categoryname,sum(price*buynum) t_money from  product_details inner join orderitem on product_details.id=orderitem.product_id inner join `order` on `order`.id=orderitem.order_id"
                + " where paystatus>0 group by categoryname";
        try {
            ps = conn.prepareStatement(sql);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();
            // 循环遍历订单和用户信息
            while (rs.next()) {
                // 设置订单信息
                Product p = new Product();
                p.setPrice(rs.getDouble("t_money"));
                p.getCategory().setName(rs.getString("categoryname"));
                products.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return products;
    }

    // 查询近5年的销售额
    public List<Order> findYearTotalPay() throws Exception {
        conn = DBUtil.getConnection();
        // 创建订单集合
        List<Order> orders = new ArrayList<Order>();
        // 1.创建sql
        String sql = "select year(ordertime) y,sum(money) m from `order`" + " where paystatus>0"
                + " group by year(ordertime) order by y limit 5;";
        try {
            ps = conn.prepareStatement(sql);
            // 执行SQL语句，返回记录集
            rs = ps.executeQuery();
            // 循环遍历订单和用户信息
            while (rs.next()) {
                // 设置订单信息
                Order order = new Order();
                order.setMoney(rs.getDouble("m"));
                order.setOrdertime(rs.getString("y")+"-1-1");
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return orders;
    }
}
