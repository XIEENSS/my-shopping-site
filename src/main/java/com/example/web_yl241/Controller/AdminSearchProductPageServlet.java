package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Page;
import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.ProductService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AdminSearchProductPageServlet", value = "/admin/pagesearchproduct")
public class AdminSearchProductPageServlet extends HttpServlet {
    ProductService productService;
    int flag;

    public AdminSearchProductPageServlet() {
        super();
        productService=new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        flag=1;  //默认能找到数据
        String select=request.getParameter("select");
        String value=request.getParameter("value");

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

        // 调用业务层的功能：以分页的形式查询当前页类别下商品信息
        // 返回Page对象
        Page pm = new Page();
        Product p=new Product();
        try {
            if (value==null) {
                pm = productService.findProductWithPage (curNum,pageSize);
            }else {
                switch(select) {
                    case "name":
                        p.setName(value);
                        pm=productService.FindProductByNameWithPage(curNum,pageSize,p);
                        break;
                    case "cname":
                        p.getCategory().setName(value);
                        pm=productService.FindProductByCategoryWithPage(curNum,pageSize,p);
                        break;
                    case "price":
                        p.setPrice(Double.parseDouble(value));
                        pm=productService.FindProductByPriceWithPage(curNum,pageSize,p);
                        break;
                    case "pubDate":
                        p.setMfg(value);
                        pm=productService.FindProductByMfgWithPage(curNum,pageSize,p);
                        break;
                    default: pm = productService.findProductWithPage (curNum,pageSize);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        // 关联url
        pm.setUrl("admin/pagesearchproduct");

        if(pm.getList().size()<1) flag=0;
        //将基本环境变量放入request
        request.setAttribute("flag",flag);
        request.setAttribute("select",select);
        request.setAttribute("value",value);
        // 将Page对象放入request
        request.setAttribute("page", pm);
        // 将请求转发到productListPage.jsp页面
        RequestDispatcher dis=request.getRequestDispatcher("/web/admin/productListPage.jsp");
        dis.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
