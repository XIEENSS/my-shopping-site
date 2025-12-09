package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.User;
import com.example.web_yl241.service.UserService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "AdminLoginServlet", value = "/admin/loginservlet")
public class AdminLoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UserService userService = new UserService();
        // 设置response、request对象的解码方式
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");// 数据获取之前
        // 接收来自view层的请求数据
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        User u = new User();
        u.setPassword(password);
        u.setUsername(username);
        // 接收来自service 层的数据，将用户信息存入Session对象
        HttpSession session = request.getSession();

        String result = null;
        User ruser = userService.userLogin(u);
        if (ruser == null) {
            result = "用户不存在";
        } else {
            if (ruser.getPassword().equals(u.getPassword())) {
                result = ruser.getRole().getRolename();
            } else {
                result = "密码错误";
            }
        }

        if(result.equals("用户不存在") || result.equals("密码错误")){
            request.setAttribute("infomation", result);
            request.setAttribute("url", "/web/admin/login.jsp");
            RequestDispatcher dis = request.getRequestDispatcher("/web/admin/tip.jsp");
            dis.forward(request, response);
        }else{
            if (result.equals("管理员")) {
                // 将用户信息存入Session
                session.setAttribute("user", ruser);
                RequestDispatcher dis = request.getRequestDispatcher("/web/admin/default.jsp");
                dis.forward(request, response);
            }else {
                request.setAttribute("infomation", "用户不存在");
                request.setAttribute("url", "/web/admin/login.jsp");
                RequestDispatcher dis = request.getRequestDispatcher("/web/admin/tip.jsp");
                dis.forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
