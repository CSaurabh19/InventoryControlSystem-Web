package com.inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryDAO {

    // ==============================
    // CREATE - Add Category
    // ==============================
    public void addCategory(String categoryName) {

        String sql = "INSERT INTO categories (category_name) VALUES (?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, categoryName);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Category added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding category: " + e.getMessage());
        }
    }


    // ==============================
    // READ - Get All Categories
    // ==============================
    public List<Map<String, Object>> getAllCategories() {

        List<Map<String, Object>> categories = new ArrayList<>();

        String sql = "SELECT category_id, category_name FROM categories";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> category = new HashMap<>();

                category.put("id", rs.getInt("category_id"));
                category.put("name", rs.getString("category_name"));

                categories.add(category);
            }

        } catch (SQLException e) {
            System.out.println(
                "Error getting categories: " + e.getMessage()
            );
        }

        return categories;
    }


    // ==============================
    // READ - Get Category By ID
    // ==============================
    public Map<String, Object> getCategoryById(int categoryId) {

        Map<String, Object> category = new HashMap<>();

        String sql = "SELECT category_id, category_name " +
                     "FROM categories " +
                     "WHERE category_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    category.put(
                        "id",
                        rs.getInt("category_id")
                    );

                    category.put(
                        "name",
                        rs.getString("category_name")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(
                "Error getting category: " + e.getMessage()
            );
        }

        return category;
    }


    // ==============================
    // UPDATE - Update Category
    // ==============================
    public void updateCategory(
            int categoryId,
            String categoryName) {

        String sql = "UPDATE categories " +
                     "SET category_name = ? " +
                     "WHERE category_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, categoryName);
            ps.setInt(2, categoryId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Category updated successfully!"
                );
            } else {
                System.out.println("Category not found.");
            }

        } catch (SQLException e) {
            System.out.println(
                "Error updating category: " + e.getMessage()
            );
        }
    }


    // ==============================
    // DELETE - Delete Category
    // ==============================
    public void deleteCategory(int categoryId) {

        String sql =
            "DELETE FROM categories WHERE category_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Category deleted successfully!"
                );
            } else {
                System.out.println("Category not found.");
            }

        } catch (SQLException e) {
            System.out.println(
                "Error deleting category: " + e.getMessage()
            );
        }
    }
    // ==============================
    // COUNT - Total Categories
    // ==============================
    public int getCategoryCount() {

        String sql = "SELECT COUNT(*) FROM categories";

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
    // READ - View Categories
    // ==============================
    public void viewCategories() {

        String sql = "SELECT category_id, category_name FROM categories";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== CATEGORY LIST =====");

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("category_id") +
                    " | Name: " + rs.getString("category_name")
                );
            }

        } catch (SQLException e) {

            System.out.println(
                "Error viewing categories: " + e.getMessage()
            );
        }
    }


}