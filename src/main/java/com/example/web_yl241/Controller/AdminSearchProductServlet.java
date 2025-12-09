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
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "AdminSearchProductServlet", value = "/admin/searchproduct")
public class AdminSearchProductServlet extends HttpServlet {
    ProductService productService;
    List<Product> products;
    int flag;

    public AdminSearchProductServlet() {
            super();
            productService=new ProductService();
            products=new ArrayList<Product>();
            //flag=1;  //不能放这，因为此处只在刚启动时赋值，后面不会再执行。
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        flag=1;  //默认能找到数据
        String select=request.getParameter("select");
        String value=request.getParameter("value");
        Product p=new Product();
        if (value==null) {
            products=productService.AllProduct();
        }else {
            switch(select) {
                case "name":
                    p.setName(value);
                    products=productService.FindProductByName(p);
                    break;
                case "cname":
                    p.getCategory().setName(value);
                    products=productService.FindProductByCategory(p);
                    break;
                case "price":
                    p.setPrice(Double.parseDouble(value));
                    products=productService.FindProductByPrice(p);
                    break;
                case "pubDate":
                    p.setMfg(value);
                    products=productService.FindProductByPubDate(p);
                    break;
                default: products=productService.AllProduct();
            }
        }
        if(products.size()<1) flag=0;
        request.setAttribute("flag",flag);
        request.setAttribute("select",select);
        request.setAttribute("value",value);
        request.setAttribute("products", products);
        RequestDispatcher dis=request.getRequestDispatcher("/web/admin/productList.jsp");

        dis.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
