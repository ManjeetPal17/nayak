package com.example.nykaa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.nykaa.model.Product;
import com.example.nykaa.repo.ProductRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductRepository productRepo;

    public AdminController(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    // Dashboard page - list all products
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("products", productRepo.findAll());
        return "admin/dashboard"; // templates/admin/dashboard.html
    }

    // Show form to add new product
    @GetMapping("/products/new")
    public String newProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "admin/product-form"; // templates/admin/product-form.html
    }

    // Save new product
    @PostMapping("/products")
    public String saveProduct(@ModelAttribute Product product) {
        productRepo.save(product);
        return "redirect:/admin/dashboard";
    }

    // Show form to edit existing product
    @GetMapping("/products/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        Product product = productRepo.findById(id).orElseThrow(
            () -> new IllegalArgumentException("Invalid product Id:" + id)
        );
        model.addAttribute("product", product);
        return "admin/product-form"; // reuse same form for edit
    }

    // Update existing product
    @PostMapping("/products/update/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute Product product) {
        product.setId(id); // ensure correct product ID is set
        productRepo.save(product);
        return "redirect:/admin/dashboard";
    }

    // Delete product
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepo.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}
