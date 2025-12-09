package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "AdminS_Category_T_SellServlet", value = "/admin/categorysell")
public class AdminS_Category_T_SellServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 创建Service层对象
        OrderService service = new OrderService();
        // 调用Service层对象的s_category_t_sell.jsp方法查询订单列表
        List<Product> ps = null;
        try {
            ps = service.findCategoryTotalSell();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        int flag = 0;
        // 按显示数据格式组织数据
        String x = "", y = "";
        for (Product p : ps) {
            if (flag == 0) {
                x = "'" + p.getCategory().getName() + "'";
                y = "" + "{value: " + p.getPrice() + ", name: '" + p.getCategory().getName() + "'}";
                flag = 1;
            } else {
                x = x + ",'" + p.getCategory().getName() + "'";
                y = y + "," + "{value: " + p.getPrice() + ", name: '" + p.getCategory().getName() + "'}";
            }
        }
        // 将格式化后的数据添加到request作用域
        request.setAttribute("xAxis", x);
        request.setAttribute("yAxis", y);
        // 将请求转发到s_category_t_sell.jsp页面
        request.getRequestDispatcher("/web/admin/s_category_t_sell.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
