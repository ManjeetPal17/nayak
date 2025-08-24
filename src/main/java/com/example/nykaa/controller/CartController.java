package com.example.nykaa.controller;

import com.example.nykaa.model.Product;
import com.example.nykaa.repo.ProductRepository;
import com.example.nykaa.dto.CartItemDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final ProductRepository productRepo;
    public CartController(ProductRepository productRepo){ this.productRepo = productRepo; }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, HttpSession session){
        Map<Long,Integer> cart = (Map<Long,Integer>) session.getAttribute("CART");
        if(cart == null){ cart = new HashMap<>(); }
        cart.put(productId, cart.getOrDefault(productId,0) + 1);
        session.setAttribute("CART", cart);
        session.setAttribute("cartSize", cart.values().stream().mapToInt(i->i).sum());
        return "redirect:/cart";
    }

    @GetMapping
    public String viewCart(Model m, HttpSession session){
        Map<Long,Integer> cart = (Map<Long,Integer>) session.getAttribute("CART");
        if(cart == null || cart.isEmpty()){ m.addAttribute("items", Collections.emptyList()); m.addAttribute("total", 0); return "cart"; }
        List<CartItemDto> items = new ArrayList<>();
        for(var e: cart.entrySet()){
            Product p = productRepo.findById(e.getKey()).orElse(null);
            if(p!=null) items.add(new CartItemDto(p, e.getValue()));
        }
        m.addAttribute("items", items);
        m.addAttribute("total", items.stream().mapToDouble(i->i.getProduct().getPrice()*i.getQty()).sum());
        return "cart";
    }

    @PostMapping("/remove")
    public String remove(@RequestParam Long productId, HttpSession session){
        Map<Long,Integer> cart = (Map<Long,Integer>) session.getAttribute("CART");
        if(cart != null){
            cart.remove(productId);
            session.setAttribute("CART", cart);
            session.setAttribute("cartSize", cart.values().stream().mapToInt(i->i).sum());
        }
        return "redirect:/cart";
    }
}
