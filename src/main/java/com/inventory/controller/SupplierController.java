package com.inventory.controller;

import com.inventory.SupplierDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SupplierController {

    private final SupplierDAO supplierDAO = new SupplierDAO();

    // VIEW ALL SUPPLIERS
    @GetMapping("/suppliers")
    public String suppliers(Model model) {

        model.addAttribute(
                "suppliers",
                supplierDAO.getAllSuppliers()
        );

        model.addAttribute(
                "supplierCount",
                supplierDAO.getSupplierCount()
        );

        return "suppliers";
    }

    // ADD SUPPLIER PAGE
    @GetMapping("/suppliers/add")
    public String addSupplierPage() {

        return "add-supplier";
    }

    // SAVE SUPPLIER
    @PostMapping("/suppliers/add")
    public String addSupplier(
            @RequestParam String supplierName,
            @RequestParam String phone,
            @RequestParam String email) {

        supplierDAO.addSupplier(
                supplierName,
                phone,
                email
        );

        return "redirect:/suppliers";
    }

    // EDIT SUPPLIER PAGE
    @GetMapping("/suppliers/edit")
    public String editSupplierPage(
            @RequestParam int id,
            Model model) {

        model.addAttribute(
                "supplier",
                supplierDAO.getSupplierById(id)
        );

        return "edit-supplier";
    }

    // UPDATE SUPPLIER
    @PostMapping("/suppliers/edit")
    public String updateSupplier(
            @RequestParam int supplierId,
            @RequestParam String supplierName,
            @RequestParam String phone,
            @RequestParam String email) {

        supplierDAO.updateSupplier(
                supplierId,
                supplierName,
                phone,
                email
        );

        return "redirect:/suppliers";
    }

    // DELETE SUPPLIER
    @GetMapping("/suppliers/delete")
    public String deleteSupplier(
            @RequestParam int id) {

        supplierDAO.deleteSupplier(id);

        return "redirect:/suppliers";
    }
}