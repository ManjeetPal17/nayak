package com.example.nykaa.dto;

import com.example.nykaa.model.Product;

public class CartItemDto {
    private Product product;
    private int qty;

    public CartItemDto(Product product, int qty){ this.product = product; this.qty = qty; }

    public Product getProduct(){ return product; }
    public void setProduct(Product product){ this.product = product; }

    public int getQty(){ return qty; }
    public void setQty(int qty){ this.qty = qty; }
}
