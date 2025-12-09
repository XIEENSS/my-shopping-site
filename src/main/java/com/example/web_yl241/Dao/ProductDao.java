package com.example.web_yl241.Dao;

import com.example.web_yl241.bean.Product;
import com.example.web_yl241.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    private Connection conn= null;
    private PreparedStatement ps = null;
    private ResultSet rs= null;
    private List<Product> result = new ArrayList<>();
    private Product product= new Product();

    // 1查询所有商品
    public List<Product> AllProduct() {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id";
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
                // System.out.println(product.toString());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 2按名称查询商品
    public List<Product> FindProductByName(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where product.name like ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + p.getName() + "%");
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 3按类别名称查询商品
    public List<Product> FindProductByCategory(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where category.name like ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + p.getCategory().getName() + "%");
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 4按生产日期查询商品
    public List<Product> FindProductByPubDate(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where mfg= ?";
        try {
            ps = conn.prepareStatement(sql);
            SimpleDateFormat fmt=new SimpleDateFormat("yyyy-MM-dd");
            String d=fmt.format(p.getMfg());
            ps.setDate(1,java.sql.Date.valueOf(d));
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 5按id查询商品
    public List<Product> FindProductByID(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where product.id = ?";
        try {
            ps = conn.prepareStatement(sql);
            String id = p.getId();
            ps.setString(1, id);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 6按价格查询商品
    public List<Product> FindProductByPrice(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where price < ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setDouble(1, p.getPrice());
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 添加商品
    public int AddProduct(Product p) {
        int n = -1;
        // System.out.println(p);
        try {
            conn = DBUtil.getConnection();
            String sql = "insert into product values(?,?,?,?,?,?,?,?,?,?,?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, p.getId());
            ps.setString(2, p.getName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getCover());
            ps.setString(6, p.getImage1());
            ps.setString(7, p.getImage2());
            ps.setString(8, p.getDescription());
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
            String d = fmt.format(p.getMfg());
            ps.setDate(9, java.sql.Date.valueOf(d));
            ps.setInt(10, p.getCategory_id());
            ps.setString(11, p.getQrpicture());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按id删除商品
    public int DeleteProductById(Product p) {
        int i = 0;
        conn = DBUtil.getConnection();
        String sql = "delete from product where id = ?";
        try {
            ps = conn.prepareStatement(sql);
            // 设置PrepareStatement对象SQL语句的参数值
            ps.setString(1, p.getId());
            i = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return i;
    }

    // 按id更新商品
    public int UpdateProductByID(Product p) {
        int n = -1;
        try {
            conn = DBUtil.getConnection();
            String sql = "update product set name=?,price=?,stock=?,cover=?,image1=?,image2=?,description=?,mfg=?,category_id=?  where id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getCover());
            ps.setString(5, p.getImage1());
            ps.setString(6, p.getImage2());
            ps.setString(7, p.getDescription());
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
            String d = fmt.format(p.getMfg());
            ps.setDate(8, java.sql.Date.valueOf(d));
            ps.setInt(9, p.getCategory_id());
//            ps.setString(11, p.getQrpicture());
            ps.setString(10, p.getId());
            n = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    //统计所有产品数量
    public int findtotalRecords() {
        conn = DBUtil.getConnection();
        // 1.创建sql
        String sql = "select count(*) as product_num from product";
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    //分页查询所有产品
    public List<Product> AllProduct(int startIndex, int pageSize) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id  order by cname  limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, startIndex);
            ps.setInt(2, pageSize);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
                // System.out.println(product.toString());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 查询按名称查询的产品数
    public int findtotalRecordsByName(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select count(*) as product_num from product where name like ?";
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + p.getName() + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按名称分页查询商品
    public List<Product> FindProductByName(Product p, int startIndex, int pageSize) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where product.name like ? limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + p.getName() + "%");
            ps.setInt(2, startIndex);
            ps.setInt(3, pageSize);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 查询按分类名查询的产品数
    public int findtotalRecordsByCategory(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select count(*) as product_num from product join category on product.category_id=category.id where category.name like ?";
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + p.getCategory().getName() + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按类别名称分页查询商品
    public List<Product> FindProductByCategory(Product p, int startIndex, int pageSize) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where category.name like ? limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + p.getCategory().getName() + "%");
            ps.setInt(2, startIndex);
            ps.setInt(3, pageSize);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 查询按生产日期查询的产品数
    public int findtotalRecordsByMfg(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select count(*) as product_num from product where mfg= ?";
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            SimpleDateFormat fmt=new SimpleDateFormat("yyyy-MM-dd");
            String d=fmt.format(p.getMfg());
            ps.setDate(1,java.sql.Date.valueOf(d));
            rs = ps.executeQuery();
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按生产日期分页查询商品
    public List<Product> FindProductByMfg(Product p, int startIndex, int pageSize) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where mfg= ? limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            SimpleDateFormat fmt=new SimpleDateFormat("yyyy-MM-dd");
            String d=fmt.format(p.getMfg());
            ps.setDate(1,java.sql.Date.valueOf(d));
            ps.setInt(2, startIndex);
            ps.setInt(3, pageSize);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

    // 查询按价格查询的产品数
    public int findtotalRecordsByPrice(Product p) {
        conn = DBUtil.getConnection();
        String sql = "select count(*) as product_num from product where price < ?";
        int n = 0;
        try {
            ps = conn.prepareStatement(sql);
            ps.setDouble(1, p.getPrice());
            rs = ps.executeQuery();
            while (rs.next()) {
                n = Integer.parseInt(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return n;
    }

    // 按价格分页查询商品
    public List<Product> FindProductByPrice(Product p, int startIndex, int pageSize) {
        conn = DBUtil.getConnection();
        String sql = "select product.*,category.name cname from product join category on product.category_id=category.id where price < ? limit ?,?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setDouble(1, p.getPrice());
            ps.setInt(2, startIndex);
            ps.setInt(3, pageSize);
            rs = ps.executeQuery();
            result.clear();
            while (rs.next()) {
                product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCover(rs.getString("cover"));
                product.setImage1(rs.getString("image1"));
                product.setImage2(rs.getString("image2"));
                product.setDescription(rs.getString("description"));
                product.setMfg(rs.getString("mfg"));
                product.setCategory_id(rs.getInt("category_id"));
                product.getCategory().setName(rs.getString("cname"));
                product.setQrpicture(rs.getString("qrpicture"));
                result.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return result;
    }

}
