package com.inventory.controller;

import com.inventory.ProductDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class ProductController {

    private final ProductDAO productDAO = new ProductDAO();

    // ==============================
    // VIEW ALL PRODUCTS
    // ==============================
    @GetMapping("/products")
    public String products(Model model) {

        model.addAttribute("products", productDAO.getAllProducts());

        return "products";
    }


    // ==============================
    // OPEN ADD PRODUCT PAGE
    // ==============================
    @GetMapping("/products/add")
    public String addProductPage() {

        return "add-product";
    }


    // ==============================
    // SAVE NEW PRODUCT
    // ==============================
    @PostMapping("/products/add")
    public String addProduct(
            @RequestParam String productName,
            @RequestParam int categoryId,
            @RequestParam int supplierId,
            @RequestParam double price) {

        productDAO.addProduct(
                productName,
                categoryId,
                supplierId,
                price
        );

        return "redirect:/products";
    }


    // ==============================
    // OPEN EDIT PRODUCT PAGE
    // ==============================
    @GetMapping("/products/edit")
    public String editProductPage(
            @RequestParam int id,
            Model model) {

        Map<String, Object> product = productDAO.getProductById(id);

        model.addAttribute("product", product);

        return "edit-product";
    }


    // ==============================
    // UPDATE PRODUCT
    // ==============================
    @PostMapping("/products/edit")
    public String updateProduct(
            @RequestParam int productId,
            @RequestParam String productName,
            @RequestParam int categoryId,
            @RequestParam int supplierId,
            @RequestParam double price) {

        productDAO.updateProduct(
                productId,
                productName,
                categoryId,
                supplierId,
                price
        );

        return "redirect:/products";
    }


    // ==============================
    // DELETE PRODUCT
    // ==============================
    @GetMapping("/products/delete")
    public String deleteProduct(
            @RequestParam int id) {

        productDAO.deleteProduct(id);

        return "redirect:/products";
    }
}