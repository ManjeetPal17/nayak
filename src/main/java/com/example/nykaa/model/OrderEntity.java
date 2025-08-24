package com.example.nykaa.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private double total;
    private LocalDateTime createdAt = LocalDateTime.now();
    private String status = "PLACED";

    public OrderEntity(){}

    public OrderEntity(String username, double total){
        this.username = username;
        this.total = total;
    }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getUsername(){ return username; }
    public void setUsername(String username){ this.username = username; }

    public double getTotal(){ return total; }
    public void setTotal(double total){ this.total = total; }

    public LocalDateTime getCreatedAt(){ return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt){ this.createdAt = createdAt; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }
}
