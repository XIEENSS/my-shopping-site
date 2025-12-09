package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Category;
import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.CategoryService;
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

@WebServlet(name = "AdminUpdateProductInitServlet", value = "/admin/updateproductinit")
public class AdminUpdateProductInitServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ProductService productsService=new ProductService();
        CategoryService categoryservice = new CategoryService();
        List<Product> presult=new ArrayList<Product>();//用于接收查询到的产品数据
        List<Category> cresult=new ArrayList<>();  //用于接收查询到的产品类别数据

        cresult = categoryservice.AllCategory();  //获取类别数据

        //根据产品ID查找商品
        Product p=new Product();
        String id=request.getParameter("id");
        p.setId(id);
        presult=productsService.FindProductByID(p);//获取要修改的产品数据

        if (presult.size()>0 && cresult.size()>0) {
            request.setAttribute("product", presult.get(0));
            request.setAttribute("categorys",cresult);
            RequestDispatcher dis=request.getRequestDispatcher("/web/admin/editProduct.jsp") ;
            dis.forward(request, response);
        }else {
            request.setAttribute("infomation", "该ID没有相应的记录或没有产品类别的信息！");
            request.setAttribute("url", "searchproduct");
            RequestDispatcher dis=request.getRequestDispatcher("tip.jsp");
            dis.forward(request, response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
