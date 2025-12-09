package com.example.web_yl241.Controller;


import com.example.web_yl241.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AdminDelOrderById", value = "/admin/delorderbyid")
public class AdminDelOrderById extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取用户类型
        String type = request.getParameter("type");
        // 获取订单编号
        String id = request.getParameter("id");
        String receiverName = request.getParameter("receiverName");
        String paystatus = request.getParameter("paystatus");
        int n = 0;
        if (type.equals("admin")) {
            // 创建Service层对象
            OrderService service = new OrderService();
            // 调用Service层对象的delOrderById方法删除订单
            n = service.delOrderById(id);

            // 从请网址request.getHeader("Referer")中取出页面名称，并将请求转发到该页面
            int n1 = request.getHeader("Referer").lastIndexOf('/');
            int n2 = request.getHeader("Referer").lastIndexOf('?');
            String urlstr=new String();
            if(n2>0) {
                urlstr=request.getHeader("Referer").substring(n1 + 1,n2);
            }else {
                urlstr=request.getHeader("Referer").substring(n1 + 1);
            }
            request.setAttribute("receiverName", receiverName);
            request.setAttribute("paystatus", paystatus);
            request.getRequestDispatcher(urlstr+"?num=1&id=").forward(request, response);
        } else {
            request.getRequestDispatcher("/web/admin/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
