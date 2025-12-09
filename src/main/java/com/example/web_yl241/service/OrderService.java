package com.example.web_yl241.service;


import com.example.web_yl241.Dao.OrderDao;
import com.example.web_yl241.Dao.OrderItemDao;
import com.example.web_yl241.bean.Order;
import com.example.web_yl241.bean.OrderItem;
import com.example.web_yl241.bean.Page;
import com.example.web_yl241.bean.Product;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    OrderDao orderdao;
    OrderItemDao orderItemDao;

    public OrderService() {
        orderdao = new OrderDao();
        orderItemDao=new OrderItemDao();
    }

    // 添加订单
    public int AddOrders(Order o) {
        return orderdao.AddOrders(o);
    }

    // 处理支付
    public int payOrderById(String id) {
        return orderdao.payOrderById(id);
    }

    // 处理发货
    public int shipOrderById(String id) {
        return orderdao.shipOrderById(id);
    }

    // 根据id删除订单 管理员删除订单
    public int delOrderById(String id) {
        return orderdao.delOrderById(id);
    }

    // 根据订单ID查询订单——显示订单明细
    public Order findOrderById(String id) {
        Order order = null;
        try {
            //根据订单ID查找订单
            order = orderdao.findOrderById(id);
            //根据订单查询订单明细
            List<OrderItem> items = new ArrayList<OrderItem>();
            items=orderItemDao.findOrderItemByOrder(order);
            order.setOrderItems(items);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return order;
    }

    // 分页查询所有订单
    public Page findOrderByWithPage(int curNum, int pageSize) throws Exception {
        // 1 创建page对象 目的：计算分页参数
        // 统计订单数 select count(*) from orders
        int totalRecords = orderdao.findtotalRecords();
        Page page = new Page(curNum, pageSize, totalRecords);
        // 2.关联集合select orders.*,user.* from orders,user where user.id=orders.user_id
        // order by orders.user_id limit ?,?
        List<Order> list = orderdao.findOrderByWithPage(page.getStartIndex(), page.getPageSize());
        page.setList(list);
        // 3.关联url
        page.setUrl("FindOrdersServlet");
        return page;
    }

    // 多条件分页查询订单
    public Page findOrderWithPageByManyCondition(int curNum,int pageSize, Order order) {
        //1.统计订单数
        int totalRecords = orderdao.findtotalRecordsByManyCondition(order);
        //2.创建page对象 目的：计算分页参数
        Page page = new Page(curNum, pageSize, totalRecords);
        //3.关联集合
        List<Order> list = orderdao.findOrderWithPageByManyCondition(page.getStartIndex(), page.getPageSize(), order);
        page.setList(list);
        //4.关联url
        page.setUrl("admin/findorders");
        return page;
    }

    // 查询各用户消费总额
    public List<Order> findUserTotalPay() throws Exception {
        return orderdao.findUserTotalPay();
    }

    // 查询各产品类别的销售额
    public List<Product> findCategoryTotalSell() throws Exception {
        return orderdao.findCategoryTotalSell();
    }

    // 查询各年份的销售额
    public List<Order> findYearTotalPay() throws Exception {
        return orderdao.findYearTotalPay();
    }


}
