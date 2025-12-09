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

@WebServlet(name = "FrontIndexServlet", value = "/front/indexservlet")
public class FrontIndexServlet extends HttpServlet {
    ProductService productService;
    int flag;

    public FrontIndexServlet() {
        super();
        this.productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");//
        flag=1;  //默认能找到数据
        String pname = request.getParameter("pname");  //获得请求参数产品名称

        // 分页
        int curNum = 1;
        int pageSize = 16;
        // 获取当前页数num
        if (request.getParameter("num") != null) {
            curNum = Integer.parseInt(request.getParameter("num"));
        }
        // 获取页面大小pages
        if (request.getParameter("pages") != null) {
            pageSize = Integer.parseInt(request.getParameter("pages"));
        }

        // 调用业务层的功能：以分页的形式查询当前页类别下商品信息
        Page pm = new Page(); // 用于接收返回Page对象
        Product p=new Product(); // 用于封装查询条件数据
        try {
            if (pname==null) {
                pm = productService.findProductWithPage (curNum,pageSize);
            }else {
                p.setName(pname);
                pm=productService.FindProductByNameWithPage(curNum,pageSize,p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        // 关联url
        pm.setUrl("/front/indexservlet");

        if(pm.getList().size()<1) flag=0;
        //将基本环境变量放入request
        request.setAttribute("flag",flag);
        request.setAttribute("pname",pname);
        // 将Page对象放入request
        request.setAttribute("page", pm);
        // 将请求转发到productListPage.jsp页面
        RequestDispatcher dis=request.getRequestDispatcher("/index.jsp");
        dis.forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
