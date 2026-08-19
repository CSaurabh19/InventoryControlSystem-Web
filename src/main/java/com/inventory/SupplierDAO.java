package com.inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SupplierDAO {

    // CREATE
    public void addSupplier(String supplierName, String phone, String email) {

        String sql = "INSERT INTO suppliers (supplier_name, phone, email) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, supplierName);
            ps.setString(2, phone);
            ps.setString(3, email);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error adding supplier: " + e.getMessage());
        }
    }

    // READ - WEB
    public List<Map<String, Object>> getAllSuppliers() {

        List<Map<String, Object>> suppliers = new ArrayList<>();

        String sql = "SELECT supplier_id, supplier_name, phone, email FROM suppliers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> supplier = new HashMap<>();

                supplier.put("id", rs.getInt("supplier_id"));
                supplier.put("name", rs.getString("supplier_name"));
                supplier.put("phone", rs.getString("phone"));
                supplier.put("email", rs.getString("email"));

                suppliers.add(supplier);
            }

        } catch (SQLException e) {
            System.out.println("Error getting suppliers: " + e.getMessage());
        }

        return suppliers;
    }

    // READ - CONSOLE
    public void viewSuppliers() {

        String sql = "SELECT supplier_id, supplier_name, phone, email FROM suppliers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("supplier_id") +
                    " | Name: " + rs.getString("supplier_name") +
                    " | Phone: " + rs.getString("phone") +
                    " | Email: " + rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error viewing suppliers: " + e.getMessage());
        }
    }

    // UPDATE
    public void updateSupplier(
            int supplierId,
            String supplierName,
            String phone,
            String email) {

        String sql = "UPDATE suppliers SET supplier_name = ?, phone = ?, email = ? WHERE supplier_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, supplierName);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setInt(4, supplierId);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error updating supplier: " + e.getMessage());
        }
    }

    // DELETE
    public void deleteSupplier(int supplierId) {

        String sql = "DELETE FROM suppliers WHERE supplier_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, supplierId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error deleting supplier: " + e.getMessage());
        }
    }

    // COUNT
    public int getSupplierCount() {

        String sql = "SELECT COUNT(*) FROM suppliers";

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
    public Map<String, Object> getSupplierById(int supplierId) {

    Map<String, Object> supplier = new HashMap<>();

    String sql = "SELECT supplier_id, supplier_name, phone, email " +
                 "FROM suppliers WHERE supplier_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, supplierId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                supplier.put("id", rs.getInt("supplier_id"));
                supplier.put("name", rs.getString("supplier_name"));
                supplier.put("phone", rs.getString("phone"));
                supplier.put("email", rs.getString("email"));
            }
        }

    } catch (SQLException e) {
        System.out.println(
                "Error getting supplier: " + e.getMessage()
        );
    }

    return supplier;
}
}