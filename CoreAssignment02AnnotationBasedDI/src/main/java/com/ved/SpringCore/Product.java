package com.ved.SpringCore;


import org.springframework.stereotype.Component;

@Component
public class Product {

    private int productId = 201;
    private String productName = "Wireless Mouse";
    private double price = 899.0;

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}