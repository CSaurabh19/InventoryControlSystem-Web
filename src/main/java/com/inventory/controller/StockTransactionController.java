package com.inventory.controller;

import com.inventory.ProductDAO;
import com.inventory.StockTransactionDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StockTransactionController {

    private final StockTransactionDAO stockTransactionDAO =
            new StockTransactionDAO();

    private final ProductDAO productDAO =
            new ProductDAO();


    // ==========================================
    // STOCK MANAGEMENT PAGE
    // ==========================================

    @GetMapping("/stock")
    public String stockPage(Model model) {

        model.addAttribute(
                "products",
                productDAO.getAllProducts()
        );

        model.addAttribute(
                "transactions",
                stockTransactionDAO.getAllStockTransactions()
        );

        return "stock";
    }


    // ==========================================
    // ADD STOCK / STOCK IN
    // ==========================================

    @PostMapping("/stock/in")
    public String stockIn(
            @RequestParam("productId") int productId,
            @RequestParam("quantity") int quantity) {

        stockTransactionDAO.addStockTransaction(
                productId,
                "IN",
                quantity
        );

        return "redirect:/stock";
    }


    // ==========================================
    // REMOVE STOCK / STOCK OUT
    // ==========================================

    @PostMapping("/stock/out")
    public String stockOut(
            @RequestParam("productId") int productId,
            @RequestParam("quantity") int quantity) {

        stockTransactionDAO.addStockTransaction(
                productId,
                "OUT",
                quantity
        );

        return "redirect:/stock";
    }
}