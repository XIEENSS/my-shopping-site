package com.example.web_yl241.Dao;


import com.example.web_yl241.bean.Category;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDao {
    // 定义类属性
    private Connection conn = null; // 连接对象
    private PreparedStatement ps = null; // 预编译，SQL执行对象
    private ResultSet rs = null; // 结果集
    private List<Category> result = new ArrayList<>(); // 封装结果集的列表
    private Category category = null;

    // 查询所有商品类别
    public List<Category> AllCategory() {
        // 1、取得连接
        conn = DBUtil.getConnection();
        // 构建SQL语句
        String sql = "select * from category";
        try {
            // 2.构建PrepareStatement对象
            ps = conn.prepareStatement(sql);
            // 3、执行SQL语句、返回结果集
            rs = ps.executeQuery();
            // 清空列表
            result.clear();
            // 4、遍历结果集，封装到result列表中
            while (rs.next()) {
                //实例化一个产品对象，用于接受一条记录的值
                category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                //将产品添加进产品列表
                result.add(category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // 5、关闭资源
            DBUtil.close(rs, ps, conn);
        }
        // 6、将结果返回
        return result;
    }

    public int AddCategory(Category c) {
        int n = -1;
        // System.out.println(p);
        try {
            conn = DBUtil.getConnection();
            String sql = "insert into category(name) values(?)";// 类别表的ID为自增
            ps = conn.prepareStatement(sql);
            ps.setString(1, c.getName());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    public int DeleteCategoryById(Category c) {
        int i=0;
        conn = DBUtil.getConnection();
        String sql = "delete from category where id = ?";
        try {
            ps = conn.prepareStatement(sql);
            //设置PrepareStatement对象SQL语句的参数值
            ps.setInt(1, c.getId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }

    public int UpdateCategoryById(Category c) {
        int i=0;
        conn = DBUtil.getConnection();
        String sql = "update category set name = ? where id = ?";
        try {
            ps = conn.prepareStatement(sql);
            //设置PrepareStatement对象SQL语句的参数值
            ps.setString(1, c.getName());
            ps.setInt(2, c.getId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }
}
