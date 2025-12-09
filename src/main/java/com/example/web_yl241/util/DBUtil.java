package com.example.web_yl241.util;

import java.sql.*;

public class DBUtil {
    //    本机mysql8
    private static final String DRIVER ="com.mysql.cj.jdbc.Driver";
    // 数据库连接（主机、端口、数据库）
    private static final String URL="jdbc:mysql://localhost:3306/myshop?characterEncoding=UTF-8&allowPublicKeyRetrieval=true&&useSSL=false&serverTimezone=Asia/Shanghai";
    private static final String USERNAME="root";
    private static final String PASSWORD="root";
    private static Connection conn=null;

    // 使用静态块加载驱动程序
    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // 定义一个获取数据库连接的方法
    public static Connection getConnection() {
        try {
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("连接数据库成功");
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return conn;
    }

    //关闭回收数据源
    public static void close(ResultSet rs, Statement stat, Connection conn) {
        try {
            if (rs != null)
                rs.close();
            if (stat != null)
                stat.close();
            if (conn != null)
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
