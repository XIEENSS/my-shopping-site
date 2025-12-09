package com.example.web_yl241.Controller;

import com.example.web_yl241.bean.Cart;
import com.example.web_yl241.bean.Order;
import com.example.web_yl241.bean.OrderItem;
import com.example.web_yl241.bean.User;
import com.example.web_yl241.service.CartService;
import com.example.web_yl241.service.OrderService;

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
import java.util.UUID;

@WebServlet(name = "FrontAddOrderServlet", value = "/front/addorder")
public class FrontAddOrderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        OrderService service = new OrderService();
        CartService cservice = new CartService();
        List<Cart> carts = new ArrayList<Cart>();
        Order o = new Order();
        // 1获得session对象
        HttpSession session = request.getSession();
        // 2从session中获取用户信息
        User user = (User) session.getAttribute("user");
        if (user == null) {
            request.setAttribute("infomation", "你还没有登录，请先登录！");
            request.setAttribute("url", "/web/front/login.jsp");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/web/front/tip.jsp");
            dispatcher.forward(request, response);
        }
        // 3获取购物车对象
        carts = cservice.FindCartByUser(user);
        if (carts == null) {
            request.setAttribute("infomation", "亲！您的购物车还是空的！");
            request.setAttribute("url", "/front/indexservlet");
            RequestDispatcher dis = request.getRequestDispatcher("/web/front/tip.jsp");
            dis.forward(request, response);
        } else {
            // 4获取订单基本信息
            request.setCharacterEncoding("utf-8");// 请求对象的中文乱码
            String id = UUID.randomUUID().toString();
            String uname = request.getParameter("uname");
            String tel = request.getParameter("tel");
            String address = request.getParameter("address");
            String totalprice = request.getParameter("totalprice");
            // 5封装订单对象
            o.setId(id);
            o.setUsername(user.getUsername());
            o.setReceiverName(uname);
            o.setReceiverAddress(address);
            o.setReceiverPhone(tel);
            o.setMoney(Double.parseDouble(totalprice));
            o.setUser(user);
            //将购物车数据封装到订单对象中的订单明细列表中
            List<OrderItem> orderItems=new ArrayList<>();
            for (Cart cart : carts) {
                OrderItem orderItem=new OrderItem();
                orderItem.setOrder_id(o.getId());
                orderItem.setProduct_id(cart.getPid());
                orderItem.setBuynum(cart.getAmount());
                orderItem.setBuyprice(cart.getProduct().getPrice());
                orderItems.add(orderItem);
            }
            o.setOrderItems(orderItems);
            // 6提交订单
            service.AddOrders(o);

            // 处理支付（需要知道两个参数：订单ID、订单的总金额）
            request.setAttribute("totalprice",Double.parseDouble(request.getParameter("totalprice")));
            request.setAttribute("id", id);
            RequestDispatcher dis = request.getRequestDispatcher("/web/front/pay.jsp");
            dis.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
