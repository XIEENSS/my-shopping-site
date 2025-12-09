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
import java.util.UUID;

@WebServlet(name = "FrontAddCartServlet", value = "/front/addcart")
public class FrontAddCartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");//
        // 获取登录用户的信息，判断用户是否登录
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            request.setAttribute("infomation", "你还没有登录，请先登录！");
            request.setAttribute("url", "/web/front/login.jsp");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/web/front/tip.jsp");
            dispatcher.forward(request, response);
        } else {
            CartService cartService = new CartService();
            // 获取选择产品的信息
            String pid = request.getParameter("pid");
            // 封装购物车信息
            Cart cart = new Cart();
            cart.setCid(UUID.randomUUID().toString());// 产随机ID
            cart.setUsername(user.getUsername());
            cart.setPid(pid);
            cart.setAmount(1);
            // 插入购物车数据
            int n = cartService.AddCart(cart);
            if (n >= 1) {
                request.setAttribute("infomation", "产品已放入购物车！");
            } else {
                request.setAttribute("infomation", "产品放入购物车失败！");
            }

            // 分页
            int curNum = 1;
            int pageSize = 16;
            String pname = "";
            // 获取当前页数num
            if (request.getParameter("num") != null) {
                curNum = Integer.parseInt(request.getParameter("num"));
            }
            // 获取页面大小pages
            if (request.getParameter("pages") != null) {
                pageSize = Integer.parseInt(request.getParameter("pages"));
            }
            //获得请求参数产品名称
            if (request.getParameter("pname") != null) {
//                System.out.println("000000");
                pname = request.getParameter("pname");
            }
            request.setAttribute("url", "/front/indexservlet?num="+curNum+"&pages="+pageSize+"&pname="+pname);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/web/front/tip.jsp");
            dispatcher.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
