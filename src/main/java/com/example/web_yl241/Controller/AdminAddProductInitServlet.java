package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Category;
import com.example.web_yl241.service.CategoryService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "AdminAddProductInitServlet", value = "/admin/addproductinit")
public class AdminAddProductInitServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Category> result=new ArrayList<>();  //用于接收查询到的娄据
        CategoryService categoryservice = new CategoryService();

        result = categoryservice.AllCategory();  //调用服务取得产品类别

        if(result.size()>0) {
            request.setAttribute("categorys",result);
            RequestDispatcher dis=request.getRequestDispatcher("/web/admin/addProduct.jsp");
            dis.forward(request, response);
        }else{
            request.setAttribute("infomation", "没有产品类别的信息！");
            request.setAttribute("url", "default.jsp");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/web/admin/tip.jsp");
            dispatcher.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
