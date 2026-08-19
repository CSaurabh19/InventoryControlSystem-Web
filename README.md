# Inventory Control System

A simple DBMS mini project developed using Java, JDBC, Maven, and MySQL.

The project is designed as a college-level database management system project to demonstrate fundamental DBMS concepts such as CRUD operations, primary keys, foreign keys, SQL JOINs, and MySQL triggers.

---

## 1. Project Objective

The objective of this project is to develop a simple Inventory Control System that allows users to:

- Add, view, update, and delete products
- Add, view, update, and delete suppliers
- Add and view categories
- Record stock IN and OUT transactions
- Automatically update product stock using a MySQL trigger
- Display products with supplier information using SQL JOINs
- Display products with category and supplier information using multiple-table JOINs

The application is console-based and is designed to be simple and easy to understand.

---

## 2. Technologies Used

- Java 25
- JDBC
- MySQL 8.4.11
- MySQL Connector/J
- Apache Maven
- Visual Studio Code
- MySQL Workbench

---

## 3. Project Features

### Product Management

- Add product
- View products
- Update product
- Delete product

### Supplier Management

- Add supplier
- View suppliers
- Update supplier
- Delete supplier

### Category Management

- Add category
- View categories

### Stock Management

- Add stock IN transaction
- Add stock OUT transaction
- View stock transactions
- Automatically update product stock using a MySQL trigger
- Prevent stock from becoming negative

### SQL JOINs

- Products with supplier details
- Products with category and supplier details

---

## 4. Project Structure

```text
InventoryControlSystem/
│
├── database/
│   └── inventory_db.sql
│
├── src/
│   └── main/
│       └── java/
│           ├── Main.java
│           ├── DBConnection.java
│           ├── ProductDAO.java
│           ├── SupplierDAO.java
│           ├── CategoryDAO.java
│           └── StockTransactionDAO.java
│
├── .gitignore
├── pom.xml
└── README.md