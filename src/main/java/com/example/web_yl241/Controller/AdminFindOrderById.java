package com.example.web_yl241.Controller;

import com.example.web_yl241.bean.Order;
import com.example.web_yl241.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AdminFindOrderById", value = "/admin/findorderbyid")
public class AdminFindOrderById extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取用户类型
        String type = request.getParameter("type");
        // 获取订单编号
        String id = request.getParameter("id");
        // 若用户类型不为空，则转到订单详情页,否则转发到登录界面
        if (type.equals("admin")) {
            // 创建Service层对象
            OrderService service = new OrderService();
            // 根据id查询订单
            Order order = service.findOrderById(id);
            // 将查询到的订单信息添加到request作用域
            request.setAttribute("order", order);
            request.getRequestDispatcher("/web/admin/Orderdetails.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/web/admin/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
