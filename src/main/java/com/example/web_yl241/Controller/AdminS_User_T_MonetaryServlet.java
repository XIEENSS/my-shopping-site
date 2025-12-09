package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Order;
import com.example.web_yl241.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "AdminS_User_T_MonetaryServlet", value = "/admin/usertotalpay")
public class AdminS_User_T_MonetaryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 创建Service层对象
        OrderService service = new OrderService();
        // 调用Service层对象的findAllOrder()方法查询订单列表
        List<Order> orders = null;
        try {
            orders = service.findUserTotalPay();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        int flag=0;
        String x="",y="";
        for(Order order:orders){
            if(flag==0) {
                x="'"+order.getUsername()+"'";
                y=""+order.getMoney();
                flag=1;
            }else {
                x=x+",'"+order.getUsername()+"'";
                y=y+","+order.getMoney();
            }
        }
        //将查询到的订单信息添加到request作用域
        request.setAttribute("xAxis", x);
        request.setAttribute("yAxis", y);
        // 将请求转发到list.jsp页面
        request.getRequestDispatcher("/web/admin/s_user_t_monetary.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
