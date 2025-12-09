package com.example.web_yl241.service;


import com.example.web_yl241.Dao.UserDao;
import com.example.web_yl241.bean.User;

import javax.servlet.jsp.PageContext;
import java.util.List;

public class UserService {
    UserDao ud;
    private PageContext pageContext;

    public UserService() {
        super();
        ud = new UserDao();
    }

    // 查询所有用户
    public List<User> AllUser() { return ud.AllUser();}

    // 根据用户名查询用户
    public List<User> FindUserByUsername(User u) {return ud.FindUserByUsername(u);}

    // 根据用户姓名查询用户
    public List<User> FindUserByName(User u) {return ud.FindUserByName(u);}

    // 根据用户地址查询用户
    public List<User> FindUserByAddress(User u) {return ud.FindUserByAddress(u);}

    // 根据用户电话查询用户
    public List<User> FindUserByTelephone(User u) {return ud.FindUserByTelephone(u);}

    // 根据角色查询用户
    public List<User> FindUserByRole(User u) {return ud.FindUserByRole(u);}

    // 用户注册
    public String UserRegister(User u) {
        if(ud.FindUserByUsername(u).size()!=0){
            return "用户已存在！";
        }else{
            int result = ud.AddUser(u);
            if (result>0)
                return "注册成功";
            else
                return "注册失败";
        }
    }

    // 用户登录
    public User userLogin(User u) {
        if(ud.FindUserByUsername(u).size()!=0){
            return ud.FindUserByUsername(u).get(0);
        }else{
            return null;
        }
    }

    // 修改密码
    public String UpdateUserPassword(User u,String pwd) {
        User user = new User();//助于判断用户名是否存在，接收找到的用户
        user = ud.FindUserByUsername(u).get(0);
        if (user.getPassword().equals(u.getPassword())) {
            u.setPassword(pwd);
            int result = ud.UpdateUserPassword(u);
            if (result>0)
                return "密码修改成功";
            else
                return "密码修改失败";
        } else {
            return "旧密码错误！";
        }
    }

    // 按id删除用户
    public int DeleteUserById(User u) { return ud.DeleteUserById(u);}

    // 按用户名删除用户
    public int DeleteUserByUsername(User u) {return ud.DeleteUserByUsername(u);}

    // 按id更新用户(用户名不改)
    public int UpdateUserByID(User u) {return ud.UpdateUserByID(u);}

    // 按用户名更新用户
    public int UpdateUserByUsername(User u) {return ud.UpdateUserByUsername(u);}


}
