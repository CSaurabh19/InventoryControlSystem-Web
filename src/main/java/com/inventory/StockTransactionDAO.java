package com.inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StockTransactionDAO {

    // ==========================================
    // STOCK IN / STOCK OUT
    // ==========================================

    public boolean addStockTransaction(int productId,
                                       String transactionType,
                                       int quantity) {

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0.");
            return false;
        }

        if (!transactionType.equals("IN") &&
            !transactionType.equals("OUT")) {

            System.out.println("Invalid transaction type.");
            return false;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            // Start transaction
            con.setAutoCommit(false);

            // ------------------------------------------
            // Check current stock
            // ------------------------------------------

            String stockSql =
                    "SELECT stock_quantity " +
                    "FROM products " +
                    "WHERE product_id = ?";

            int currentStock;

            try (PreparedStatement ps =
                         con.prepareStatement(stockSql)) {

                ps.setInt(1, productId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Product not found.");
                        con.rollback();
                        return false;
                    }

                    currentStock =
                            rs.getInt("stock_quantity");
                }
            }


            // ------------------------------------------
            // Calculate new stock
            // ------------------------------------------

            int newStock;

            if (transactionType.equals("IN")) {

                newStock = currentStock + quantity;

            } else {

                // Stock OUT

                if (quantity > currentStock) {

                    System.out.println(
                        "Insufficient stock. " +
                        "Current stock: " + currentStock
                    );

                    con.rollback();
                    return false;
                }

                newStock = currentStock - quantity;
            }


            // ------------------------------------------
            // Update product stock
            // ------------------------------------------

            String updateStockSql =
                    "UPDATE products " +
                    "SET stock_quantity = ? " +
                    "WHERE product_id = ?";

            try (PreparedStatement ps =
                         con.prepareStatement(updateStockSql)) {

                ps.setInt(1, newStock);
                ps.setInt(2, productId);

                ps.executeUpdate();
            }


            // ------------------------------------------
            // Record transaction
            // ------------------------------------------

            String transactionSql =
                    "INSERT INTO stock_transactions " +
                    "(product_id, transaction_type, quantity) " +
                    "VALUES (?, ?, ?)";

            try (PreparedStatement ps =
                         con.prepareStatement(transactionSql)) {

                ps.setInt(1, productId);
                ps.setString(2, transactionType);
                ps.setInt(3, quantity);

                ps.executeUpdate();
            }


            // ------------------------------------------
            // Commit
            // ------------------------------------------

            con.commit();

            System.out.println(
                "Stock transaction completed successfully!"
            );

            System.out.println(
                "Previous stock: " + currentStock
            );

            System.out.println(
                "New stock: " + newStock
            );

            return true;

        } catch (SQLException e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException rollbackError) {

                System.out.println(
                    "Rollback error: " +
                    rollbackError.getMessage()
                );
            }

            System.out.println(
                "Error adding stock transaction: " +
                e.getMessage()
            );

            return false;

        } finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException e) {

                System.out.println(
                    "Error closing connection: " +
                    e.getMessage()
                );
            }
        }
    }


    // ==========================================
    // READ - Get All Stock Transactions
    // ==========================================

    public List<Map<String, Object>> getAllStockTransactions() {

        List<Map<String, Object>> transactions =
                new ArrayList<>();

        String sql =
                "SELECT st.transaction_id, " +
                "st.product_id, " +
                "p.product_name, " +
                "st.transaction_type, " +
                "st.quantity, " +
                "st.transaction_date " +
                "FROM stock_transactions st " +
                "INNER JOIN products p " +
                "ON st.product_id = p.product_id " +
                "ORDER BY st.transaction_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> transaction =
                        new HashMap<>();

                transaction.put(
                    "id",
                    rs.getInt("transaction_id")
                );

                transaction.put(
                    "productId",
                    rs.getInt("product_id")
                );

                transaction.put(
                    "productName",
                    rs.getString("product_name")
                );

                transaction.put(
                    "type",
                    rs.getString("transaction_type")
                );

                transaction.put(
                    "quantity",
                    rs.getInt("quantity")
                );

                transaction.put(
                    "date",
                    rs.getTimestamp("transaction_date")
                );

                transactions.add(transaction);
            }

        } catch (SQLException e) {

            System.out.println(
                "Error getting stock transactions: " +
                e.getMessage()
            );
        }

        return transactions;
    }


    // ==========================================
    // READ - Console View
    // ==========================================

    public void viewStockTransactions() {

        List<Map<String, Object>> transactions =
                getAllStockTransactions();

        System.out.println(
            "\n===== STOCK TRANSACTION LIST ====="
        );

        for (Map<String, Object> transaction :
                transactions) {

            System.out.println(
                "Transaction ID: " +
                transaction.get("id") +

                " | Product: " +
                transaction.get("productName") +

                " | Type: " +
                transaction.get("type") +

                " | Quantity: " +
                transaction.get("quantity") +

                " | Date: " +
                transaction.get("date")
            );
        }
    }
}