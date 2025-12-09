package com.example.web_yl241.Dao;



import com.example.web_yl241.bean.User;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class UserDao {
    private Connection conn= null;
    private PreparedStatement ps = null;
    private ResultSet rs= null;
    private List<User> result = new ArrayList<>();
    private User user= new User();

    // 查询所有用户
    public List<User> AllUser() {
        conn = DBUtil.getConnection();
        String sql = "select user.*,role.rolename rname from user join role on user.role_id=role.id";
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setName(rs.getString("name"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setTelephone(rs.getString("telephone"));
                user.setAddress(rs.getString("address"));
                user.setPhoto(rs.getString("photo"));
                user.setRole_id(rs.getInt("role_id"));
                user.getRole().setRolename(rs.getString("rname"));
                user.setIsvalidate(rs.getInt("isvalidate"));
                user.setActiveCode(rs.getString("activeCode"));
                user.setRegistTime(rs.getString("registTime"));
                result.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 根据用户名查询用户,用户名唯一，只会找到一个
    public List<User> FindUserByUsername(User u) {
        conn = DBUtil.getConnection();
        String sql = "select user.*,role.rolename rname from user join role on user.role_id=role.id where username = ?";
        System.out.println(u.toString());
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setName(rs.getString("name"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setTelephone(rs.getString("telephone"));
                user.setAddress(rs.getString("address"));
                user.setPhoto(rs.getString("photo"));
                user.setRole_id(rs.getInt("role_id"));
                user.getRole().setRolename(rs.getString("rname"));
                user.setIsvalidate(rs.getInt("isvalidate"));
                user.setActiveCode(rs.getString("activeCode"));
                user.setRegistTime(rs.getString("registTime"));
                result.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 根据用户姓名查询用户
    public List<User> FindUserByName(User u) {
        conn = DBUtil.getConnection();
        String sql = "select user.*,role.rolename rname from user join role on user.role_id=role.id where name like ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + u.getName() + "%");
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setName(rs.getString("name"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setTelephone(rs.getString("telephone"));
                user.setAddress(rs.getString("address"));
                user.setPhoto(rs.getString("photo"));
                user.setRole_id(rs.getInt("role_id"));
                user.getRole().setRolename(rs.getString("rname"));
                user.setIsvalidate(rs.getInt("isvalidate"));
                user.setActiveCode(rs.getString("activeCode"));
                user.setRegistTime(rs.getString("registTime"));
                result.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 根据用户地址查询用户
    public List<User> FindUserByAddress(User u) {
        conn = DBUtil.getConnection();
        String sql = "select user.*,role.rolename rname from user join role on user.role_id=role.id where address like ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + u.getAddress() + "%");
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setName(rs.getString("name"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setTelephone(rs.getString("telephone"));
                user.setAddress(rs.getString("address"));
                user.setPhoto(rs.getString("photo"));
                user.setRole_id(rs.getInt("role_id"));
                user.getRole().setRolename(rs.getString("rname"));
                user.setIsvalidate(rs.getInt("isvalidate"));
                user.setActiveCode(rs.getString("activeCode"));
                user.setRegistTime(rs.getString("registTime"));
                result.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 根据用户电话查询用户
    public List<User> FindUserByTelephone(User u) {
        conn = DBUtil.getConnection();
        String sql = "select user.*,role.rolename rname from user join role on user.role_id=role.id where telephone like ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + u.getTelephone() + "%");
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setName(rs.getString("name"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setTelephone(rs.getString("telephone"));
                user.setAddress(rs.getString("address"));
                user.setPhoto(rs.getString("photo"));
                user.setRole_id(rs.getInt("role_id"));
                user.getRole().setRolename(rs.getString("rname"));
                user.setIsvalidate(rs.getInt("isvalidate"));
                user.setActiveCode(rs.getString("activeCode"));
                user.setRegistTime(rs.getString("registTime"));
                result.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 根据角色查询用户
    public List<User> FindUserByRole(User u) {
        conn = DBUtil.getConnection();
        String sql = "select user.*,role.rolename rname from user join role on user.role_id=role.id where rolename like ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + u.getRole().getRolename() + "%");
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setName(rs.getString("name"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setTelephone(rs.getString("telephone"));
                user.setAddress(rs.getString("address"));
                user.setPhoto(rs.getString("photo"));
                user.setRole_id(rs.getInt("role_id"));
                user.getRole().setRolename(rs.getString("rname"));
                user.setIsvalidate(rs.getInt("isvalidate"));
                user.setActiveCode(rs.getString("activeCode"));
                user.setRegistTime(rs.getString("registTime"));
                result.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 添加用户
    public int AddUser(User u) {
        int n = -1;
        try {
            conn = DBUtil.getConnection();
            String sql = "insert into user(username,password,name,gender,email,telephone,address,photo) values(?,?,?,?,?,?,?,?) ";
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getName());
            ps.setString(4, u.getGender());
            ps.setString(5, u.getEmail());
            ps.setString(6, u.getTelephone());
            ps.setString(7, u.getAddress());
            ps.setString(8, u.getPhoto());
            //Id数据库中设为自动增加;role_id、isvalidate、activeCode数据库中设有默认值，在后续状态改变时修改值;
            //SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
            //String d = fmt.format(user.getRegistTime());
            //ps.setDate(11, java.sql.Date.valueOf(d));//数据库中设默认值为当前时间
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按id删除用户
    public int DeleteUserById(User u) {
        int i = 0;
        conn = DBUtil.getConnection();
        String sql = "delete from user where id = ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, u.getId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }

    // 按用户名删除用户
    public int DeleteUserByUsername(User u) {
        int i = 0;
        conn = DBUtil.getConnection();
        String sql = "delete from user where username = ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }

    // 按id更新用户(用户名不改)
    public int UpdateUserByID(User u) {
        int n = -1;
        try {
            conn = DBUtil.getConnection();
            String sql = "update user set password=?,name=?,gender=?,email=?,telephone=?,address=?,photo=?,role_id=?,isvalidate=?,activeCode=?,registtime=? where id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getName());
            ps.setString(3, u.getGender());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getTelephone());
            ps.setString(6, u.getAddress());
            ps.setString(7, u.getPhoto());
            ps.setInt(8, u.getRole_id());
            ps.setInt(9, u.getIsvalidate());
            ps.setString(10, u.getActiveCode());
            //最近修改时间
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
            String d = fmt.format(new Date());
            ps.setDate(11, java.sql.Date.valueOf(d));
            ps.setInt(12, u.getId());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按用户名更新用户
    public int UpdateUserByUsername(User u) {
        int n = -1;
        try {
            conn = DBUtil.getConnection();
            String sql = "update user set password=?,name=?,gender=?,email=?,telephone=?,address=?,photo=?,role_id=?,isvalidate=?,activeCode=?,registtime=? where username = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getName());
            ps.setString(3, u.getGender());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getTelephone());
            ps.setString(6, u.getAddress());
            ps.setString(7, u.getPhoto());
            ps.setInt(8, u.getRole_id());
            ps.setInt(9, u.getIsvalidate());
            ps.setString(10, u.getActiveCode());
            //最近修改时间
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
            String d = fmt.format(new Date());
            ps.setDate(11, java.sql.Date.valueOf(d));
            ps.setString(12, u.getUsername());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 修改用户密码
    public int UpdateUserPassword(User u) {
        int n = -1;
        try {
            conn = DBUtil.getConnection();
            String sql = "update user set password=? where username = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getUsername());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }
}
