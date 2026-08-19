package com.inventory.controller;

import com.inventory.ProductDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InventoryController {

    private final ProductDAO productDAO = new ProductDAO();

    @GetMapping("/inventory")
    public String inventoryPage(Model model) {

        model.addAttribute(
                "products",
                productDAO.getAllProducts()
        );

        return "inventory";
    }
}