package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Order;
import com.example.web_yl241.bean.Page;
import com.example.web_yl241.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AdminFindOrdersServlet", value = "/admin/findorders")
public class AdminFindOrdersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String id=request.getParameter("id");
        String receiverName=request.getParameter("receiverName");
        String  paystatus=request.getParameter("paystatus");
        if (id==null){id="";}
        if (receiverName==null){receiverName="";}
        if (paystatus==null){paystatus="3";}//前端3代表全部
        Order order = new Order();
        order.setId(id);
        order.setReceiverName(receiverName);
        order.setPaystatus(Integer.parseInt(paystatus));

            // 分页
        int curNum = 1;
        int pageSize = 10;
        // 获取当前页数num
        if (request.getParameter("num") != null) {
            curNum = Integer.parseInt(request.getParameter("num"));
        }
        // 获取页面大小pages
        if (request.getParameter("pages") != null) {
            pageSize = Integer.parseInt(request.getParameter("pages"));
        }

        // 创建Service层对象
        OrderService service = new OrderService();

        // 调用业务层的功能：以分页的形式查询当前页订单信息
        // 返回Page对象
        Page pm = new Page();
        try {
            pm = service.findOrderWithPageByManyCondition(curNum,pageSize,order);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        //将基本环境变量放入request
        request.setAttribute("id",id);
        request.setAttribute("receiverName",receiverName);
        request.setAttribute("paystatus",paystatus);
        // 将Page对象放入request
        request.setAttribute("page", pm);
        // 将请求转发到OrderList.jsp页面
        request.getRequestDispatcher("/web/admin/OrderList.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
