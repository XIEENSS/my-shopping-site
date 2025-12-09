package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.ProductService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "FrontProductDetailsServlet", value = "/front/ProductDetailsServlet")
public class FrontProductDetailsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");//
        ProductService productService=new ProductService();
        Product result=new Product();//接收查询结果的对象
        Product p=new Product();//封装参数的对象
        String id=request.getParameter("id");
        p.setId(id);
        result=productService.FindProductByID(p).get(0);
        if (result!=null) {
            request.setAttribute("product", result);
            RequestDispatcher dis=request.getRequestDispatcher("/web/front/ProductDetails.jsp") ;
            dis.forward(request, response);
        }else {
            request.setAttribute("infomation", "该ID没有相应的记录");
            request.setAttribute("url", "${pageContext.request.contextPath }/front/indexservlet");
            RequestDispatcher dis=request.getRequestDispatcher("/web/front/tip.jsp");
            dis.forward(request, response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
