package com.ved.SpringCore;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ShoppingCart {

    private int cartId = 5001;
    private String customerName = "Rahul Sharma";

    @Autowired
    private Product product;

    public void display() {

        System.out.println("Cart Id       : " + cartId);
        System.out.println("Customer Name : " + customerName);

        System.out.println("\nProduct Details");
        System.out.println("---------------");
        System.out.println("Product Id    : " + product.getProductId());
        System.out.println("Product Name  : " + product.getProductName());
        System.out.println("Price         : " + product.getPrice());
    }
}