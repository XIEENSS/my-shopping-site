package com.example.web_yl241.Controller;

import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.ProductService;
import com.example.web_yl241.util.UploadFileUtil;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AdminDeleteProductByIDServlet", value = "/admin/deleteproductbyid")
public class AdminDeleteProductByIDServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");//数据获取之前
        ProductService productService = new ProductService();
        Product p = new Product();//用于封存请求参数,作为各层之间传递数据的载体
        String id = request.getParameter("id");//获得请求参数
        p.setId(id);//封存请求参数

        // 1、根据ID查找相应的产品记录
        Product result = new Product(); //用于接收SQL执行返回的结果,主要用于存放查找到的产品
        result = productService.FindProductByID(p).get(0);//FindProductByID(p)返回一个列表

        // 2、删除图片文件
        UploadFileUtil uploadFileUtil = new UploadFileUtil();
        // 本地：
        uploadFileUtil.delete("d:/upload/" + result.getImage1());
        uploadFileUtil.delete("d:/upload/" + result.getImage2());
        uploadFileUtil.delete("d:/upload/" + result.getCover());
        // 云主机
//        uploadFileUtil.delete("/var/lib/tomcat8/upload/"+result.getImage1());
//        uploadFileUtil.delete("/var/lib/tomcat8/upload/"+result.getImage2());
//        uploadFileUtil.delete("/var/lib/tomcat8/upload/"+result.getCover());

        // 3、删除记录
        int n = productService.DeleteProductById(p);

        if (n>=1) {
            request.setAttribute("infomation", "删除成功！");
            request.setAttribute("url", "/admin/pagesearchproduct");
            RequestDispatcher dis=request.getRequestDispatcher("/web/admin/tip.jsp");
            dis.forward(request, response);
        }else {
            request.setAttribute("infomation", "删除失败……");
            request.setAttribute("url", "/admin/pagesearchproduct");
            RequestDispatcher dis=request.getRequestDispatcher("/web/admin/tip.jsp");
            dis.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
