package com.inventory.controller;

import com.inventory.ProductDAO;
import com.inventory.SupplierDAO;
import com.inventory.CategoryDAO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        ProductDAO productDAO = new ProductDAO();
        SupplierDAO supplierDAO = new SupplierDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        int productCount = productDAO.getProductCount();

System.out.println("PRODUCT COUNT = " + productCount);

model.addAttribute("productCount", productCount);
        model.addAttribute("supplierCount", supplierDAO.getSupplierCount());
        model.addAttribute("categoryCount", categoryDAO.getCategoryCount());

        return "index";
    }
}