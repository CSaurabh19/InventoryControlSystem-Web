package com.inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductDAO {

    // ==============================
    // CREATE - Add Product
    // ==============================
    public void addProduct(String productName, int categoryId,
                           int supplierId, double price) {

        String sql = "INSERT INTO products " +
                     "(product_name, category_id, supplier_id, price) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, productName);
            ps.setInt(2, categoryId);
            ps.setInt(3, supplierId);
            ps.setDouble(4, price);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }


    // ==============================
    // READ - View All Products
    // ==============================
    public void viewProducts() {

        String sql = "SELECT product_id, product_name, category_id, " +
                     "supplier_id, price, stock_quantity " +
                     "FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== PRODUCT LIST =====");

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("product_id") +
                    " | Name: " + rs.getString("product_name") +
                    " | Category ID: " + rs.getInt("category_id") +
                    " | Supplier ID: " + rs.getInt("supplier_id") +
                    " | Price: " + rs.getDouble("price") +
                    " | Stock: " + rs.getInt("stock_quantity")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error viewing products: " + e.getMessage());
        }
    }


    // ==============================
    // READ - Get All Products for Web
    // ==============================
    public List<Map<String, Object>> getAllProducts() {

        List<Map<String, Object>> products = new ArrayList<>();

        String sql = "SELECT p.product_id, p.product_name, " +
                     "c.category_name, s.supplier_name, " +
                     "p.price, p.stock_quantity " +
                     "FROM products p " +
                     "LEFT JOIN categories c " +
                     "ON p.category_id = c.category_id " +
                     "LEFT JOIN suppliers s " +
                     "ON p.supplier_id = s.supplier_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> product = new HashMap<>();

                product.put("id", rs.getInt("product_id"));
                product.put("name", rs.getString("product_name"));
                product.put("category", rs.getString("category_name"));
                product.put("supplier", rs.getString("supplier_name"));
                product.put("price", rs.getDouble("price"));
                product.put("stock", rs.getInt("stock_quantity"));

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println(
                "Error getting products: " + e.getMessage()
            );
        }

        return products;
    }


    // ==============================
    // COUNT - Total Products
    // ==============================
    public int getProductCount() {

        String sql = "SELECT COUNT(*) FROM products";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // ==============================
    // UPDATE - Update Product
    // ==============================
    public void updateProduct(int productId, String productName,
                              int categoryId, int supplierId,
                              double price) {

        String sql = "UPDATE products " +
                     "SET product_name = ?, category_id = ?, " +
                     "supplier_id = ?, price = ? " +
                     "WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, productName);
            ps.setInt(2, categoryId);
            ps.setInt(3, supplierId);
            ps.setDouble(4, price);
            ps.setInt(5, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating product: " + e.getMessage());
        }
    }


    // ==============================
    // DELETE - Delete Product
    // ==============================
    public void deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found.");
            }

        } catch (SQLException e) {
            System.out.println(
                "Error deleting product: " + e.getMessage()
            );
        }
    }


    // ==============================
    // JOIN 1 - Products with Supplier
    // ==============================
    public void viewProductsWithSupplier() {

        String sql = "SELECT p.product_id, p.product_name, " +
                     "p.price, p.stock_quantity, " +
                     "s.supplier_name, s.phone, s.email " +
                     "FROM products p " +
                     "INNER JOIN suppliers s " +
                     "ON p.supplier_id = s.supplier_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println(
                "\n===== PRODUCTS WITH SUPPLIER DETAILS ====="
            );

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("product_id") +
                    " | Product: " + rs.getString("product_name") +
                    " | Price: " + rs.getDouble("price") +
                    " | Stock: " + rs.getInt("stock_quantity") +
                    " | Supplier: " + rs.getString("supplier_name") +
                    " | Phone: " + rs.getString("phone") +
                    " | Email: " + rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println(
                "Error displaying supplier details: " + e.getMessage()
            );
        }
    }


    // ==========================================
    // JOIN 2 - Products with Category + Supplier
    // ==========================================
    public void viewProductsWithCategoryAndSupplier() {

        String sql = "SELECT p.product_id, p.product_name, " +
                     "c.category_name, s.supplier_name, " +
                     "p.price, p.stock_quantity " +
                     "FROM products p " +
                     "INNER JOIN categories c " +
                     "ON p.category_id = c.category_id " +
                     "INNER JOIN suppliers s " +
                     "ON p.supplier_id = s.supplier_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println(
                "\n===== PRODUCTS WITH CATEGORY AND SUPPLIER ====="
            );

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("product_id") +
                    " | Product: " + rs.getString("product_name") +
                    " | Category: " + rs.getString("category_name") +
                    " | Supplier: " + rs.getString("supplier_name") +
                    " | Price: " + rs.getDouble("price") +
                    " | Stock: " + rs.getInt("stock_quantity")
                );
            }

        } catch (SQLException e) {
            System.out.println(
                "Error displaying product details: " + e.getMessage()
            );
        }
    }
    // ==============================
// READ - Get Product By ID
// ==============================
public Map<String, Object> getProductById(int productId) {

    Map<String, Object> product = new HashMap<>();

    String sql = "SELECT product_id, product_name, category_id, " +
                 "supplier_id, price " +
                 "FROM products " +
                 "WHERE product_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, productId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                product.put("id", rs.getInt("product_id"));
                product.put("name", rs.getString("product_name"));
                product.put("categoryId", rs.getInt("category_id"));
                product.put("supplierId", rs.getInt("supplier_id"));
                product.put("price", rs.getDouble("price"));
            }
        }

    } catch (SQLException e) {
        System.out.println(
            "Error getting product: " + e.getMessage()
        );
    }

    return product;
}
}