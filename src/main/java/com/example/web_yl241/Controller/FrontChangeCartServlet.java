package com.example.web_yl241.Controller;

import com.example.web_yl241.bean.Cart;
import com.example.web_yl241.service.CartService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "FrontChangeCartServlet", value = "/front/changecart")
public class FrontChangeCartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CartService cService = new CartService();
        Cart cart = new Cart();
        int num = 0;
        // 设置response、request对象的解码方式
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");
        // 1.得到购物id
        String cid = request.getParameter("cid");
        // 2.得到要修改的数量
        int count = Integer.parseInt(request.getParameter("count"));
        cart.setCid(cid);
        cart.setAmount(count);
        if (count != 0) {
            num = cService.updateCart(cart);
        } else {
            num = cService.delCart(cart);
        }
//        if (num>0) {
//            request.setAttribute("infomation", "商品数量修改成功！");
//        } else {
//            request.setAttribute("infomation", "商品数量修改失败！");
//        }
//        request.setAttribute("url", "/front/cartservlet");
//        RequestDispatcher dis = request.getRequestDispatcher("/web/front/tip.jsp");
//        dis.forward(request, response);
        RequestDispatcher dis = request.getRequestDispatcher("/front/cartservlet");
        dis.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
