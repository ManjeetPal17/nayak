package com.example.nykaa.config;

import com.example.nykaa.model.Product;
import com.example.nykaa.repo.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataInitializer {
    private final ProductRepository productRepository;
    public DataInitializer(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @PostConstruct
    public void init(){
        if(productRepository.count() == 0){
            productRepository.saveAll(List.of(
                new Product("Radiant Glow Serum","GlowCo","Skincare","Brightening serum for daily use",499.0,699.0,"/images/serum.jpg"),
                new Product("Velvet Matte Lipstick","ColorLux","Makeup","Long-lasting matte lipstick",299.0,499.0,"/images/lipstick.jpg"),
                new Product("Herbal Shampoo","HairCare","Hair","Sulfate-free herbal shampoo",199.0,299.0,"/images/shampoo.jpg")
            ));
        }
    }
}
