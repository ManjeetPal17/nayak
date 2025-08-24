package com.example.nykaa.controller;

import com.example.nykaa.model.Product;
import com.example.nykaa.repo.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepo;
    public ProductController(ProductRepository productRepo){ this.productRepo = productRepo; }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model){
        Product p = productRepo.findById(id).orElse(null);
        model.addAttribute("p", p);
        return "product";
    }

    @GetMapping("/search")
    public String search(@RequestParam String q, Model model){
        var results = productRepo.findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(q,q);
        model.addAttribute("products", results);
        return "home";
    }
}
