package com.inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ProductDAO productDAO = new ProductDAO();
    private static final SupplierDAO supplierDAO = new SupplierDAO();
    private static final CategoryDAO categoryDAO = new CategoryDAO();
    private static final StockTransactionDAO stockTransactionDAO =
            new StockTransactionDAO();

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("      INVENTORY CONTROL SYSTEM");
        System.out.println("======================================");

        if (!testDatabaseConnection()) {
            System.out.println("Unable to connect to the database.");
            System.out.println("Please check DBConnection.java.");
            return;
        }

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    productDAO.viewProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    addSupplier();
                    break;

                case 6:
                    supplierDAO.viewSuppliers();
                    break;

                case 7:
                    updateSupplier();
                    break;

                case 8:
                    deleteSupplier();
                    break;

                case 9:
                    addCategory();
                    break;

                case 10:
                    categoryDAO.viewCategories();
                    break;

                case 11:
                    addStockTransaction();
                    break;

                case 12:
                    stockTransactionDAO.viewStockTransactions();
                    break;

                case 13:
                    productDAO.viewProductsWithSupplier();
                    break;

                case 14:
                    productDAO.viewProductsWithCategoryAndSupplier();
                    break;

                case 15:
                    running = false;
                    System.out.println("Thank you for using Inventory Control System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1-15.");
            }
        }

        scanner.close();
    }


    // ==========================================
    // DISPLAY MENU
    // ==========================================
    private static void displayMenu() {

        System.out.println();
        System.out.println("===== INVENTORY CONTROL SYSTEM =====");

        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");

        System.out.println("5. Add Supplier");
        System.out.println("6. View Suppliers");
        System.out.println("7. Update Supplier");
        System.out.println("8. Delete Supplier");

        System.out.println("9. Add Category");
        System.out.println("10. View Categories");

        System.out.println("11. Add Stock Transaction");
        System.out.println("12. View Stock Transactions");

        System.out.println("13. View Products with Supplier Details");
        System.out.println("14. View Products with Category and Supplier Details");

        System.out.println("15. Exit");

        System.out.println("===================================");
    }


    // ==========================================
    // TEST DATABASE CONNECTION
    // ==========================================
    private static boolean testDatabaseConnection() {

        try (Connection con = DBConnection.getConnection()) {

            if (con != null && !con.isClosed()) {
                System.out.println("Database connection successful!");
                return true;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database connection failed: " + e.getMessage()
            );
        }

        return false;
    }


    // ==========================================
    // PRODUCT METHODS
    // ==========================================

    private static void addProduct() {

        System.out.println("\n===== ADD PRODUCT =====");

        String productName = readNonEmptyString("Enter product name: ");

        double price = readNonNegativeDouble("Enter product price: ");

        int categoryId = readExistingId(
                "Enter category ID: ",
                "categories",
                "category_id"
        );

        int supplierId = readExistingId(
                "Enter supplier ID: ",
                "suppliers",
                "supplier_id"
        );

        productDAO.addProduct(
                productName,
                categoryId,
                supplierId,
                price
        );
    }


    private static void updateProduct() {

        System.out.println("\n===== UPDATE PRODUCT =====");

        int productId = readExistingId(
                "Enter product ID to update: ",
                "products",
                "product_id"
        );

        String productName = readNonEmptyString("Enter new product name: ");

        double price = readNonNegativeDouble("Enter new price: ");

        int categoryId = readExistingId(
                "Enter new category ID: ",
                "categories",
                "category_id"
        );

        int supplierId = readExistingId(
                "Enter new supplier ID: ",
                "suppliers",
                "supplier_id"
        );

        productDAO.updateProduct(
                productId,
                productName,
                categoryId,
                supplierId,
                price
        );
    }


    private static void deleteProduct() {

        System.out.println("\n===== DELETE PRODUCT =====");

        int productId = readExistingId(
                "Enter product ID to delete: ",
                "products",
                "product_id"
        );

        productDAO.deleteProduct(productId);
    }


    // ==========================================
    // SUPPLIER METHODS
    // ==========================================

    private static void addSupplier() {

        System.out.println("\n===== ADD SUPPLIER =====");

        String supplierName =
                readNonEmptyString("Enter supplier name: ");

        String phone =
                readNonEmptyString("Enter phone number: ");

        String email =
                readNonEmptyString("Enter email: ");

        supplierDAO.addSupplier(
                supplierName,
                phone,
                email
        );
    }


    private static void updateSupplier() {

        System.out.println("\n===== UPDATE SUPPLIER =====");

        int supplierId = readExistingId(
                "Enter supplier ID to update: ",
                "suppliers",
                "supplier_id"
        );

        String supplierName =
                readNonEmptyString("Enter new supplier name: ");

        String phone =
                readNonEmptyString("Enter new phone number: ");

        String email =
                readNonEmptyString("Enter new email: ");

        supplierDAO.updateSupplier(
                supplierId,
                supplierName,
                phone,
                email
        );
    }


    private static void deleteSupplier() {

        System.out.println("\n===== DELETE SUPPLIER =====");

        int supplierId = readExistingId(
                "Enter supplier ID to delete: ",
                "suppliers",
                "supplier_id"
        );

        supplierDAO.deleteSupplier(supplierId);
    }


    // ==========================================
    // CATEGORY METHODS
    // ==========================================

    private static void addCategory() {

        System.out.println("\n===== ADD CATEGORY =====");

        String categoryName =
                readNonEmptyString("Enter category name: ");

        categoryDAO.addCategory(categoryName);
    }


    // ==========================================
    // STOCK TRANSACTION METHODS
    // ==========================================

    private static void addStockTransaction() {

        System.out.println("\n===== ADD STOCK TRANSACTION =====");

        int productId = readExistingId(
                "Enter product ID: ",
                "products",
                "product_id"
        );

        String transactionType;

        while (true) {

            transactionType = readNonEmptyString(
                    "Enter transaction type (IN/OUT): "
            ).toUpperCase();

            if (transactionType.equals("IN")
                    || transactionType.equals("OUT")) {

                break;
            }

            System.out.println(
                    "Invalid transaction type. Enter IN or OUT."
            );
        }

        int quantity = readPositiveInt(
                "Enter quantity: "
        );

        stockTransactionDAO.addStockTransaction(
                productId,
                transactionType,
                quantity
        );
    }


    // ==========================================
    // INPUT VALIDATION METHODS
    // ==========================================

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a number."
                );
            }
        }
    }


    private static int readPositiveInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println(
                    "Value must be greater than 0."
            );
        }
    }


    private static double readNonNegativeDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                double value = Double.parseDouble(
                        scanner.nextLine().trim()
                );

                if (value >= 0) {
                    return value;
                }

                System.out.println(
                        "Price cannot be negative."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid price. Please enter a number."
                );
            }
        }
    }


    private static String readNonEmptyString(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                    "This field cannot be empty."
            );
        }
    }


    // ==========================================
    // CHECK WHETHER ID EXISTS
    // ==========================================

    private static int readExistingId(
            String message,
            String tableName,
            String idColumn) {

        while (true) {

            int id = readPositiveInt(message);

            if (recordExists(tableName, idColumn, id)) {
                return id;
            }

            System.out.println(
                    "No record found with ID " + id + "."
            );
        }
    }


    private static boolean recordExists(
            String tableName,
            String idColumn,
            int id) {

        String sql =
                "SELECT 1 FROM " +
                tableName +
                " WHERE " +
                idColumn +
                " = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error checking database record: "
                    + e.getMessage()
            );

            return false;
        }
    }
}