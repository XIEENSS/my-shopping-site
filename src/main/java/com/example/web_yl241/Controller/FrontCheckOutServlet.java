package com.example.web_yl241.Controller;

import com.example.web_yl241.bean.Cart;
import com.example.web_yl241.bean.User;
import com.example.web_yl241.service.CartService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "FrontCheckOutServlet", value = "/front/checkout")
public class FrontCheckOutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CartService cservice = new CartService();
        List<Cart> carts = new ArrayList<Cart>();
        User user=new User();
        // 1获得session对象
        HttpSession session = request.getSession();
        user=(User)session.getAttribute("user");
        carts=cservice.FindCartByUser(user);
        if (carts.size()>0) {
            request.setAttribute("carts", carts);
            RequestDispatcher dis = request.getRequestDispatcher( "/web/front/checkout.jsp");
            dis.forward(request, response);
        } else {
            request.setAttribute("infomation", "你的购物车为空，请先挑选商品！");
            request.setAttribute("url", "/front/indexservlet");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/web/front/tip.jsp");
            dispatcher.forward(request, response);
        }
        return;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
