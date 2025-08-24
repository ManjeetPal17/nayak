package com.example.nykaa.controller;

import com.example.nykaa.model.OrderEntity;
import com.example.nykaa.model.Product;
import com.example.nykaa.repo.OrderRepository;
import com.example.nykaa.repo.ProductRepository;
import com.example.nykaa.dto.CartItemDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;
    public CheckoutController(ProductRepository productRepo, OrderRepository orderRepo){
        this.productRepo = productRepo; this.orderRepo = orderRepo;
    }

    @GetMapping
    public String checkoutPage(Model model, HttpSession session){
        Map<Long,Integer> cart = (Map<Long,Integer>) session.getAttribute("CART");
        if(cart == null || cart.isEmpty()){ model.addAttribute("items", Collections.emptyList()); model.addAttribute("total", 0); return "checkout"; }
        List<CartItemDto> items = new ArrayList<>();
        for(var e: cart.entrySet()){
            Product p = productRepo.findById(e.getKey()).orElse(null);
            if(p!=null) items.add(new CartItemDto(p, e.getValue()));
        }
        double total = items.stream().mapToDouble(i->i.getProduct().getPrice()*i.getQty()).sum();
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "checkout";
    }

    @PostMapping("/pay")
    public String pay(@RequestParam String paymentMethod, HttpSession session, Model model){
        Map<Long,Integer> cart = (Map<Long,Integer>) session.getAttribute("CART");
        if(cart == null || cart.isEmpty()){ model.addAttribute("msg", "Cart empty"); return "payment"; }
        double total = 0;
        for(var e: cart.entrySet()){
            Product p = productRepo.findById(e.getKey()).orElse(null);
            if(p!=null) total += p.getPrice() * e.getValue();
        }
        // create simple order with username from session (not required for demo)
        String username = "guest";
        OrderEntity order = new OrderEntity(username, total);
        orderRepo.save(order);

        // clear cart
        session.removeAttribute("CART");
        session.setAttribute("cartSize", 0);

        model.addAttribute("order", order);
        model.addAttribute("msg", "Payment successful (simulated) via " + paymentMethod);
        return "payment";
    }
}
