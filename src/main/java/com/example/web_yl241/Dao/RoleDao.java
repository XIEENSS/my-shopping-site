package com.example.web_yl241.Dao;


import com.example.web_yl241.bean.Role;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleDao {
    // 定义类属性
    private Connection conn = null; // 连接对象
    private PreparedStatement ps = null; // 预编译，SQL执行对象
    private ResultSet rs = null; // 结果集
    private List<Role> result = new ArrayList<>(); // 封装结果集的列表
    private Role role = null;

    // 查询所有用户类别
    public List<Role> AllRole() {
        conn = DBUtil.getConnection();
        String sql = "select * from role";
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                role = new Role();
                role.setId(rs.getInt("id"));
                role.setRolename(rs.getString("rolename"));
                role.setDesc(rs.getString("desc"));
                result.add(role);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    public int AddRole(Role r) {
        int n = -1;
         try {
            conn = DBUtil.getConnection();
            String sql = "insert into role(rolename,desc) values(?,?)";// 类别表的ID为自增
            ps = conn.prepareStatement(sql);
            ps.setString(1, r.getRolename());
             ps.setString(2, r.getDesc());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    public int DeleteRoleById(Role r) {
        int i=0;
        conn = DBUtil.getConnection();
        String sql = "delete from role where id = ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, r.getId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }

    public int UpdateRoleById(Role r) {
        int i=0;
        conn = DBUtil.getConnection();
        String sql = "update Role set rolename=?,desc=? where id = ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, r.getRolename());
            ps.setString(2, r.getDesc());
            ps.setInt(3, r.getId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }
}
