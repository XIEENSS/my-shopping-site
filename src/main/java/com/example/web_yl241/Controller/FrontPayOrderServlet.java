package com.example.web_yl241.Controller;


import com.example.web_yl241.service.OrderService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "FrontPayOrderServlet", value = "/front/payservlet")
public class FrontPayOrderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");// 请求对象的中文乱码
        String id = request.getParameter("id");
        int n = 0;
        // 创建Service层对象
        OrderService service = new OrderService();
        // 调用Service层对象的shipOrderById（）方法改变订单状态
        n = service.payOrderById(id);
        if (n >= 1) {
            request.setAttribute("infomation", "支付成功！");
            request.setAttribute("url", "/front/indexservlet");
            RequestDispatcher dis = request.getRequestDispatcher("/web/front/tip.jsp");
            dis.forward(request, response);
        } else {
            request.setAttribute("infomation", "支付失败！");
            request.setAttribute("url", "/front/indexservlet");
            RequestDispatcher dis = request.getRequestDispatcher("/web/front/tip.jsp");
            dis.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
