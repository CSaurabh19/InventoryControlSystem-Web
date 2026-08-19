package com.inventory.controller;

import com.inventory.CategoryDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CategoryController {

    private final CategoryDAO categoryDAO = new CategoryDAO();

    // VIEW ALL CATEGORIES
    @GetMapping("/categories")
    public String categories(Model model) {

        model.addAttribute(
                "categories",
                categoryDAO.getAllCategories()
        );

        return "categories";
    }

    // OPEN ADD CATEGORY PAGE
    @GetMapping("/categories/add")
    public String addCategoryPage() {

        return "add-category";
    }

    // SAVE NEW CATEGORY
    @PostMapping("/categories/add")
    public String addCategory(
            @RequestParam String categoryName) {

        categoryDAO.addCategory(categoryName);

        return "redirect:/categories";
    }

    // OPEN EDIT CATEGORY PAGE
    @GetMapping("/categories/edit")
    public String editCategoryPage(
            @RequestParam int id,
            Model model) {

        model.addAttribute(
                "category",
                categoryDAO.getCategoryById(id)
        );

        return "edit-category";
    }

    // UPDATE CATEGORY
    @PostMapping("/categories/edit")
    public String updateCategory(
            @RequestParam int categoryId,
            @RequestParam String categoryName) {

        categoryDAO.updateCategory(
                categoryId,
                categoryName
        );

        return "redirect:/categories";
    }

    // DELETE CATEGORY
    @GetMapping("/categories/delete")
    public String deleteCategory(
            @RequestParam int id) {

        categoryDAO.deleteCategory(id);

        return "redirect:/categories";
    }
}