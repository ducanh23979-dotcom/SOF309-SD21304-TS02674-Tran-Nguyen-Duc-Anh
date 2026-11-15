
package com.foodgo.dao;

import com.foodgo.model.Product;
import com.foodgo.util.DBConnection;

import java.sql.*;
import java.util.*;

public class ProductDAO {

    private static final String SELECT =
        "SELECT p.*, c.CategoryName " +
        "FROM Products p " +
        "JOIN Categories c ON p.CategoryID = c.CategoryID ";

    private Product map(ResultSet rs) throws SQLException {
        Product p = new Product();

        p.setId(rs.getInt("ProductID"));
        p.setCategoryId(rs.getInt("CategoryID"));
        p.setName(rs.getString("ProductName"));
        p.setDescription(rs.getString("Description"));
        p.setPrice(rs.getBigDecimal("Price"));
        p.setStock(rs.getInt("Stock"));
        p.setImageUrl(rs.getString("ImageURL"));
        p.setActive(rs.getBoolean("IsActive"));
        p.setCategoryName(rs.getString("CategoryName"));

        return p;
    }

    // Lấy sản phẩm đang kinh doanh (dùng cho trang chủ)
    public List<Product> findAll(String keyword, Integer categoryId)
            throws Exception {

        List<Product> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(SELECT);
        sql.append("WHERE p.IsActive = 1 ");

        if (keyword != null && !keyword.isBlank()) {
            sql.append("AND (p.ProductName LIKE ? OR p.Description LIKE ?) ");
        }

        if (categoryId != null && categoryId > 0) {
            sql.append("AND p.CategoryID = ? ");
        }

        sql.append("ORDER BY p.ProductID DESC");

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {

            int i = 1;

            if (keyword != null && !keyword.isBlank()) {
                ps.setString(i++, "%" + keyword.trim() + "%");
                ps.setString(i++, "%" + keyword.trim() + "%");
            }

            if (categoryId != null && categoryId > 0) {
                ps.setInt(i, categoryId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }

        return list;
    }

    // Lấy sản phẩm theo trạng thái: true = đang bán, false = đã ẩn
    public List<Product> findAllByStatus(boolean active)
            throws Exception {

        List<Product> list = new ArrayList<>();

        String sql = SELECT +
                     "WHERE p.IsActive = ? " +
                     "ORDER BY p.ProductID DESC";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBoolean(1, active);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }

        return list;
    }

    public Product findById(int id) throws Exception {

        String sql = SELECT +
                     "WHERE p.ProductID = ? AND p.IsActive = 1";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    // Thêm hoặc cập nhật sản phẩm
    public void save(Product p) throws Exception {

        String sql;

        if (p.getId() > 0) {
            sql = "UPDATE Products SET CategoryID=?, ProductName=?, " +
                  "Description=?, Price=?, Stock=?, ImageURL=?, IsActive=? " +
                  "WHERE ProductID=?";
        } else {
            sql = "INSERT INTO Products(CategoryID, ProductName, Description, " +
                  "Price, Stock, ImageURL, IsActive) VALUES(?,?,?,?,?,?,?)";
        }

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, p.getCategoryId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDescription());
            ps.setBigDecimal(4, p.getPrice());
            ps.setInt(5, p.getStock());
            ps.setString(6, p.getImageUrl());
            ps.setBoolean(7, p.isActive());

            if (p.getId() > 0) {
                ps.setInt(8, p.getId());
            }

            ps.executeUpdate();
        }
    }

    // Ẩn sản phẩm
    public void delete(int id) throws Exception {

        String sql =
            "UPDATE Products SET IsActive = 0 WHERE ProductID = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Khôi phục sản phẩm
    public void restore(int id) throws Exception {

        String sql =
            "UPDATE Products SET IsActive = 1 WHERE ProductID = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Danh sách danh mục
    public List<Map<String, Object>> categories() throws Exception {

        List<Map<String, Object>> out = new ArrayList<>();

        String sql =
            "SELECT CategoryID, CategoryName " +
            "FROM Categories WHERE IsActive = 1 " +
            "ORDER BY CategoryName";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> m = new HashMap<>();

                m.put("id", rs.getInt("CategoryID"));
                m.put("name", rs.getString("CategoryName"));

                out.add(m);
            }
        }

        return out;
    }
}
