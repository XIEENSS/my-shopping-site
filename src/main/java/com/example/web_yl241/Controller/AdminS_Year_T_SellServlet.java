package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Order;
import com.example.web_yl241.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;

@WebServlet(name = "AdminS_Year_T_SellServlet", value = "/admin/yearsellservlet")
public class AdminS_Year_T_SellServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 创建Service层对象
        OrderService service = new OrderService();
        // 调用Service层对象的findAllOrder()方法查询订单列表
        List<Order> orders = null;
        try {
            orders = service.findYearTotalPay();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        int flag = 0;
        Calendar c = Calendar.getInstance();
        String x = "", y = "";
        for (Order order : orders) {
            c.setTime(order.getOrdertime());
            int year = c.get(Calendar.YEAR);
            if (flag == 0) {
                x = "'" + year + "'";
                y = "" + order.getMoney();
                flag = 1;
            } else {
                x = x + ",'" + year + "'";
                y = y + "," + order.getMoney();
            }
        }
        // 将查询到的订单信息添加到request作用域
        request.setAttribute("xAxis", x);
        request.setAttribute("yAxis", y);
        // 将请求转发
        request.getRequestDispatcher("/web/admin/s_year_t_sell.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
