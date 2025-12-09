package com.example.web_yl241.Controller;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "FrontLogoutServlet", value = "/front/logoutservlet")
public class FrontLogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession().removeAttribute("user");
        //用session实现购物车时还需下面两句
        //request.getSession().removeAttribute("cart");
        //request.getSession().removeAttribute("trancart");
        request.setAttribute("infomation", "您已退出，可重新<a href='/web/front/login.jsp'>登录</a>");
        request.setAttribute("url", "/web/front/login.jsp");
        RequestDispatcher dis = request.getRequestDispatcher("/web/front/tip.jsp");
        dis.forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
