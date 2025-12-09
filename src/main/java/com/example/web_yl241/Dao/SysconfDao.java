package com.example.web_yl241.Dao;


import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SysconfDao {
    Connection conn = null; // 连接对象
    PreparedStatement ps = null; // 预编译，SQL执行对象
    ResultSet rs = null; // 结果集


    //根据项目名查询项目值   Integer.parseInt(rs.getString(1))
    public String finditemvalue(String itemname) {
        conn = DBUtil.getConnection();
        // 1.创建sql
        String sql = "select itemvalue from sysconf where itemname=?";
        String result = null; // 结果
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, itemname);
            rs = ps.executeQuery();
            while (rs.next()) {
                result = rs.getString(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    //根据项目名更新项目值
    public int updateitemvalue(String itemname,String itemvalue) {
        int num = 0;
        System.out.println("KKKK2:"+itemvalue);
        try {
            // 获得数据的连接
            conn = DBUtil.getConnection();
            // 发送SQL语句
            String sql = "update sysconf set itemvalue=? where itemname=?";
            // 获得prepareStatement对象
            ps = conn.prepareStatement(sql);
            ps.setString(1, itemvalue);
            ps.setString(2, itemname);
            num = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                throw new SQLException("MySql访问异常 ");
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return num;
    }

}
