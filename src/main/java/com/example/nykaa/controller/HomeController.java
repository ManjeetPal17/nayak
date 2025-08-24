package com.example.nykaa.controller;

import com.example.nykaa.model.Product;
import com.example.nykaa.repo.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {
    private final ProductRepository productRepo;
    public HomeController(ProductRepository productRepo){ this.productRepo = productRepo; }

    @GetMapping({"/", "/home"})
    public String home(Model model, @RequestParam(required=false) String cat){
        List<Product> products;
        if(cat != null && !cat.isBlank()){
            products = productRepo.findByCategory(cat);
        } else {
            products = productRepo.findAll();
        }
        model.addAttribute("products", products);
        return "home";
    }
}
